package com.ws.system.mapper;

import java.util.List;
import com.ws.system.domain.FlinkJob;

/**
 * Flink作业监控Mapper接口
 * 
 * @author WS
 * @date 2025-08-14
 */
public interface FlinkJobMapper 
{
    /**
     * 查询Flink作业监控
     * 
     * @param id Flink作业监控主键
     * @return Flink作业监控
     */
    public FlinkJob selectFlinkJobById(Long id);

    /**
     * 查询Flink作业监控列表
     * 
     * @param flinkJob Flink作业监控
     * @return Flink作业监控集合
     */
    public List<FlinkJob> selectFlinkJobList(FlinkJob flinkJob);

    /**
     * 新增Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    public int insertFlinkJob(FlinkJob flinkJob);

    /**
     * 修改Flink作业监控
     * 
     * @param flinkJob Flink作业监控
     * @return 结果
     */
    public int updateFlinkJob(FlinkJob flinkJob);

    /**
     * 删除Flink作业监控
     * 
     * @param id Flink作业监控主键
     * @return 结果
     */
    public int deleteFlinkJobById(Long id);

    /**
     * 批量删除Flink作业监控
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFlinkJobByIds(Long[] ids);
}
