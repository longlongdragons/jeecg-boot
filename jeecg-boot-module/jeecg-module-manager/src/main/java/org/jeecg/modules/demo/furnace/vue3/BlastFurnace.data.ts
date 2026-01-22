import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '高炉编号',
    align:"center",
    dataIndex: 'furnaceNo'
   },
   {
    title: '高炉规格',
    align:"center",
    dataIndex: 'spec'
   },
   {
    title: '所属车间',
    align:"center",
    dataIndex: 'workshop'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '高炉编号',
    field: 'furnaceNo',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入高炉编号!'},
          ];
     },
  },
  {
    label: '高炉规格',
    field: 'spec',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入高炉规格!'},
          ];
     },
  },
  {
    label: '所属车间',
    field: 'workshop',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入所属车间!'},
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
  furnaceNo: {title: '高炉编号',order: 0,view: 'text', type: 'string',},
  spec: {title: '高炉规格',order: 1,view: 'text', type: 'string',},
  workshop: {title: '所属车间',order: 2,view: 'text', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}