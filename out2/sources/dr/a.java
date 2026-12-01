package dr;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.j;
import fr.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements er.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final er.e b;

    @NotNull
    public static final er.b c;

    @NotNull
    public static final fr.a d;

    @Nullable
    public static pp.d.a e;

    static {
        er.e eVar = new er.e();
        b = eVar;
        er.b bVar = new er.b();
        c = bVar;
        fr.a aVar = new fr.a();
        d = aVar;
        hr.c cVar = new hr.c();
        hr.b bVar2 = new hr.b();
        gr.c cVar2 = new gr.c();
        hr.f fVar = new hr.f();
        hr.e eVar2 = new hr.e();
        gr.d dVar = new gr.d();
        if (j.a.f()) {
            aVar.a(new fr.e());
            aVar.a(new fr.d());
        }
        if (AdcConfigManager.a.e("enable_pre_env_host_transform", true)) {
            aVar.b(new hr.d());
        }
        aVar.a(new h());
        aVar.a(new fr.c());
        aVar.b(fVar);
        aVar.b(cVar);
        aVar.b(bVar2);
        aVar.b(eVar2);
        aVar.b(new hr.a());
        eVar.a(cVar2);
        eVar.a(dVar);
        bVar.a(cVar2);
        bVar.a(new gr.b());
        bVar.a(new gr.e());
        bVar.a(dVar);
        bVar.a(new gr.a());
    }

    @Nullable
    public final c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1041631478") ? (c) iSurgeon.surgeon$dispatch("1041631478", new Object[]{this}) : e;
    }

    @NotNull
    public final g b(@NotNull Uri uri, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154526594")) {
            return (g) iSurgeon.surgeon$dispatch("1154526594", new Object[]{this, uri, jSONObject});
        }
        i.f(uri, "uri");
        c("[route-start]:" + uri);
        fr.a aVar = d;
        g gVarF = aVar.f(new g(aVar.c(uri, jSONObject), jSONObject));
        c("[route-end]:" + (gVarF.p() ? b : c).getRenderType() + ' ' + gVarF.e());
        return gVarF;
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826369180")) {
            iSurgeon.surgeon$dispatch("-1826369180", new Object[]{this, str});
        } else {
            er.c.a.b(this, str);
        }
    }

    @NotNull
    public final f d(@NotNull Uri uri, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80299709")) {
            return (f) iSurgeon.surgeon$dispatch("80299709", new Object[]{this, uri, jSONObject});
        }
        i.f(uri, "uri");
        c("[route-start]:" + uri);
        fr.a aVar = d;
        g gVarF = aVar.f(new g(aVar.c(uri, jSONObject), jSONObject));
        b bVar = gVarF.p() ? b : c;
        c("[route-end]:" + bVar.getRenderType() + ' ' + gVarF.e());
        return bVar.c(gVarF);
    }

    public final void e(@Nullable pp.d.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596413568")) {
            iSurgeon.surgeon$dispatch("-596413568", new Object[]{this, aVar});
        } else {
            e = aVar;
        }
    }
}
