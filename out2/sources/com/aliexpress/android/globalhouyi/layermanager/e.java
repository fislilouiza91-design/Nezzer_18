package com.aliexpress.android.globalhouyi.layermanager;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.view.PopLayerViewContainer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements i30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public WeakReference<Activity> b;
    public boolean c;
    public d d;

    @Override // i30.a
    public final int a(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1391784807") ? ((Integer) iSurgeon.surgeon$dispatch("1391784807", new Object[]{this, popRequest})).intValue() : this.a.d(popRequest);
    }

    @Override // i30.a
    public final void b(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20443788")) {
            iSurgeon.surgeon$dispatch("-20443788", new Object[]{this, arrayList});
        } else {
            this.a.g(arrayList);
        }
    }

    @Override // i30.a
    public final void c(ArrayList<PopRequest> arrayList) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024345608")) {
            iSurgeon.surgeon$dispatch("-1024345608", new Object[]{this, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2094357113");
        a aVar = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-2094357113", new Object[]{this});
        } else if (!this.c && (activity = (Activity) k.d(this.b)) != null) {
            PopLayerViewContainer popLayerViewContainerC = this.d.f.c(activity);
            aVar.h(popLayerViewContainerC.getCanvas());
            new WeakReference(popLayerViewContainerC);
            this.c = true;
        }
        aVar.a(arrayList);
    }

    @Override // i30.a
    public final void d(com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837162938")) {
            iSurgeon.surgeon$dispatch("-1837162938", new Object[]{this, kVar});
        } else {
            this.a.j(kVar);
        }
    }

    @Override // i30.a
    public final void e(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623404969")) {
            iSurgeon.surgeon$dispatch("623404969", new Object[]{this, arrayList});
        } else {
            this.a.c(arrayList);
        }
    }

    @Override // i30.a
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133134444")) {
            iSurgeon.surgeon$dispatch("133134444", new Object[]{this});
        } else {
            this.a.e();
        }
    }

    public final void g(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662311797")) {
            iSurgeon.surgeon$dispatch("-1662311797", new Object[]{this, activity});
            return;
        }
        if (k.m(activity)) {
            this.b = new WeakReference<>(activity);
        }
        this.c = false;
    }
}
