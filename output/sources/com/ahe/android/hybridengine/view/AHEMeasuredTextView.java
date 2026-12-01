package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEMeasuredTextView extends TextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7471a;

    public AHEMeasuredTextView(Context context) {
        super(context);
        this.f7471a = Thread.currentThread().getId();
    }

    public long getInitThreadId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832700720") ? ((Long) iSurgeon.surgeon$dispatch("1832700720", new Object[]{this})).longValue() : this.f7471a;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895545480")) {
            iSurgeon.surgeon$dispatch("895545480", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onMeasure(i12, i13);
        }
    }
}
