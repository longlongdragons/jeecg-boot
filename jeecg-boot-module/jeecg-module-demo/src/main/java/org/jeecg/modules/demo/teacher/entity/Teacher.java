package org.jeecg.modules.demo.teacher.entity;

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
 * @Description: 教师信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-15
 * @Version: V1.0
 */
@Data
@TableName("teacher")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="教师信息表")
public class Teacher implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private String id;
	/**教师工号*/
	@Excel(name = "教师工号", width = 15)
    @Schema(description = "教师工号")
    private String teacherNo;
	/**教师姓名*/
	@Excel(name = "教师姓名", width = 15)
    @Schema(description = "教师姓名")
    private String name;
	/**性别*/
	@Excel(name = "性别", width = 15)
    @Schema(description = "性别")
    private Integer gender;
	/**职称*/
	@Excel(name = "职称", width = 15)
    @Schema(description = "职称")
    private String title;
}
