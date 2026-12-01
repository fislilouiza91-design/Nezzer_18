package com.aliexpress.android.aesearch.srp.module.performance;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/performance/b;", "Landroidx/lifecycle/v0;", "<init>", "()V", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<Integer, com.aliexpress.android.aesearch.srp.module.performance.a> a = new ConcurrentHashMap<>();

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(true);

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1987574935")) {
                return (T) iSurgeon.surgeon$dispatch("1987574935", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new b();
        }
    }

    public final void N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578411057")) {
            iSurgeon.surgeon$dispatch("1578411057", new Object[]{this});
        } else {
            this.b.set(false);
        }
    }

    public final void O0(int i, @NotNull l<? super com.aliexpress.android.aesearch.srp.module.performance.a, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49218767")) {
            iSurgeon.surgeon$dispatch("-49218767", new Object[]{this, Integer.valueOf(i), lVar});
            return;
        }
        ConcurrentHashMap<Integer, com.aliexpress.android.aesearch.srp.module.performance.a> concurrentHashMap = this.a;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        com.aliexpress.android.aesearch.srp.module.performance.a aVarRemove = concurrentHashMap.remove(Integer.valueOf(i));
        if (aVarRemove != null) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("AhePreRender"));
                sb.append(": ");
                sb.append("query HIT pos=" + i);
                System.out.println((Object) sb.toString());
            }
            lVar.invoke(aVarRemove);
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ky.b.a("AhePreRender"));
            sb2.append(": ");
            sb2.append("query MISS pos=" + i + " firstFrameActive=" + this.b.get());
            System.out.println((Object) sb2.toString());
        }
    }

    public final void P0(int i, @NotNull com.aliexpress.android.aesearch.srp.module.performance.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153728009")) {
            iSurgeon.surgeon$dispatch("1153728009", new Object[]{this, Integer.valueOf(i), aVar, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("AhePreRender"));
                sb.append(": ");
                sb.append("store SKIP destroyed pos=" + i);
                System.out.println((Object) sb.toString());
                return;
            }
            return;
        }
        this.a.put(Integer.valueOf(i), aVar);
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ky.b.a("AhePreRender"));
            sb2.append(": ");
            sb2.append("store OK pos=" + i);
            System.out.println((Object) sb2.toString());
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865320205")) {
            iSurgeon.surgeon$dispatch("-1865320205", new Object[]{this});
            return;
        }
        super.onCleared();
        this.a.clear();
        this.b.set(false);
    }
}
