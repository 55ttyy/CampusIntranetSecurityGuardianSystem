package com.ws.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ws.system.domain.Tasks;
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
import com.ws.system.domain.WsFlinkTask;
import com.ws.system.service.IWsFlinkTaskService;
import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;
import org.springframework.web.client.RestTemplate;

/**
 * 规则模块Controller
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
@RestController
@RequestMapping("/system/task")
public class WsFlinkTaskController extends BaseController
{
    @Autowired
    private IWsFlinkTaskService wsFlinkTaskService;

    private final RestTemplate restTemplate = new RestTemplate();

    private final String OVERVIEW_URL = "http://47.93.79.91:8081/jobs/overview";

    /**
     * 查询规则模块列表
     */
    @PreAuthorize("@ss.hasPermi('system:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(WsFlinkTask wsFlinkTask)
    {
//
//        ArrayList<Tasks> tasksList = new ArrayList<>();
//        startPage();
//        ResponseEntity<yyHttpResult> forEntity = restTemplate.getForEntity(OVERVIEW_URL, yyHttpResult.class);
//        yyHttpResult body = forEntity.getBody();
//        System.out.println("body" + body);
//        List<JOBS> jobs = body.getJobs();
//        if (jobs != null) {
//            for (JOBS job : jobs) {
//                Tasks t1 = new Tasks();
//                t1.setJid(job.getJid());
//                t1.setName(job.getName());
//                t1.setDuration(job.getDuration());
//                t1.setStartTime(job.getStartTime());
//                t1.setEndTime(job.getEndTime());
//                t1.setLastModification(job.getLastModification());
//                t1.setState(job.getState());
//                t1.setTotal(job.getTasks().getTotal());
//                t1.setRunning(job.getTasks().getRunning());
//                tasksList.add(t1);
//            }
//        }
//        return getDataTable(tasksList);
        startPage();
        List<WsFlinkTask> list = wsFlinkTaskService.selectWsFlinkTaskList(wsFlinkTask);
        return getDataTable(list);
    }

    /**
     * 导出规则模块列表
     */
    @PreAuthorize("@ss.hasPermi('system:task:export')")
    @Log(title = "规则模块", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WsFlinkTask wsFlinkTask)
    {
        List<WsFlinkTask> list = wsFlinkTaskService.selectWsFlinkTaskList(wsFlinkTask);
        ExcelUtil<WsFlinkTask> util = new ExcelUtil<WsFlinkTask>(WsFlinkTask.class);
        util.exportExcel(response, list, "规则模块数据");
    }

    /**
     * 获取规则模块详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:task:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(wsFlinkTaskService.selectWsFlinkTaskById(id));
    }

    /**
     * 新增规则模块
     */
    @PreAuthorize("@ss.hasPermi('system:task:add')")
    @Log(title = "规则模块", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WsFlinkTask wsFlinkTask)
    {
        return toAjax(wsFlinkTaskService.insertWsFlinkTask(wsFlinkTask));
    }

    /**
     * 修改规则模块
     */
    @PreAuthorize("@ss.hasPermi('system:task:edit')")
    @Log(title = "规则模块", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WsFlinkTask wsFlinkTask)
    {
        return toAjax(wsFlinkTaskService.updateWsFlinkTask(wsFlinkTask));
    }

    /**
     * 删除规则模块
     */
    @PreAuthorize("@ss.hasPermi('system:task:remove')")
    @Log(title = "规则模块", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(wsFlinkTaskService.deleteWsFlinkTaskByIds(ids));
    }
}









