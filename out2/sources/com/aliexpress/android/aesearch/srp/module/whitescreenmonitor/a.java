package com.aliexpress.android.aesearch.srp.module.whitescreenmonitor;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.types.ErrorClassification;
import j00.b;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import u10.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final v10.a c;

    @NotNull
    public final String d = "white_screen_monitor";

    @NotNull
    public c e = new c(0);
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.a$a, reason: collision with other inner class name */
    public static final class C0049a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final v10.a a = new v10.a();

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "239732938")) {
                return (T) iSurgeon.surgeon$dispatch("239732938", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            if (cls.isAssignableFrom(a.class)) {
                return new a(this.a);
            }
            throw new IllegalArgumentException("Unknown ViewModel class: ".concat(cls.getName()));
        }
    }

    public a(@NotNull v10.a aVar) {
        this.c = aVar;
    }

    @NotNull
    public final String P0(int i, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29536941")) {
            return (String) iSurgeon.surgeon$dispatch("-29536941", new Object[]{this, str, Integer.valueOf(i), str2, str3});
        }
        i.f(str, "message");
        i.f(str2, "templateName");
        i.f(str3, "bizType");
        return this.c.a(i, str, str2, str3);
    }

    @NotNull
    public final Map S0(@NotNull WhiteScreenMonitorModule$buildContextMap$1 whiteScreenMonitorModule$buildContextMap$1, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083139802")) {
            return (Map) iSurgeon.surgeon$dispatch("-2083139802", new Object[]{this, whiteScreenMonitorModule$buildContextMap$1, str});
        }
        i.f(str, "traceId");
        return this.c.b(whiteScreenMonitorModule$buildContextMap$1, str);
    }

    @NotNull
    public final String T0(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955557489")) {
            return (String) iSurgeon.surgeon$dispatch("-1955557489", new Object[]{this, map});
        }
        i.f(map, "contextMap");
        return this.c.c(map);
    }

    @NotNull
    public final ErrorClassification U0(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "315849211") ? (ErrorClassification) iSurgeon.surgeon$dispatch("315849211", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)}) : this.c.e(z, z2);
    }

    public final int V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203087473") ? ((Integer) iSurgeon.surgeon$dispatch("-203087473", new Object[]{this})).intValue() : this.f;
    }

    public final void W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555487589")) {
            iSurgeon.surgeon$dispatch("-555487589", new Object[]{this});
            return;
        }
        this.e = new c(0);
        this.f = 0;
        this.g = false;
    }

    public final void X0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683329371")) {
            iSurgeon.surgeon$dispatch("1683329371", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.f = i;
        }
    }

    public final boolean Y0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1827409736") ? ((Boolean) iSurgeon.surgeon$dispatch("1827409736", new Object[]{this, Integer.valueOf(i)})).booleanValue() : v10.a.d(this.c, i);
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379186501")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("379186501", new Object[]{this})).booleanValue();
        }
        if (this.g) {
            return false;
        }
        this.g = true;
        return true;
    }

    public final boolean a1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234191311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1234191311", new Object[]{this, str})).booleanValue();
        }
        int iB = this.e.b();
        v10.a aVar = this.c;
        if (!aVar.h(iB, str)) {
            return false;
        }
        this.e = c.a(this.e, aVar.g(str));
        return true;
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-827792989") ? (String) iSurgeon.surgeon$dispatch("-827792989", new Object[]{this}) : this.d;
    }
}
