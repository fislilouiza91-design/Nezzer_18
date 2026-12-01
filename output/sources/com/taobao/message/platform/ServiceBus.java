package com.taobao.message.platform;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ServiceBus extends BaseContainer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class SingletonHolder {
        private static ServiceBus instance = new ServiceBus();

        private SingletonHolder() {
        }
    }

    public static ServiceBus getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "612117650") ? (ServiceBus) iSurgeon.surgeon$dispatch("612117650", new Object[0]) : (ServiceBus) SingletonHolder.instance.getLazy();
    }
}
