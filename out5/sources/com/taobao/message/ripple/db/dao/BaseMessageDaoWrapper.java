package com.taobao.message.ripple.db.dao;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.MessageModel;
import com.taobao.message.orm_common.model.MessageModelDao;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.DatabaseManager;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.ConditionBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nz1.g;
import nz1.i;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseMessageDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "ripple_sdk:MessageDaoWrapper";
    protected String mIdentifier;

    public BaseMessageDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    private List<MessageModel> getQueryListByContidion(g<MessageModel> gVar, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496998578")) {
            return (List) iSurgeon.surgeon$dispatch("-1496998578", new Object[]{this, gVar, callContext});
        }
        List<MessageModel> arrayList = new ArrayList<>();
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
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, RippleMonitorConstants.MONITOR_DB_MESSAGE_QUERY);
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
        }
        MessageLog.d(this.TAG, new Object[]{"query result: ", Integer.valueOf(arrayList.size())});
        return arrayList;
    }

    public boolean add(MessageModel messageModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759497641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1759497641", new Object[]{this, messageModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (messageModel == null) {
            MessageLog.e(this.TAG, "add error: message is null");
            return false;
        }
        if (messageModel.getSenderId() == null) {
            stringBuffer.append("senderId is null;");
        }
        if (messageModel.getSessionId() == null) {
            stringBuffer.append("sessionId is null;");
        }
        if (messageModel.getClientCode() == null) {
            stringBuffer.append("clientCode is null;");
        }
        if (messageModel.getSendTime() == 0) {
            stringBuffer.append("senderTime is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, "add error:" + stringBuffer.toString());
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            long jInsert = getMessageDao().insert(messageModel);
            if (jInsert == -1) {
                MessageLog.d(this.TAG, " add fail：" + jInsert + ":" + messageModel.toString());
                return false;
            }
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", MessageService.MSG_ACCS_READY_REPORT);
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(1.0d));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsert), ":", messageModel.toString()});
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD);
            return true;
        } catch (Exception e) {
            MessageLog.e(this.TAG, "add exception" + e.getMessage() + ":" + messageModel.toString());
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean addBatch(List<MessageModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333409347")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1333409347", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " addBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            getMessageDao().insertInTx(list);
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", MessageService.MSG_ACCS_READY_REPORT);
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD);
            MessageLog.d(this.TAG, " addBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"addbatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean deleteBatch(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809966912")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-809966912", new Object[]{this, str, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.isEmpty(str)) {
            stringBuffer.append("deleteBatch error, sessionId is empty;");
            MessageLog.e(this.TAG, stringBuffer.toString());
            return false;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"deleteBatch error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            g gVarQueryBuilder = getMessageDao().queryBuilder();
            gVarQueryBuilder.f(MessageModelDao.Properties.SessionId.a(str), new i[0]);
            gVarQueryBuilder.b().a();
            MessageLog.d(this.TAG, new Object[]{" deleteBatch success：", ":sessionId=", str});
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"deleteBatch exception", e.getMessage(), ":sessionId=", str});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public boolean deleteByCondition(@NonNull Condition condition, @NonNull CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743840957")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1743840957", new Object[]{this, condition, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            getMessageDao().deleteByKeyInTx(new Object[0]);
            g gVarQueryBuilder = getMessageDao().queryBuilder();
            ConditionBuilder.build(gVarQueryBuilder, condition);
            gVarQueryBuilder.b().a();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"deleteBatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public abstract a getMessageDao();

    public List<MessageModel> query(MessageModel messageModel, int i, boolean z, List<String> list, Condition condition, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687984136")) {
            return (List) iSurgeon.surgeon$dispatch("1687984136", new Object[]{this, messageModel, Integer.valueOf(i), Boolean.valueOf(z), list, condition, callContext});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (messageModel == null) {
            MessageLog.e(this.TAG, "query error: message is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<MessageModel> gVarQueryBuilder = getMessageDao().queryBuilder();
        if (!TextUtils.isEmpty(messageModel.getClientCode())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.ClientCode.a(messageModel.getClientCode()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getSenderId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.SenderId.a(messageModel.getSenderId()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getSessionId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.SessionId.a(messageModel.getSessionId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = MessageModelDao.Properties.SessionId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getMessageId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.MessageId.a(messageModel.getMessageId()), new i[0]);
        }
        if (condition != null) {
            ConditionBuilder.build(gVarQueryBuilder, condition);
        }
        if (messageModel.getQueryTime() > 0 || messageModel.getQueryId() > 0) {
            if (z) {
                if (messageModel.getQueryTime() > 0 && messageModel.getQueryId() > 0) {
                    i.b bVarB = MessageModelDao.Properties.SendTime.b(Long.valueOf(messageModel.getQueryTime()));
                    e eVar2 = MessageModelDao.Properties.Id;
                    Long lValueOf = Long.valueOf(messageModel.getQueryId());
                    eVar2.getClass();
                    gVarQueryBuilder.g(bVarB, new i.b(eVar2, ">?", lValueOf), new i[0]);
                } else if (messageModel.getQueryTime() > 0) {
                    gVarQueryBuilder.f(MessageModelDao.Properties.SendTime.b(Long.valueOf(messageModel.getQueryTime())), new i[0]);
                } else if (messageModel.getQueryId() > 0) {
                    e eVar3 = MessageModelDao.Properties.Id;
                    Long lValueOf2 = Long.valueOf(messageModel.getQueryId());
                    eVar3.getClass();
                    gVarQueryBuilder.f(new i.b(eVar3, ">?", lValueOf2), new i[0]);
                }
            } else if (messageModel.getQueryTime() > 0 && messageModel.getQueryId() > 0) {
                i.b bVarD = MessageModelDao.Properties.SendTime.d(Long.valueOf(messageModel.getQueryTime()));
                e eVar4 = MessageModelDao.Properties.Id;
                Long lValueOf3 = Long.valueOf(messageModel.getQueryId());
                eVar4.getClass();
                gVarQueryBuilder.g(bVarD, new i.b(eVar4, "<?", lValueOf3), new i[0]);
            } else if (messageModel.getQueryTime() > 0) {
                gVarQueryBuilder.f(MessageModelDao.Properties.SendTime.d(Long.valueOf(messageModel.getQueryTime())), new i[0]);
            } else if (messageModel.getQueryId() > 0) {
                e eVar5 = MessageModelDao.Properties.Id;
                Long lValueOf4 = Long.valueOf(messageModel.getQueryId());
                eVar5.getClass();
                gVarQueryBuilder.f(new i.b(eVar5, "<?", lValueOf4), new i[0]);
            }
        }
        if (z) {
            gVarQueryBuilder.e(" ASC", MessageModelDao.Properties.SendTime, MessageModelDao.Properties.Id);
        } else {
            gVarQueryBuilder.e(" DESC", MessageModelDao.Properties.SendTime, MessageModelDao.Properties.Id);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    public List<MessageModel> queryByCondition(@NonNull Condition condition, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373698488")) {
            return (List) iSurgeon.surgeon$dispatch("-1373698488", new Object[]{this, condition, Integer.valueOf(i), callContext});
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<MessageModel> gVarQueryBuilder = getMessageDao().queryBuilder();
        ConditionBuilder.build(gVarQueryBuilder, condition);
        if (i <= 0) {
            i = 100;
        }
        gVarQueryBuilder.c(i);
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    public List<MessageModel> queryByMessageIds(MessageModel messageModel, int i, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997049783")) {
            return (List) iSurgeon.surgeon$dispatch("1997049783", new Object[]{this, messageModel, Integer.valueOf(i), list, callContext});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (messageModel == null) {
            MessageLog.e(this.TAG, "query error: message is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<MessageModel> gVarQueryBuilder = getMessageDao().queryBuilder();
        if (!TextUtils.isEmpty(messageModel.getMessageId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.MessageId.a(messageModel.getMessageId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = MessageModelDao.Properties.MessageId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    public List<MessageModel> queryUnReadMessageList(MessageModel messageModel, Condition condition, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038074608")) {
            return (List) iSurgeon.surgeon$dispatch("1038074608", new Object[]{this, messageModel, condition, callContext});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (messageModel == null) {
            MessageLog.e(this.TAG, "query error: message is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<MessageModel> gVarQueryBuilder = getMessageDao().queryBuilder();
        if (!TextUtils.isEmpty(messageModel.getClientCode())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.ClientCode.a(messageModel.getClientCode()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getSenderId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.SenderId.a(messageModel.getSenderId()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getSessionId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.SessionId.a(messageModel.getSessionId()), new i[0]);
        }
        if (!TextUtils.isEmpty(messageModel.getMessageId())) {
            gVarQueryBuilder.f(MessageModelDao.Properties.MessageId.a(messageModel.getMessageId()), new i[0]);
        }
        e eVar = MessageModelDao.Properties.Body;
        eVar.getClass();
        gVarQueryBuilder.f(new i.b(eVar, " LIKE ?", "%\"readStatus\":0%"), new i[0]);
        if (condition != null) {
            ConditionBuilder.build(gVarQueryBuilder, condition);
        }
        return getQueryListByContidion(gVarQueryBuilder, callContext);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean replace(MessageModel messageModel, CallContext callContext) {
        char c;
        char c2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933389244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1933389244", new Object[]{this, messageModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (messageModel == null) {
            MessageLog.e(this.TAG, "replace error: message is null");
            return false;
        }
        if (messageModel.getSenderId() == null) {
            stringBuffer.append("senderId is null;");
        }
        if (messageModel.getClientCode() == null) {
            stringBuffer.append("clientCode is null;");
        }
        if (messageModel.getSessionId() == null) {
            stringBuffer.append("sessionId is null;");
        }
        if (messageModel.getSendTime() == 0) {
            stringBuffer.append("senderTime is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"replace error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            long jInsertOrReplace = getMessageDao().insertOrReplace(messageModel);
            if (jInsertOrReplace == -1) {
                MessageLog.d(this.TAG, new Object[]{" replace fail：", Long.valueOf(jInsertOrReplace), ":", messageModel.toString()});
                return false;
            }
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            c = 3;
            c2 = 2;
            try {
                map.put("type", MessageService.MSG_ACCS_READY_REPORT);
                HashMap map2 = new HashMap();
                map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(1.0d));
                MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "message_replace");
                MessageLog.d(this.TAG, new Object[]{" replace result：", Long.valueOf(jInsertOrReplace), ":", messageModel.toString()});
                return true;
            } catch (Exception e) {
                e = e;
                String str = this.TAG;
                String message = e.getMessage();
                String string = messageModel.toString();
                Object[] objArr = new Object[4];
                objArr[0] = "replace exception";
                objArr[1] = message;
                objArr[c2] = ":";
                objArr[c] = string;
                MessageLog.e(str, objArr);
                MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, "message_replace", AgooConstants.ACK_BODY_NULL, e.getMessage());
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            c = 3;
            c2 = 2;
        }
    }

    public boolean replaceBatch(List<MessageModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269764784")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1269764784", new Object[]{this, list, callContext})).booleanValue();
        }
        MessageLog.d(this.TAG, " replaceBatch begin：");
        if (list == null || DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            getMessageDao().insertOrReplaceInTx(list);
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", MessageService.MSG_ACCS_READY_REPORT);
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD);
            MessageLog.d(this.TAG, " replaceBatch over：");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean update(List<MessageModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480872461")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-480872461", new Object[]{this, list, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (list == null) {
            MessageLog.e(this.TAG, "update error: messageModelList is null");
            return false;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"update error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (MessageModel messageModel : list) {
            if (messageModel != null) {
                if (!TextUtils.isEmpty(messageModel.getMessageId())) {
                    arrayList.add(messageModel.getMessageId());
                }
                if (!TextUtils.isEmpty(messageModel.getClientCode())) {
                    arrayList2.add(messageModel.getClientCode());
                }
                if (messageModel.getId() != null) {
                    arrayList3.add(messageModel.getId());
                }
            }
        }
        try {
            g gVarQueryBuilder = getMessageDao().queryBuilder();
            if (!arrayList3.isEmpty()) {
                e eVar = MessageModelDao.Properties.Id;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(arrayList3.toArray()), new i[0]);
            } else if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                e eVar2 = MessageModelDao.Properties.MessageId;
                eVar2.getClass();
                i.b bVarC = eVar2.c(arrayList.toArray());
                e eVar3 = MessageModelDao.Properties.ClientCode;
                eVar3.getClass();
                gVarQueryBuilder.f(gVarQueryBuilder.a.c(" OR ", bVarC, eVar3.c(arrayList2.toArray()), new i[0]), new i[0]);
            } else if (!arrayList.isEmpty()) {
                e eVar4 = MessageModelDao.Properties.MessageId;
                eVar4.getClass();
                gVarQueryBuilder.f(eVar4.c(arrayList.toArray()), new i[0]);
            } else {
                if (arrayList2.isEmpty()) {
                    MessageLog.e(this.TAG, "update error: messageIdList and clientCodeList are both empty!");
                    return false;
                }
                e eVar5 = MessageModelDao.Properties.ClientCode;
                eVar5.getClass();
                gVarQueryBuilder.f(eVar5.c(arrayList2.toArray()), new i[0]);
            }
            List<MessageModel> listD = gVarQueryBuilder.d();
            if (listD.size() > 0) {
                for (MessageModel messageModel2 : listD) {
                    for (MessageModel messageModel3 : list) {
                        if (messageModel3 != null && !messageModel3.isRemoved() && ((messageModel2.getId() != null && messageModel3.getId() != null && messageModel2.getId().longValue() == messageModel3.getId().longValue()) || ((!TextUtils.isEmpty(messageModel2.getMessageId()) && TextUtils.equals(messageModel2.getMessageId(), messageModel3.getMessageId())) || (!TextUtils.isEmpty(messageModel2.getClientCode()) && TextUtils.equals(messageModel2.getClientCode(), messageModel3.getClientCode()))))) {
                            messageModel2.restoreSenseableData(messageModel3.getStoreSenseableMap());
                        }
                    }
                }
                long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
                getMessageDao().updateInTx(listD);
                long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
                HashMap map = new HashMap();
                map.put("type", MessageService.MSG_ACCS_READY_REPORT);
                HashMap map2 = new HashMap();
                map2.put("timeCost", Double.valueOf(currentTimeStamp2));
                map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(listD.size()));
                MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
                MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION);
            }
            MessageLog.d(this.TAG, new Object[]{" update success：", ":", list.toString()});
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_UPDATE);
            return true;
        } catch (Exception e) {
            MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_MESSAGE_UPDATE, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }
}
