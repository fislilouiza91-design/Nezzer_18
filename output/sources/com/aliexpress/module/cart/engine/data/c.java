package com.aliexpress.module.cart.engine.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29341a;

    public static final class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f29342b = new a("filter");
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f29343b = new b("none");
    }

    public c(String str) {
        this.f29341a = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "954300601") ? (String) iSurgeon.surgeon$dispatch("954300601", new Object[]{this}) : this.f29341a;
    }
}
