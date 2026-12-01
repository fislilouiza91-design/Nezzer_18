package com.aliexpress.module.placeorder.engine.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends com.aliexpress.component.ahe.event.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public WeakReference<IAncItemModel> f34484d;

    @Nullable
    public final IAncItemModel g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-375173328")) {
            return (IAncItemModel) iSurgeon.surgeon$dispatch("-375173328", new Object[]{this});
        }
        WeakReference<IAncItemModel> weakReference = this.f34484d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void h(@Nullable IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2119646837")) {
            iSurgeon.surgeon$dispatch("2119646837", new Object[]{this, iAncItemModel});
        } else {
            this.f34484d = new WeakReference<>(iAncItemModel);
        }
    }
}
