package com.ws.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import lombok.Data;
import org.springframework.data.redis.core.RedisTemplate;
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
import com.ws.system.domain.Jars;

import com.ws.common.utils.poi.ExcelUtil;
import com.ws.common.core.page.TableDataInfo;
import org.springframework.web.client.RestTemplate;

/**
 * JAR可执行任务Controller
 * 
 * @author ruoyi
 * @date 2025-08-11
 */
@RestController
@RequestMapping("/system/jars")
public class JarsController extends BaseController
{

    private final RestTemplate restTemplate = new RestTemplate();

    private final String JARS_URL = "http://47.93.79.91:8081/jars/";
      /**
     * 查询JAR可执行任务列表
     */
    @PreAuthorize("@ss.hasPermi('system:jars:list')")
    @GetMapping("/list")
    public TableDataInfo list(Jars jars)
    {
        List<Jars> resJar = new ArrayList<>();
        startPage();
        ResponseEntity<HttpResult> forEntity = restTemplate.getForEntity(JARS_URL, HttpResult.class);
        HttpResult body = forEntity.getBody();
        System.out.println("body = " + body);
        List<Job> files = body.getFiles();

        if(files != null){
            for(Job job:files)
            {
                Jars js = new Jars();
                js.setId(job.getId());
                js.setJarName(job.getName());
                js.setUploadTime(job.getUploaded());
                if(job.getEntry() != null &&  !job.getEntry().isEmpty())
                {
                    List<Entry> entry = job.getEntry();
                    js.setMainClass(entry.get(0).getName());
                    js.setDescription(entry.get(0).getDescription());
                }
                resJar.add(js);
            }
        }

        return getDataTable(resJar);
    }

    /**
     * 导出JAR可执行任务列表
     */
    @PreAuthorize("@ss.hasPermi('system:jars:export')")
    @Log(title = "JAR可执行任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Jars jars)
    {

    }

    /**
     * 获取JAR可执行任务详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:jars:query')")
    @GetMapping(value = "/{id}")
    public void getInfo(@PathVariable("id") String id)
    {
//        return success(jarsService.selectJarsById(id));
    }

    /**
     * 新增JAR可执行任务
     */
    @PreAuthorize("@ss.hasPermi('system:jars:add')")
    @Log(title = "JAR可执行任务", businessType = BusinessType.INSERT)
    @PostMapping
    public void add(@RequestBody Jars jars)
    {
//        return toAjax(jarsService.insertJars(jars));
    }

    /**
     * 修改JAR可执行任务
     */
    @PreAuthorize("@ss.hasPermi('system:jars:edit')")
    @Log(title = "JAR可执行任务", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NewJars jars)
    {
        // url 拼接
        String final_url = JARS_URL;
        final_url = final_url +  jars.getId()+"/run?entry-class=" +jars.getMainClass();
        if(jars.getParallelism() != null)
        {
            final_url = final_url+ "&parallelism="+jars.getParallelism();
        }
        if(jars.getProgram_args() != null)
        {
            final_url = final_url+ "&program-args="+jars.getProgram_args();
        }

        Res res = restTemplate.postForObject(final_url, "", Res.class);

        if(res == null)
        {
            toAjax(false);
        }
        return toAjax(1);
//        return toAjax(jarsService.updateJars(jars));
    }

    /**
     * 删除JAR可执行任务
     */
    @PreAuthorize("@ss.hasPermi('system:jars:remove')")
    @Log(title = "JAR可执行任务", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public void remove(@PathVariable String[] ids)
    {
//        return toAjax(jarsService.deleteJarsByIds(ids));
    }
}
@Data
class HttpResult
{
    private String address;
    private List<Job> files;
}
@Data
class Job
{
    private String id;
    private String name;
    private Long uploaded;
    private List<Entry> entry;
}
@Data
class Entry
{
    private String name;
    private String description;
}


@Data
class NewJars
{
    private String id;
    private String jarName;
    private Long uploadTime;
    private String mainClass;
    private String description;
    private String parallelism;
    private String program_args;
}


@Data
class Res{
    private String jobid;
}