package com.taobao.message.sync.smartheart;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.MessageLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GlobalSynStatusListener implements OnSyncTaskCallBack {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "GlobalSynStatusListener";
    private static GlobalSynStatusListener mInstance;

    private GlobalSynStatusListener() {
    }

    private HashMap<String, String> buildSyncExtras(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242936625")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1242936625", new Object[]{this, str, Integer.valueOf(i)});
        }
        HashMap<String, String> map = new HashMap<>(2);
        map.put("phase", str);
        map.put("sceneType", String.valueOf(i));
        return map;
    }

    public static GlobalSynStatusListener getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187819525")) {
            return (GlobalSynStatusListener) iSurgeon.surgeon$dispatch("1187819525", new Object[0]);
        }
        if (mInstance == null) {
            synchronized (GlobalSynStatusListener.class) {
                mInstance = new GlobalSynStatusListener();
            }
        }
        return mInstance;
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onError(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2119837363")) {
            iSurgeon.surgeon$dispatch("2119837363", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        MessageLog.e(TAG, "onError()" + i);
        SmartHeartManager.getInstance().onError(i);
        if (ConfigManager.getInstance().getUtTrackProvider() != null) {
            ConfigManager.getInstance().getUtTrackProvider().commitCustomEvent("im_sync_event", buildSyncExtras("error", i));
        }
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onStart(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338994163")) {
            iSurgeon.surgeon$dispatch("-338994163", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i == 2) {
            SmartHeartManager.getInstance().onStart(i);
        }
        if (ConfigManager.getInstance().getUtTrackProvider() != null) {
            ConfigManager.getInstance().getUtTrackProvider().commitCustomEvent("im_sync_event", buildSyncExtras("start", i));
        }
    }

    @Override // com.taobao.message.sync.smartheart.OnSyncTaskCallBack
    public void onSuccess(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781369874")) {
            iSurgeon.surgeon$dispatch("-1781369874", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        MessageLog.e(TAG, "onSuccess() fromType:" + i);
        SmartHeartManager.getInstance().onSuccess(i);
        if (ConfigManager.getInstance().getUtTrackProvider() != null) {
            ConfigManager.getInstance().getUtTrackProvider().commitCustomEvent("im_sync_event", buildSyncExtras("suc", i));
        }
    }
}
