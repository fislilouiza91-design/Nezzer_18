package com.taobao.message.sync.init;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.sync.MessageSyncFacade;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncSDK {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageSyncSDK";

    public static void initSyncSDK() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043615860")) {
            iSurgeon.surgeon$dispatch("2043615860", new Object[0]);
        } else {
            startMessageSmartHeartBeat();
        }
    }

    private static void startMessageSmartHeartBeat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254757615")) {
            iSurgeon.surgeon$dispatch("254757615", new Object[0]);
        } else if (ConfigManager.getInstance().getLoginAdapter() != null) {
            MessageSyncFacade.getInstance().getSmartHeartRrefreshHandler().startSyncTask(ConfigManager.getInstance().getLoginAdapter().getUserId(""));
        }
    }
}
