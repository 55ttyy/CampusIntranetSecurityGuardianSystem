package com.ws.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ws.common.annotation.Excel;
import com.ws.common.core.domain.BaseEntity;

/**
 * JAR可执行任务对象 jars
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
public class Jars extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文件唯一标识 */
    private String id;

    /** JAR名 */
    @Excel(name = "JAR名")
    private String jarName;

    /** 上传时间 */
    @Excel(name = "上传时间")
    private Long uploadTime;

    /** 主类全限定名 */
    @Excel(name = "主类全限定名")
    private String mainClass;

    /** 文件描述 */
    @Excel(name = "文件描述")
    private String description;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setJarName(String jarName) 
    {
        this.jarName = jarName;
    }

    public String getJarName() 
    {
        return jarName;
    }

    public void setUploadTime(Long uploadTime) 
    {
        this.uploadTime = uploadTime;
    }

    public Long getUploadTime() 
    {
        return uploadTime;
    }

    public void setMainClass(String mainClass) 
    {
        this.mainClass = mainClass;
    }

    public String getMainClass() 
    {
        return mainClass;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("jarName", getJarName())
            .append("uploadTime", getUploadTime())
            .append("mainClass", getMainClass())
            .append("description", getDescription())
            .toString();
    }
}
