package com.aliexpress.android.aesearch.common.searchbar.ui;

import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.i;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarLifecycleBinding {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public x f18852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public kv1.a<l> f18853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public kv1.a<l> f18854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SearchBarLifecycleBinding$observer$1 f18858g = new i() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.SearchBarLifecycleBinding$observer$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // androidx.p004lifecycle.i
        public final void onCreate(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-815586355")) {
                iSurgeon.surgeon$dispatch("-815586355", new Object[]{this, xVar});
            }
        }

        @Override // androidx.p004lifecycle.i
        public final void onDestroy(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1162342855")) {
                iSurgeon.surgeon$dispatch("-1162342855", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.f18859a;
            if (xVar != searchBarLifecycleBinding.f18852a) {
                return;
            }
            searchBarLifecycleBinding.f18852a = null;
            xVar.getLifecycle().c(this);
            searchBarLifecycleBinding.g(true);
        }

        @Override // androidx.p004lifecycle.i
        public final void onPause(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1927687413")) {
                iSurgeon.surgeon$dispatch("1927687413", new Object[]{this, xVar});
            }
        }

        @Override // androidx.p004lifecycle.i
        public final void onResume(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1725604290")) {
                iSurgeon.surgeon$dispatch("-1725604290", new Object[]{this, xVar});
            }
        }

        @Override // androidx.p004lifecycle.i
        public final void onStart(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "580557409")) {
                iSurgeon.surgeon$dispatch("580557409", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.f18859a;
            if (xVar == searchBarLifecycleBinding.f18852a) {
                searchBarLifecycleBinding.g(false);
            }
        }

        @Override // androidx.p004lifecycle.i
        public final void onStop(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1032034157")) {
                iSurgeon.surgeon$dispatch("-1032034157", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.f18859a;
            if (xVar == searchBarLifecycleBinding.f18852a) {
                searchBarLifecycleBinding.g(true);
            }
        }
    };

    public final void a(@Nullable x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809655876")) {
            iSurgeon.surgeon$dispatch("1809655876", new Object[]{this, xVar});
            return;
        }
        if (xVar == null || xVar != this.f18852a) {
            d();
            if (xVar == null) {
                g(false);
                return;
            }
            if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                g(true);
                return;
            }
            this.f18852a = xVar;
            xVar.getLifecycle().a(this.f18858g);
            if (xVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                return;
            }
            g(true);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28454999")) {
            iSurgeon.surgeon$dispatch("28454999", new Object[]{this});
            return;
        }
        h();
        this.f18853b = null;
        this.f18854c = null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301171911")) {
            iSurgeon.surgeon$dispatch("-1301171911", new Object[]{this});
        } else {
            this.f18856e = true;
            i();
        }
    }

    public final void d() {
        Lifecycle lifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278779976")) {
            iSurgeon.surgeon$dispatch("1278779976", new Object[]{this});
            return;
        }
        x xVar = this.f18852a;
        if (xVar != null && (lifecycle = xVar.getLifecycle()) != null) {
            lifecycle.c(this.f18858g);
        }
        this.f18852a = null;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-673527570")) {
            iSurgeon.surgeon$dispatch("-673527570", new Object[]{this});
        } else {
            this.f18856e = false;
            i();
        }
    }

    public final void f(@NotNull kv1.a<l> aVar, @NotNull kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367538440")) {
            iSurgeon.surgeon$dispatch("1367538440", new Object[]{this, aVar, aVar2});
            return;
        }
        this.f18853b = aVar;
        this.f18854c = aVar2;
        if (this.f18857f) {
            aVar2.invoke();
        }
    }

    public final void g(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294047620")) {
            iSurgeon.surgeon$dispatch("294047620", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f18855d = z12;
            i();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537070352")) {
            iSurgeon.surgeon$dispatch("-537070352", new Object[]{this});
        } else {
            d();
            g(true);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003400586")) {
            iSurgeon.surgeon$dispatch("1003400586", new Object[]{this});
            return;
        }
        boolean z12 = this.f18855d || this.f18856e;
        if (this.f18857f == z12) {
            return;
        }
        this.f18857f = z12;
        if (z12) {
            kv1.a<l> aVar = this.f18854c;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        kv1.a<l> aVar2 = this.f18853b;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }
}
