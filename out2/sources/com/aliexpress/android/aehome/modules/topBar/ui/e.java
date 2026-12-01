package com.aliexpress.android.aehome.modules.topBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements MsgRemindView.OnClickPreHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageEntryView a;

    public e(MessageEntryView messageEntryView) {
        this.a = messageEntryView;
    }

    public final boolean onHandleClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148321058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1148321058", new Object[]{this})).booleanValue();
        }
        kv1.a<l> onMessageClick = this.a.getOnMessageClick();
        if (onMessageClick != null) {
            onMessageClick.invoke();
        }
        return false;
    }
}
