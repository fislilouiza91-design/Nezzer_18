package com.taobao.message.configs;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UiConfigManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class UiConfigManagerHolder {
        private static final UiConfigManager INSTANCE = new UiConfigManager();

        private UiConfigManagerHolder() {
        }
    }

    public static UiConfigManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "807679180") ? (UiConfigManager) iSurgeon.surgeon$dispatch("807679180", new Object[0]) : UiConfigManagerHolder.INSTANCE;
    }

    public boolean isUseNewIMBAUi() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340975758")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1340975758", new Object[]{this})).booleanValue();
        }
        return true;
    }

    private UiConfigManager() {
    }
}
