package com.taobao.message.msgboxtree.local.db.dao.impl;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper;
import com.taobao.message.orm_common.model.FolderModel;
import com.taobao.message.orm_common.model.FolderModelDao;
import com.taobao.message.ripple.db.DatabaseManager;
import java.util.ArrayList;
import java.util.List;
import nz1.g;
import nz1.i;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderDaoWrapperImpl implements IFolderDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "FolderDaoWrapper";
    private String mIdentifier;

    public FolderDaoWrapperImpl(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper
    public boolean add(FolderModel folderModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145091627")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2145091627", new Object[]{this, folderModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (folderModel == null) {
            MessageLog.e(this.TAG, "add error: folderModel is null");
            return false;
        }
        if (TextUtils.isEmpty(folderModel.getFolderId())) {
            stringBuffer.append("folderId is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"add error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long jInsert = DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().insert(folderModel);
            if (jInsert != -1) {
                MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsert), ":", folderModel.toString()});
                return true;
            }
            MessageLog.e(this.TAG, new Object[]{" add fail：", jInsert + "", ":", folderModel.toString()});
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"add exception", e.getMessage(), ":", folderModel.toString()});
            return false;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper
    public boolean addBatch(List<FolderModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895242708")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("895242708", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " addBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().insertInTx(list);
            MessageLog.d(this.TAG, " addBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"addbatch exception", e.getMessage()});
            return false;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper
    public List<FolderModel> query(FolderModel folderModel, int i, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824025235")) {
            return (List) iSurgeon.surgeon$dispatch("-824025235", new Object[]{this, folderModel, Integer.valueOf(i), list, callContext});
        }
        List<FolderModel> arrayList = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        if (folderModel == null) {
            MessageLog.e(this.TAG, "query error: folderModel is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<FolderModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().queryBuilder();
        if (!TextUtils.isEmpty(folderModel.getFolderId())) {
            gVarQueryBuilder.f(FolderModelDao.Properties.FolderId.a(folderModel.getFolderId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = FolderModelDao.Properties.FolderId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (folderModel.getViewType() >= 0) {
            gVarQueryBuilder.f(FolderModelDao.Properties.ViewType.a(Integer.valueOf(folderModel.getViewType())), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        try {
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(this.TAG, new Object[]{"query success: ", ":", folderModel.toString()});
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage(), ":", folderModel.toString()});
            return arrayList;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper
    public boolean replaceBatch(List<FolderModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571346529")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1571346529", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " replaceBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().insertOrReplaceInTx(list);
            MessageLog.d(this.TAG, " replaceBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            return false;
        }
    }

    @Override // com.taobao.message.msgboxtree.local.db.dao.IFolderDaoWrapper
    public boolean update(List<FolderModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997999556")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("997999556", new Object[]{this, list, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (list == null) {
            MessageLog.e(this.TAG, "update error: folderModel is null");
            return false;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"update error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            ArrayList arrayList = new ArrayList();
            for (FolderModel folderModel : list) {
                if (folderModel != null && !TextUtils.isEmpty(folderModel.getFolderId())) {
                    arrayList.add(folderModel.getFolderId());
                }
            }
            try {
                g<FolderModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().queryBuilder();
                if (arrayList.isEmpty()) {
                    MessageLog.e(this.TAG, "update error: sessionIdList is empty!");
                    return false;
                }
                e eVar = FolderModelDao.Properties.FolderId;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(arrayList.toArray()), new i[0]);
                List<FolderModel> listD = gVarQueryBuilder.d();
                if (listD.size() > 0) {
                    for (FolderModel folderModel2 : listD) {
                        for (FolderModel folderModel3 : list) {
                            if (folderModel3 != null && !TextUtils.isEmpty(folderModel2.getFolderId()) && TextUtils.equals(folderModel2.getFolderId(), folderModel3.getFolderId())) {
                                folderModel2.setLocalData(folderModel3.getLocalData());
                                folderModel2.restoreSenseableData(folderModel3.getStoreSenseableMap());
                            }
                        }
                    }
                    DatabaseManager.getInstance(this.mIdentifier).getSession().getFolderModelDao().updateInTx(listD);
                    MessageLog.d(this.TAG, new Object[]{" update success：", ":", list.toString()});
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
            }
        }
        return false;
    }
}
