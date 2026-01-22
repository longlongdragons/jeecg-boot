import { render } from '@/common/renderUtils';
//列表数据
export const columns = [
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