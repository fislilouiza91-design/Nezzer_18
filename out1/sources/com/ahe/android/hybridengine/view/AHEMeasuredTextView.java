package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEMeasuredTextView extends TextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5368a;

    public AHEMeasuredTextView(Context context) {
        super(context);
        this.f5368a = Thread.currentThread().getId();
    }

    public long getInitThreadId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832700720") ? ((Long) iSurgeon.surgeon$dispatch("1832700720", new Object[]{this})).longValue() : this.f5368a;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895545480")) {
            iSurgeon.surgeon$dispatch("895545480", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }
}
