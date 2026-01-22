package org.jeecg.modules.demo.furnace.controller;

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
import org.jeecg.modules.demo.furnace.entity.BlastFurnace;
import org.jeecg.modules.demo.furnace.service.IBlastFurnaceService;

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
 * @Description: 高炉信息表
 * @Author: jeecg-boot
 * @Date:   2026-01-16
 * @Version: V1.0
 */
 @Tag(name = "高炉信息表")
 @RestController
 @RequestMapping("/furnace/blastFurnace")
 @Slf4j
 public class BlastFurnaceController extends JeecgController<BlastFurnace, IBlastFurnaceService> {
	 @Autowired
	 private IBlastFurnaceService blastFurnaceService;
	 @Autowired
	 private IRawMaterialConsumeService rawMaterialConsumeService;
	 /**
	  * 分页列表查询
	  *
	  * @param blastFurnace
	  * @param pageNo
	  * @param pageSize
	  * @param req
	  * @return
	  */
//@AutoLog(value = "高炉信息表-分页列表查询")
	 @Operation(summary = "高炉信息表-分页列表查询")
	 @GetMapping(value = "/list")
	 public Result<IPage<BlastFurnace>> queryPageList(BlastFurnace blastFurnace,
													  @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
													  @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
													  HttpServletRequest req) {
		 QueryWrapper<BlastFurnace> queryWrapper = QueryGenerator.initQueryWrapper(blastFurnace, req.getParameterMap());
		 Page<BlastFurnace> page = new Page<BlastFurnace>(pageNo, pageSize);
		 queryWrapper.eq("del_flag", 0);
		 IPage<BlastFurnace> pageList = blastFurnaceService.page(page, queryWrapper);
		 return Result.OK(pageList);
	 }

	 /**
	  * 添加
	  *
	  * @param blastFurnace
	  * @return
	  */
	 @AutoLog(value = "高炉信息表-添加")
	 @Operation(summary = "高炉信息表-添加")
	 @RequiresPermissions("furnace:blast_furnace:add")
	 @PostMapping(value = "/add")
	 public Result<String> add(@RequestBody BlastFurnace blastFurnace) {
		 return blastFurnaceService.insertFurnace(blastFurnace);
	 }

	 /**
	  * 编辑
	  *
	  * @param blastFurnace
	  * @return
	  */
	 @AutoLog(value = "高炉信息表-编辑")
	 @Operation(summary = "高炉信息表-编辑")
	 @RequiresPermissions("furnace:blast_furnace:edit")
	 @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
	 public Result<String> edit(@RequestBody BlastFurnace blastFurnace) {
		 //更新之前判断是否被逻辑删除
		 BlastFurnace one = blastFurnaceService.getOne(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getId, blastFurnace.getId()).eq(BlastFurnace::getDelFlag, 0));
		 //判断是否存在，存在则更新
		 if (ObjectUtil.isEmpty(one)) {
			 return Result.error("更新失败！数据不存在");
		 }
		 blastFurnaceService.updateById(blastFurnace);
		 return Result.OK("编辑成功!");
	 }

	 /**
	  * 通过id删除
	  *
	  * @param id
	  * @return
	  */
	 @AutoLog(value = "高炉信息表-通过id删除")
	 @Operation(summary = "高炉信息表-通过id删除")
	 @RequiresPermissions("furnace:blast_furnace:delete")
	 @DeleteMapping(value = "/delete")
	 public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
		 //查询数据
		 BlastFurnace blastFurnace = blastFurnaceService.getOne(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getId, id).eq(BlastFurnace::getDelFlag, 0));
		 //判断数据是否为空
		 if (ObjectUtil.isEmpty(blastFurnace)) {
			 return Result.error("删除失败！数据不存在");
		 }
		 //查询是否关联消耗数据
		 RawMaterialConsume one = rawMaterialConsumeService.getOne(new LambdaQueryWrapper<RawMaterialConsume>().eq(RawMaterialConsume::getFurnaceNo, blastFurnace.getFurnaceNo()).eq(RawMaterialConsume::getDelFlag, 0));
		 //如果消耗数据不为空则不能删除，代表当前有消耗的关联
		 if (ObjectUtil.isNotEmpty(one)) {
			 return Result.error("无法删除！有关联的消耗数据");
		 }
		 //更新删除标识从0变成1代表已删除
		 blastFurnace.setDelFlag(1);
		 //执行更新操作
		 blastFurnaceService.updateById(blastFurnace);
		 return Result.OK("删除成功!");
	 }

	 /**
	  * 批量删除
	  *
	  * @param ids
	  * @return
	  */
	 @AutoLog(value = "高炉信息表-批量删除")
	 @Operation(summary = "高炉信息表-批量删除")
	 @RequiresPermissions("furnace:blast_furnace:deleteBatch")
	 @DeleteMapping(value = "/deleteBatch")
	 public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
		 //传过来的id列表
		 List<String> list = Arrays.asList(ids.split(","));
		 //查询所有数据
		 List<BlastFurnace> blastFurnaces = blastFurnaceService.list(new LambdaQueryWrapper<BlastFurnace>().in(BlastFurnace::getId, list).eq(BlastFurnace::getDelFlag, 0));
		 //判断是否为空
		 if (CollectionUtil.isEmpty(blastFurnaces)) {
			 return Result.error("未查询到相关数据！");
		 }
		 //判断是否有关联的消耗数据，如果有则不可以被删除，获取所有的code编码
		 List<String> codeList = blastFurnaces.stream().map(BlastFurnace::getFurnaceNo).toList();
		 //查询是否有消耗数据
		 List<RawMaterialConsume> consumeList = rawMaterialConsumeService.list(new LambdaQueryWrapper<RawMaterialConsume>().in(RawMaterialConsume::getMaterialCode, codeList).eq(RawMaterialConsume::getDelFlag, 0));
		 if (CollectionUtil.isNotEmpty(consumeList)) {
			 return Result.error("删除失败！有关联的消耗数据");
		 }
		 //我们执行更新删除标识，通过循环设置删除标识为1
		 blastFurnaces.forEach(item -> {
			 item.setDelFlag(1);
		 });
		 //执行批量更新的操作
		 blastFurnaceService.updateBatchById(blastFurnaces);
		 return Result.OK("批量删除成功!");
	 }

	 /**
	  * 通过id查询
	  *
	  * @param id
	  * @return
	  */
