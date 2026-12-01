package com.aliexpress.component.photopicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AddMoreView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AddMoreView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129582207")) {
            iSurgeon.surgeon$dispatch("-2129582207", new Object[]{this, context});
        } else {
            LayoutInflater.from(context).inflate(2131559011, (ViewGroup) this, true);
        }
    }

    public AddMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public AddMoreView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(context);
    }
}
