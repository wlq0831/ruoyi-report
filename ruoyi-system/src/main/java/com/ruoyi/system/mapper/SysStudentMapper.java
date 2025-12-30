package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.system.domain.SysStudent;

import java.util.List;

/**
 * 学生信息Mapper接口
 *
 * @author ruoyi
 * @date 2025-12-09
 */
public interface SysStudentMapper extends BaseMapper<SysStudent>
{

    public List<SysStudent> selectFilterPageList(SysStudent bo);
}
