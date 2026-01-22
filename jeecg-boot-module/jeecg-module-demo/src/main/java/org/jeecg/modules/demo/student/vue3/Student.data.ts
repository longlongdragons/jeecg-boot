import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '学号',
    align:"center",
    dataIndex: 'studentNo'
   },
   {
    title: '学生姓名',
    align:"center",
    dataIndex: 'name'
   },
   {
    title: '性别',
    align:"center",
    dataIndex: 'gender'
   },
   {
    title: '出生日期',
    align:"center",
    dataIndex: 'birthday',
    customRender:({text}) =>{
      text = !text ? "" : (text.length > 10 ? text.substr(0,10) : text);
      return text;
    },
   },
   {
    title: '所属班级',
    align:"center",
    dataIndex: 'className'
   },
   {
    title: '联系电话',
    align:"center",
    dataIndex: 'phone'
   },
   {
    title: '电子邮箱',
    align:"center",
    dataIndex: 'email'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '学号',
    field: 'studentNo',
    component: 'Input',
  },
  {
    label: '学生姓名',
    field: 'name',
    component: 'Input',
  },
  {
    label: '性别',
    field: 'gender',
    component: 'InputNumber',
  },
  {
    label: '出生日期',
    field: 'birthday',
    component: 'DatePicker',
    componentProps: {
      valueFormat: 'YYYY-MM-DD'
    },
  },
  {
    label: '所属班级',
    field: 'className',
    component: 'Input',
  },
  {
    label: '联系电话',
    field: 'phone',
    component: 'Input',
  },
  {
    label: '电子邮箱',
    field: 'email',
    component: 'Input',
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
  studentNo: {title: '学号',order: 0,view: 'text', type: 'string',},
  name: {title: '学生姓名',order: 1,view: 'text', type: 'string',},
  gender: {title: '性别',order: 2,view: 'number', type: 'number',},
  birthday: {title: '出生日期',order: 3,view: 'date', type: 'string',},
  className: {title: '所属班级',order: 4,view: 'text', type: 'string',},
  phone: {title: '联系电话',order: 5,view: 'text', type: 'string',},
  email: {title: '电子邮箱',order: 6,view: 'text', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}