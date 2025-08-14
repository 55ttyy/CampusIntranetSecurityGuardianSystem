package com.ws.system.domain;

import com.ws.common.core.domain.BaseEntity;

/**
 * Flink 集群状态信息实体类（手动实现 Getter/Setter）
 */

public class Tasks extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private String  jid;
    private String name;
    private String state;
    private Long startTime;
    private Long endTime;
    private Long duration;
    private Long lastModification;
    private int total;
    private int running;

    public String getJid() {
        return jid;
    }

    public void setJid(String jid) {
        this.jid = jid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    public Long getDuration() {
        return duration;
    }

    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public Long getLastModification() {
        return lastModification;
    }

    public void setLastModification(Long lastModification) {
        this.lastModification = lastModification;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getRunning() {
        return running;
    }

    public void setRunning(int running) {
        this.running = running;
    }

    @Override
    public String toString() {
        return "Tasks{" +
                "jid=" + jid +
                ", name=" + name +
                ", state=" + state +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", duration=" + duration +
                ", lastModification=" + lastModification +
                ", total=" + total +
                ", running=" + running +
                '}';
    }
}