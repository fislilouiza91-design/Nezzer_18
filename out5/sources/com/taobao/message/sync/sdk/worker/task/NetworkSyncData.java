package com.taobao.message.sync.sdk.worker.task;

import android.app.Application;
import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.JsonObjectConvert;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.NetworkUtil;
import com.taobao.message.sync.network.syncdata.NetworkSyncDataModel;
import com.taobao.message.sync.network.syncdata.SyncDataRequest;
import com.taobao.message.sync.network.syncdata.SyncDataResponse;
import com.taobao.message.sync.network.uploadlog.LogServiceUploadLogManager;
import com.taobao.message.sync.sdk.model.DataSyncModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkSyncData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "NetworkSyncData";
    private long requestTime = 0;
    private final String ERROR_SYNC = "error_sync";
    private final String ERROR_SYNC_DB = "error_sync_db";
    private final String ERROR_SYNC_MTOP = "error_sync_mtop";

    public NetworkSyncDataModel syncData(int i, int i2, String str, Map<String, Long> map, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013171449")) {
            return (NetworkSyncDataModel) iSurgeon.surgeon$dispatch("1013171449", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, map, num});
        }
        Application application = Env.getApplication();
        if (application != null && !NetworkUtil.isNetworkAvailable(application)) {
            MsgMonitor.commitFail("im", "sync_request_rate", "-1", "network unavailable");
            return null;
        }
        String str2 = (String) a.b("sync_data_api_key");
        this.requestTime = MsgKitTimeUtil.getCurrentTimeStamp();
        if (TextUtils.isEmpty(str2)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("Sync data api not registered");
            }
            return null;
        }
        SyncDataRequest syncDataRequest = new SyncDataRequest();
        syncDataRequest.setApiName(str2);
        syncDataRequest.setNamespace(i);
        syncDataRequest.setAccountType(i2);
        syncDataRequest.setDataTypeIdMap(map);
        if (num == null) {
            num = SyncDataRequest.SOURCE_VALUE_PASSIVE;
        }
        syncDataRequest.setSource(num);
        syncDataRequest.setFetchSize(MessageService.MSG_DB_COMPLETE);
        Result resultSyncRequest = ConnectionAdapterManager.instance().getConnection(1).syncRequest(syncDataRequest, SyncDataResponse.class, (JsonObjectConvert) null, false);
        this.requestTime = System.currentTimeMillis() - this.requestTime;
        ConfigManager.getInstance().getLogAdapter().log(3, this.TAG, "sync请求成功 耗时" + this.requestTime);
        if (resultSyncRequest == null || !resultSyncRequest.isSuccess()) {
            if (resultSyncRequest == null) {
                MsgMonitor.commitFail("im", "sync_request_rate", "-1", "mtop error");
                return null;
            }
            ConfigManager.getInstance().getLogAdapter().log(4, this.TAG, "sync请求失败 RetCode " + resultSyncRequest.getErrorCode());
            MsgMonitor.commitFail("im", "sync_request_rate", resultSyncRequest.getErrorCode(), resultSyncRequest.getErrorMsg());
            return null;
        }
        NetworkSyncDataModel networkSyncDataModel = (NetworkSyncDataModel) resultSyncRequest.getData();
        if (networkSyncDataModel == null) {
            MsgMonitor.commitFail("im", "sync_request_rate", "-1", "data is null");
            return networkSyncDataModel;
        }
        try {
            MsgMonitor.commitSuccess("im", "sync_request_rate");
            HashMap map2 = new HashMap();
            map2.put("accountType", String.valueOf(i2));
            map2.put("syncDataType", String.valueOf(map));
            HashMap map3 = new HashMap();
            map3.put("timeCost", Double.valueOf(this.requestTime));
            map3.put("syncCount", Double.valueOf(networkSyncDataModel.size()));
            MsgMonitor.commitStat("im", "sync_request", map2, map3);
            if (networkSyncDataModel.getSyncDataValuesMap() != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, List<DataSyncModel>>> it = networkSyncDataModel.getSyncDataValuesMap().entrySet().iterator();
                while (it.hasNext()) {
                    Iterator<DataSyncModel> it2 = it.next().getValue().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(String.valueOf(it2.next().getSyncBody().getSyncId()));
                    }
                }
                LogServiceUploadLogManager.uploadSync(arrayList, null);
                return networkSyncDataModel;
            }
        } catch (Exception e) {
            ConfigManager.getInstance().getLogAdapter().log(4, this.TAG, "sync解析失败 " + e.toString());
            e.printStackTrace();
            MsgMonitor.commitFail("im", "sync_request_rate", "-1", e.toString());
        }
        return networkSyncDataModel;
    }
}
