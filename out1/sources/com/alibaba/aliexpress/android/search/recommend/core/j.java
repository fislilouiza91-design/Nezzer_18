package com.alibaba.aliexpress.android.search.recommend.core;

import android.os.Handler;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f7471b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final j f7472c = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Handler f7473a = new Handler(a0.b("walleDataBaseHandler").getLooper());

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1289649665") ? (j) iSurgeon.surgeon$dispatch("-1289649665", new Object[]{this}) : j.f7472c;
        }
    }

    public final void a(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960844347")) {
            iSurgeon.surgeon$dispatch("960844347", new Object[]{this, runnable});
        } else {
            this.f7473a.post(runnable);
        }
    }
}
