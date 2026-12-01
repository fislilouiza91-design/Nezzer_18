package com.aliexpress.module.cart.widget.java.com.qw.curtain.lib;

import android.graphics.Rect;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import km0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class HollowInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f29680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f29681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f29682c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface direction {
    }

    public final int a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941686087")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-941686087", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        return 0;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841937490")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-841937490", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966740212")) {
            iSurgeon.surgeon$dispatch("1966740212", new Object[]{this, Boolean.TRUE});
        }
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684306171")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-684306171", new Object[]{this, obj})).booleanValue();
        }
        if (obj instanceof HollowInfo) {
            return ((HollowInfo) obj).f29680a == this.f29680a;
        }
        return super.equals(obj);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-137957700") ? ((Integer) iSurgeon.surgeon$dispatch("-137957700", new Object[]{this})).intValue() : super.hashCode();
    }
}
