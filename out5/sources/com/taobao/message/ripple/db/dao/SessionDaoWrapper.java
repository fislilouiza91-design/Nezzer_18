package com.taobao.message.ripple.db.dao;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.KVStore;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.orm_common.model.DaoSession;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.orm_common.model.SessionModelDao;
import com.taobao.message.ripple.constant.DBConstants;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.DatabaseManager;
import com.taobao.message.ripple.utils.SessionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nz1.g;
import nz1.h;
import nz1.i;
import org.android.agoo.common.AgooConstants;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int DATABASE_ADD_SORTTIME_VERSION = 3;
    private static final String KEY_DATABASE_VERSION = "key_database_version_";
    public static final int LIMIT = 3000;
    public static final int SESSION_ALL = -1;
    public static final int SESSION_LIMIT = -2;
    public static final String SESSION_TAG_STAR = "star";
    public static final String SESSION_TAG_STICKY = "sticky";
    private static final String TAG = "SessionDaoWrapper";
    private String mIdentifier;

    public SessionDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    private void checkSortTime() {
        boolean zReplaceBatch = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6839262")) {
            iSurgeon.surgeon$dispatch("-6839262", new Object[]{this});
            return;
        }
        String stringKV = KVStore.getStringKV(DBConstants.KEY_DATABASE_OLD_VERSION + this.mIdentifier);
        if (ValueUtil.getInteger(stringKV) >= 3) {
            return;
        }
        String stringKV2 = KVStore.getStringKV(KEY_DATABASE_VERSION + this.mIdentifier);
        if (ValueUtil.getInteger(stringKV2) >= 3) {
            return;
        }
        try {
            MessageLog.d(TAG, new Object[]{"check sort time, oldVersion", stringKV, " ,curVersion ", stringKV2});
            List<SessionModel> listD = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder().d();
            Session session = new Session();
            if (listD != null && listD.size() > 0) {
                for (SessionModel sessionModel : listD) {
                    session.setSessionData(sessionModel.getSessionData());
                    sessionModel.setSortTime(session.getSortTime());
                }
                zReplaceBatch = replaceBatch(listD, null);
            }
            if (zReplaceBatch) {
                KVStore.addStringKV(KEY_DATABASE_VERSION + this.mIdentifier, String.valueOf(10));
            }
            MessageLog.d(TAG, "check sort time ,query success: ");
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, "check sort time ,query error: ");
        }
    }

    private boolean replaceBatch(List<SessionModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290665968")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1290665968", new Object[]{this, list, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        MessageLog.d(TAG, " replaceBatch begin：");
        if (list == null || list.size() <= 0) {
            return true;
        }
        try {
            MessageLog.d(TAG, " replaceBatch over：");
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().insertOrReplaceInTx(list);
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "2");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_ADD);
            return true;
        } catch (Exception e) {
            MessageLog.e(TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    private boolean updateUnLock(List<SessionModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195812483")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-195812483", new Object[]{this, list})).booleanValue();
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().updateInTx(list);
            MessageLog.d(TAG, new Object[]{" update success：", ":", list.toString()});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "2");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_ADD);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean delete(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420122628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1420122628", new Object[]{this, str, callContext})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            MessageLog.e(TAG, "deleted error: sessionId is null");
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
            gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(str), new i[0]);
            gVarQueryBuilder.b().a();
            MessageLog.d(TAG, new Object[]{" deleted success：", ":sessionId=", str});
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"deleted exception", e.getMessage(), ":sessionId=", str});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete", AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public List<SessionModel> query(SessionModel sessionModel, int i, long j, boolean z, List<String> list, boolean z2, CallContext callContext) {
        int i2 = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236903546")) {
            return (List) iSurgeon.surgeon$dispatch("236903546", new Object[]{this, sessionModel, Integer.valueOf(i2), Long.valueOf(j), Boolean.valueOf(z), list, Boolean.valueOf(z2), callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (sessionModel == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
        if (!TextUtils.isEmpty(sessionModel.getSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(sessionModel.getSessionId()), new i[0]);
        } else if (list != null && !list.isEmpty()) {
            e eVar = SessionModelDao.Properties.SessionId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getMergeTag())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergeTag.a(sessionModel.getMergeTag()), new i[0]);
        }
        if (-1 != sessionModel.getType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.Type.a(Integer.valueOf(sessionModel.getType())), new i[0]);
        } else if (!z2) {
            gVarQueryBuilder.f(SessionModelDao.Properties.Type.e(1000), new i[0]);
        }
        if (-1 != sessionModel.getMergedAccount()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.a(Integer.valueOf(sessionModel.getMergedAccount())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getParentSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.ParentSessionId.a(sessionModel.getParentSessionId()), new i[0]);
        }
        if (-1 != sessionModel.getTargetAccountType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountType.a(Integer.valueOf(sessionModel.getTargetAccountType())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getTargetAccountId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountId.a(sessionModel.getTargetAccountId()), new i[0]);
        }
        gVarQueryBuilder.f(SessionModelDao.Properties.Status.a(0), new i[0]);
        if (j > 0) {
            if (z) {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.b(Long.valueOf(j)), new i[0]);
            } else {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.d(Long.valueOf(j)), new i[0]);
            }
        }
        gVarQueryBuilder.e(" DESC", SessionModelDao.Properties.SortTime);
        if (i2 == 0) {
            i2 = 100;
        } else if (i2 == -2) {
            i2 = 3000;
        }
        gVarQueryBuilder.c(i2);
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: ", sessionModel.toString(), " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", sessionModel.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> queryNonRead(String str, int i, long j, boolean z, boolean z2, CallContext callContext) {
        char c;
        int i2 = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003363840")) {
            return (List) iSurgeon.surgeon$dispatch("-2003363840", new Object[]{this, str, Integer.valueOf(i2), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (str == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        if (i2 == 0) {
            i2 = 100;
        } else if (i2 == -2) {
            i2 = 3000;
        }
        long j2 = j < 0 ? Long.MAX_VALUE : j;
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
            c = 2;
            try {
                h<SessionModel> hVar = gVarQueryBuilder.a;
                hVar.a(SessionModelDao.Properties.Status.a(0), new i[0]);
                hVar.a(SessionModelDao.Properties.MergeTag.a(str), new i[0]);
                e eVar = SessionModelDao.Properties.SortTime;
                Long lValueOf = Long.valueOf(j2);
                eVar.getClass();
                hVar.a(new i.b(eVar, "<?", lValueOf), new i[0]);
                e eVar2 = SessionModelDao.Properties.SessionData;
                eVar2.getClass();
                i.b bVar = new i.b(eVar2, " NOT LIKE ?", "%\"nonReadNumber\":\"0\"%");
                e eVar3 = SessionModelDao.Properties.LocalData;
                eVar3.getClass();
                gVarQueryBuilder.g(bVar, gVarQueryBuilder.a.c(" AND ", new i.b(eVar3, " LIKE ?", "%\"nonReadNumber\"%"), new i.b(eVar3, " NOT LIKE ?", "%\"nonReadNumber\":\"0\"%"), new i[0]), new i[0]);
                if (!z2) {
                    gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.e(1), new i[0]);
                }
                if (!z) {
                    gVarQueryBuilder.f(SessionModelDao.Properties.Type.e(1000), new i[0]);
                }
                gVarQueryBuilder.e(" DESC", eVar);
                gVarQueryBuilder.c(i2);
                arrayList = gVarQueryBuilder.d();
                MessageLog.d(TAG, new Object[]{"query success: ", str, " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
                long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                HashMap map = new HashMap();
                map.put("type", "1");
                HashMap map2 = new HashMap();
                map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
                MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
                return arrayList;
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                String message = e.getMessage();
                Object[] objArr = new Object[4];
                objArr[0] = "query error: ";
                objArr[1] = message;
                objArr[c] = ":";
                objArr[3] = str;
                MessageLog.e(TAG, objArr);
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
                return arrayList;
            }
        } catch (Exception e2) {
            e = e2;
            c = 2;
        }
    }

    public List<SessionModel> queryNonReadMergeAccount(String str, CallContext callContext) {
        char c;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101018058")) {
            return (List) iSurgeon.surgeon$dispatch("1101018058", new Object[]{this, str, callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (str == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
            c = 2;
            try {
                c2 = 3;
                try {
                    h<SessionModel> hVar = gVarQueryBuilder.a;
                    hVar.a(SessionModelDao.Properties.Status.a(0), new i[0]);
                    hVar.a(SessionModelDao.Properties.MergeTag.a(str), new i[0]);
                    hVar.a(SessionModelDao.Properties.MergedAccount.a(1), new i[0]);
                    e eVar = SessionModelDao.Properties.SessionData;
                    eVar.getClass();
                    i.b bVar = new i.b(eVar, " NOT LIKE ?", "%\"nonReadNumber\":\"0\"%");
                    e eVar2 = SessionModelDao.Properties.LocalData;
                    eVar2.getClass();
                    gVarQueryBuilder.g(bVar, gVarQueryBuilder.a.c(" AND ", new i.b(eVar2, " LIKE ?", "%\"nonReadNumber\"%"), new i.b(eVar2, " NOT LIKE ?", "%\"nonReadNumber\":\"0\"%"), new i[0]), new i[0]);
                    gVarQueryBuilder.e(" DESC", SessionModelDao.Properties.SortTime);
                    gVarQueryBuilder.c(3000);
                    arrayList = gVarQueryBuilder.d();
                    MessageLog.d(TAG, new Object[]{"query success: ", str, " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
                    long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                    HashMap map = new HashMap();
                    map.put("type", "1");
                    HashMap map2 = new HashMap();
                    map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                    map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
                    MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                    MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    String message = e.getMessage();
                    Object[] objArr = new Object[4];
                    objArr[0] = "query error: ";
                    objArr[1] = message;
                    objArr[c] = ":";
                    objArr[c2] = str;
                    MessageLog.e(TAG, objArr);
                    MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
                    return arrayList;
                }
            } catch (Exception e2) {
                e = e2;
                c2 = 3;
                e.printStackTrace();
                String message2 = e.getMessage();
                Object[] objArr2 = new Object[4];
                objArr2[0] = "query error: ";
                objArr2[1] = message2;
                objArr2[c] = ":";
                objArr2[c2] = str;
                MessageLog.e(TAG, objArr2);
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
            c = 2;
        }
    }

    public List<SessionModel> querySessionUnreadNumber(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext) {
        int i2 = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593640306")) {
            return (List) iSurgeon.surgeon$dispatch("-1593640306", new Object[]{this, sessionModel, Integer.valueOf(i2), Long.valueOf(j), Boolean.valueOf(z), list, callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (sessionModel == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
        if (!TextUtils.isEmpty(sessionModel.getSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(sessionModel.getSessionId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = SessionModelDao.Properties.SessionId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getMergeTag())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergeTag.a(sessionModel.getMergeTag()), new i[0]);
        }
        if (-1 != sessionModel.getType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.Type.a(Integer.valueOf(sessionModel.getType())), new i[0]);
        }
        if (-1 != sessionModel.getMergedAccount()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.a(Integer.valueOf(sessionModel.getMergedAccount())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getParentSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.ParentSessionId.a(sessionModel.getParentSessionId()), new i[0]);
        }
        if (-1 != sessionModel.getTargetAccountType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountType.a(Integer.valueOf(sessionModel.getTargetAccountType())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getTargetAccountId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountId.a(sessionModel.getTargetAccountId()), new i[0]);
        }
        gVarQueryBuilder.f(SessionModelDao.Properties.Status.a(0), new i[0]);
        e eVar2 = SessionModelDao.Properties.Type;
        gVarQueryBuilder.g(eVar2.a(101), eVar2.a(103), eVar2.a(1000));
        if (j > 0) {
            if (z) {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.b(Long.valueOf(j)), new i[0]);
            } else {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.d(Long.valueOf(j)), new i[0]);
            }
        }
        gVarQueryBuilder.e(" DESC", SessionModelDao.Properties.SortTime);
        if (i2 == 0) {
            i2 = 100;
        } else if (i2 == -2) {
            i2 = 3000;
        }
        gVarQueryBuilder.c(i2);
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: ", sessionModel.toString(), " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", sessionModel.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> querySessionWithChild(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965016846")) {
            return (List) iSurgeon.surgeon$dispatch("-1965016846", new Object[]{this, str, callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (TextUtils.isEmpty(str)) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
        if (session == null) {
            return null;
        }
        checkSortTime();
        g<SessionModel> gVarQueryBuilder = session.getSessionModelDao().queryBuilder();
        i.b bVarA = SessionModelDao.Properties.SessionId.a(str);
        e eVar = SessionModelDao.Properties.ParentSessionId;
        eVar.getClass();
        gVarQueryBuilder.g(bVarA, gVarQueryBuilder.a.c(" AND ", new i.b(eVar), eVar.a(str), new i[0]), new i[0]);
        gVarQueryBuilder.f(SessionModelDao.Properties.Status.a(0), new i[0]);
        gVarQueryBuilder.c(3000);
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: ", str, " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", str});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> queryStaredSession(String str, int i, long j, CallContext callContext, String str2, boolean z, boolean z2) {
        int i2 = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173813356")) {
            return (List) iSurgeon.surgeon$dispatch("-1173813356", new Object[]{this, str, Integer.valueOf(i2), Long.valueOf(j), callContext, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (str == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        if (i2 == 0) {
            i2 = 100;
        } else if (i2 == -2) {
            i2 = 3000;
        }
        long j2 = j < 0 ? Long.MAX_VALUE : j;
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
            h<SessionModel> hVar = gVarQueryBuilder.a;
            hVar.a(SessionModelDao.Properties.Status.a(0), new i[0]);
            hVar.a(SessionModelDao.Properties.MergeTag.a(str), new i[0]);
            e eVar = SessionModelDao.Properties.SortTime;
            Long lValueOf = Long.valueOf(j2);
            eVar.getClass();
            hVar.a(new i.b(eVar, "<?", lValueOf), new i[0]);
            e eVar2 = SessionModelDao.Properties.SessionData;
            eVar2.getClass();
            gVarQueryBuilder.f(new i.b(eVar2, " LIKE ?", "%" + str2 + "%"), new i[0]);
            if (!z2) {
                gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.e(1), new i[0]);
            }
            if (!z) {
                gVarQueryBuilder.f(SessionModelDao.Properties.Type.e(1000), new i[0]);
            }
            gVarQueryBuilder.e(" DESC", eVar);
            gVarQueryBuilder.c(i2);
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: ", str, " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            MessageLog.e(TAG, new Object[]{"queryNonRead success: time = ", Long.valueOf(currentTimeStamp2)});
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", str});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> queryTagsSession(String str, int i, long j, CallContext callContext, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404854524")) {
            return (List) iSurgeon.surgeon$dispatch("404854524", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j), callContext, str2});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (str == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        long j2 = j < 0 ? Long.MAX_VALUE : j;
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            SessionModelDao sessionModelDao = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao();
            StringBuilder sb = new StringBuilder(" where ");
            sb.append(SessionModelDao.Properties.Status.e);
            sb.append("=? and ");
            sb.append(SessionModelDao.Properties.MergeTag.e);
            sb.append("=? and ");
            e eVar = SessionModelDao.Properties.SortTime;
            sb.append(eVar.e);
            sb.append("<? and ");
            sb.append(SessionModelDao.Properties.SessionTag.e);
            sb.append(" like ? order by ");
            sb.append(eVar.e);
            sb.append(" DESC");
            arrayList = sessionModelDao.queryRaw(sb.toString(), "0", str, String.valueOf(j2), "%" + str2 + "%");
            MessageLog.d(TAG, new Object[]{"query success: ", str, " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            MessageLog.e(TAG, new Object[]{"queryNonRead success: time = ", Long.valueOf(currentTimeStamp2)});
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", str});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> queryTargetTypeSessionList(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext) {
        int i2 = i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550868777")) {
            return (List) iSurgeon.surgeon$dispatch("1550868777", new Object[]{this, sessionModel, Integer.valueOf(i2), Long.valueOf(j), Boolean.valueOf(z), list, callContext});
        }
        List<SessionModel> arrayList = new ArrayList<>();
        if (sessionModel == null) {
            MessageLog.e(TAG, "query error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        checkSortTime();
        g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
        if (!TextUtils.isEmpty(sessionModel.getSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(sessionModel.getSessionId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = SessionModelDao.Properties.SessionId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getMergeTag())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergeTag.a(sessionModel.getMergeTag()), new i[0]);
        }
        if (-1 != sessionModel.getType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.Type.a(Integer.valueOf(sessionModel.getType())), new i[0]);
        }
        if (-1 != sessionModel.getMergedAccount()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.a(Integer.valueOf(sessionModel.getMergedAccount())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getParentSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.ParentSessionId.a(sessionModel.getParentSessionId()), new i[0]);
        }
        if (-1 != sessionModel.getTargetAccountType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountType.a(Integer.valueOf(sessionModel.getTargetAccountType())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getTargetAccountId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountId.a(sessionModel.getTargetAccountId()), new i[0]);
        }
        if (j > 0) {
            if (z) {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.b(Long.valueOf(j)), new i[0]);
            } else {
                gVarQueryBuilder.f(SessionModelDao.Properties.SortTime.d(Long.valueOf(j)), new i[0]);
            }
        }
        gVarQueryBuilder.e(" DESC", SessionModelDao.Properties.SortTime);
        if (i2 == 0) {
            i2 = 100;
        } else if (i2 == -2) {
            i2 = 3000;
        }
        gVarQueryBuilder.c(i2);
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: ", sessionModel.toString(), " :size ", arrayList != null ? Integer.valueOf(arrayList.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY);
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage(), ":", sessionModel.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_SESSION_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return arrayList;
        }
    }

    public List<SessionModel> replaceSessions(List<Session> list, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524152442")) {
            return (List) iSurgeon.surgeon$dispatch("1524152442", new Object[]{this, list, Boolean.valueOf(z), callContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Session> it = list.iterator();
        while (it.hasNext()) {
            String sessionId = SessionCodeConverter.getSessionId(it.next().getSessionCode());
            if (sessionId != null && sessionId.length() > 0) {
                arrayList3.add(sessionId);
            }
        }
        HashMap map = new HashMap();
        List<SessionModel> listQuery = query(new SessionModel(), -2, -1L, false, arrayList3, true, callContext);
        if (listQuery != null && listQuery.size() > 0) {
            for (SessionModel sessionModel : listQuery) {
                map.put(sessionModel.getSessionId(), sessionModel);
            }
        }
        Iterator<Session> it2 = list.iterator();
        while (it2.hasNext()) {
            SessionModel sessionDoToSessionModel = SessionUtils.parseSessionDoToSessionModel(it2.next());
            SessionModel sessionModel2 = (SessionModel) map.get(sessionDoToSessionModel.getSessionId());
            if (sessionModel2 == null) {
                arrayList.add(sessionDoToSessionModel);
            } else {
                arrayList2.add(SessionUtils.sessionMerge(sessionModel2, sessionDoToSessionModel));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        boolean zUpdateUnLock = arrayList2.isEmpty() ? true : updateUnLock(arrayList2);
        if (zUpdateUnLock) {
            arrayList4.addAll(arrayList2);
        }
        if (!arrayList.isEmpty()) {
            zUpdateUnLock &= replaceBatch(arrayList, callContext);
        }
        if (zUpdateUnLock) {
            arrayList4.addAll(arrayList);
        }
        return arrayList4;
    }

    public boolean update(SessionModel sessionModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1318830398")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1318830398", new Object[]{this, sessionModel, callContext})).booleanValue();
        }
        if (sessionModel == null) {
            MessageLog.e(TAG, "update error: sessionModel is null");
            return false;
        }
        if (TextUtils.isEmpty(sessionModel.getSessionId())) {
            MessageLog.e(TAG, new Object[]{"update error:", "sessionId is null;"});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            try {
                g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
                if (!TextUtils.isEmpty(sessionModel.getSessionId())) {
                    gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(sessionModel.getSessionId()), new i[0]);
                }
                List<SessionModel> listD = gVarQueryBuilder.d();
                if (listD.size() > 0) {
                    Iterator<SessionModel> it = listD.iterator();
                    while (it.hasNext()) {
                        it.next().restoreSenseableData(sessionModel.getStoreSenseableMap());
                    }
                    return updateUnLock(listD);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean updateLocalData(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "422700167")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("422700167", new Object[]{this, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            List<SessionModel> listD = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder().d();
            if (listD != null && listD.size() > 0) {
                Iterator<SessionModel> it = listD.iterator();
                while (it.hasNext()) {
                    it.next().setLocalData(null);
                }
                return updateUnLock(listD);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780602357")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("780602357", new Object[]{this, list, callContext})).booleanValue();
        }
        if (list == null || list.size() == 0) {
            MessageLog.e(TAG, "delete error, sessionIds is empty;");
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
            if (list.size() > 0) {
                e eVar = SessionModelDao.Properties.SessionId;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
            }
            gVarQueryBuilder.b().a();
            MessageLog.d(TAG, new Object[]{" delete success：", ":sessionIds=", Integer.valueOf(list.size())});
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"delete exception", e.getMessage(), ":sessionIds=", Integer.valueOf(list.size())});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete", AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public List<SessionModel> update(List<SessionModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1952546856")) {
            return (List) iSurgeon.surgeon$dispatch("-1952546856", new Object[]{this, list, callContext});
        }
        if (list == null) {
            MessageLog.e(TAG, "update error: sessionModel is null");
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            ArrayList arrayList = new ArrayList();
            for (SessionModel sessionModel : list) {
                if (sessionModel != null && !TextUtils.isEmpty(sessionModel.getSessionId())) {
                    arrayList.add(sessionModel.getSessionId());
                }
            }
            try {
                g<SessionModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getSessionModelDao().queryBuilder();
                if (arrayList.isEmpty()) {
                    MessageLog.e(TAG, "update error: sessionIdList is empty!");
                    return null;
                }
                e eVar = SessionModelDao.Properties.SessionId;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(arrayList.toArray()), new i[0]);
                List<SessionModel> listD = gVarQueryBuilder.d();
                if (listD.size() > 0) {
                    for (SessionModel sessionModel2 : listD) {
                        for (SessionModel sessionModel3 : list) {
                            if (sessionModel3 != null && !TextUtils.isEmpty(sessionModel2.getSessionId()) && TextUtils.equals(sessionModel2.getSessionId(), sessionModel3.getSessionId())) {
                                sessionModel2.restoreSenseableData(sessionModel3.getStoreSenseableMap());
                            }
                        }
                    }
                    if (updateUnLock(listD)) {
                        return listD;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public List<SessionModel> delete(@NonNull SessionModel sessionModel, CallContext callContext) {
        SessionModelDao sessionModelDao;
        char c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872744793")) {
            return (List) iSurgeon.surgeon$dispatch("-1872744793", new Object[]{this, sessionModel, callContext});
        }
        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
        if (session == null || (sessionModelDao = session.getSessionModelDao()) == null) {
            return null;
        }
        g<SessionModel> gVarQueryBuilder = sessionModelDao.queryBuilder();
        if (!TextUtils.isEmpty(sessionModel.getSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.SessionId.a(sessionModel.getSessionId()), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getMergeTag())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergeTag.a(sessionModel.getMergeTag()), new i[0]);
        }
        if (-1 != sessionModel.getType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.Type.a(Integer.valueOf(sessionModel.getType())), new i[0]);
        }
        if (-1 != sessionModel.getMergedAccount()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.MergedAccount.a(Integer.valueOf(sessionModel.getMergedAccount())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getParentSessionId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.ParentSessionId.a(sessionModel.getParentSessionId()), new i[0]);
        }
        if (-1 != sessionModel.getTargetAccountType()) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountType.a(Integer.valueOf(sessionModel.getTargetAccountType())), new i[0]);
        }
        if (!TextUtils.isEmpty(sessionModel.getTargetAccountId())) {
            gVarQueryBuilder.f(SessionModelDao.Properties.TargetAccountId.a(sessionModel.getTargetAccountId()), new i[0]);
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            List<SessionModel> listD = gVarQueryBuilder.d();
            if (listD != null && !listD.isEmpty()) {
                sessionModelDao.deleteInTx(listD);
            }
            c = 2;
            try {
                MessageLog.d(TAG, new Object[]{"delete success: ", sessionModel.toString(), " :size ", listD != null ? Integer.valueOf(listD.size()) : "0"});
                long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                HashMap map = new HashMap();
                map.put("type", "1");
                HashMap map2 = new HashMap();
                map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(listD == null ? 0 : listD.size()));
                MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete");
                return listD;
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                String message = e.getMessage();
                String string = sessionModel.toString();
                Object[] objArr = new Object[4];
                objArr[0] = "delete error: ";
                objArr[1] = message;
                objArr[c] = ":";
                objArr[3] = string;
                MessageLog.e(TAG, objArr);
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "session_delete", AgooConstants.ACK_BODY_NULL, e.getMessage());
                return null;
            }
        } catch (Exception e2) {
            e = e2;
            c = 2;
        }
    }
}
