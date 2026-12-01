package com.taobao.message.sync.datasource;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.framework.pojo.b;
import com.facebook.m;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.sync.util.KeyGenerator;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SyncDataSource";
    private static SyncDataSource instance;
    private final ResetStorage resetStorage;
    private Map<String, List<SyncDataSourceModel>> syncDataSourceModelMap;

    public interface ResetStorage {
        boolean commit(String str, String str2);

        String read(String str);
    }

    private SyncDataSource() {
        this(new ResetStorage() { // from class: com.taobao.message.sync.datasource.SyncDataSource.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.sync.datasource.SyncDataSource.ResetStorage
            public boolean commit(String str, String str2) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "105350696") ? ((Boolean) iSurgeon.surgeon$dispatch("105350696", new Object[]{this, str, str2})).booleanValue() : SharedPreferencesUtil.addSharedPreferenceByCommit(str, str2);
            }

            @Override // com.taobao.message.sync.datasource.SyncDataSource.ResetStorage
            public String read(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "772628901") ? (String) iSurgeon.surgeon$dispatch("772628901", new Object[]{this, str}) : SharedPreferencesUtil.getStringSharedPreference(str);
            }
        });
    }

    private boolean checkParamValid(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942873673")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1942873673", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2})).booleanValue();
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            return true;
        }
        if (Env.isDebug()) {
            throw new RuntimeException("syncDataType is null");
        }
        MessageLog.e(m.c("checkParamValid == false ,syncDataType = ", str2, " accountId ", str), new Object[0]);
        return false;
    }

    public static SyncDataSource getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839886069")) {
            return (SyncDataSource) iSurgeon.surgeon$dispatch("-839886069", new Object[0]);
        }
        if (instance == null) {
            synchronized (SyncDataSource.class) {
                try {
                    if (instance == null) {
                        instance = new SyncDataSource();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private SyncDataSourceModel getSyncDataSourceModel(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636952424")) {
            return (SyncDataSourceModel) iSurgeon.surgeon$dispatch("-1636952424", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2});
        }
        List<SyncDataSourceModel> syncDataSourceModelMap = getSyncDataSourceModelMap(i12, i13, str);
        SyncDataSourceModel syncDataSourceModelBySyncDataType = getSyncDataSourceModelBySyncDataType(syncDataSourceModelMap, str2);
        if (syncDataSourceModelBySyncDataType != null) {
            return syncDataSourceModelBySyncDataType;
        }
        SyncDataSourceModel syncDataSourceModel = new SyncDataSourceModel(str2);
        syncDataSourceModelMap.add(syncDataSourceModel);
        return syncDataSourceModel;
    }

    private SyncDataSourceModel getSyncDataSourceModelBySyncDataType(List<SyncDataSourceModel> list, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787236615")) {
            return (SyncDataSourceModel) iSurgeon.surgeon$dispatch("787236615", new Object[]{this, list, str});
        }
        for (SyncDataSourceModel syncDataSourceModel : list) {
            if (syncDataSourceModel != null && TextUtils.equals(syncDataSourceModel.getSyncDataType(), str)) {
                return syncDataSourceModel;
            }
        }
        return null;
    }

    public synchronized void clearSyncDataSourceModelLocal(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180183377")) {
            iSurgeon.surgeon$dispatch("1180183377", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str});
            return;
        }
        SessionIdDiagnostics.detail("init_sync_queue", "CLEAR_START", "准备清除该账号的同步队列状态", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "accountScope", SessionIdDiagnostics.accountScope(str));
        SharedPreferencesUtil.addStringSharedPreference(KeyGenerator.generate(Integer.valueOf(i12), Integer.valueOf(i13), str), "");
        List<SyncDataSourceModel> syncDataSourceModelMap = getSyncDataSourceModelMap(i12, i13, str);
        MessageLog.e(TAG, "clearSyncDataSourceModelLocal:" + syncDataSourceModelMap.size());
        syncDataSourceModelMap.clear();
        SessionIdDiagnostics.detail("init_sync_queue", "CLEARED", "队列内存已清空，偏好存储清除调用已返回", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "accountScope", SessionIdDiagnostics.accountScope(str));
    }

    public Long getAccsPushSyncId(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073564963")) {
            return (Long) iSurgeon.surgeon$dispatch("1073564963", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2});
        }
        if (checkParamValid(i12, i13, str, str2)) {
            return Long.valueOf(getSyncDataSourceModel(i12, i13, str, str2).getAccsPushSyncId());
        }
        return null;
    }

    public Long getErrorSyncId(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604295765")) {
            return (Long) iSurgeon.surgeon$dispatch("1604295765", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2});
        }
        if (checkParamValid(i12, i13, str, str2)) {
            return Long.valueOf(getSyncDataSourceModel(i12, i13, str, str2).getErrorSyncId());
        }
        return null;
    }

    public Set<String> getInitSuccessSyncDataTypes(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630786424")) {
            return (Set) iSurgeon.surgeon$dispatch("1630786424", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str});
        }
        List<SyncDataSourceModel> syncDataSourceModelMap = getSyncDataSourceModelMap(i12, i13, str);
        HashSet hashSet = new HashSet();
        for (SyncDataSourceModel syncDataSourceModel : syncDataSourceModelMap) {
            if (syncDataSourceModel != null && !TextUtils.isEmpty(syncDataSourceModel.getSyncDataType())) {
                if (syncDataSourceModel.getStatus() == 1) {
                    MessageLog.i("SyncSdkDataReceiver, model.getSyncDataType  = " + syncDataSourceModel.getSyncDataType(), new Object[0]);
                    hashSet.add(syncDataSourceModel.getSyncDataType());
                } else {
                    MessageLog.e("SyncSdkDataReceiver, model.getStatus = " + syncDataSourceModel.getStatus(), new Object[0]);
                }
            }
        }
        return hashSet;
    }

    public Set<String> getInvalidSyncId(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648655190")) {
            return (Set) iSurgeon.surgeon$dispatch("648655190", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str});
        }
        List<SyncDataSourceModel> syncDataSourceModelMap = getSyncDataSourceModelMap(i12, i13, str);
        HashSet hashSet = new HashSet();
        for (SyncDataSourceModel syncDataSourceModel : syncDataSourceModelMap) {
            if (syncDataSourceModel != null && !TextUtils.isEmpty(syncDataSourceModel.getSyncDataType()) && syncDataSourceModel.getLocalSyncId() == -1) {
                hashSet.add(syncDataSourceModel.getSyncDataType());
            }
        }
        return hashSet;
    }

    public Long getLocalSyncId(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159904136")) {
            return (Long) iSurgeon.surgeon$dispatch("-159904136", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2});
        }
        if (checkParamValid(i12, i13, str, str2)) {
            return Long.valueOf(getSyncDataSourceModel(i12, i13, str, str2).getLocalSyncId());
        }
        return null;
    }

    public Long getMemSyncId(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896436190")) {
            return (Long) iSurgeon.surgeon$dispatch("-1896436190", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2});
        }
        if (checkParamValid(i12, i13, str, str2)) {
            return Long.valueOf(getSyncDataSourceModel(i12, i13, str, str2).getMemSyncId());
        }
        return null;
    }

    public List<SyncDataSourceModel> getSyncDataSourceModelMap(int i12, int i13, String str) {
        List<SyncDataSourceModel> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833658896")) {
            return (List) iSurgeon.surgeon$dispatch("1833658896", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str});
        }
        String strGenerate = KeyGenerator.generate(Integer.valueOf(i12), Integer.valueOf(i13), str);
        List<SyncDataSourceModel> list = this.syncDataSourceModelMap.get(strGenerate);
        if (list != null) {
            return list;
        }
        synchronized (SyncDataSource.class) {
            arrayList = this.syncDataSourceModelMap.get(strGenerate);
            if (arrayList == null) {
                String stringSharedPreference = SharedPreferencesUtil.getStringSharedPreference(strGenerate);
                if (TextUtils.isEmpty(stringSharedPreference)) {
                    arrayList = new ArrayList<>();
                } else {
                    try {
                        arrayList = JSON.parseArray(stringSharedPreference, SyncDataSourceModel.class);
                    } catch (Exception e12) {
                        if (Env.isDebug()) {
                            throw new RuntimeException(e12);
                        }
                        MessageLog.e(TAG, e12, new Object[0]);
                        arrayList = new ArrayList<>();
                    }
                }
            }
            this.syncDataSourceModelMap.put(strGenerate, arrayList);
        }
        return arrayList;
    }

    public void init(int i12, int i13, String str, String str2, long j12, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567489079")) {
            iSurgeon.surgeon$dispatch("567489079", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12), Integer.valueOf(i14)});
            return;
        }
        if (!checkParamValid(i12, i13, str, str2)) {
            SessionIdDiagnostics.detail("init_sync_queue", "REJECTED", "队列初始化参数无效", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "syncType", str2, "accountScope", SessionIdDiagnostics.accountScope(str));
            return;
        }
        SyncDataSourceModel syncDataSourceModel = getSyncDataSourceModel(i12, i13, str, str2);
        SessionIdDiagnostics.detail("init_sync_queue", "START", "准备设置队列位点和初始化状态", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "syncType", str2, "accountScope", SessionIdDiagnostics.accountScope(str), "previousStatus", Integer.valueOf(syncDataSourceModel.getStatus()), "localSyncId", Long.valueOf(syncDataSourceModel.getLocalSyncId()), "syncId", Long.valueOf(j12), "queueStatus", Integer.valueOf(i14));
        syncDataSourceModel.setLocalSyncId(j12);
        syncDataSourceModel.setStatus(i14);
        syncDataSourceModel.setMemSyncId(j12);
        saveSyncDataSourceModelLocal(i12, i13, str, str2, syncDataSourceModel);
        SessionIdDiagnostics.detail("init_sync_queue", "APPLIED", "队列内存状态已设置，偏好存储保存调用已返回，非磁盘刷盘确认", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "syncType", str2, "accountScope", SessionIdDiagnostics.accountScope(str), "queueStatus", Integer.valueOf(syncDataSourceModel.getStatus()), "localSyncId", Long.valueOf(syncDataSourceModel.getLocalSyncId()));
    }

    public boolean isInitSuccess(int i12, int i13, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875374715")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-875374715", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2})).booleanValue();
        }
        if (checkParamValid(i12, i13, str, str2)) {
            return getSyncDataSourceModel(i12, i13, str, str2).getStatus() == 1;
        }
        MessageLog.e(m.c("isInitSuccess == false ,syncDataType = ", str2, " accountId ", str), new Object[0]);
        return false;
    }

    public void logUninitializedPush(int i12, int i13, String str, String str2, Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429681546")) {
            iSurgeon.surgeon$dispatch("-429681546", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, l12});
            return;
        }
        try {
            SyncDataSourceModel syncDataSourceModel = checkParamValid(i12, i13, str, str2) ? getSyncDataSourceModel(i12, i13, str, str2) : null;
            SessionIdDiagnostics.detail("push_filter_reason", "TYPE_REMOVED", "该同步类型尚未初始化，原过滤器移除该类型", "filter", "InitDataReceiverFilter", TLogEventConst.PARAM_UPLOAD_REASON, "SYNC_NOT_INITIALIZED", OfficialTabModelKey.NAMESPACE, Integer.valueOf(i12), "accountType", Integer.valueOf(i13), "syncType", str2, "pushSyncId", l12, "accountScope", SessionIdDiagnostics.accountScope(str), "queueStatus", syncDataSourceModel == null ? "INVALID_ARGUMENT" : Integer.valueOf(syncDataSourceModel.getStatus()), "localSyncId", syncDataSourceModel == null ? GrsBaseInfo.CountryCodeSource.UNKNOWN : Long.valueOf(syncDataSourceModel.getLocalSyncId()));
        } catch (Exception unused) {
        }
    }

    public boolean resetForSessionIdSwitch(int i12, int i13, String str, Set<String> set) {
        boolean zCommit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957198482")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-957198482", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, set})).booleanValue();
        }
        if (str == null || str.length() == 0 || set == null || set.isEmpty() || set.contains(null) || set.contains("")) {
            SessionIdDiagnostics.record("sync_reset_argument", MailingAddress.ADDRESS_STATUS_ERROR);
            return false;
        }
        try {
            HashSet hashSet = new HashSet(set);
            synchronized (this) {
                try {
                    String strGenerate = KeyGenerator.generate(Integer.valueOf(i12), Integer.valueOf(i13), str);
                    List<SyncDataSourceModel> arrayList = this.syncDataSourceModelMap.get(strGenerate);
                    if (arrayList == null) {
                        String str2 = this.resetStorage.read(strGenerate);
                        arrayList = (str2 == null || str2.length() == 0) ? new ArrayList<>() : JSON.parseArray(str2, SyncDataSourceModel.class);
                    }
                    if (arrayList == null) {
                        throw new IllegalStateException();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (SyncDataSourceModel syncDataSourceModel : arrayList) {
                        if (syncDataSourceModel == null || syncDataSourceModel.getSyncDataType() == null) {
                            throw new IllegalStateException();
                        }
                        if (hashSet.contains(syncDataSourceModel.getSyncDataType())) {
                            SyncDataSourceModel syncDataSourceModel2 = (SyncDataSourceModel) JSON.parseObject(JSON.toJSONString(syncDataSourceModel), SyncDataSourceModel.class);
                            syncDataSourceModel2.setLocalSyncId(-1L);
                            syncDataSourceModel2.setStatus(2);
                            arrayList2.add(syncDataSourceModel2);
                        } else {
                            arrayList2.add(syncDataSourceModel);
                        }
                    }
                    zCommit = this.resetStorage.commit(strGenerate, JSON.toJSONString(arrayList2));
                    if (zCommit) {
                        for (SyncDataSourceModel syncDataSourceModel3 : arrayList) {
                            if (hashSet.contains(syncDataSourceModel3.getSyncDataType())) {
                                syncDataSourceModel3.setLocalSyncId(-1L);
                                syncDataSourceModel3.setMemSyncId(-1L);
                                syncDataSourceModel3.setStatus(2);
                            }
                        }
                        this.syncDataSourceModelMap.put(strGenerate, arrayList);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            SessionIdDiagnostics.record("sync_reset", zCommit ? "SUCCESS" : MailingAddress.ADDRESS_STATUS_ERROR);
            return zCommit;
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("sync_reset", e12, true);
            return false;
        }
    }

    public void saveAccsPushSyncId(int i12, int i13, String str, String str2, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406169061")) {
            iSurgeon.surgeon$dispatch("-406169061", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12)});
        } else if (checkParamValid(i12, i13, str, str2)) {
            getSyncDataSourceModel(i12, i13, str, str2).setAccsPushSyncId(j12);
        }
    }

    public void saveLocalSyncId(int i12, int i13, String str, String str2, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176258242")) {
            iSurgeon.surgeon$dispatch("-176258242", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12)});
            return;
        }
        if (checkParamValid(i12, i13, str, str2)) {
            SyncDataSourceModel syncDataSourceModel = getSyncDataSourceModel(i12, i13, str, str2);
            syncDataSourceModel.setLocalSyncId(j12);
            syncDataSourceModel.setErrorSyncId(-1L);
            MessageLog.d(TAG, b.c(androidx.recyclerview.widget.b.b(i12, "saveLocalSyncId, namespace:", i13, ",accountType:", ",accountId:"), str2, ",syncId:", j12));
            saveSyncDataSourceModelLocal(i12, i13, str, str2, syncDataSourceModel);
        }
    }

    public void saveMemSyncId(int i12, int i13, String str, String str2, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-649920984")) {
            iSurgeon.surgeon$dispatch("-649920984", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12)});
        } else if (checkParamValid(i12, i13, str, str2)) {
            SyncDataSourceModel syncDataSourceModel = getSyncDataSourceModel(i12, i13, str, str2);
            MessageLog.d(TAG, b.c(androidx.recyclerview.widget.b.b(i12, "saveMemSyncId, namespace:", i13, ",accountType:", ",accountId:"), str2, ",syncId:", j12));
            syncDataSourceModel.setMemSyncId(j12);
        }
    }

    public synchronized void saveSyncDataSourceModelLocal(int i12, int i13, String str, String str2, SyncDataSourceModel syncDataSourceModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127955040")) {
            iSurgeon.surgeon$dispatch("-1127955040", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, syncDataSourceModel});
        } else {
            String strGenerate = KeyGenerator.generate(Integer.valueOf(i12), Integer.valueOf(i13), str);
            SharedPreferencesUtil.addStringSharedPreference(strGenerate, JSON.toJSONString(this.syncDataSourceModelMap.get(strGenerate)));
        }
    }

    public void setErrorSyncId(int i12, int i13, String str, String str2, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860653960")) {
            iSurgeon.surgeon$dispatch("-1860653960", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), str, str2, Long.valueOf(j12)});
        } else if (checkParamValid(i12, i13, str, str2)) {
            SyncDataSourceModel syncDataSourceModel = getSyncDataSourceModel(i12, i13, str, str2);
            syncDataSourceModel.setErrorSyncId(j12);
            saveSyncDataSourceModelLocal(i12, i13, str, str2, syncDataSourceModel);
        }
    }

    public SyncDataSource(ResetStorage resetStorage) {
        this.resetStorage = resetStorage;
        this.syncDataSourceModelMap = new HashMap();
    }
}
