package com.taobao.message.kit;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class OpenKVStore {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean addStringKV(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470460485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-470460485", new Object[]{str, str2})).booleanValue();
        }
        if (ConfigManager.getInstance().getOpenKVStoreProvider() == null) {
            return false;
        }
        return ConfigManager.getInstance().getOpenKVStoreProvider().addStringKV(str, str2);
    }

    public static void addStringKVByApply(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834248828")) {
            iSurgeon.surgeon$dispatch("-834248828", new Object[]{str, str2});
        } else {
            if (ConfigManager.getInstance().getOpenKVStoreProvider() == null) {
                return;
            }
            ConfigManager.getInstance().getOpenKVStoreProvider().addStringKVByApply(str, str2);
        }
    }

    public static String getStringKV(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144569592")) {
            return (String) iSurgeon.surgeon$dispatch("-2144569592", new Object[]{str});
        }
        if (ConfigManager.getInstance().getOpenKVStoreProvider() == null) {
            return null;
        }
        return ConfigManager.getInstance().getOpenKVStoreProvider().getStringKV(str);
    }
}
