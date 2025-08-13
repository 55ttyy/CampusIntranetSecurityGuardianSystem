package com.ws.quartz.task;

import cn.hutool.core.lang.Snowflake;
import com.ws.quartz.dto.DeviceInfo;
import com.ws.system.domain.WsSwitch;
import com.ws.system.service.IWsSwitchService;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.xml.crypto.Data;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component("deviceTask")
public class DeviceTask {
    //定时任务，定期访问交换机中心的接口，获取设备信息   然后同步到mysql
    @Autowired
    private IWsSwitchService switchService;

    private Snowflake snowflake = new Snowflake(1, 1);

    public void syncStatus() {

        //1.模拟https请求  获取所有在线设备信息
        RestTemplate restTemplate = new RestTemplate();
        DeviceInfo result = new DeviceInfo();
        try{
            ResponseEntity<DeviceInfo> responseEntity = restTemplate.getForEntity(
                    "http://8.152.5.132:9999/switch/list", DeviceInfo.class /*以DeviceCenter类的形式*/);
            result = responseEntity.getBody();
        }catch (Exception e)
        {
            e.printStackTrace();
        }
          //获取响应体

        // 1. 获取在线交换机列表
        List<WsSwitch> onlineSwitchList = result.getData();
        // 2.获取mysql中所有交换机
        List<WsSwitch> wsSwitches = switchService.selectWsSwitchList(new WsSwitch());

        // 情况1如果两个 列表都为空 就 什么也不做
        if(onlineSwitchList == null &&  wsSwitches == null)
        {
            return;
        }
        // 如果 在线交换机列表不为空，而mysql 数据库 数据为空 全部插入
        if(onlineSwitchList != null && wsSwitches == null)
        {
            for (WsSwitch onlineSwitch : onlineSwitchList)
            {
                onlineSwitch.setSwitchId(String.valueOf(snowflake.nextId()));
                onlineSwitch.setOnlineStatus(0L);
                // 当前交换机 为上线时间
                onlineSwitch.setOnlineTime(System.currentTimeMillis());
                switchService.insertWsSwitch(onlineSwitch);
            }
            return;
        }
        // 如果 在线交换机列表为空，而mysql 数据库 数据不为空 全部更新为离线
        if(onlineSwitchList == null && wsSwitches != null)
        {
            for (WsSwitch wsSwitch : wsSwitches)
            {
                wsSwitch.setOnlineStatus(2L);
                wsSwitch.setOfflineTime(System.currentTimeMillis());
                switchService.updateWsSwitch(wsSwitch);
            }
            return;
        }

        // 两者都不为空
        List<String> onlineSwitchNumber = onlineSwitchList.stream().map(WsSwitch::getSwitchNumber).collect(Collectors.toList());
        List<String> mySqlSwitchNumber = wsSwitches.stream().map(WsSwitch::getSwitchNumber).collect(Collectors.toList());
        // 找出需要 需要插入的 修改 为在线的  修改为离线的

        List<WsSwitch> insertSwitchList = onlineSwitchList.stream()
                .filter( s -> (!mySqlSwitchNumber.contains(s.getSwitchNumber()))).collect(Collectors.toList());
        System.out.println("insertSwitchList = " + insertSwitchList);
        List<WsSwitch> upDateToOnlineList = onlineSwitchList.stream()
                .filter( s -> mySqlSwitchNumber.contains(s.getSwitchNumber())).collect(Collectors.toList());
        System.out.println("upDateToOnlineList = " + upDateToOnlineList);
        List<WsSwitch> upDateToOfflineList = wsSwitches.stream()
                .filter( s -> (!onlineSwitchNumber.contains(s.getSwitchNumber()))).collect(Collectors.toList());
        System.out.println("upDateToOfflineList = " + upDateToOfflineList);

        for (WsSwitch wsSwitch : insertSwitchList)
        {
            wsSwitch.setSwitchId(String.valueOf(snowflake.nextId()));
            wsSwitch.setOnlineStatus(0L);
            wsSwitch.setOnlineTime(System.currentTimeMillis());
            switchService.insertWsSwitch(wsSwitch);
        }
        for (WsSwitch wsSwitch : upDateToOnlineList)
        {
            wsSwitch.setOnlineStatus(0L);
            wsSwitch.setOnlineTime(System.currentTimeMillis());
            switchService.updateWsSwitchByNumber(wsSwitch);
        }
        for (WsSwitch wsSwitch : upDateToOfflineList)
        {
            wsSwitch.setOnlineStatus(2L);
            wsSwitch.setOfflineTime(System.currentTimeMillis());
            switchService.updateWsSwitchByNumber(wsSwitch);
        }
    }
}