package com.ws.system.service.impl;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ws.common.annotation.DataSource;
import com.ws.common.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.OriginalNetworkPacketMapper;
import com.ws.system.domain.OriginalNetworkPacket;
import com.ws.system.service.IOriginalNetworkPacketService;

/**
 * 原始网络数据包Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-04
 */
@Service
@DataSource(value = DataSourceType.SLAVE)
public class OriginalNetworkPacketServiceImpl implements IOriginalNetworkPacketService 
{
    @Autowired
    private OriginalNetworkPacketMapper originalNetworkPacketMapper;

    /**
     * 查询原始网络数据包
     * 
     * @param id 原始网络数据包主键
     * @return 原始网络数据包
     */
    @Override
    public OriginalNetworkPacket selectOriginalNetworkPacketById(Long id)
    {
        return originalNetworkPacketMapper.selectOriginalNetworkPacketById(id);
    }

    /**
     * 查询原始网络数据包列表
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 原始网络数据包
     */
    @Override
    public List<OriginalNetworkPacket> selectOriginalNetworkPacketList(OriginalNetworkPacket originalNetworkPacket)
    {
        // 根据 id 集合 查询原始日志
        if(originalNetworkPacket != null && originalNetworkPacket.getMergedIds() !=null && !originalNetworkPacket.getMergedIds().isEmpty())
        {
            System.out.println("originalNetworkPacket = " + originalNetworkPacket);

            // 字符串转列表
            try{
                ObjectMapper objectMapper = new ObjectMapper();
                List<Long> mergedIds = objectMapper.readValue(originalNetworkPacket.getMergedIds(),List.class);
                System.out.println("ids = " + mergedIds);
                List<OriginalNetworkPacket> originalNetworkPackets = originalNetworkPacketMapper.selectOriginalNetworkPacketByMergedIds(mergedIds);
                return originalNetworkPackets;

            }catch(Exception e){
                e.printStackTrace();
            }
        }
        return originalNetworkPacketMapper.selectOriginalNetworkPacketList(originalNetworkPacket);
    }

    /**
     * 新增原始网络数据包
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 结果
     */
    @Override
    public int insertOriginalNetworkPacket(OriginalNetworkPacket originalNetworkPacket)
    {
        return originalNetworkPacketMapper.insertOriginalNetworkPacket(originalNetworkPacket);
    }

    /**
     * 修改原始网络数据包
     * 
     * @param originalNetworkPacket 原始网络数据包
     * @return 结果
     */
    @Override
    public int updateOriginalNetworkPacket(OriginalNetworkPacket originalNetworkPacket)
    {
        return originalNetworkPacketMapper.updateOriginalNetworkPacket(originalNetworkPacket);
    }

    /**
     * 批量删除原始网络数据包
     * 
     * @param ids 需要删除的原始网络数据包主键
     * @return 结果
     */
    @Override
    public int deleteOriginalNetworkPacketByIds(Long[] ids)
    {
        return originalNetworkPacketMapper.deleteOriginalNetworkPacketByIds(ids);
    }

    /**
     * 删除原始网络数据包信息
     * 
     * @param id 原始网络数据包主键
     * @return 结果
     */
    @Override
    public int deleteOriginalNetworkPacketById(Long id)
    {
        return originalNetworkPacketMapper.deleteOriginalNetworkPacketById(id);
    }
}
