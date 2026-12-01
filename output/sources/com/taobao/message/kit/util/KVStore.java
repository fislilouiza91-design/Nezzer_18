package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class KVStore {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void addStringKV(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703925351")) {
            iSurgeon.surgeon$dispatch("-703925351", new Object[]{str, str2});
        } else {
            ConfigManager.getInstance().getKvStoreProvider().addStringKV(str, str2);
        }
    }

    public static String getStringKV(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "618845926") ? (String) iSurgeon.surgeon$dispatch("618845926", new Object[]{str}) : ConfigManager.getInstance().getKvStoreProvider().getStringKV(str);
    }
}
