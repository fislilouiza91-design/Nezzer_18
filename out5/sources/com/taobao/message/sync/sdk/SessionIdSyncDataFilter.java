package com.taobao.message.sync.sdk;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdWireProtocol;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.model.DataSyncModel;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SessionIdSyncDataFilter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile Scope current;

    public static final class Scope {
        final String accountId;
        final int accountType;
        final String identifier;
        final SessionIdPolicy.Mode mode;
        final int namespace;
        volatile boolean prepared;
        final Set<String> types;

        private Scope(String str, int i, int i2, String str2, SessionIdPolicy.Mode mode, Set<String> set) {
            this.namespace = i;
            this.accountType = i2;
            this.accountId = str2;
            this.identifier = str;
            this.mode = mode;
            this.types = Collections.unmodifiableSet(new HashSet(set));
        }
    }

    private SessionIdSyncDataFilter() {
    }

    public static boolean accept(int i, int i2, String str, Map<String, List<DataSyncModel>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683277276")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-683277276", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str, map})).booleanValue();
        }
        Scope scope = current;
        if (scope == null || i != scope.namespace) {
            return true;
        }
        try {
            if (i2 == scope.accountType && scope.accountId.equals(str)) {
                if (!scope.prepared) {
                    return reject("LOCAL_RESET_PENDING");
                }
                if (map != null && !map.isEmpty()) {
                    HashMap map2 = new HashMap();
                    for (Map.Entry<String, List<DataSyncModel>> entry : map.entrySet()) {
                        if (scope.types.contains(entry.getKey()) && entry.getValue() != null) {
                            for (DataSyncModel dataSyncModel : entry.getValue()) {
                                if (dataSyncModel == null) {
                                    return reject("INVALID_ROW");
                                }
                                String bizData = dataSyncModel.getBizData();
                                JSONObject object = JSON.parseObject(bizData);
                                JSONObject jSONObjectObject = null;
                                JSONObject jSONObjectObject2 = object == null ? null : object(object.get(ANetBridge.KEY_HEADER));
                                if (jSONObjectObject2 == null) {
                                    return reject("INVALID_HEADER");
                                }
                                String strValueOf = String.valueOf(jSONObjectObject2.get("type"));
                                if ("1".equals(strValueOf) || AgooConstants.ACK_PACK_NULL.equals(strValueOf)) {
                                    JSONObject jSONObjectObject3 = object(object.get("body"));
                                    if (jSONObjectObject3 != null) {
                                        jSONObjectObject = object(jSONObjectObject3.get("typeData"));
                                    }
                                    if (jSONObjectObject == null) {
                                        return reject("INVALID_BODY");
                                    }
                                    Object objSelectIdentifier = SessionIdWireProtocol.selectIdentifier(jSONObjectObject.get("1".equals(strValueOf) ? "sid" : "sessionId"), jSONObjectObject.get("1".equals(strValueOf) ? "secSid" : "secSessionId"), scope.mode);
                                    if ((objSelectIdentifier instanceof String) && SessionIdFormat.matches((String) objSelectIdentifier, scope.mode)) {
                                        Result resultNormalize = SessionIdWireProtocol.normalize(bizData, scope.mode);
                                        if (!resultNormalize.isSuccess()) {
                                            return reject("NORMALIZE_FAILED");
                                        }
                                        map2.put(dataSyncModel, resultNormalize.getData());
                                    }
                                    return reject("SESSION_MODE_MISMATCH");
                                }
                            }
                        }
                    }
                    if (current == scope && scope.prepared) {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            ((DataSyncModel) entry2.getKey()).setBizData((String) entry2.getValue());
                        }
                        SessionIdDiagnostics.detail("sync_data_parse", "SUCCESS", "同步批次校验和字段归一完成，即将交原消费链，尚未确认落库", new Object[]{"datasetMode", scope.mode, "normalizedRows", Integer.valueOf(map2.size()), "batchTypes", map.keySet()});
                        return true;
                    }
                    return reject("DATASET_CHANGED");
                }
                return true;
            }
            return reject("ACCOUNT_MISMATCH");
        } catch (Exception e) {
            SessionIdDiagnostics.exception("sync_data_admission", e, true);
            return false;
        }
    }

    public static boolean acceptPush(int i, int i2, String str, List<CommandSyncModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430422976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-430422976", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str, list})).booleanValue();
        }
        if (!isManaged()) {
            return true;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (CommandSyncModel commandSyncModel : list) {
                if (commandSyncModel == null) {
                    return reject("INVALID_PUSH_COMMAND");
                }
                DataSyncModel dataSyncModel = new DataSyncModel();
                dataSyncModel.setBizData(commandSyncModel.getBizDataV2());
                arrayList.add(dataSyncModel);
            }
            if (!accept(i, i2, str, Collections.singletonMap("im", arrayList))) {
                SyncSdkFacade.getInstance().requestSessionIdCatchup(i, i2, str);
                return false;
            }
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).setBizDataV2(((DataSyncModel) arrayList.get(i3)).getBizData());
            }
            return true;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("push_data_admission", e, true);
            return false;
        }
    }

    public static boolean allowsWrite(String str, Iterable<String> iterable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709735433")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("709735433", new Object[]{str, iterable})).booleanValue();
        }
        Scope scope = current;
        if (scope == null) {
            return true;
        }
        if (!scope.identifier.equals(str)) {
            return reject("WRITE_ACCOUNT_MISMATCH");
        }
        if (!scope.prepared) {
            return reject("WRITE_RESET_PENDING");
        }
        if (iterable != null) {
            Iterator<String> it = iterable.iterator();
            while (it.hasNext()) {
                if (!SessionIdFormat.matches(it.next(), scope.mode)) {
                    return reject("WRITE_MODE_MISMATCH");
                }
            }
        }
        return true;
    }

    public static Scope begin(int i, int i2, String str, SessionIdPolicy.Mode mode, Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228369117") ? (Scope) iSurgeon.surgeon$dispatch("228369117", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str, mode, set}) : begin(str, i, i2, str, mode, set);
    }

    public static void disable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785876321")) {
            iSurgeon.surgeon$dispatch("-1785876321", new Object[0]);
        } else {
            current = null;
        }
    }

    public static boolean isManaged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125288746")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1125288746", new Object[0])).booleanValue();
        }
        return current != null;
    }

    public static SessionIdPolicy.Mode modeFor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101379686")) {
            return (SessionIdPolicy.Mode) iSurgeon.surgeon$dispatch("2101379686", new Object[]{str});
        }
        Scope scope = current;
        if (scope == null || !scope.identifier.equals(str)) {
            return null;
        }
        return scope.mode;
    }

    private static JSONObject object(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175189376")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-175189376", new Object[]{obj});
        }
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        if (obj instanceof String) {
            return JSON.parseObject((String) obj);
        }
        return null;
    }

    public static void prepared(Scope scope) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "234948523")) {
            iSurgeon.surgeon$dispatch("234948523", new Object[]{scope});
        } else {
            if (scope == null || current != scope) {
                return;
            }
            scope.prepared = true;
        }
    }

    private static boolean reject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673923826")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1673923826", new Object[]{str})).booleanValue();
        }
        SessionIdDiagnostics.record("sync_data_discard", str);
        Scope scope = current;
        SessionIdDiagnostics.detail("sync_batch_discard", "DISCARDED", "整批拒绝，不部分归一或消费，后续补偿查看 catchup 日志", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, str, "datasetMode", scope == null ? "UNMANAGED" : scope.mode, "localPrepared", Boolean.valueOf(scope != null && scope.prepared)});
        return false;
    }

    public static void requestCatchupAfterDiscard() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963710650")) {
            iSurgeon.surgeon$dispatch("963710650", new Object[0]);
            return;
        }
        Scope scope = current;
        if (scope == null || !scope.prepared) {
            SessionIdDiagnostics.skipped("discard_catchup", scope == null ? "UNMANAGED" : "RESET_PENDING", scope == null ? "ORIGINAL_SYNC" : "CATCHUP_AFTER_ROOT");
            return;
        }
        try {
            SyncSdkFacade.getInstance().requestSessionIdCatchup(scope.namespace, scope.accountType, scope.accountId);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("discard_catchup", e, false);
        }
    }

    public static String selectPushId(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076199984")) {
            return (String) iSurgeon.surgeon$dispatch("2076199984", new Object[]{str, str2, str3});
        }
        SessionIdPolicy.Mode modeModeFor = modeFor(str);
        if (modeModeFor == null) {
            return str2;
        }
        Object objSelectIdentifier = SessionIdWireProtocol.selectIdentifier(str2, str3, modeModeFor);
        if (objSelectIdentifier instanceof String) {
            String str4 = (String) objSelectIdentifier;
            if (SessionIdFormat.matches(str4, modeModeFor)) {
                return str4;
            }
        }
        SessionIdDiagnostics.record("push_target", "MODE_MISMATCH");
        requestCatchupAfterDiscard();
        return null;
    }

    public static Scope begin(String str, int i, int i2, String str2, SessionIdPolicy.Mode mode, Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046941657")) {
            return (Scope) iSurgeon.surgeon$dispatch("-1046941657", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2), str2, mode, set});
        }
        Scope scope = new Scope(str, i, i2, str2, mode, set);
        current = scope;
        return scope;
    }

    public static boolean isManaged(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996158464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1996158464", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str})).booleanValue();
        }
        Scope scope = current;
        return scope != null && scope.namespace == i && scope.accountType == i2 && scope.accountId.equals(str);
    }
}
