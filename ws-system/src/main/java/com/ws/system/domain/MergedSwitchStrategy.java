package com.ws.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 融合日志与策略对应对象 merged_switch_strategy
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
public class MergedSwitchStrategy extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long mergedId;

    private Long strategyId;

    private Date createdAt;

    private Date updatedAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setMergedId(Long mergedId) 
    {
        this.mergedId = mergedId;
    }

    public Long getMergedId() 
    {
        return mergedId;
    }

    public void setStrategyId(Long strategyId) 
    {
        this.strategyId = strategyId;
    }

    public Long getStrategyId() 
    {
        return strategyId;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    public void setUpdatedAt(Date updatedAt) 
    {
        this.updatedAt = updatedAt;
    }

    public Date getUpdatedAt() 
    {
        return updatedAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("mergedId", getMergedId())
            .append("strategyId", getStrategyId())
            .append("createdAt", getCreatedAt())
            .append("updatedAt", getUpdatedAt())
            .toString();
    }
}
