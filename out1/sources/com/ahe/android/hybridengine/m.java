package com.ahe.android.hybridengine;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AHEJSContextWrapper$1 f5251b;

    public m(Context context, AHEJSContextWrapper$1 aHEJSContextWrapper$1) {
        this.f5250a = context;
        this.f5251b = aHEJSContextWrapper$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519685792")) {
            iSurgeon.surgeon$dispatch("-519685792", new Object[]{this});
        } else {
            ((FragmentActivity) this.f5250a).getLifecycle().a(this.f5251b);
        }
    }
}
