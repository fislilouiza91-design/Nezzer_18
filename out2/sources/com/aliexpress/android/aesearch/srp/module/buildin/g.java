package com.aliexpress.android.aesearch.srp.module.buildin;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;
import java.util.Map;
import kotlin.collections.i0;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BuildInFilterRepo c;

    @NotNull
    public final o00.a d;

    @NotNull
    public final String e;

    @NotNull
    public final StateFlowImpl f;

    @NotNull
    public final n1 g;

    @Nullable
    public String h;

    @NotNull
    public Map<String, ? extends AHETemplateItem> i;

    @Nullable
    public String j;
    public boolean k;

    @Nullable
    public n00.b l;

    @NotNull
    public Map<String, String> m;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final BuildInFilterRepo a = new BuildInFilterRepo();

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1170578092")) {
                return (T) iSurgeon.surgeon$dispatch("1170578092", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            BuildInFilterRepo buildInFilterRepo = this.a;
            return new g(buildInFilterRepo, new o00.a(buildInFilterRepo));
        }
    }

    public g(@NotNull BuildInFilterRepo buildInFilterRepo, @NotNull o00.a aVar) {
        kotlin.jvm.internal.i.f(buildInFilterRepo, "repo");
        this.c = buildInFilterRepo;
        this.d = aVar;
        this.e = "searchRefineFilters";
        StateFlowImpl stateFlowImplA = x1.a(new f(false));
        this.f = stateFlowImplA;
        this.g = new n1(stateFlowImplA);
        this.i = i0.e();
        this.m = i0.e();
    }

    @Nullable
    public final o00.a.C0172a P0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996869429")) {
            return (o00.a.C0172a) iSurgeon.surgeon$dispatch("-996869429", new Object[]{this, jSONObject});
        }
        o00.a.C0172a c0172aB = this.d.b(jSONObject, this.k, this.m);
        if (c0172aB == null) {
            return null;
        }
        Map<String, String> mapB = c0172aB.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1193017459")) {
            iSurgeon2.surgeon$dispatch("-1193017459", new Object[]{this, mapB});
            return c0172aB;
        }
        kotlin.jvm.internal.i.f(mapB, "params");
        this.m = mapB;
        return c0172aB;
    }

    @NotNull
    public final b S0(@NotNull BuildInFilterModule$onCreate$jsBridge$1 buildInFilterModule$onCreate$jsBridge$1, @NotNull BuildInFilterModule$onCreate$jsBridge$2 buildInFilterModule$onCreate$jsBridge$2, @NotNull BuildInFilterModule$onCreate$jsBridge$3 buildInFilterModule$onCreate$jsBridge$3, @NotNull BuildInFilterModule$onCreate$jsBridge$4 buildInFilterModule$onCreate$jsBridge$4, @NotNull BuildInFilterModule$onCreate$jsBridge$5 buildInFilterModule$onCreate$jsBridge$5) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1148025020") ? (b) iSurgeon.surgeon$dispatch("-1148025020", new Object[]{this, buildInFilterModule$onCreate$jsBridge$1, buildInFilterModule$onCreate$jsBridge$2, buildInFilterModule$onCreate$jsBridge$3, buildInFilterModule$onCreate$jsBridge$4, buildInFilterModule$onCreate$jsBridge$5}) : new b(this.c, buildInFilterModule$onCreate$jsBridge$1, buildInFilterModule$onCreate$jsBridge$2, buildInFilterModule$onCreate$jsBridge$3, buildInFilterModule$onCreate$jsBridge$4, buildInFilterModule$onCreate$jsBridge$5);
    }

    public final void T0(@NotNull Map map, @NotNull BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916231196")) {
            iSurgeon.surgeon$dispatch("916231196", new Object[]{this, map, buildInFilterModule$openWebView$1});
        } else {
            kotlin.jvm.internal.i.f(map, "searchParams");
            this.d.c(map, buildInFilterModule$openWebView$1);
        }
    }

    @NotNull
    public final Map<String, AHETemplateItem> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848951898") ? (Map) iSurgeon.surgeon$dispatch("-848951898", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200337515") ? (String) iSurgeon.surgeon$dispatch("-200337515", new Object[]{this}) : this.j;
    }

    @Nullable
    public final n00.b W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064111707") ? (n00.b) iSurgeon.surgeon$dispatch("1064111707", new Object[]{this}) : this.l;
    }

    @NotNull
    public final w1<f> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1749192719") ? (w1) iSurgeon.surgeon$dispatch("1749192719", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1468929697") ? (String) iSurgeon.surgeon$dispatch("1468929697", new Object[]{this}) : this.h;
    }

    public final boolean Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "683170772") ? ((Boolean) iSurgeon.surgeon$dispatch("683170772", new Object[]{this})).booleanValue() : this.k;
    }

    public final void a1(@NotNull Map<String, ? extends AHETemplateItem> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455074496")) {
            iSurgeon.surgeon$dispatch("-1455074496", new Object[]{this, map});
        } else {
            kotlin.jvm.internal.i.f(map, "map");
            this.i = map;
        }
    }

    public final void b1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032602391")) {
            iSurgeon.surgeon$dispatch("-1032602391", new Object[]{this, str});
        } else {
            this.j = str;
        }
    }

    public final void c1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842595054")) {
            iSurgeon.surgeon$dispatch("1842595054", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.k = z;
        }
    }

    public final void d1(@Nullable n00.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302372703")) {
            iSurgeon.surgeon$dispatch("302372703", new Object[]{this, bVar});
        } else {
            this.l = bVar;
        }
    }

    public final void e1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963798457")) {
            iSurgeon.surgeon$dispatch("963798457", new Object[]{this, Boolean.valueOf(z)});
        } else {
            StateFlowImpl stateFlowImpl = this.f;
            stateFlowImpl.setValue(((f) stateFlowImpl.getValue()).a(z));
        }
    }

    public final void f1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477264221")) {
            iSurgeon.surgeon$dispatch("477264221", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768969477") ? (String) iSurgeon.surgeon$dispatch("768969477", new Object[]{this}) : this.e;
    }
}
