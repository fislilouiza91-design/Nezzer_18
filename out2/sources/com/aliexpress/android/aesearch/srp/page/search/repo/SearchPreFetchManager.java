package com.aliexpress.android.aesearch.srp.page.search.repo;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo.CouponFloorFatigueRepoImpl;
import com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase;
import com.aliexpress.android.aesearch.srp.page.search.repo.SearchPreFetchManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import ky.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.c;
import z10.d;
import z10.l;
import z10.n;
import z10.o;
import z10.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchPreFetchManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final SearchPreFetchManager a = new SearchPreFetchManager();

    @Nullable
    public static volatile d b;

    @Nullable
    public static volatile c c;

    public static final class a implements p {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // z10.p
        public final void a(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull String str2, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-946672761")) {
                iSurgeon.surgeon$dispatch("-946672761", new Object[]{this, jSONObject, str, str2, obj});
                return;
            }
            i.f(jSONObject, AHEWrapperView.DATA);
            i.f(str2, "traceId");
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(b.a("PreFetch"));
                sb.append(": ");
                sb.append("prefetch onDataReceived, segmentId=" + str);
                System.out.println((Object) sb.toString());
            }
            this.a.a(new d.a.b(str, jSONObject, str2, obj));
        }

        @Override // z10.p
        public final void b(@NotNull z10.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1564889207")) {
                iSurgeon.surgeon$dispatch("1564889207", new Object[]{this, bVar});
                return;
            }
            i.f(bVar, "errorInfo");
            if (b.a.b()) {
                b.a("PreFetch");
                bVar.a();
                bVar.c();
            }
            this.a.a(new d.a.c(bVar));
        }

        @Override // z10.p
        public final void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1490509915")) {
                iSurgeon.surgeon$dispatch("1490509915", new Object[]{this});
                return;
            }
            if (b.a.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "PreFetch", ": prefetch onCompleted"));
            }
            this.a.a(d.a.C0247a.a);
        }
    }

    public static void a(c cVar, n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100260862")) {
            iSurgeon.surgeon$dispatch("-2100260862", new Object[]{cVar, nVar});
            return;
        }
        i.f(nVar, "result");
        boolean z = nVar instanceof n.b;
        if (b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b.a("PreFetch"));
            sb.append(": ");
            sb.append("prefetch normal onResult, success=" + z);
            System.out.println((Object) sb.toString());
        }
        cVar.c(nVar);
    }

    @JvmStatic
    public static final void d(@NotNull Bundle bundle) {
        String str;
        z10.i iVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227054577")) {
            iSurgeon.surgeon$dispatch("227054577", new Object[]{bundle});
            return;
        }
        i.f(bundle, "bundle");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1134959037")) {
            iSurgeon2.surgeon$dispatch("-1134959037", new Object[0]);
        } else {
            b = null;
            c = null;
        }
        px.a aVar = new px.a(new nx.a(), new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.page.search.repo.SearchPreFetchManager$prefetch$debugParamUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m594invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon3, "1024311250") ? (Boolean) iSurgeon3.surgeon$dispatch("1024311250", new Object[]{this}) : Boolean.valueOf(y51.c.b().a().isDebug());
            }
        });
        boolean zB = aVar.b();
        SearchPreFetchManager searchPreFetchManager = a;
        boolean z = !zB;
        searchPreFetchManager.getClass();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2066503821")) {
            iVarA = (z10.i) iSurgeon3.surgeon$dispatch("-2066503821", new Object[]{searchPreFetchManager, bundle, Boolean.valueOf(z), aVar});
        } else {
            Set<String> setKeySet = bundle.keySet();
            i.e(setKeySet, "bundle.keySet()");
            int iA = h0.a(s.m(setKeySet));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : setKeySet) {
                Object obj2 = bundle.get((String) obj);
                linkedHashMap.put(obj, obj2 != null ? obj2.toString() : null);
            }
            try {
                HashMap map = ke.i.e;
                str = map != null ? (String) map.get("TmUrl") : null;
            } catch (Throwable unused) {
            }
            iVarA = new com.aliexpress.android.aesearch.srp.page.a().d(null, str, null, linkedHashMap).a();
            iVarA.h("page", "1");
            UserBehaviorUseCase userBehaviorUseCase = new UserBehaviorUseCase();
            iVarA.e(userBehaviorUseCase.a());
            y10.a aVar2 = new y10.a();
            String strA = iVarA.a("q");
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            iVarA.e(aVar2.a(strA, userBehaviorUseCase.b()));
            if (!zB) {
                iVarA.h("isStream", "true");
            }
            for (Map.Entry<String, String> entry : aVar.a("999").entrySet()) {
                iVarA.h(entry.getKey(), entry.getValue());
            }
            c00.a aVar3 = new c00.a(new c00.b(new CouponFloorFatigueRepoImpl(), new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.page.search.repo.SearchPreFetchManager$buildDynamicParams$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "733224370")) {
                        return (String) iSurgeon4.surgeon$dispatch("733224370", new Object[]{this});
                    }
                    String str2 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
                    i.e(str2, "SimpleDateFormat(\"yyyyMM…Locale.US).format(Date())");
                    return str2;
                }
            }));
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1776210434")) {
                iSurgeon4.surgeon$dispatch("-1776210434", new Object[]{searchPreFetchManager, iVarA, aVar3});
            } else {
                iVarA.g("dayFloorFatigue");
                for (Map.Entry<String, String> entry2 : aVar3.a(true).entrySet()) {
                    iVarA.h(entry2.getKey(), entry2.getValue());
                }
            }
        }
        if (zB) {
            final c cVar = new c();
            c = cVar;
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "prefetch start (normal), q=", sb);
                sbA.append(iVarA.a("q"));
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            new l(0).a(iVarA, false, new o() { // from class: z10.k
                @Override // z10.o
                public final void a(n nVar) {
                    SearchPreFetchManager.a(cVar, nVar);
                }
            });
            return;
        }
        d dVar = new d();
        b = dVar;
        if (b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "prefetch start (stream), q=", sb2);
            sbA2.append(iVarA.a("q"));
            sb2.append(sbA2.toString());
            System.out.println((Object) sb2.toString());
        }
        new l(0).b(iVarA, false, new a(dVar));
    }

    public final boolean b(@NotNull o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503178814")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-503178814", new Object[]{this, oVar})).booleanValue();
        }
        c cVar = c;
        if (cVar == null) {
            if (b.a.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "PreFetch", ": consumeNormal: no entry"));
            }
            return false;
        }
        if (System.currentTimeMillis() - cVar.b() > 20000) {
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "consumeNormal: expired, age=", sb);
                sbA.append(System.currentTimeMillis() - cVar.b());
                sbA.append("ms");
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            c = null;
            return false;
        }
        c = null;
        if (b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "consumeNormal: hit, age=", sb2);
            sbA2.append(System.currentTimeMillis() - cVar.b());
            sbA2.append("ms");
            sb2.append(sbA2.toString());
            System.out.println((Object) sb2.toString());
        }
        cVar.a(oVar);
        return true;
    }

    public final boolean c(@NotNull p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651699224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("651699224", new Object[]{this, pVar})).booleanValue();
        }
        d dVar = b;
        if (dVar == null) {
            if (b.a.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "PreFetch", ": consumeStream: no entry"));
            }
            return false;
        }
        if (System.currentTimeMillis() - dVar.d() <= 20000) {
            b = null;
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "consumeStream: hit, age=", sb);
                sbA.append(System.currentTimeMillis() - dVar.d());
                sbA.append("ms");
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            dVar.c(pVar);
            return true;
        }
        if (b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("PreFetch", ": ", "consumeStream: expired, age=", sb2);
            sbA2.append(System.currentTimeMillis() - dVar.d());
            sbA2.append("ms");
            sb2.append(sbA2.toString());
            System.out.println((Object) sb2.toString());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1134959037")) {
            iSurgeon2.surgeon$dispatch("-1134959037", new Object[0]);
            return false;
        }
        b = null;
        c = null;
        return false;
    }
}
