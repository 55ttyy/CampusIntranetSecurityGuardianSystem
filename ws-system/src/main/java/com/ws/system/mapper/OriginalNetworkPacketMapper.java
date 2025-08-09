package com.ws.system.mapper;

import java.util.List;
import com.ws.system.domain.OriginalNetworkPacket;
import org.springframework.data.repository.query.Param;

/**
 * 原始网络数据包Mapper接口
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
public interface OriginalNetworkPacketMapper 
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
     * 删除原始网络数据包
     * 
     * @param id 原始网络数据包主键
     * @return 结果
     */
    public int deleteOriginalNetworkPacketById(Long id);

    /**
     * 批量删除原始网络数据包
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOriginalNetworkPacketByIds(Long[] ids);

    public List<OriginalNetworkPacket> selectOriginalNetworkPacketByMergedIds(List<Long> mergedIds);

}
