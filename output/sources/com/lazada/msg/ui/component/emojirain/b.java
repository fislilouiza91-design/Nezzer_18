package com.lazada.msg.ui.component.emojirain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.PhenixEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements IPhenixListener<FailPhenixEvent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.phenix.intf.event.IPhenixListener
    public final boolean onHappen(PhenixEvent phenixEvent) {
        FailPhenixEvent failPhenixEvent = (FailPhenixEvent) phenixEvent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294215712")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1294215712", new Object[]{this, failPhenixEvent})).booleanValue();
        }
        return false;
    }
}
