package com.alibaba.aliexpress.android.search.core.monitor.analysis;

import androidx.p002lifecycle.i;
import androidx.p002lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.e;
import kotlin.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/monitor/analysis/SearchMonitorDelegate;", "Landroidx/lifecycle/i;", "Lcom/alibaba/aliexpress/android/search/core/monitor/analysis/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SearchMonitorDelegate implements i, a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final t9.a f7063a = new t9.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f7064b = f.b(new kv1.a<SearchMonitorManager>() { // from class: com.alibaba.aliexpress.android.search.core.monitor.analysis.SearchMonitorDelegate$searchMonitorManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SearchMonitorManager m124invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-201564876") ? (SearchMonitorManager) iSurgeon.surgeon$dispatch("-201564876", new Object[]{this}) : new SearchMonitorManager(this.this$0.f7063a);
        }
    });

    @Override // com.alibaba.aliexpress.android.search.core.monitor.analysis.a
    public final void a(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976889397")) {
            iSurgeon.surgeon$dispatch("-1976889397", new Object[]{this, map});
        } else {
            g().a(map);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.monitor.analysis.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090353747")) {
            iSurgeon.surgeon$dispatch("-2090353747", new Object[]{this});
        } else {
            g().c();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.monitor.analysis.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276842992")) {
            iSurgeon.surgeon$dispatch("276842992", new Object[]{this});
        } else {
            this.f7063a.b(Long.valueOf(System.currentTimeMillis()));
            g().d(System.currentTimeMillis());
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.monitor.analysis.a
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597616759")) {
            iSurgeon.surgeon$dispatch("-597616759", new Object[]{this});
        } else {
            this.f7063a.c(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.monitor.analysis.a
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-485354441") ? ((Boolean) iSurgeon.surgeon$dispatch("-485354441", new Object[]{this})).booleanValue() : g().b();
    }

    public final void f(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981050583")) {
            iSurgeon.surgeon$dispatch("-981050583", new Object[]{this, str, obj});
        } else {
            this.f7063a.a(obj, str);
        }
    }

    public final SearchMonitorManager g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1769854466") ? (SearchMonitorManager) iSurgeon.surgeon$dispatch("-1769854466", new Object[]{this}) : (SearchMonitorManager) this.f7064b.getValue();
    }

    @Override // androidx.p002lifecycle.i
    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906342238")) {
            iSurgeon.surgeon$dispatch("-1906342238", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616036860")) {
            iSurgeon.surgeon$dispatch("-616036860", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709728896")) {
            iSurgeon.surgeon$dispatch("-1709728896", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478607123")) {
            iSurgeon.surgeon$dispatch("1478607123", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238108396")) {
            iSurgeon.surgeon$dispatch("1238108396", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037218472")) {
            iSurgeon.surgeon$dispatch("2037218472", new Object[]{this, xVar});
        }
    }
}
