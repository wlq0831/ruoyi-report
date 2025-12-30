package com.ruoyi.system.service.impl;

import com.ruoyi.common.annotation.DataScope;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.SysStudent;
import com.ruoyi.system.mapper.SysStudentMapper;
import com.ruoyi.system.service.ISysStudentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 学生信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-09
 */
@Service
public class SysStudentServiceImpl
        extends ServiceImpl<SysStudentMapper, SysStudent>
        implements ISysStudentService
{
    /**
     * 查询学生信息列表（不带数据权限过滤）
     */
    @Override
    public TableDataInfo<SysStudent> selectPageList(SysStudent bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SysStudent> queryWrapper = this.buildQueryWrapper(bo);
        Page<SysStudent> result = baseMapper.selectPage(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    /**
     * 查询学生信息列表（数据权限过滤）
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysStudent> selectFilterPageList(SysStudent bo)
    {
        return baseMapper.selectFilterPageList(bo);
    }

    private LambdaQueryWrapper<SysStudent> buildQueryWrapper(SysStudent bo) {
        LambdaQueryWrapper<SysStudent> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getStudentName()), SysStudent::getStudentName, bo.getStudentName());
        lqw.eq(StringUtils.isNotBlank(bo.getStudentSex()), SysStudent::getStudentSex, bo.getStudentSex());
        lqw.eq(StringUtils.isNotBlank(bo.getStudentStatus()), SysStudent::getStudentStatus, bo.getStudentStatus());
        return lqw;
    }
}
