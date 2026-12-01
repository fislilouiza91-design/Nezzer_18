package com.aliexpress.android.aesearch.common.searchbar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.message.service.widgets.MsgRemindView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements MsgRemindView.OnClickPreHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CommonSearchBar a;

    public c(CommonSearchBar commonSearchBar) {
        this.a = commonSearchBar;
    }

    public final boolean onHandleClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748070482")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("748070482", new Object[]{this})).booleanValue();
        }
        d listener = this.a.getListener();
        if (listener != null) {
            listener.b();
        }
        return true;
    }
}
