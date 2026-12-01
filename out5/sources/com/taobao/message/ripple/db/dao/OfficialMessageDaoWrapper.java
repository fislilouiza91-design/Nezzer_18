package com.taobao.message.ripple.db.dao;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.DaoSession;
import com.taobao.message.orm_common.model.OfficialMessageModel;
import com.taobao.message.orm_common.model.OfficialMessageModelDao;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.DatabaseManager;
import com.taobao.message.ripple.udm.condition.AndCondition;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.ConditionBuilder;
import com.taobao.message.ripple.udm.condition.OperatorCondition;
import com.taobao.message.ripple.udm.condition.OperatorEnum;
import com.taobao.message.ripple.udm.condition.OrCondition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nz1.g;
import nz1.i;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "OfficialMessageDaoWrapper";
    private String mIdentifier;
    private OfficialMessageModelDao mOfficialMessageModelDao;

    public OfficialMessageDaoWrapper(String str) {
        this.mIdentifier = str;
        DaoSession session = DatabaseManager.getInstance(str).getSession();
        if (session != null) {
            this.mOfficialMessageModelDao = session.getOfficialMessageModelDao();
        }
    }

    private List<OfficialMessageModel> getQueryListByContidion(g<OfficialMessageModel> gVar, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352118516")) {
            return (List) iSurgeon.surgeon$dispatch("352118516", new Object[]{this, gVar, callContext});
        }
        List<OfficialMessageModel> arrayList = new ArrayList<>();
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            arrayList = gVar.d();
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", MessageService.MSG_DB_NOTIFY_DISMISS);
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(arrayList == null ? 0 : arrayList.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_QUERY);
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
        }
        MessageLog.d(TAG, new Object[]{"query result: ", Integer.valueOf(arrayList.size())});
        return arrayList;
    }

    @Nullable
    private void retryGetDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167705449")) {
            iSurgeon.surgeon$dispatch("-167705449", new Object[]{this});
            return;
        }
        if (this.mOfficialMessageModelDao == null) {
            synchronized (this) {
                try {
                    if (this.mOfficialMessageModelDao == null) {
                        MessageLog.e(TAG, "retryGetDao");
                        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
                        if (session != null) {
                            MessageLog.e(TAG, "retryGetDao suc");
                            this.mOfficialMessageModelDao = session.getOfficialMessageModelDao();
                        } else {
                            MessageLog.e(TAG, "retryGetDao failed, reason:session is null");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void deleteAllMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658224030")) {
            iSurgeon.surgeon$dispatch("1658224030", new Object[]{this});
            return;
        }
        retryGetDao();
        OfficialMessageModelDao officialMessageModelDao = this.mOfficialMessageModelDao;
        if (officialMessageModelDao == null) {
            return;
        }
        officialMessageModelDao.deleteAll();
    }

    public void deleteAllMessages(OfficialMessageModel officialMessageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686382593")) {
            iSurgeon.surgeon$dispatch("686382593", new Object[]{this, officialMessageModel});
            return;
        }
        retryGetDao();
        OfficialMessageModelDao officialMessageModelDao = this.mOfficialMessageModelDao;
        if (officialMessageModelDao == null) {
            return;
        }
        g<OfficialMessageModel> gVarQueryBuilder = officialMessageModelDao.queryBuilder();
        gVarQueryBuilder.a.a(OfficialMessageModelDao.Properties.SessionId.a(officialMessageModel.getSessionId()), new i[0]);
        gVarQueryBuilder.b().a();
    }

    public List<OfficialMessageModel> query(String str, long j, int i, boolean z, Condition condition, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219681358")) {
            return (List) iSurgeon.surgeon$dispatch("-1219681358", new Object[]{this, str, Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z), condition, callContext});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.isEmpty(str)) {
            MessageLog.e(TAG, "query error: message is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        retryGetDao();
        OfficialMessageModelDao officialMessageModelDao = this.mOfficialMessageModelDao;
        if (officialMessageModelDao == null) {
            return null;
        }
        g<OfficialMessageModel> gVarQueryBuilder = officialMessageModelDao.queryBuilder();
        gVarQueryBuilder.f(OfficialMessageModelDao.Properties.SessionId.a(str), new i[0]);
        if (z) {
            e eVar = OfficialMessageModelDao.Properties.SendTime;
            gVarQueryBuilder.f(eVar.d(Long.valueOf(j)), new i[0]);
            gVarQueryBuilder.e(" DESC", eVar, OfficialMessageModelDao.Properties.Id);
        } else if (j > 0) {
            e eVar2 = OfficialMessageModelDao.Properties.SendTime;
            gVarQueryBuilder.f(eVar2.b(Long.valueOf(j)), new i[0]);
            gVarQueryBuilder.e(" ASC", eVar2, OfficialMessageModelDao.Properties.Id);
        } else {
            gVarQueryBuilder.e(" DESC", OfficialMessageModelDao.Properties.SendTime, OfficialMessageModelDao.Properties.Id);
        }
        if (condition != null) {
            ConditionBuilder.build(gVarQueryBuilder, condition);
        }
        if (i == 0) {
            i = 20;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    public List<OfficialMessageModel> queryByCondition(@NonNull Condition condition, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114356578")) {
            return (List) iSurgeon.surgeon$dispatch("114356578", new Object[]{this, condition, Integer.valueOf(i), callContext});
        }
        retryGetDao();
        OfficialMessageModelDao officialMessageModelDao = this.mOfficialMessageModelDao;
        if (officialMessageModelDao == null) {
            return null;
        }
        g<OfficialMessageModel> gVarQueryBuilder = officialMessageModelDao.queryBuilder();
        ConditionBuilder.build(gVarQueryBuilder, condition);
        if (i <= 0) {
            i = 100;
        }
        gVarQueryBuilder.c(i);
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    public boolean replaceBatch(List<OfficialMessageModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726593674")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-726593674", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(TAG, " replaceBatch begin：");
        if (list == null) {
            return false;
        }
        retryGetDao();
        if (this.mOfficialMessageModelDao == null) {
            return false;
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            this.mOfficialMessageModelDao.insertOrReplaceInTx(list);
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", MessageService.MSG_ACCS_READY_REPORT);
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_ADD);
            MessageLog.d(TAG, " replaceBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public List<OfficialMessageModel> update(List<OfficialMessageModel> list, CallContext callContext) {
        char c;
        char c2;
        char c3;
        List<OfficialMessageModel> listD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994936594")) {
            return (List) iSurgeon.surgeon$dispatch("994936594", new Object[]{this, list, callContext});
        }
        if (list == null) {
            MessageLog.e(TAG, "update error: messageModelList is null");
            return null;
        }
        retryGetDao();
        if (this.mOfficialMessageModelDao == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (OfficialMessageModel officialMessageModel : list) {
            if (officialMessageModel != null) {
                if (!TextUtils.isEmpty(officialMessageModel.getMessageId())) {
                    arrayList.add(officialMessageModel.getMessageId());
                }
                if (!TextUtils.isEmpty(officialMessageModel.getClientCode())) {
                    arrayList2.add(officialMessageModel.getClientCode());
                }
                if (officialMessageModel.getId() != null) {
                    arrayList3.add(officialMessageModel.getId());
                }
            }
        }
        try {
            g<OfficialMessageModel> gVarQueryBuilder = this.mOfficialMessageModelDao.queryBuilder();
            try {
                if (!arrayList3.isEmpty()) {
                    e eVar = OfficialMessageModelDao.Properties.Id;
                    eVar.getClass();
                    gVarQueryBuilder.f(eVar.c(arrayList3.toArray()), new i[0]);
                } else if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                    e eVar2 = OfficialMessageModelDao.Properties.MessageId;
                    eVar2.getClass();
                    i.b bVarC = eVar2.c(arrayList.toArray());
                    e eVar3 = OfficialMessageModelDao.Properties.ClientCode;
                    eVar3.getClass();
                    gVarQueryBuilder.f(gVarQueryBuilder.a.c(" OR ", bVarC, eVar3.c(arrayList2.toArray()), new i[0]), new i[0]);
                } else if (!arrayList.isEmpty()) {
                    e eVar4 = OfficialMessageModelDao.Properties.MessageId;
                    eVar4.getClass();
                    gVarQueryBuilder.f(eVar4.c(arrayList.toArray()), new i[0]);
                } else {
                    if (arrayList2.isEmpty()) {
                        MessageLog.e(TAG, "update error: messageIdList and clientCodeList are both empty!");
                        return null;
                    }
                    e eVar5 = OfficialMessageModelDao.Properties.ClientCode;
                    eVar5.getClass();
                    gVarQueryBuilder.f(eVar5.c(arrayList2.toArray()), new i[0]);
                }
                List<OfficialMessageModel> listD2 = gVarQueryBuilder.d();
                if (listD2.size() > 0) {
                    for (OfficialMessageModel officialMessageModel2 : listD2) {
                        for (OfficialMessageModel officialMessageModel3 : list) {
                            if (officialMessageModel3 != null && !officialMessageModel3.isRemoved()) {
                                if (officialMessageModel2.getId() == null || officialMessageModel3.getId() == null || officialMessageModel2.getId().longValue() != officialMessageModel3.getId().longValue()) {
                                    if (!TextUtils.isEmpty(officialMessageModel2.getMessageId())) {
                                        c = 1;
                                        try {
                                            if (!TextUtils.equals(officialMessageModel2.getMessageId(), officialMessageModel3.getMessageId())) {
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            String message = e.getMessage();
                                            String string = list.toString();
                                            Object[] objArr = new Object[4];
                                            objArr[0] = "update exception";
                                            objArr[c] = message;
                                            objArr[2] = ":";
                                            objArr[3] = string;
                                            MessageLog.e(TAG, objArr);
                                            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_UPDATE, AgooConstants.ACK_BODY_NULL, e.getMessage());
                                            return null;
                                        }
                                    }
                                    if (TextUtils.isEmpty(officialMessageModel2.getClientCode()) || !TextUtils.equals(officialMessageModel2.getClientCode(), officialMessageModel3.getClientCode())) {
                                    }
                                }
                                officialMessageModel2.restoreSenseableData(officialMessageModel3.getStoreSenseableMap());
                            }
                        }
                    }
                    c2 = 1;
                    c3 = 0;
                    long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
                    this.mOfficialMessageModelDao.updateInTx(listD2);
                    listD = gVarQueryBuilder.d();
                    long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                    HashMap map = new HashMap();
                    map.put("type", MessageService.MSG_ACCS_READY_REPORT);
                    HashMap map2 = new HashMap();
                    map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                    map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(listD2.size()));
                    MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                } else {
                    c2 = 1;
                    c3 = 0;
                    listD = null;
                }
                String string2 = list.toString();
                Object[] objArr2 = new Object[3];
                objArr2[c3] = " update success：";
                objArr2[c2] = ":";
                objArr2[2] = string2;
                MessageLog.d(TAG, objArr2);
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_UPDATE);
                return listD;
            } catch (Exception e2) {
                e = e2;
                String message2 = e.getMessage();
                String string3 = list.toString();
                Object[] objArr3 = new Object[4];
                objArr3[0] = "update exception";
                objArr3[c] = message2;
                objArr3[2] = ":";
                objArr3[3] = string3;
                MessageLog.e(TAG, objArr3);
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_UPDATE, AgooConstants.ACK_BODY_NULL, e.getMessage());
                return null;
            }
        } catch (Exception e3) {
            e = e3;
            c = 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<OfficialMessageModel> updateAll(List<OfficialMessageModel> list, boolean z, CallContext callContext) {
        List<OfficialMessageModel> list2;
        Pair pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194478363")) {
            return (List) iSurgeon.surgeon$dispatch("194478363", new Object[]{this, list, Boolean.valueOf(z), callContext});
        }
        List<OfficialMessageModel> list3 = null;
        if (list == null) {
            MessageLog.e(TAG, "update error: messageModelList is null");
            return null;
        }
        retryGetDao();
        if (this.mOfficialMessageModelDao == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (OfficialMessageModel officialMessageModel : list) {
            if (officialMessageModel != null) {
                String sessionId = officialMessageModel.getSessionId();
                if (!TextUtils.isEmpty(sessionId)) {
                    Pair pair2 = (Pair) map.get(sessionId);
                    List<OfficialMessageModel> list4 = list3;
                    if (pair2 == null) {
                        pair = new Pair(new ArrayList(), new ArrayList());
                        map.put(sessionId, pair);
                    } else {
                        pair = pair2;
                    }
                    String messageId = officialMessageModel.getMessageId();
                    if (!TextUtils.isEmpty(messageId)) {
                        ((ArrayList) pair.a).add(messageId);
                    }
                    Long id = officialMessageModel.getId();
                    if (id != null) {
                        ((ArrayList) pair.b).add(id);
                    }
                    list3 = list4;
                }
            }
        }
        List<OfficialMessageModel> list5 = list3;
        if (map.isEmpty()) {
            return list5;
        }
        try {
            g<OfficialMessageModel> gVarQueryBuilder = this.mOfficialMessageModelDao.queryBuilder();
            Condition[] conditionArr = new Condition[map.size()];
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                try {
                    Pair pair3 = (Pair) entry.getValue();
                    Condition operatorCondition = new OperatorCondition(OfficialMessageModelDao.Properties.SessionId, OperatorEnum.EQUAL, entry.getKey());
                    List list6 = (List) pair3.a;
                    List list7 = (List) pair3.b;
                    Object operatorCondition2 = list7.isEmpty() ? !list6.isEmpty() ? new OperatorCondition(OfficialMessageModelDao.Properties.MessageId, OperatorEnum.IN, list6) : list5 : new OperatorCondition(OfficialMessageModelDao.Properties.Id, OperatorEnum.IN, list7);
                    if (operatorCondition2 == null) {
                        conditionArr[i] = operatorCondition;
                    } else {
                        AndCondition andCondition = new AndCondition();
                        andCondition.addCondition(operatorCondition, operatorCondition2);
                        conditionArr[i] = andCondition;
                    }
                    i++;
                } catch (Exception e) {
                    e = e;
                    MessageLog.e(TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
                    MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_UPDATE, AgooConstants.ACK_BODY_NULL, e.getMessage());
                    return list5;
                }
            }
            OrCondition orCondition = new OrCondition();
            orCondition.addCondition(conditionArr);
            ConditionBuilder.build(gVarQueryBuilder, orCondition);
            ArrayList arrayList = new ArrayList(list.size());
            ArrayList arrayList2 = new ArrayList(list.size());
            List<OfficialMessageModel> listD = gVarQueryBuilder.d();
            if (listD.isEmpty()) {
                list2 = listD;
                arrayList.addAll(list);
            } else {
                HashMap map2 = new HashMap();
                for (OfficialMessageModel officialMessageModel2 : listD) {
                    map2.put(officialMessageModel2.getSessionId() + "_" + officialMessageModel2.getMessageId(), officialMessageModel2);
                    listD = listD;
                }
                list2 = listD;
                for (OfficialMessageModel officialMessageModel3 : list) {
                    if (officialMessageModel3 != null) {
                        OfficialMessageModel officialMessageModel4 = (OfficialMessageModel) map2.get(officialMessageModel3.getSessionId() + "_" + officialMessageModel3.getMessageId());
                        if (officialMessageModel4 != null) {
                            officialMessageModel3.setId(officialMessageModel4.getId());
                            arrayList2.add(officialMessageModel3);
                        } else {
                            arrayList.add(officialMessageModel3);
                        }
                    }
                }
            }
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            g<OfficialMessageModel> gVarQueryBuilder2 = this.mOfficialMessageModelDao.queryBuilder();
            this.mOfficialMessageModelDao.updateInTx(arrayList2);
            if (z) {
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((OfficialMessageModel) it.next()).getId());
                }
                e eVar = OfficialMessageModelDao.Properties.Id;
                eVar.getClass();
                gVarQueryBuilder2.f(eVar.c(arrayList3.toArray()), new i[0]);
            } else {
                this.mOfficialMessageModelDao.insertInTx(arrayList);
                ConditionBuilder.build(gVarQueryBuilder2, orCondition);
            }
            List<OfficialMessageModel> listD2 = gVarQueryBuilder2.d();
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map3 = new HashMap();
            map3.put("type", MessageService.MSG_ACCS_READY_REPORT);
            HashMap map4 = new HashMap();
            map4.put("timeCost", Double.valueOf(currentTimeStamp2));
            map4.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list2.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map3, map4);
            MessageLog.d(TAG, new Object[]{" update success：", ":", list.toString()});
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_MESSAGE_UPDATE);
            return listD2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public List<OfficialMessageModel> query(List<String> list, Condition condition, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767036890")) {
            return (List) iSurgeon.surgeon$dispatch("-1767036890", new Object[]{this, list, condition, callContext});
        }
        if (list != null && !list.isEmpty()) {
            retryGetDao();
            OfficialMessageModelDao officialMessageModelDao = this.mOfficialMessageModelDao;
            if (officialMessageModelDao == null) {
                return null;
            }
            g<OfficialMessageModel> gVarQueryBuilder = officialMessageModelDao.queryBuilder();
            e eVar = OfficialMessageModelDao.Properties.MessageId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
            if (condition != null) {
                ConditionBuilder.build(gVarQueryBuilder, condition);
            }
            return getQueryListByContidion(gVarQueryBuilder, callContext);
        }
        MessageLog.e(TAG, "query error: message is null");
        return null;
    }
}
