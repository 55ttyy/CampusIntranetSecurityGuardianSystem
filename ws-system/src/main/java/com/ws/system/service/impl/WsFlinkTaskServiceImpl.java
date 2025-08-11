package com.ws.system.service.impl;

import java.util.List;
import com.ws.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ws.system.mapper.WsFlinkTaskMapper;
import com.ws.system.domain.WsFlinkTask;
import com.ws.system.service.IWsFlinkTaskService;

/**
 * 规则模块Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
@Service
public class WsFlinkTaskServiceImpl implements IWsFlinkTaskService 
{
    @Autowired
    private WsFlinkTaskMapper wsFlinkTaskMapper;

    /**
     * 查询规则模块
     * 
     * @param id 规则模块主键
     * @return 规则模块
     */
    @Override
    public WsFlinkTask selectWsFlinkTaskById(Long id)
    {
        return wsFlinkTaskMapper.selectWsFlinkTaskById(id);
    }

    /**
     * 查询规则模块列表
     * 
     * @param wsFlinkTask 规则模块
     * @return 规则模块
     */
    @Override
    public List<WsFlinkTask> selectWsFlinkTaskList(WsFlinkTask wsFlinkTask)
    {
        return wsFlinkTaskMapper.selectWsFlinkTaskList(wsFlinkTask);
    }

    /**
     * 新增规则模块
     * 
     * @param wsFlinkTask 规则模块
     * @return 结果
     */
    @Override
    public int insertWsFlinkTask(WsFlinkTask wsFlinkTask)
    {
        wsFlinkTask.setCreateTime(DateUtils.getNowDate());
        return wsFlinkTaskMapper.insertWsFlinkTask(wsFlinkTask);
    }

    /**
     * 修改规则模块
     * 
     * @param wsFlinkTask 规则模块
     * @return 结果
     */
    @Override
    public int updateWsFlinkTask(WsFlinkTask wsFlinkTask)
    {
        return wsFlinkTaskMapper.updateWsFlinkTask(wsFlinkTask);
    }

    /**
     * 批量删除规则模块
     * 
     * @param ids 需要删除的规则模块主键
     * @return 结果
     */
    @Override
    public int deleteWsFlinkTaskByIds(Long[] ids)
    {
        return wsFlinkTaskMapper.deleteWsFlinkTaskByIds(ids);
    }

    /**
     * 删除规则模块信息
     * 
     * @param id 规则模块主键
     * @return 结果
     */
    @Override
    public int deleteWsFlinkTaskById(Long id)
    {
        return wsFlinkTaskMapper.deleteWsFlinkTaskById(id);
    }
}
