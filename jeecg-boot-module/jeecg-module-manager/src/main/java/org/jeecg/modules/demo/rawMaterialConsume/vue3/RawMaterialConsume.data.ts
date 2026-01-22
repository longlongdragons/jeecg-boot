import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '关联高炉号',
    align:"center",
    dataIndex: 'furnaceNo_dictText'
   },
   {
    title: '关联原料编码',
    align:"center",
    dataIndex: 'materialCode_dictText'
   },
   {
    title: '消耗日期',
    align:"center",
    dataIndex: 'consumeDate',
    customRender:({text}) =>{
      text = !text ? "" : (text.length > 10 ? text.substr(0,10) : text);
      return text;
    },
   },
   {
    title: '关联班次编码',
    align:"center",
    dataIndex: 'shiftCode_dictText'
   },
   {
    title: '消耗数量',
    align:"center",
    dataIndex: 'consumeQuantity'
   },
   {
    title: '损耗率',
    align:"center",
    dataIndex: 'lossRate'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '关联高炉号',
    field: 'furnaceNo',
    component: 'JSearchSelect',
    componentProps:{
       dict:"blast_furnace,furnace_no,furnace_no"
    },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入关联高炉号!'},
          ];
     },
  },
  {
    label: '关联原料编码',
    field: 'materialCode',
    component: 'JSearchSelect',
    componentProps:{
       dict:"raw_material,material_code,material_code"
    },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入关联原料编码!'},
          ];
     },
  },
  {
    label: '消耗日期',
    field: 'consumeDate',
    component: 'DatePicker',
    componentProps: {
      valueFormat: 'YYYY-MM-DD'
    },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入消耗日期!'},
          ];
     },
  },
  {
    label: '关联班次编码',
    field: 'shiftCode',
    component: 'JSearchSelect',
    componentProps:{
       dict:"shift,shift_name,shift_code"
    },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入关联班次编码!'},
          ];
     },
  },
  {
    label: '消耗数量',
    field: 'consumeQuantity',
    component: 'InputNumber',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入消耗数量!'},
          ];
     },
  },
  {
    label: '损耗率',
    field: 'lossRate',
    component: 'InputNumber',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入损耗率!'},
          ];
     },
  },
	// TODO 主键隐藏字段，目前写死为ID
	{
	  label: '',
	  field: 'id',
	  component: 'Input',
	  show: false
	},
];

// 高级查询数据
export const superQuerySchema = {
  furnaceNo: {title: '关联高炉号',order: 0,view: 'sel_search', type: 'string',dictTable: "blast_furnace", dictCode: 'furnace_no', dictText: 'furnace_no',},
  materialCode: {title: '关联原料编码',order: 1,view: 'sel_search', type: 'string',dictTable: "raw_material", dictCode: 'material_code', dictText: 'material_code',},
  consumeDate: {title: '消耗日期',order: 2,view: 'date', type: 'string',},
  shiftCode: {title: '关联班次编码',order: 3,view: 'sel_search', type: 'string',dictTable: "shift", dictCode: 'shift_code', dictText: 'shift_name',},
  consumeQuantity: {title: '消耗数量',order: 4,view: 'number', type: 'number',},
  lossRate: {title: '损耗率',order: 5,view: 'number', type: 'number',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}