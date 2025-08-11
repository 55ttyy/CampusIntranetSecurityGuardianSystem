package com.ws.system.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.WsSwitchMapper;
import com.ws.system.domain.WsSwitch;
import com.ws.system.service.IWsSwitchService;

/**
 * 交换机设备信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-05
 */
@Service
public class WsSwitchServiceImpl implements IWsSwitchService 
{
    @Autowired
    private WsSwitchMapper wsSwitchMapper;

    /**
     * 查询交换机设备信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 交换机设备信息
     */
    @Override
    public WsSwitch selectWsSwitchBySwitchId(String switchId)
    {
        return wsSwitchMapper.selectWsSwitchBySwitchNumber(switchId);
    }

    /**
     * 查询交换机设备信息列表
     * 
     * @param wsSwitch 交换机设备信息
     * @return 交换机设备信息
     */
    @Override
    public List<WsSwitch> selectWsSwitchList(WsSwitch wsSwitch)
    {
        return wsSwitchMapper.selectWsSwitchList(wsSwitch);
    }

    /**
     * 新增交换机设备信息
     * 
     * @param wsSwitch 交换机设备信息
     * @return 结果
     */
    @Override
    public int insertWsSwitch(WsSwitch wsSwitch)
    {
        return wsSwitchMapper.insertWsSwitch(wsSwitch);
    }

    /**
     * 修改交换机设备信息
     * 
     * @param wsSwitch 交换机设备信息
     * @return 结果
     */
    @Override
    public int updateWsSwitch(WsSwitch wsSwitch)
    {
        return wsSwitchMapper.updateWsSwitch(wsSwitch);
    }

    @Override
    public int updateWsSwitchByNumber(WsSwitch wsSwitch)
    {
        return wsSwitchMapper.updateWsSwitchByNumber(wsSwitch);
    }

    /**
     * 批量删除交换机设备信息
     * 
     * @param switchIds 需要删除的交换机设备信息主键
     * @return 结果
     */
    @Override
    public int deleteWsSwitchBySwitchIds(String[] switchIds)
    {
        return wsSwitchMapper.deleteWsSwitchBySwitchIds(switchIds);
    }

    /**
     * 删除交换机设备信息信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 结果
     */
    @Override
    public int deleteWsSwitchBySwitchId(String switchId)
    {
        return wsSwitchMapper.deleteWsSwitchBySwitchId(switchId);
    }

    @Override
    public int syncDeviceStatus(List<WsSwitch> deviceCurrent) {
        //上次设备状态
        List<WsSwitch> lastDevicesList = wsSwitchMapper.selectWsSwitchList(new WsSwitch());


        Set<String>  deviceNumCurrent = new HashSet<>();
        if (deviceNumCurrent !=null) {
            deviceNumCurrent = deviceCurrent.stream().map(WsSwitch::getSwitchNumber).collect(Collectors.toSet());
        }


        return 0;
    }
}
