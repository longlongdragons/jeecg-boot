import { render } from '@/common/renderUtils';
//列表数据
export const columns = [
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