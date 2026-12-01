package com.taobao.message.uicommon.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessagePresenter<T extends Serializable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Host mHost;

    public interface Host {
        void notifyAllRangeChanged();

        void notifyDataSetChanged(boolean z12);
    }

    public Host getHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811130692") ? (Host) iSurgeon.surgeon$dispatch("811130692", new Object[]{this}) : this.mHost;
    }

    public void onCreate(Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514981213")) {
            iSurgeon.surgeon$dispatch("-514981213", new Object[]{this, host});
        } else {
            this.mHost = host;
        }
    }
}
