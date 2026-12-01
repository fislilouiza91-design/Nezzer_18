package com.taobao.message.msgboxtree.local.db.dao.impl;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper;
import com.taobao.message.orm_common.model.NodeModel;
import com.taobao.message.orm_common.model.NodeModelDao;
import com.taobao.message.ripple.db.DatabaseManager;
import java.util.ArrayList;
import java.util.List;
import nz1.g;
import nz1.i;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeDaoWrapperImpl implements INodeDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "NodeDaoWrapper";
    private String mIdentifier;

    public NodeDaoWrapperImpl(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper
    public boolean add(NodeModel nodeModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361253397")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1361253397", new Object[]{this, nodeModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (nodeModel == null) {
            MessageLog.e(this.TAG, "add error: nodeModel is null");
            return false;
        }
        if (TextUtils.isEmpty(nodeModel.getNodeId())) {
            stringBuffer.append("nodeId is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"add error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long jInsert = DatabaseManager.getInstance(this.mIdentifier).getSession().getNodeModelDao().insert(nodeModel);
            if (jInsert != -1) {
                MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsert), ":", nodeModel.toString()});
                return true;
            }
            MessageLog.e(this.TAG, new Object[]{" add fail：", jInsert + "", ":", nodeModel.toString()});
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"add exception", e.getMessage(), ":", nodeModel.toString()});
            return false;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper
    public boolean addBatch(List<NodeModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680903000")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1680903000", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " addBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getNodeModelDao().insertInTx(list);
            MessageLog.d(this.TAG, " addBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"addbatch exception", e.getMessage()});
            return false;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper
    public List<NodeModel> query(NodeModel nodeModel, int i, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009945875")) {
            return (List) iSurgeon.surgeon$dispatch("-2009945875", new Object[]{this, nodeModel, Integer.valueOf(i), list, callContext});
        }
        List<NodeModel> arrayList = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        if (nodeModel == null) {
            MessageLog.e(this.TAG, "query error: nodeModel is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<NodeModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getNodeModelDao().queryBuilder();
        if (!TextUtils.isEmpty(nodeModel.getNodeId())) {
            gVarQueryBuilder.f(NodeModelDao.Properties.NodeId.a(nodeModel.getNodeId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = NodeModelDao.Properties.NodeId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (!TextUtils.isEmpty(nodeModel.getParentId())) {
            gVarQueryBuilder.f(NodeModelDao.Properties.ParentId.a(nodeModel.getParentId()), new i[0]);
        }
        if (!TextUtils.isEmpty(nodeModel.getVersion())) {
            gVarQueryBuilder.f(NodeModelDao.Properties.Version.a(nodeModel.getVersion()), new i[0]);
        }
        if (!TextUtils.isEmpty(nodeModel.getDataId())) {
            gVarQueryBuilder.f(NodeModelDao.Properties.DataId.a(nodeModel.getDataId()), new i[0]);
        }
        if (nodeModel.getType() >= 0) {
            gVarQueryBuilder.f(NodeModelDao.Properties.Type.a(Integer.valueOf(nodeModel.getType())), new i[0]);
        }
        if (nodeModel.getSortType() >= 0) {
            gVarQueryBuilder.f(NodeModelDao.Properties.SortType.a(Integer.valueOf(nodeModel.getSortType())), new i[0]);
        }
        if (nodeModel.getChildSortType() >= 0) {
            gVarQueryBuilder.f(NodeModelDao.Properties.ChildSortType.a(Integer.valueOf(nodeModel.getChildSortType())), new i[0]);
        }
        if (nodeModel.getSyncMode() >= 0) {
            gVarQueryBuilder.f(NodeModelDao.Properties.SyncMode.a(Integer.valueOf(nodeModel.getSyncMode())), new i[0]);
        }
        if (nodeModel.getStatus() >= 0) {
            gVarQueryBuilder.f(NodeModelDao.Properties.Status.a(Integer.valueOf(nodeModel.getStatus())), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        try {
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(this.TAG, new Object[]{"query success: ", ":", nodeModel.toString()});
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage(), ":", nodeModel.toString()});
            return arrayList;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.INodeDaoWrapper
    public boolean replaceBatch(List<NodeModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030123829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1030123829", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " replaceBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getNodeModelDao().insertOrReplaceInTx(list);
            MessageLog.d(this.TAG, " replaceBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            return false;
        }
    }
}
