package com.ws.web.controller.system;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ws.common.core.domain.entity.SysUser;
import lombok.Data;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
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
import org.springframework.web.multipart.MultipartFile;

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
     * 上传jar包
     */
    @PreAuthorize("@ss.hasPermi('system:jars:list')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        // 1. 校验文件
        if (file.isEmpty()) {
            return AjaxResult.error("文件上传失败");
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // 3. 封装文件资源
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();  // 必须重写文件名[6](@ref)
            }
        });

        // 4. 发送请求到目标URL
        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "http://47.93.79.91:8081/jars/upload",
                requestEntity,
                String.class
        );


        return AjaxResult.success("文件上传成功");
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
	@PostMapping("/delete")
    public AjaxResult remove(@RequestBody Jars jars)
    {
        // 拼 删除 url

        if(jars.getId() == null ||  "".equals(jars.getId()) )
        {
            return AjaxResult.error("参数错误");
        }
        String final_url = JARS_URL + "/" + jars.getId() ;
        restTemplate.delete(final_url);
        return AjaxResult.success("删除成功");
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


