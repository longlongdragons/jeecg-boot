package org.jeecg.modules.demo.furnace.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 高炉信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-16
 * @Version: V1.0
 */
@Data
@TableName("blast_furnace")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="高炉信息表")
public class BlastFurnace implements Serializable {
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
	/**高炉编号*/
	@Excel(name = "高炉编号", width = 15)
    @Schema(description = "高炉编号")
    private String furnaceNo;
	/**高炉规格*/
	@Excel(name = "高炉规格", width = 15)
    @Schema(description = "高炉规格")
    private String spec;
	/**所属车间*/
	@Excel(name = "所属车间", width = 15)
    @Schema(description = "所属车间")
    private String workshop;
    /**
     * 删除标识
     */
    @Schema(description = "删除标识")
    private Integer delFlag;
}
