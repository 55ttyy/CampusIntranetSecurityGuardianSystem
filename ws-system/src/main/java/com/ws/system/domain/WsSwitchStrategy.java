package com.ws.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * 网络交换策略配置对象 ws_switch_strategy
 * 
 * @author ruoyi
 * @date 2025-08-08
 */
public class WsSwitchStrategy extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 策略ID */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long strategyId;

    /** 交换机序列号 */
    @Excel(name = "交换机序列号")
    private String switchNumber;

    /** 策略排名 */
    @Excel(name = "策略排名")
    private Long strategyRanking;

    /** 执行策略 */
    @Excel(name = "执行策略")
    private Long strategy;

    /** 策略状态 */
    @Excel(name = "策略状态")
    private Long strategyStatus;

    /** 策略详情 */
    @Excel(name = "策略详情")
    private String strategyRemark;

    /** 源IP地址 */
    @Excel(name = "源IP地址")
    private String srcIp;

    /** 目标IP地址 */
    @Excel(name = "目标IP地址")
    private String dstIp;

    /** 源端口号 */
    @Excel(name = "源端口号")
    private Long srcPort;

    /** 目标端口号 */
    @Excel(name = "目标端口号")
    private Long dstPort;

    /** 协议类型 */
    @Excel(name = "协议类型")
    private Long protocol;

    public void setStrategyId(Long strategyId) 
    {
        this.strategyId = strategyId;
    }

    public Long getStrategyId() 
    {
        return strategyId;
    }

    public void setSwitchNumber(String switchNumber) 
    {
        this.switchNumber = switchNumber;
    }

    public String getSwitchNumber() 
    {
        return switchNumber;
    }

    public void setStrategyRanking(Long strategyRanking) 
    {
        this.strategyRanking = strategyRanking;
    }

    public Long getStrategyRanking() 
    {
        return strategyRanking;
    }

    public void setStrategy(Long strategy) 
    {
        this.strategy = strategy;
    }

    public Long getStrategy() 
    {
        return strategy;
    }

    public void setStrategyStatus(Long strategyStatus) 
    {
        this.strategyStatus = strategyStatus;
    }

    public Long getStrategyStatus() 
    {
        return strategyStatus;
    }

    public void setSrcIp(String srcIp) 
    {
        this.srcIp = srcIp;
    }

    public String getSrcIp() 
    {
        return srcIp;
    }

    public void setDstIp(String dstIp) 
    {
        this.dstIp = dstIp;
    }

    public String getDstIp() 
    {
        return dstIp;
    }

    public void setSrcPort(Long srcPort) 
    {
        this.srcPort = srcPort;
    }

    public Long getSrcPort() 
    {
        return srcPort;
    }

    public void setDstPort(Long dstPort) 
    {
        this.dstPort = dstPort;
    }

    public Long getDstPort() 
    {
        return dstPort;
    }

    public void setProtocol(Long protocol) 
    {
        this.protocol = protocol;
    }

    public Long getProtocol() 
    {
        return protocol;
    }

    public void setStrategyRemark(String strategyRemark)
    {
        this.strategyRemark = strategyRemark;
    }

    public String getStrategyRemark()
    {
        return strategyRemark;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("strategyId", getStrategyId())
            .append("switchNumber", getSwitchNumber())
            .append("strategyRanking", getStrategyRanking())
            .append("strategy", getStrategy())
            .append("strategyStatus", getStrategyStatus())
            .append("strategyRemark", getStrategyRemark())
            .append("srcIp", getSrcIp())
            .append("dstIp", getDstIp())
            .append("srcPort", getSrcPort())
            .append("dstPort", getDstPort())
            .append("protocol", getProtocol())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
    // 判断五元组 是否匹配
    public boolean isQuintupleMatching(WsSwitchStrategy wsSwitchStrategy)
    {
        if(wsSwitchStrategy ==  null) return false;
        try{
            if(this.srcIp.equals(wsSwitchStrategy.getSrcIp()) && this.dstIp.equals(wsSwitchStrategy.getDstIp()) &&
            this.dstPort.equals(this.getSrcPort()) && this.dstPort.equals(this.getDstPort()) && this.protocol.equals(wsSwitchStrategy.getProtocol())) return true;
        }catch(Exception e){
            return false;
        }
        return false;
    }
}
