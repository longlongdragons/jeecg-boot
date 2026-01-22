package org.jeecg.modules.demo.material.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.demo.material.entity.RawMaterial;
import org.jeecg.modules.demo.material.service.IRawMaterialService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecg.modules.demo.rawMaterialConsume.entity.RawMaterialConsume;
import org.jeecg.modules.demo.rawMaterialConsume.service.IRawMaterialConsumeService;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.apache.shiro.authz.annotation.RequiresPermissions;
 /**
 * @Description: 原料信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-16
 * @Version: V1.0
 */
 @Tag(name = "原料信息表")
 @RestController
 @RequestMapping("/material/rawMaterial")
 @Slf4j
 public class RawMaterialController extends JeecgController<RawMaterial, IRawMaterialService> {
	 @Autowired
	 private IRawMaterialService rawMaterialService;
	 @Autowired
	 private IRawMaterialConsumeService rawMaterialConsumeService;
	 /**
	  * 分页列表查询
	  *
	  * @param rawMaterial
	  * @param pageNo
	  * @param pageSize
	  * @param req
	  * @return
	  */
//@AutoLog(value = "原料信息表-分页列表查询")
	 @Operation(summary = "原料信息表-分页列表查询")
	 @GetMapping(value = "/list")
	 public Result<IPage<RawMaterial>> queryPageList(RawMaterial rawMaterial,
													 @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
													 @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
													 HttpServletRequest req) {


		 QueryWrapper<RawMaterial> queryWrapper = QueryGenerator.initQueryWrapper(rawMaterial, req.getParameterMap());
		 //添加个查询所有删除标识为0的数据，代表未删除
		 queryWrapper.eq("del_flag", 0);
		 Page<RawMaterial> page = new Page<RawMaterial>(pageNo, pageSize);
		 IPage<RawMaterial> pageList = rawMaterialService.page(page, queryWrapper);
		 return Result.OK(pageList);
	 }

	 /**
	  * 添加
	  *
	  * @param rawMaterial
	  * @return
	  */
	 @AutoLog(value = "原料信息表-添加")
	 @Operation(summary = "原料信息表-添加")
	 @RequiresPermissions("material:raw_material:add")
	 @PostMapping(value = "/add")
	 public Result<String> add(@RequestBody RawMaterial rawMaterial) {
		 return rawMaterialService.insertMaterial(rawMaterial);
	 }

	 /**
	  * 编辑
	  *
	  * @param rawMaterial
	  * @return
	  */
	 @AutoLog(value = "原料信息表-编辑")
	 @Operation(summary = "原料信息表-编辑")
	 @RequiresPermissions("material:raw_material:edit")
	 @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
	 public Result<String> edit(@RequestBody RawMaterial rawMaterial) {
		 //更新之前判断是否被逻辑删除
		 RawMaterial one = rawMaterialService.getOne(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getId, rawMaterial.getId()).eq(RawMaterial::getDelFlag, 0));
		 //判断是否存在，存在则更新
		 if (ObjectUtil.isEmpty(one)) {
			 return Result.error("更新失败！数据不存在");
		 }
		 rawMaterialService.updateById(rawMaterial);
		 return Result.OK("编辑成功!");
	 }

	 /**
	  * 通过id删除
	  *
	  * @param id
	  * @return
	  */
	 @AutoLog(value = "原料信息表-通过id删除")
	 @Operation(summary = "原料信息表-通过id删除")
	 @RequiresPermissions("material:raw_material:delete")
	 @DeleteMapping(value = "/delete")
	 public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
		 //查询数据
		 RawMaterial rawMaterial = rawMaterialService.getOne(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getId, id).eq(RawMaterial::getDelFlag, 0));
		 //判断数据是否为空
		 if (ObjectUtil.isEmpty(rawMaterial)) {
			 return Result.error("删除失败！数据不存在");
		 }
		 //查询是否关联消耗数据
		 RawMaterialConsume one = rawMaterialConsumeService.getOne(new LambdaQueryWrapper<RawMaterialConsume>().eq(RawMaterialConsume::getMaterialCode, rawMaterial.getMaterialCode()).eq(RawMaterialConsume::getDelFlag, 0));
		 //如果消耗数据不为空则不能删除，代表当前有消耗的关联
		 if (ObjectUtil.isNotEmpty(one)) {
			 return Result.error("无法删除！有关联的消耗数据");
		 }
		 //更新删除标识从0变成1代表已删除
		 rawMaterial.setDelFlag(1);
		 //执行更新操作
		 rawMaterialService.updateById(rawMaterial);
		 return Result.OK("删除成功!");
	 }

	 /**
	  * 批量删除
	  *
	  * @param ids
	  * @return
	  */
	 @AutoLog(value = "原料信息表-批量删除")
	 @Operation(summary = "原料信息表-批量删除")
	 @RequiresPermissions("material:raw_material:deleteBatch")
	 @DeleteMapping(value = "/deleteBatch")
	 public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
		 //传过来的id列表
		 List<String> list = Arrays.asList(ids.split(","));
		 //查询所有数据
		 List<RawMaterial> rawMaterials = rawMaterialService.list(new LambdaQueryWrapper<RawMaterial>().in(RawMaterial::getId, list).eq(RawMaterial::getDelFlag, 0));
		 //判断是否为空
		 if (CollectionUtil.isEmpty(rawMaterials)) {
			 return Result.error("未查询到相关数据！");
		 }
		 //判断是否有关联的消耗数据，如果有则不可以被删除，获取所有的code编码
		 List<String> codeList = rawMaterials.stream().map(RawMaterial::getMaterialCode).toList();
		 //查询是否有消耗数据
		 List<RawMaterialConsume> consumeList = rawMaterialConsumeService.list(new LambdaQueryWrapper<RawMaterialConsume>().in(RawMaterialConsume::getMaterialCode, codeList).eq(RawMaterialConsume::getDelFlag, 0));
		 if (CollectionUtil.isNotEmpty(consumeList)) {
			 return Result.error("删除失败！有关联的消耗数据");
		 }
		 //我们执行更新删除标识，通过循环设置删除标识为1
		 rawMaterials.forEach(item -> {
			 item.setDelFlag(1);
		 });
		 //执行批量更新的操作
		 rawMaterialService.updateBatchById(rawMaterials);
		 return Result.OK("批量删除成功!");
	 }

	 /**
	  * 通过id查询
	  *
	  * @param id
	  * @return
	  */
