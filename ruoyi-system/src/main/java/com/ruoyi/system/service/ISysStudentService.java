package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.system.domain.SysStudent;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Collection;
import java.util.List;

/**
 * 学生信息Service接口
 *
 * @author ruoyi
 * @date 2025-12-09
 */
public interface ISysStudentService extends IService<SysStudent>
{
    /**
     * 查询学生信息列表
     */
    TableDataInfo<SysStudent> selectPageList(SysStudent bo, PageQuery pageQuery);

    /**
     * 数据权限过滤查询
     */
    public List<SysStudent> selectFilterPageList(SysStudent bo);
}
