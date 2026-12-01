package com.aliexpress.android.aesearch.common.searchbar.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarLifecycleBinding {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public x a;

    @Nullable
    public kv1.a<l> b;

    @Nullable
    public kv1.a<l> c;
    public boolean d;
    public boolean e;
    public boolean f;

    @NotNull
    public final SearchBarLifecycleBinding$observer$1 g = new i() { // from class: com.aliexpress.android.aesearch.common.searchbar.ui.SearchBarLifecycleBinding$observer$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onCreate(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-815586355")) {
                iSurgeon.surgeon$dispatch("-815586355", new Object[]{this, xVar});
            }
        }

        public final void onDestroy(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1162342855")) {
                iSurgeon.surgeon$dispatch("-1162342855", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.a;
            if (xVar != searchBarLifecycleBinding.a) {
                return;
            }
            searchBarLifecycleBinding.a = null;
            xVar.getLifecycle().c(this);
            searchBarLifecycleBinding.g(true);
        }

        public final void onPause(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1927687413")) {
                iSurgeon.surgeon$dispatch("1927687413", new Object[]{this, xVar});
            }
        }

        public final void onResume(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1725604290")) {
                iSurgeon.surgeon$dispatch("-1725604290", new Object[]{this, xVar});
            }
        }

        public final void onStart(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "580557409")) {
                iSurgeon.surgeon$dispatch("580557409", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.a;
            if (xVar == searchBarLifecycleBinding.a) {
                searchBarLifecycleBinding.g(false);
            }
        }

        public final void onStop(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1032034157")) {
                iSurgeon.surgeon$dispatch("-1032034157", new Object[]{this, xVar});
                return;
            }
            SearchBarLifecycleBinding searchBarLifecycleBinding = this.a;
            if (xVar == searchBarLifecycleBinding.a) {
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
        if (xVar == null || xVar != this.a) {
            d();
            if (xVar == null) {
                g(false);
                return;
            }
            if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                g(true);
                return;
            }
            this.a = xVar;
            xVar.getLifecycle().a(this.g);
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
        this.b = null;
        this.c = null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301171911")) {
            iSurgeon.surgeon$dispatch("-1301171911", new Object[]{this});
        } else {
            this.e = true;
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
        x xVar = this.a;
        if (xVar != null && (lifecycle = xVar.getLifecycle()) != null) {
            lifecycle.c(this.g);
        }
        this.a = null;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-673527570")) {
            iSurgeon.surgeon$dispatch("-673527570", new Object[]{this});
        } else {
            this.e = false;
            i();
        }
    }

    public final void f(@NotNull kv1.a<l> aVar, @NotNull kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367538440")) {
            iSurgeon.surgeon$dispatch("1367538440", new Object[]{this, aVar, aVar2});
            return;
        }
        this.b = aVar;
        this.c = aVar2;
        if (this.f) {
            aVar2.invoke();
        }
    }

    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294047620")) {
            iSurgeon.surgeon$dispatch("294047620", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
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
        boolean z = this.d || this.e;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            kv1.a<l> aVar = this.c;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        kv1.a<l> aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }
}
