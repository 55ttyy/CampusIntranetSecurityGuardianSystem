package com.ws.quartz.task;

import com.ws.quartz.dto.DeviceInfo;
import com.ws.system.domain.WsSwitch;
import com.ws.system.service.IWsSwitchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class DeviceTask {
    //定时任务，定期访问交换机中心的接口，获取设备信息   然后同步到mysql
    @Autowired
    private IWsSwitchService switchService;

    public void syncStatus() {

        //1.模拟https请求  获取所有在线设备信息
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<DeviceInfo> responseEntity = restTemplate.getForEntity(
                "https:localhost:9999/switch/list", DeviceInfo.class /*以DeviceCenter类的形式*/);
        DeviceInfo result = responseEntity.getBody();   //获取响应体
        for (WsSwitch device : result.getData()) {
            device.setOnlineStatus(1L);
        }
        //2.将对象同步到mysql中
        //全量更新  无法显示离线设备


        //增量更新
        //插入到mysql中
        switchService.syncDeviceStatus(result.getData());
    }
}