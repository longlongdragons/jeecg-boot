package org.jeecg.modules.demo.rawMaterialConsume.entity;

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
 * @Description: 原料消耗数据表
 * @Author: jeecg-boot
 * @Date:   2026-01-20
 * @Version: V1.0
 */
@Data
@TableName("raw_material_consume")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="原料消耗数据表")
public class RawMaterialConsume implements Serializable {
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
	/**关联高炉号*/
	@Excel(name = "关联高炉号", width = 15, dictTable = "blast_furnace", dicText = "furnace_no", dicCode = "furnace_no")
	@Dict(dictTable = "blast_furnace", dicText = "furnace_no", dicCode = "furnace_no")
    @Schema(description = "关联高炉号")
    private String furnaceNo;
	/**关联原料编码*/
	@Excel(name = "关联原料编码", width = 15, dictTable = "raw_material", dicText = "material_code", dicCode = "material_code")
	@Dict(dictTable = "raw_material", dicText = "material_code", dicCode = "material_code")
    @Schema(description = "关联原料编码")
    private String materialCode;
	/**消耗日期*/
	@Excel(name = "消耗日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "消耗日期")
    private Date consumeDate;
	/**关联班次编码*/
	@Excel(name = "关联班次编码", width = 15, dictTable = "shift", dicText = "shift_name", dicCode = "shift_code")
	@Dict(dictTable = "shift", dicText = "shift_name", dicCode = "shift_code")
    @Schema(description = "关联班次编码")
    private String shiftCode;
	/**消耗数量*/
	@Excel(name = "消耗数量", width = 15)
    @Schema(description = "消耗数量")
    private BigDecimal consumeQuantity;
	/**损耗率*/
	@Excel(name = "损耗率", width = 15)
    @Schema(description = "损耗率")
    private BigDecimal lossRate;
	/**是否删除*/
	@Excel(name = "是否删除", width = 15)
    @Schema(description = "是否删除")
    @TableLogic
    private Integer delFlag;
}
