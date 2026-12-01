package com.aliexpress.component.ahe.ext;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final d a;

    @NotNull
    public final b b;

    @Nullable
    public JSONObject c;

    @Nullable
    public JSONObject d;

    public a(@NotNull b bVar) {
        i.f(bVar, "dxFloorExtEngineConfig");
        this.b = bVar;
        this.a = new d(bVar.c());
    }

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601221251")) {
            iSurgeon.surgeon$dispatch("-1601221251", new Object[]{aVar});
            return;
        }
        i.f(aVar, "this$0");
        if (aVar.c().e()) {
            l.a("DXFloorExt", "cache render end, write safe flag", new Object[0]);
            d dVar = aVar.a;
            if (dVar != null) {
                dVar.c();
            }
            synchronized (aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-892221351")) {
                    iSurgeon2.surgeon$dispatch("-892221351", new Object[]{aVar});
                } else {
                    rb0.c.a.f(aVar.d, aVar.b.a(), aVar.b.c());
                }
            }
        }
    }

    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847977547")) {
            iSurgeon.surgeon$dispatch("-1847977547", new Object[]{this});
        } else {
            rb0.c.a.c(this.b.a(), this.b.c());
        }
    }

    @NotNull
    public final b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1638348150") ? (b) iSurgeon.surgeon$dispatch("-1638348150", new Object[]{this}) : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030853587")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1030853587", new Object[]{this})).booleanValue();
        }
        d dVar = this.a;
        if (dVar == null) {
            return false;
        }
        return dVar.b();
    }

    @Nullable
    public final synchronized JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19797856")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-19797856", new Object[]{this});
        }
        if (!this.b.e()) {
            return null;
        }
        if (this.d != null) {
            l.a("DXFloorExt", "return mem cache", new Object[0]);
            return this.d;
        }
        if (d()) {
            JSONObject jSONObjectD = rb0.c.a.d(this.b.b(), this.b.a(), this.b.c());
            this.c = jSONObjectD;
            return jSONObjectD;
        }
        l.a("DXFloorExt", "dbCache not safe, clear it", new Object[0]);
        b();
        return null;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482506158")) {
            iSurgeon.surgeon$dispatch("-1482506158", new Object[]{this});
            return;
        }
        l.a("DXFloorExt", "render start", new Object[0]);
        d dVar = this.a;
        if (dVar != null) {
            dVar.d(dVar.b());
        }
        if (dVar != null) {
            dVar.c();
        }
        if (dVar == null) {
            return;
        }
        dVar.e(new com.aliexpress.anc.core.container.d(this, 1));
    }

    @Nullable
    public final JSONObject g(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359846116")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1359846116", new Object[]{this, jSONObject});
        }
        l.a("DXFloorExt", "startWithData", new Object[0]);
        b bVar = this.b;
        if (bVar.e()) {
            if (!d()) {
                l.a("DXFloorExt", "last cache not safe, return origin data", new Object[0]);
                this.d = jSONObject;
                return jSONObject;
            }
            if (bVar.f()) {
                if (this.c == null) {
                    this.c = e();
                }
                JSONObject jSONObject2 = this.c;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-574437520")) {
                    jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-574437520", new Object[]{this, jSONObject, jSONObject2});
                } else if (bVar.f()) {
                    l.a("DXFloorExt", "recover data start", new Object[0]);
                    jSONObject = tb0.a.a.a(jSONObject, jSONObject2);
                }
                this.d = jSONObject;
                return jSONObject;
            }
        }
        this.d = jSONObject;
        return jSONObject;
    }
}
