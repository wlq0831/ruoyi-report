package com.ruoyi.web.controller.system;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.ruoyi.system.domain.SysConfig;
import com.ruoyi.system.domain.SysStudent;
import org.springframework.security.access.prepost.PreAuthorize;
import com.ruoyi.common.core.domain.AjaxResult;
import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysStudentService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 学生信息
 *
 * @author ruoyi
 * @date 2025-12-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/student")
public class SysStudentController extends BaseController {

    private final ISysStudentService iSysStudentService;

    /**
     * 查询学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysStudent bo) {
        startPage();
        List<SysStudent> list = iSysStudentService.selectFilterPageList(bo);
        return getDataTable(list);
    }

    /**
     * 导出学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:student:export')")
    @Log(title = "学生信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysStudent bo, HttpServletResponse response) {
        List<SysStudent> list = iSysStudentService.list();
        ExcelUtil<SysStudent> util = new ExcelUtil<SysStudent>(SysStudent.class);
        util.exportExcel(response,list, "学生信息");
    }

    /**
     * 获取学生信息详细信息
     *
     * @param studentId 主键
     */
    @PreAuthorize("@ss.hasPermi('system:student:query')")
    @GetMapping("/{studentId}")
    public AjaxResult getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long studentId) {
        return success(iSysStudentService.getById(studentId));
    }

    /**
     * 新增学生信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:add')")
    @Log(title = "学生信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public AjaxResult add(@Validated @RequestBody SysStudent bo) {
        return toAjax(iSysStudentService.save(bo));
    }

    /**
     * 修改学生信息
     */
    @PreAuthorize("@ss.hasPermi('system:student:edit')")
    @Log(title = "学生信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public AjaxResult edit(@Validated @RequestBody SysStudent bo) {
        return toAjax(iSysStudentService.updateById(bo));
    }

    /**
     * 删除学生信息
     *
     * @param studentIds 主键串
     */
    @PreAuthorize("@ss.hasPermi('system:student:remove')")
    @Log(title = "学生信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{studentIds}")
    public AjaxResult remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] studentIds) {
        return toAjax(iSysStudentService.removeBatchByIds(Arrays.asList(studentIds), true));
    }
}
