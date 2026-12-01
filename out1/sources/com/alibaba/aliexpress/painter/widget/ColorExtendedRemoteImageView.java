package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.alibaba.aliexpress.painter.util.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ColorExtendedRemoteImageView extends ExtendedRemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public ColorExtendedRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView
    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366174208")) {
            iSurgeon.surgeon$dispatch("1366174208", new Object[]{this, str});
        } else {
            load(str, d.a());
        }
    }
}
