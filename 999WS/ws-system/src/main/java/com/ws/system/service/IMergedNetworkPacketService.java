package com.ws.system.service;

import java.util.List;
import com.ws.system.domain.MergedNetworkPacket;

/**
 * 融合日志Service接口
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
public interface IMergedNetworkPacketService 
{
    /**
     * 查询融合日志
     * 
     * @param id 融合日志主键
     * @return 融合日志
     */
    public MergedNetworkPacket selectMergedNetworkPacketById(Long id);

    /**
     * 查询融合日志列表
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 融合日志集合
     */
    public List<MergedNetworkPacket> selectMergedNetworkPacketList(MergedNetworkPacket mergedNetworkPacket);

    /**
     * 新增融合日志
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 结果
     */
    public int insertMergedNetworkPacket(MergedNetworkPacket mergedNetworkPacket);

    /**
     * 修改融合日志
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 结果
     */
    public int updateMergedNetworkPacket(MergedNetworkPacket mergedNetworkPacket);

    /**
     * 批量删除融合日志
     * 
     * @param ids 需要删除的融合日志主键集合
     * @return 结果
     */
    public int deleteMergedNetworkPacketByIds(Long[] ids);

    /**
     * 删除融合日志信息
     * 
     * @param id 融合日志主键
     * @return 结果
     */
    public int deleteMergedNetworkPacketById(Long id);
}
