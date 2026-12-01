package com.taobao.message.kit.core;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Module extends BaseContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class SingletonHolder {
        private static Module instance = new Module();

        private SingletonHolder() {
        }
    }

    public static Module getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1729432103") ? (Module) iSurgeon.surgeon$dispatch("-1729432103", new Object[0]) : (Module) SingletonHolder.instance.getLazy();
    }
}