//@AutoLog(value = "高炉信息表-通过id查询")
	 @Operation(summary = "高炉信息表-通过id查询")
	 @GetMapping(value = "/queryById")
	 public Result<BlastFurnace> queryById(@RequestParam(name = "id", required = true) String id) {
		 BlastFurnace blastFurnace = blastFurnaceService.getOne(new LambdaQueryWrapper<BlastFurnace>().eq(BlastFurnace::getId, id).eq(BlastFurnace::getDelFlag, 0));
		 if (blastFurnace == null) {
			 return Result.error("未找到对应数据");
		 }
		 return Result.OK(blastFurnace);
	 }

	 /**
	  * 导出excel
	  *
	  * @param request
	  * @param blastFurnace
	  */
	 @RequiresPermissions("furnace:blast_furnace:exportXls")
	 @RequestMapping(value = "/exportXls")
	 public ModelAndView exportXls(HttpServletRequest request, BlastFurnace blastFurnace) {
		 return super.exportXls(request, blastFurnace, BlastFurnace.class, "高炉信息表");
	 }

	 /**
	  * 通过excel导入数据
	  *
	  * @param request
	  * @param response
	  * @return
	  */
	 @RequiresPermissions("furnace:blast_furnace:importExcel")
	 @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
	 public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
		 return super.importExcel(request, response, BlastFurnace.class);
	 }

 }