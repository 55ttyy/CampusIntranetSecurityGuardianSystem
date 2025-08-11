package com.ws.system.service;

import java.util.List;
import com.ws.system.domain.WsFlinkTask;

/**
 * 规则模块Service接口
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
public interface IWsFlinkTaskService 
{
    /**
     * 查询规则模块
     * 
     * @param id 规则模块主键
     * @return 规则模块
     */
    public WsFlinkTask selectWsFlinkTaskById(Long id);

    /**
     * 查询规则模块列表
     * 
     * @param wsFlinkTask 规则模块
     * @return 规则模块集合
     */
    public List<WsFlinkTask> selectWsFlinkTaskList(WsFlinkTask wsFlinkTask);

    /**
     * 新增规则模块
     * 
     * @param wsFlinkTask 规则模块
     * @return 结果
     */
    public int insertWsFlinkTask(WsFlinkTask wsFlinkTask);

    /**
     * 修改规则模块
     * 
     * @param wsFlinkTask 规则模块
     * @return 结果
     */
    public int updateWsFlinkTask(WsFlinkTask wsFlinkTask);

    /**
     * 批量删除规则模块
     * 
     * @param ids 需要删除的规则模块主键集合
     * @return 结果
     */
    public int deleteWsFlinkTaskByIds(Long[] ids);

    /**
     * 删除规则模块信息
     * 
     * @param id 规则模块主键
     * @return 结果
     */
    public int deleteWsFlinkTaskById(Long id);
}
