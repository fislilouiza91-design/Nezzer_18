package com.aliexpress.component.photopicker;

import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 implements PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ VideoFragment a;

    public a0(VideoFragment videoFragment) {
        this.a = videoFragment;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263105801")) {
            iSurgeon.surgeon$dispatch("1263105801", new Object[]{this});
        } else {
            this.a.getClass();
        }
    }
}
