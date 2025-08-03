package com.ws.system.service;

import java.util.List;

import com.ws.common.annotation.DataSource;
import com.ws.common.enums.DataSourceType;
import com.ws.system.domain.OriginalNetworkPacket;

/**
 * 原始网络数据包Service接口
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
public interface IOriginalNetworkPacketService 
{
    /**
     * 查询原始网络数据包
     * 
     * @param id 原始网络数据包主键
     * @return 原始网络数据包
     */
    public OriginalNetworkPacket selectOriginalNetworkPacketById(Long id);

    /**
     * 查询原始网络数据包列表
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 原始网络数据包集合
     */
    public List<OriginalNetworkPacket> selectOriginalNetworkPacketList(OriginalNetworkPacket originalNetworkPacket);

    /**
     * 新增原始网络数据包
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 结果
     */
    public int insertOriginalNetworkPacket(OriginalNetworkPacket originalNetworkPacket);

    /**
     * 修改原始网络数据包
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 结果
     */
    public int updateOriginalNetworkPacket(OriginalNetworkPacket originalNetworkPacket);

    /**
     * 批量删除原始网络数据包
     * 
     * @param ids 需要删除的原始网络数据包主键集合
     * @return 结果
     */
    public int deleteOriginalNetworkPacketByIds(Long[] ids);

    /**
     * 删除原始网络数据包信息
     * 
     * @param id 原始网络数据包主键
     * @return 结果
     */
    public int deleteOriginalNetworkPacketById(Long id);
}
