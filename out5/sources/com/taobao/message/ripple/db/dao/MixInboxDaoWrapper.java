package com.taobao.message.ripple.db.dao;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.MixInboxModel;
import com.taobao.message.orm_common.model.MixInboxModelDao;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.DatabaseManager;
import java.util.ArrayList;
import java.util.List;
import nz1.g;
import nz1.i;
import org.android.agoo.common.AgooConstants;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "ripple_sdk:MixInboxDaoWrapper";
    private String mIdentifier;

    public MixInboxDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    public boolean add(MixInboxModel mixInboxModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084773748")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2084773748", new Object[]{this, mixInboxModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (mixInboxModel == null) {
            MessageLog.e(this.TAG, "add error: mixInboxModel is null");
            return false;
        }
        if (TextUtils.isEmpty(mixInboxModel.getKey())) {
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
            long jInsert = DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().insert(mixInboxModel);
            if (jInsert != -1) {
                MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsert), ":", mixInboxModel.toString()});
                return true;
            }
            MessageLog.e(this.TAG, new Object[]{" add fail：", jInsert + "", ":", mixInboxModel.toString()});
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"add exception", e.getMessage(), ":", mixInboxModel.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean addBatch(List<MixInboxModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-143433497")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-143433497", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " addBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().insertInTx(list);
            MessageLog.d(this.TAG, " addBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"addbatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean deleteAll(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47618189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("47618189", new Object[]{this, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().queryBuilder().b().a();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean deleteBySessionId(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192206273")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-192206273", new Object[]{this, list})).booleanValue();
        }
        MessageLog.d(this.TAG, " replaceBatch begin：");
        if (list != null && list.size() != 0 && DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            try {
                g<MixInboxModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().queryBuilder();
                e eVar = MixInboxModelDao.Properties.Key;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
                List<MixInboxModel> listD = gVarQueryBuilder.d();
                if (listD != null && listD.size() > 0) {
                    MessageLog.d(this.TAG, " deleteBySessionId size：" + listD.size());
                    DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().deleteInTx(listD);
                }
                MessageLog.d(this.TAG, " deleteBySessionId over：");
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"deleteBySessionId exception", e.getMessage()});
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            }
        }
        return false;
    }

    public List<MixInboxModel> query(MixInboxModel mixInboxModel, int i, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777990436")) {
            return (List) iSurgeon.surgeon$dispatch("777990436", new Object[]{this, mixInboxModel, Integer.valueOf(i), list, callContext});
        }
        List<MixInboxModel> arrayList = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        if (mixInboxModel == null) {
            MessageLog.e(this.TAG, "query error: mixInboxModel is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<MixInboxModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().queryBuilder();
        if (!TextUtils.isEmpty(mixInboxModel.getKey())) {
            gVarQueryBuilder.f(MixInboxModelDao.Properties.Key.a(mixInboxModel.getKey()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = MixInboxModelDao.Properties.Key;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        try {
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(this.TAG, new Object[]{"query success: ", ":", mixInboxModel.toString()});
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage(), ":", mixInboxModel.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public boolean replaceBatch(List<MixInboxModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279717364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("279717364", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " replaceBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getMixInboxModelDao().insertOrReplaceInTx(list);
            MessageLog.d(this.TAG, " replaceBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }
}
