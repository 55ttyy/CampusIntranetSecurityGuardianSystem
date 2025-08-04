package com.ws.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.MergedNetworkPacketMapper;
import com.ws.system.domain.MergedNetworkPacket;
import com.ws.system.service.IMergedNetworkPacketService;

/**
 * 融合日志Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
@Service
public class MergedNetworkPacketServiceImpl implements IMergedNetworkPacketService 
{
    @Autowired
    private MergedNetworkPacketMapper mergedNetworkPacketMapper;

    /**
     * 查询融合日志
     * 
     * @param id 融合日志主键
     * @return 融合日志
     */
    @Override
    public MergedNetworkPacket selectMergedNetworkPacketById(Long id)
    {
        return mergedNetworkPacketMapper.selectMergedNetworkPacketById(id);
    }

    /**
     * 查询融合日志列表
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 融合日志
     */
    @Override
    public List<MergedNetworkPacket> selectMergedNetworkPacketList(MergedNetworkPacket mergedNetworkPacket)
    {
        return mergedNetworkPacketMapper.selectMergedNetworkPacketList(mergedNetworkPacket);
    }

    /**
     * 新增融合日志
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 结果
     */
    @Override
    public int insertMergedNetworkPacket(MergedNetworkPacket mergedNetworkPacket)
    {
        return mergedNetworkPacketMapper.insertMergedNetworkPacket(mergedNetworkPacket);
    }

    /**
     * 修改融合日志
     * 
     * @param mergedNetworkPacket 融合日志
     * @return 结果
     */
    @Override
    public int updateMergedNetworkPacket(MergedNetworkPacket mergedNetworkPacket)
    {
        return mergedNetworkPacketMapper.updateMergedNetworkPacket(mergedNetworkPacket);
    }

    /**
     * 批量删除融合日志
     * 
     * @param ids 需要删除的融合日志主键
     * @return 结果
     */
    @Override
    public int deleteMergedNetworkPacketByIds(Long[] ids)
    {
        return mergedNetworkPacketMapper.deleteMergedNetworkPacketByIds(ids);
    }

    /**
     * 删除融合日志信息
     * 
     * @param id 融合日志主键
     * @return 结果
     */
    @Override
    public int deleteMergedNetworkPacketById(Long id)
    {
        return mergedNetworkPacketMapper.deleteMergedNetworkPacketById(id);
    }
}
