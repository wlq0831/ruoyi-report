package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学生信息对象 sys_student
 *
 * @author ruoyi
 * @date 2025-12-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_student")
public class SysStudent extends BaseEntity
{

    private static final long serialVersionUID=1L;

    /**
     * 编号
     */
    @TableId(value = "student_id")
    @Excel(name = "编号")
    private Long studentId;
    /**
     * 学生名称
     */
    @Excel(name = "学生名称")
    private String studentName;
    /**
     * 年龄
     */
    @Excel(name = "年龄")
    private Long studentAge;
    /**
     * 爱好（0代码 1音乐 2电影）
     */
    @Excel(name = "爱好（0代码 1音乐 2电影）")
    private String studentHobby;
    /**
     * 性别（0男 1女 2未知）
     */
    @Excel(name = "性别（0男 1女 2未知）")
    private String studentSex;
    /**
     * 状态（0正常 1停用）
     */
    @Excel(name = "状态（0正常 1停用）")
    private String studentStatus;
    /**
     * 生日
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生日")
    private Date studentBirthday;

    /** 创建者 */
//    private String createBy;

    /** 创建时间 */
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    private Date createTime;

    /** 更新者 */
//    private String updateBy;

    /** 更新时间 */
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    private Date updateTime;

//    private String remark;

    /** 请求参数 */
//    @TableField(exist = false)
//    @JsonInclude(JsonInclude.Include.NON_EMPTY)
//    private Map<String, Object> params;
}
