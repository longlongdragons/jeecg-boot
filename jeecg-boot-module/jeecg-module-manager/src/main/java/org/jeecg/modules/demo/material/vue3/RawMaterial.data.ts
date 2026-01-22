import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '原料编码',
    align:"center",
    dataIndex: 'materialCode'
   },
   {
    title: '原料类型',
    align:"center",
    dataIndex: 'materialType'
   },
   {
    title: '计量单位',
    align:"center",
    dataIndex: 'unit'
   },
   {
    title: '原料规格',
    align:"center",
    dataIndex: 'spec'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '原料类型',
    field: 'materialType',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入原料类型!'},
          ];
     },
  },
  {
    label: '计量单位',
    field: 'unit',
    component: 'InputNumber',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入计量单位!'},
          ];
     },
  },
  {
    label: '原料规格',
    field: 'spec',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入原料规格!'},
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
  materialCode: {title: '原料编码',order: 0,view: 'text', type: 'string',},
  materialType: {title: '原料类型',order: 1,view: 'text', type: 'string',},
  unit: {title: '计量单位',order: 2,view: 'number', type: 'number',},
  spec: {title: '原料规格',order: 3,view: 'text', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}