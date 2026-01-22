package org.jeecg.modules.demo.shift.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 班次信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
@Data
@TableName("shift")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="班次信息表")
public class Shift implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private String id;
	/**创建人*/
    @Schema(description = "创建人")
    private String createBy;
	/**创建日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建日期")
    private Date createTime;
	/**更新人*/
    @Schema(description = "更新人")
    private String updateBy;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新日期")
    private Date updateTime;
	/**所属部门*/
    @Schema(description = "所属部门")
    private String sysOrgCode;
	/**班次编码*/
	@Excel(name = "班次编码", width = 15)
    @Schema(description = "班次编码")
    private String shiftCode;
	/**班次名称*/
	@Excel(name = "班次名称", width = 15)
    @Schema(description = "班次名称")
    private String shiftName;
	/**班次类型*/
	@Excel(name = "班次类型", width = 15, dicCode = "shift_name")
	@Dict(dicCode = "shift_name")
    @Schema(description = "班次类型")
    private Integer shifyType;
	/**班次开始时间*/
	@Excel(name = "班次开始时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "班次开始时间")
    private Date startTime;
	/**班次结束时间*/
	@Excel(name = "班次结束时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "班次结束时间")
    private Date endTime;
	/**班次人员信息*/
	@Excel(name = "班次人员信息", width = 15, dictTable = "sys_user", dicText = "realname", dicCode = "phone")
	@Dict(dictTable = "sys_user", dicText = "realname", dicCode = "phone")
    @Schema(description = "班次人员信息")
    private String userIds;
	/**是否有效*/
	@Excel(name = "是否有效", width = 15, dicCode = "is_valid")
	@Dict(dicCode = "is_valid")
    @Schema(description = "是否有效")
    private Integer isValid;
	/**是否删除*/
	@Excel(name = "是否删除", width = 15)
    @Schema(description = "是否删除")
    @TableLogic
    private Integer delFlag;
}
