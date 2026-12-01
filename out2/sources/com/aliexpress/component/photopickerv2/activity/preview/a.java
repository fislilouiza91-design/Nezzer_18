package com.aliexpress.component.photopickerv2.activity.preview;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import td0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MultiImagePreviewActivity a;

    public a(MultiImagePreviewActivity multiImagePreviewActivity) {
        this.a = multiImagePreviewActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491033787")) {
            iSurgeon.surgeon$dispatch("-491033787", new Object[]{this, view});
        } else {
            if (l.b()) {
                return;
            }
            this.a.o(true);
        }
    }
}
