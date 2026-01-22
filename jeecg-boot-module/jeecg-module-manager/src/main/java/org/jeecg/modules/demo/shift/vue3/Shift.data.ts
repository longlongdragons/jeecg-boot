import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '班次编码',
    align:"center",
    dataIndex: 'shiftCode'
   },
   {
    title: '班次名称',
    align:"center",
    dataIndex: 'shiftName'
   },
   {
    title: '班次类型',
    align:"center",
    dataIndex: 'shifyType_dictText'
   },
   {
    title: '班次开始时间',
    align:"center",
    dataIndex: 'startTime'
   },
   {
    title: '班次结束时间',
    align:"center",
    dataIndex: 'endTime'
   },
   {
    title: '班次人员信息',
    align:"center",
    dataIndex: 'userIds_dictText'
   },
   {
    title: '是否有效',
    align:"center",
    dataIndex: 'isValid_dictText'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '班次名称',
    field: 'shiftName',
    component: 'Input',
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入班次名称!'},
          ];
     },
  },
  {
    label: '班次类型',
    field: 'shifyType',
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"shift_name",
        stringToNumber: true
     },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入班次类型!'},
          ];
     },
  },
  {
    label: '班次开始时间',
    field: 'startTime',
    component: 'DatePicker',
    componentProps: {
       showTime: true,
       valueFormat: 'YYYY-MM-DD HH:mm:ss'
     },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入班次开始时间!'},
          ];
     },
  },
  {
    label: '班次结束时间',
    field: 'endTime',
    component: 'DatePicker',
    componentProps: {
       showTime: true,
       valueFormat: 'YYYY-MM-DD HH:mm:ss'
     },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入班次结束时间!'},
          ];
     },
  },
  {
    label: '班次人员信息',
    field: 'userIds',
    component: 'JSelectMultiple',
    componentProps:{
        dictCode:"sys_user,realname,phone"
     },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入班次人员信息!'},
          ];
     },
  },
  {
    label: '是否有效',
    field: 'isValid',
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"is_valid",
        stringToNumber: true
     },
    dynamicRules: ({model,schema}) => {
          return [
                 { required: true, message: '请输入是否有效!'},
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
  shiftCode: {title: '班次编码',order: 0,view: 'text', type: 'string',},
  shiftName: {title: '班次名称',order: 1,view: 'text', type: 'string',},
  shifyType: {title: '班次类型',order: 2,view: 'number', type: 'number',dictCode: 'shift_name',},
  startTime: {title: '班次开始时间',order: 3,view: 'datetime', type: 'string',},
  endTime: {title: '班次结束时间',order: 4,view: 'datetime', type: 'string',},
  userIds: {title: '班次人员信息',order: 5,view: 'list_multi', type: 'string',dictTable: "sys_user", dictCode: 'phone', dictText: 'realname',},
  isValid: {title: '是否有效',order: 6,view: 'number', type: 'number',dictCode: 'is_valid',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}