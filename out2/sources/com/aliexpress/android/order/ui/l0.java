package com.aliexpress.android.order.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l0 extends com.aliexpress.component.ahe.event.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<com.aliexpress.android.order.viewmodel.h> d;

    @Nullable
    public OrderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1 e;

    @Nullable
    public final kv1.a<kotlin.l> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "903082721") ? (kv1.a) iSurgeon.surgeon$dispatch("903082721", new Object[]{this}) : this.e;
    }

    @Nullable
    public final com.aliexpress.android.order.viewmodel.h h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55063874")) {
            return (com.aliexpress.android.order.viewmodel.h) iSurgeon.surgeon$dispatch("55063874", new Object[]{this});
        }
        WeakReference<com.aliexpress.android.order.viewmodel.h> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void i(@Nullable OrderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1 orderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877525687")) {
            iSurgeon.surgeon$dispatch("877525687", new Object[]{this, orderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1});
        } else {
            this.e = orderAHEAdapterDelegate$OrderAHEHolder$bindAHE$1;
        }
    }

    public final void j(@Nullable com.aliexpress.android.order.viewmodel.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909334370")) {
            iSurgeon.surgeon$dispatch("-1909334370", new Object[]{this, hVar});
        } else {
            this.d = hVar != null ? new WeakReference<>(hVar) : null;
        }
    }
}
