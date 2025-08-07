package com.ws.system.service;

import java.util.List;
import com.ws.system.domain.WsSwitch;

/**
 * 交换机设备信息Service接口
 * 
 * @author ruoyi
 * @date 2025-08-05
 */
public interface IWsSwitchService 
{
    /**
     * 查询交换机设备信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 交换机设备信息
     */
    public WsSwitch selectWsSwitchBySwitchId(String switchId);

    /**
     * 查询交换机设备信息列表
     * 
     * @param wsSwitch 交换机设备信息
     * @return 交换机设备信息集合
     */
    public List<WsSwitch> selectWsSwitchList(WsSwitch wsSwitch);

    /**
     * 新增交换机设备信息
     * 
     * @param wsSwitch 交换机设备信息
     * @return 结果
     */
    public int insertWsSwitch(WsSwitch wsSwitch);

    /**
     * 修改交换机设备信息
     * 
     * @param wsSwitch 交换机设备信息
     * @return 结果
     */
    public int updateWsSwitch(WsSwitch wsSwitch);

    public int updateWsSwitchByNumber(WsSwitch wsSwitch);

    /**
     * 批量删除交换机设备信息
     * 
     * @param switchIds 需要删除的交换机设备信息主键集合
     * @return 结果
     */
    public int deleteWsSwitchBySwitchIds(String[] switchIds);

    /**
     * 删除交换机设备信息信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 结果
     */
    public int deleteWsSwitchBySwitchId(String switchId);

    public int syncDeviceStatus(List<WsSwitch> devices);
}

