package com.ws.system.mapper;

import java.util.List;
import com.ws.system.domain.WsSwitch;

/**
 * 交换机设备信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-08-05
 */
public interface WsSwitchMapper 
{
    /**
     * 查询交换机设备信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 交换机设备信息
     */
    public WsSwitch selectWsSwitchBySwitchId(String switchId);

    public WsSwitch selectWsSwitchBySwitchNumber(String switchNumber);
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

    /**
     * 删除交换机设备信息
     * 
     * @param switchId 交换机设备信息主键
     * @return 结果
     */
    public int deleteWsSwitchBySwitchId(String switchId);

    /**
     * 批量删除交换机设备信息
     * 
     * @param switchIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWsSwitchBySwitchIds(String[] switchIds);

    public int updateWsSwitchByNumber(WsSwitch wsSwitch);
}
