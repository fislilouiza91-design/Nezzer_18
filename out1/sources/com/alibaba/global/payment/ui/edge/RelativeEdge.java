package com.alibaba.global.payment.ui.edge;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class RelativeEdge {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11229f;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Edge {
    }

    public final void a(@Nullable View view, @NonNull o1.b bVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317360647")) {
            return;
        }
        if (view != null) {
            view.getLayoutDirection();
        }
        if ((i10 & 2) != 0) {
            this.f11227d = this.f11224a + bVar.f14916b;
        }
        if ((i10 & 8) != 0) {
            this.f11229f = this.f11225b + bVar.f14918d;
        }
    }

    public abstract void b(@NonNull View view);
}
