package com.aliexpress.android.aesearch.srp.module.performance;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import c10.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<c10.c> c;

    @NotNull
    public final String d;
    public boolean e;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<c10.c> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends c10.c> list) {
            i.f(list, "strategies");
            this.a = list;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2013134661")) {
                return (T) iSurgeon.surgeon$dispatch("-2013134661", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new c(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends c10.c> list) {
        i.f(list, "strategies");
        this.c = list;
        this.d = "__performance__";
    }

    public final void P0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167470315")) {
            iSurgeon.surgeon$dispatch("-1167470315", new Object[]{this});
            return;
        }
        for (c10.c cVar : this.c) {
            try {
                cVar.cancel();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                cVar.getName();
            }
        }
    }

    public final void S0(@NotNull e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "201180838")) {
            iSurgeon.surgeon$dispatch("201180838", new Object[]{this, eVar});
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        for (c10.c cVar : this.c) {
            try {
                cVar.a(eVar);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                cVar.getName();
            }
        }
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407558996") ? (String) iSurgeon.surgeon$dispatch("1407558996", new Object[]{this}) : this.d;
    }
}
