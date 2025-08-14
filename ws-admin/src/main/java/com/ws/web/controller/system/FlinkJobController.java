package com.ws.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ws.system.mapper.FlinkJobMapper;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ws.common.annotation.Log;
import com.ws.common.core.controller.BaseController;
import com.ws.common.core.domain.AjaxResult;
import com.ws.common.enums.BusinessType;
import com.ws.system.domain.FlinkJob;
import com.ws.system.service.IFlinkJobService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;
import org.springframework.web.client.RestTemplate;

/**
 * Flink作业监控Controller
 * 
 * @author WS
 * @date 2025-08-14
 */
@RestController
@RequestMapping("/system/job")
public class FlinkJobController extends BaseController
{
    @Autowired
    private IFlinkJobService flinkJobService;
    @Autowired
    private FlinkJobMapper flinkJobMapper;

    private final RestTemplate restTemplate = new RestTemplate();

    private final String OVERVIEW_URL = "http://47.93.79.91:8081/jobs/overview";

    /**
     * 查询Flink作业监控列表
     */
    @PreAuthorize("@ss.hasPermi('system:job:list')")
    @GetMapping("/list")
    public TableDataInfo list(FlinkJob flinkJob)
    {
        ArrayList<FlinkJob> list = new ArrayList<>();
        startPage();
        ResponseEntity<yyHttpResult> forEntity = restTemplate.getForEntity(OVERVIEW_URL, yyHttpResult.class);
        yyHttpResult body = forEntity.getBody();
        List<JOBS> jobs = body.getJobs();
        if (jobs != null) {
            for (JOBS job : jobs) {
                FlinkJob job1 = new FlinkJob();
                job1.setJid(job.getJid());
                job1.setName(job.getName());
                job1.setDuration(job.getDuration());
                job1.setStartTime(job.getStartTime());
                job1.setEndTime(job.getEndTime());
                job1.setLastModification(job.getLastModification());
                if (job.getTasks() != null&&!job.getTasks().equals("")) {
                     job1.setTotal(job.getTasks().getTotal());
                     job1.setRunning(job.getTasks().getRunning());
                }
                list.add(job1);
            }
        }

            return getDataTable(list);
    }

    /**
     * 导出Flink作业监控列表
     */
    @PreAuthorize("@ss.hasPermi('system:job:export')")
    @Log(title = "Flink作业监控", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FlinkJob flinkJob)
    {
        List<FlinkJob> list = flinkJobService.selectFlinkJobList(flinkJob);
        ExcelUtil<FlinkJob> util = new ExcelUtil<FlinkJob>(FlinkJob.class);
        util.exportExcel(response, list, "Flink作业监控数据");
    }

    /**
     * 获取Flink作业监控详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:job:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(flinkJobService.selectFlinkJobById(id));
    }

    /**
     * 新增Flink作业监控
     */
    @PreAuthorize("@ss.hasPermi('system:job:add')")
    @Log(title = "Flink作业监控", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FlinkJob flinkJob)
    {
        return toAjax(flinkJobService.insertFlinkJob(flinkJob));
    }

    /**
     * 修改Flink作业监控
     */
    @PreAuthorize("@ss.hasPermi('system:job:edit')")
    @Log(title = "Flink作业监控", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FlinkJob flinkJob)
    {
        return toAjax(flinkJobService.updateFlinkJob(flinkJob));
    }

    /**
     * 删除Flink作业监控
     */
    @PreAuthorize("@ss.hasPermi('system:job:remove')")
    @Log(title = "Flink作业监控", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(flinkJobService.deleteFlinkJobByIds(ids));
    }
}



@Data
class yyHttpResult{
    private List<JOBS> jobs;
}

@Data
class JOBS {
    private String jid;
    private String name;
    private String state;
    private Long startTime;
    private Long endTime;
    private Long duration;
    private Long lastModification;
    private TASKS tasks;
}

@Data
class TASKS {
    private Long total;
    private int created;
    private int scheduled;
    private int deploying;
    private Long running;
    private int finished;
    private int canceling;
    private int canceled;
    private int failed;
    private int reconciling;

}