package com.taobao.message.sync.sdk;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.sdk.model.BaseSyncModel;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.model.body.CommandSyncMsgBody;
import com.taobao.message.sync.sdk.worker.DataReceiverFilter;
import com.taobao.message.sync.sdk.worker.SyncSdkDataReceiver;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncSdkFacade {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SyncSdkFacade";
    private static SyncSdkFacade instance;
    private SyncSdkDataReceiver dataReceiver;

    public static class InitDataReceiverFilter implements DataReceiverFilter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private InitDataReceiverFilter() {
        }

        @Override // com.taobao.message.sync.sdk.worker.DataReceiverFilter
        public BaseSyncModel filter(BaseSyncModel baseSyncModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "211601453")) {
                return (BaseSyncModel) iSurgeon.surgeon$dispatch("211601453", new Object[]{this, baseSyncModel});
            }
            if (baseSyncModel == null) {
                MessageLog.e(SyncConstants.SYNC_TAG, "InitDataReceiverFilter syncModel == null ");
                return null;
            }
            if (baseSyncModel instanceof CommandSyncModel) {
                CommandSyncMsgBody syncBody = ((CommandSyncModel) baseSyncModel).getSyncBody();
                Map<String, Long> typeAndIdMap = syncBody.getTypeAndIdMap();
                if (typeAndIdMap != null && !typeAndIdMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, Long> entry : typeAndIdMap.entrySet()) {
                        if (!SyncDataSource.getInstance().isInitSuccess(syncBody.getNamespace(), syncBody.getAccountType(), syncBody.getAccountId(), entry.getKey())) {
                            arrayList.add(entry.getKey());
                            SyncDataSource.getInstance().logUninitializedPush(syncBody.getNamespace(), syncBody.getAccountType(), syncBody.getAccountId(), entry.getKey(), entry.getValue());
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        MessageLog.e(SyncConstants.SYNC_TAG, "removeKeys = " + arrayList.toString() + "+syncModel = " + baseSyncModel.toString());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            typeAndIdMap.remove((String) it.next());
                        }
                    }
                }
                if (typeAndIdMap == null || typeAndIdMap.isEmpty()) {
                    SessionIdDiagnostics.detail("push_filter_reason", "DISCARDED", "过滤后没有可消费的同步类型；结合此前 TYPE_REMOVED 区分未初始化和原通知类型为空", new Object[]{"filter", "InitDataReceiverFilter", TLogEventConst.PARAM_UPLOAD_REASON, "NO_SYNC_TYPES"});
                    MessageLog.e(SyncConstants.SYNC_TAG, "syncIds ==null ||  syncIds.isEmpty()");
                    return null;
                }
            }
            return baseSyncModel;
        }
    }

    public static class LoginStatusCheckDataReceiverFilter implements DataReceiverFilter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private LoginStatusCheckDataReceiverFilter() {
        }

        @Override // com.taobao.message.sync.sdk.worker.DataReceiverFilter
        public BaseSyncModel filter(BaseSyncModel baseSyncModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "610816874")) {
                return (BaseSyncModel) iSurgeon.surgeon$dispatch("610816874", new Object[]{this, baseSyncModel});
            }
            if (ConfigManager.getInstance().getLoginAdapter() == null || Login.isLogin(ConfigManager.getInstance().getLoginAdapter().getIdentifier())) {
                return baseSyncModel;
            }
            SessionIdDiagnostics.detail("push_filter_reason", "DISCARDED", "当前登录状态未通过原 ACCS 过滤器", new Object[]{"filter", "LoginStatusCheckDataReceiverFilter", TLogEventConst.PARAM_UPLOAD_REASON, "NOT_LOGGED_IN"});
            MessageLog.e(SyncConstants.SYNC_TAG, "Login.isLogin false");
            return null;
        }
    }

    private SyncSdkFacade() {
        SyncSdkDataReceiver syncSdkDataReceiver = new SyncSdkDataReceiver();
        this.dataReceiver = syncSdkDataReceiver;
        syncSdkDataReceiver.addDataReceiverFilter(new InitDataReceiverFilter());
        this.dataReceiver.addDataReceiverFilter(new LoginStatusCheckDataReceiverFilter());
    }

    public static SyncSdkFacade getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103600365")) {
            return (SyncSdkFacade) iSurgeon.surgeon$dispatch("2103600365", new Object[0]);
        }
        if (instance == null) {
            synchronized (SyncSdkFacade.class) {
                try {
                    if (instance == null) {
                        instance = new SyncSdkFacade();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public void closeSessionIdCatchup(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1344408545")) {
            iSurgeon.surgeon$dispatch("-1344408545", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
        } else {
            this.dataReceiver.closeSessionIdCatchup(i, i2, str);
        }
    }

    public void requestSessionIdCatchup(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336199064")) {
            iSurgeon.surgeon$dispatch("-1336199064", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
        } else if (SessionIdSwitch.isEnabled()) {
            this.dataReceiver.requestSessionIdCatchup(i, i2, str);
        }
    }

    public void resumeSessionIdCatchup(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978581904")) {
            iSurgeon.surgeon$dispatch("-978581904", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
        } else if (SessionIdSwitch.isEnabled()) {
            this.dataReceiver.resumeSessionIdCatchup(i, i2, str);
        }
    }

    public void sync(String str, @Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258736726")) {
            iSurgeon.surgeon$dispatch("258736726", new Object[]{this, str, syncContext});
        } else if (ConfigManager.getInstance().getConfigurableInfoProvider().isDowngrade()) {
            MessageLog.w(SyncConstants.SYNC_TAG, "is downgrade, return");
        } else {
            this.dataReceiver.receive(str, syncContext);
        }
    }

    public void sync(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887020487")) {
            iSurgeon.surgeon$dispatch("1887020487", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
        } else {
            sync(i, i2, str, 0, true);
        }
    }

    public void sync(int i, int i2, String str, int i3, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951447608")) {
            iSurgeon.surgeon$dispatch("951447608", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, Integer.valueOf(i3), Boolean.valueOf(z)});
            return;
        }
        StringBuilder sbB = b.b(i, "SyncSdkFacade sync(", i2, " , ", ", ");
        sbB.append(str);
        sbB.append("fromType: ");
        sbB.append(i3);
        sbB.append(", forcePull:");
        sbB.append(z);
        sbB.append(" )");
        MessageLog.i(SyncConstants.SYNC_TAG, sbB.toString());
        if (ConfigManager.getInstance().getConfigurableInfoProvider().isDowngrade()) {
            MessageLog.e(SyncConstants.SYNC_TAG, "is downgrade, return");
        } else {
            this.dataReceiver.receive(i, i2, str, i3, z);
        }
    }
}