//@AutoLog(value = "原料信息表-通过id查询")
	 @Operation(summary = "原料信息表-通过id查询")
	 @GetMapping(value = "/queryById")
	 public Result<RawMaterial> queryById(@RequestParam(name = "id", required = true) String id) {
		 RawMaterial rawMaterial = rawMaterialService.getOne(new LambdaQueryWrapper<RawMaterial>().eq(RawMaterial::getId, id).eq(RawMaterial::getDelFlag, 0));
		 if (rawMaterial == null) {
			 return Result.error("未找到对应数据");
		 }
		 return Result.OK(rawMaterial);
	 }

	 /**
	  * 导出excel
	  *
	  * @param request
	  * @param rawMaterial
	  */
	 @RequiresPermissions("material:raw_material:exportXls")
	 @RequestMapping(value = "/exportXls")
	 public ModelAndView exportXls(HttpServletRequest request, RawMaterial rawMaterial) {
		 return super.exportXls(request, rawMaterial, RawMaterial.class, "原料信息表");
	 }

	 /**
	  * 通过excel导入数据
	  *
	  * @param request
	  * @param response
	  * @return
	  */
	 @RequiresPermissions("material:raw_material:importExcel")
	 @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
	 public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
		 return super.importExcel(request, response, RawMaterial.class);
	 }

 }