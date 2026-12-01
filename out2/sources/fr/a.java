package fr;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.m;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nADCRenderDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ADCRenderDispatcher.kt\ncom/aliexpress/adc/router/process/dispatcher/ADCRenderDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1855#2,2:133\n1855#2,2:135\n*S KotlinDebug\n*F\n+ 1 ADCRenderDispatcher.kt\ncom/aliexpress/adc/router/process/dispatcher/ADCRenderDispatcher\n*L\n56#1:133,2\n86#1:135,2\n*E\n"})
public final class a implements er.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final C0117a a;

    @NotNull
    public final ArrayList b;

    @NotNull
    public final ArrayList c;

    /* JADX INFO: renamed from: fr.a$a, reason: collision with other inner class name */
    public static final class C0117a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public int b;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1450661211")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1450661211", new Object[]{this})).booleanValue();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1427692324")) {
                iSurgeon2.surgeon$dispatch("-1427692324", new Object[]{this});
            } else if (this.b == 50) {
                m mVar = m.a;
                this.b = mVar.b();
                this.a = mVar.a();
            }
            int i = this.a;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (i > (InstrumentAPI.support(iSurgeon3, "-2065307178") ? ((Integer) iSurgeon3.surgeon$dispatch("-2065307178", new Object[]{this})).intValue() : AdcConfigManager.a.f(0, "upr_device_level_limit"))) {
                int i2 = this.b;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (i2 <= (InstrumentAPI.support(iSurgeon4, "1317536830") ? ((Integer) iSurgeon4.surgeon$dispatch("1317536830", new Object[]{this})).intValue() : AdcConfigManager.a.f(80, "upr_device_score_limit"))) {
                    return false;
                }
            }
            return true;
        }
    }

    public a() {
        C0117a c0117a = new C0117a();
        m mVar = m.a;
        c0117a.a = mVar.a();
        c0117a.b = mVar.b();
        this.a = c0117a;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final void a(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287128054")) {
            iSurgeon.surgeon$dispatch("-1287128054", new Object[]{this, bVar});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.contains(bVar)) {
            return;
        }
        bVar.f(this.a);
        arrayList.add(bVar);
    }

    public final void b(@NotNull dr.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278983610")) {
            iSurgeon.surgeon$dispatch("-1278983610", new Object[]{this, eVar});
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.contains(eVar)) {
            return;
        }
        arrayList.add(eVar);
    }

    @NotNull
    public final f c(@NotNull Uri uri, @Nullable JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124079146")) {
            return (f) iSurgeon.surgeon$dispatch("1124079146", new Object[]{this, uri, jSONObject});
        }
        i.f(uri, "uri");
        f fVar = new f();
        fVar.a = uri;
        fVar.b = uri;
        try {
            for (b bVar : this.b) {
                Uri uriC = fVar.c();
                g gVarE = bVar.e(uri);
                if ((gVarE != null ? gVarE.a() : null) != null) {
                    fVar.g(gVarE.a());
                    String str = '[' + bVar.a() + ']';
                    Uri uriA = gVarE.a();
                    boolean zB = gVarE.b();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1373203567")) {
                        iSurgeon2.surgeon$dispatch("1373203567", new Object[]{this, str, uriC, uriA, "ssr/csr", Boolean.valueOf(zB)});
                    } else {
                        er.c.a.d(this, str, uriC, uriA, "ssr/csr", zB);
                    }
                    if (gVarE.b()) {
                        fVar.f(gVarE.c());
                        fVar.e(gVarE.d());
                        break;
                    }
                } else {
                    e("ssr/csr", '[' + bVar.a() + "] not execute");
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d("ADCRenderDispatcher", String.valueOf(th2));
        }
        return fVar;
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968094007")) {
            iSurgeon.surgeon$dispatch("968094007", new Object[]{this, str, str2});
        } else {
            er.c.a.a(this, str, str2);
        }
    }

    public final void e(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213401302")) {
            iSurgeon.surgeon$dispatch("-1213401302", new Object[]{this, str, str2});
        } else {
            er.c.a.c(this, str, str2);
        }
    }

    @NotNull
    public final dr.g f(@NotNull dr.g gVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921853727")) {
            return (dr.g) iSurgeon.surgeon$dispatch("1921853727", new Object[]{this, gVar});
        }
        for (dr.e eVar : this.c) {
            try {
                Uri uriD = eVar.d(gVar);
                if (uriD != null) {
                    String str = '[' + eVar.b() + ']';
                    Uri uriE = gVar.e();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1373203567")) {
                        iSurgeon2.surgeon$dispatch("1373203567", new Object[]{this, str, uriE, uriD, "url-query", Boolean.FALSE});
                    } else {
                        er.c.a.d(this, str, uriE, uriD, "url-query", false);
                    }
                    try {
                        gVar.q(uriD);
                    } catch (Throwable th) {
                        th = th;
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    e("url-query", '[' + eVar.b() + "] not execute");
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                th = th2;
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                d("ADCRenderDispatcher", eVar.b() + " + " + th3);
                com.aliexpress.adc.monitor.i iVar = com.aliexpress.adc.monitor.i.a;
                StringBuilder sb = new StringBuilder("ADCRenderDispatcher_");
                sb.append(eVar.b());
                iVar.b(sb.toString(), th3);
            }
        }
        return gVar;
    }
}
