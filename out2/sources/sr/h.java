package sr;

import androidx.core.app.a0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.s;
import okhttp3.x;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCdnStreamSsrPrefetch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CdnStreamSsrPrefetch.kt\ncom/aliexpress/adc/ssr/CdnStreamSsrPrefetch\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,191:1\n1#2:192\n215#3,2:193\n215#3,2:195\n215#3,2:197\n*S KotlinDebug\n*F\n+ 1 CdnStreamSsrPrefetch.kt\ncom/aliexpress/adc/ssr/CdnStreamSsrPrefetch\n*L\n159#1:193,2\n162#1:195,2\n166#1:197,2\n*E\n"})
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @Nullable
    public static x b;

    @NotNull
    public static final ConcurrentHashMap<String, String> c;

    static {
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        c = concurrentHashMap;
        try {
            String strB = wa0.a.b();
            kotlin.jvm.internal.i.e(strB, "getTTID()");
            concurrentHashMap.put("x-ttid", strB);
            concurrentHashMap.put("x-app-ver", wa0.b.c() + '.' + wa0.b.b());
            String strC = ne.a.c(com.aidc.immortal.a.a);
            kotlin.jvm.internal.i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            concurrentHashMap.put("x-utdid", strC);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void a(long j, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685835297")) {
            iSurgeon.surgeon$dispatch("685835297", new Object[]{str, Long.valueOf(j), str2});
        } else {
            kotlin.jvm.internal.i.f(str, "$url");
            or.c.a.e(str, -1, -1, (int) j, str2, "adc-html-prefetch", false);
        }
    }

    public static void b(d0 d0Var, String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322330702")) {
            iSurgeon.surgeon$dispatch("-322330702", new Object[]{d0Var, str, Long.valueOf(j)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        com.aliexpress.adc.ssr.chunk.b.a aVar = com.aliexpress.adc.ssr.chunk.b.d;
        s sVar = d0Var.g;
        String strB = aVar.b("x-cache", sVar.h());
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (strB == null) {
            strB = InitSecurityBridge.BLANK_STRING;
        }
        String strB2 = aVar.b("x-cache-remote", sVar.h());
        if (strB2 != null) {
            str2 = strB2;
        }
        boolean z = a0.c(strB, "this as java.lang.String).toLowerCase()", "hit", false) || a0.c(str2, "this as java.lang.String).toLowerCase()", "hit", false);
        String strValueOf = String.valueOf(d0Var.d);
        int i = d0Var.e;
        or.c.a.e(str, i, i, (int) j, strValueOf, "adc-html-prefetch", z);
    }

    public final y c(String str, Map<String, String> map) {
        Map map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883800591")) {
            return (y) iSurgeon.surgeon$dispatch("883800591", new Object[]{this, str, map});
        }
        y.a aVar = new y.a();
        aVar.g(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-313583842")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("-313583842", new Object[]{this, str});
        } else {
            LinkedHashMap linkedHashMapC = d1.c("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*,image/avif;q=0.8");
            linkedHashMapC.put("user-agent", com.aliexpress.adc.prefetch.html.k.b());
            try {
                linkedHashMapC.putAll(ur.c.a.b(str));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            map2 = linkedHashMapC;
        }
        Iterator it = map2.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str4 != null) {
                str2 = str4;
            }
            aVar.a(str3, str2);
        }
        for (Map.Entry<String, String> entry2 : c.entrySet()) {
            aVar.a(entry2.getKey(), entry2.getValue());
        }
        if (map != null) {
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                String key = entry3.getKey();
                String value = entry3.getValue();
                if (value == null) {
                    value = InitSecurityBridge.BLANK_STRING;
                }
                aVar.a(key, value);
            }
        }
        if (com.aliexpress.adc.config.e.d.c("enable_add_debug_header", false)) {
            aVar.a("Pragma", "akamai-x-cache-on, akamai-x-cache-remote-on");
            aVar.a("X-Akamai-Debug", "ueTLrvMaXC4MW%q4&&4dcHsPF$9L6");
        }
        aVar.e(NetType.GET, (c0) null);
        return aVar.b();
    }

    public final x d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869037188")) {
            return (x) iSurgeon.surgeon$dispatch("-1869037188", new Object[]{this});
        }
        x xVar = b;
        if (xVar != null) {
            return xVar;
        }
        synchronized (h.class) {
            try {
                if (b == null) {
                    b = new OkHttpClient3Factory().d();
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4 A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7 A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100 A[Catch: all -> 0x0068, TryCatch #2 {all -> 0x0068, blocks: (B:18:0x005e, B:26:0x0075, B:28:0x00a2, B:30:0x00a6, B:32:0x00ac, B:36:0x00c9, B:37:0x00d0, B:39:0x00e4, B:44:0x0108, B:40:0x00f7, B:43:0x0100, B:33:0x00b9), top: B:61:0x005e, inners: #1 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(@NotNull final String str, @Nullable String str2, @NotNull com.aliexpress.adc.prefetch.html.c cVar) {
        char c2;
        char c3;
        Map<String, String> mapB;
        Object obj;
        final d0 d0VarExecute;
        final long jCurrentTimeMillis;
        ISurgeon iSurgeon;
        byte[] bArrF;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1522970619")) {
            iSurgeon2.surgeon$dispatch("1522970619", new Object[]{this, str, str2, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        com.aliexpress.adc.prefetch.html.b.a aVar = new com.aliexpress.adc.prefetch.html.b.a(0);
        x xVarD = d();
        if (xVarD == null) {
            com.aliexpress.adc.utils.d.h("client is null");
            cVar.a(aVar);
            return;
        }
        h hVar = a;
        if (str2 != null) {
            try {
                if (str2.length() == 0) {
                    c2 = 3;
                    c3 = 2;
                    mapB = null;
                } else {
                    c2 = 3;
                    c3 = 2;
                    try {
                        mapB = h0.b(new Pair("x-fcc-key", str2));
                    } catch (Throwable th) {
                        th = th;
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                }
                d0VarExecute = xVarD.a(hVar.c(str, mapB)).execute();
                com.aliexpress.adc.utils.d.m("CdnStreamSsrPrefetch", d0VarExecute.e + " -" + d0VarExecute.d);
                if (d0VarExecute.h()) {
                    e0 e0Var = d0VarExecute.h;
                    bArrF = e0Var != null ? e0Var.f() : null;
                    if (bArrF != null) {
                        aVar.g();
                        aVar.e(new String(bArrF, kotlin.text.d.b));
                        try {
                            aVar.f(d0VarExecute.g.h());
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                }
                cVar.a(aVar);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-360729965")) {
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    Object[] objArr = new Object[4];
                    objArr[0] = hVar;
                    objArr[1] = str;
                    objArr[c3] = lValueOf;
                    objArr[c2] = d0VarExecute;
                    iSurgeon.surgeon$dispatch("-360729965", objArr);
                } else if (!com.aliexpress.adc.config.e.d.c("enable_html_prefetch_monitor", true)) {
                    TaskUtil.j(new Runnable() { // from class: sr.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            h.b(d0VarExecute, str, jCurrentTimeMillis);
                        }
                    }, ManifestProperty.FetchType.DEFAULT);
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th3) {
                th = th3;
                c2 = 3;
                c3 = 2;
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            c2 = 3;
            c3 = 2;
            mapB = null;
            d0VarExecute = xVarD.a(hVar.c(str, mapB)).execute();
            com.aliexpress.adc.utils.d.m("CdnStreamSsrPrefetch", d0VarExecute.e + " -" + d0VarExecute.d);
            if (d0VarExecute.h()) {
                e0 e0Var2 = d0VarExecute.h;
                if (e0Var2 != null) {
                }
                if (bArrF != null) {
                    aVar.g();
                    aVar.e(new String(bArrF, kotlin.text.d.b));
                    aVar.f(d0VarExecute.g.h());
                    Result.constructor-impl(kotlin.l.a);
                }
            }
            cVar.a(aVar);
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-360729965")) {
                Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
                Object[] objArr2 = new Object[4];
                objArr2[0] = hVar;
                objArr2[1] = str;
                objArr2[c3] = lValueOf2;
                objArr2[c2] = d0VarExecute;
                iSurgeon.surgeon$dispatch("-360729965", objArr2);
            } else if (!com.aliexpress.adc.config.e.d.c("enable_html_prefetch_monitor", true)) {
                TaskUtil.j(new Runnable() { // from class: sr.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.b(d0VarExecute, str, jCurrentTimeMillis);
                    }
                }, ManifestProperty.FetchType.DEFAULT);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            com.aliexpress.adc.utils.d.i("CdnStreamSsrPrefetch", "error , e = " + th4);
            cVar.a(aVar);
            final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            final String strValueOf = String.valueOf(th4);
            hVar.getClass();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "872192057")) {
                if (com.aliexpress.adc.config.e.d.c("enable_html_prefetch_monitor", true)) {
                    TaskUtil.j(new Runnable() { // from class: sr.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str3 = strValueOf;
                            h.a(jCurrentTimeMillis3, str, str3);
                        }
                    }, ManifestProperty.FetchType.DEFAULT);
                    return;
                }
                return;
            }
            Long lValueOf3 = Long.valueOf(jCurrentTimeMillis3);
            Object[] objArr3 = new Object[4];
            objArr3[0] = hVar;
            objArr3[1] = str;
            objArr3[c3] = lValueOf3;
            objArr3[c2] = strValueOf;
            iSurgeon3.surgeon$dispatch("872192057", objArr3);
        }
    }

    @Nullable
    public final as.b f(@Nullable LinkedHashMap linkedHashMap, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764552700")) {
            return (as.b) iSurgeon.surgeon$dispatch("-1764552700", new Object[]{this, str, linkedHashMap});
        }
        x xVarD = d();
        if (xVarD != null) {
            try {
                d0 d0VarExecute = xVarD.a(c(str, linkedHashMap)).execute();
                if (d0VarExecute.h()) {
                    s sVar = d0VarExecute.g;
                    String strA = sVar.a("Content-Type");
                    if (strA == null) {
                        strA = null;
                    }
                    String str2 = "UTF-8";
                    if (strA != null) {
                        String strQ = w.Q(strA, "charset=");
                        if (strQ.length() != 0) {
                            str2 = strQ;
                        }
                    }
                    String str3 = str2;
                    e0 e0Var = d0VarExecute.h;
                    if (e0Var != null) {
                        InputStream inputStreamI0 = e0Var.n().i0();
                        if (com.aliexpress.adc.utils.j.a.f()) {
                            com.aliexpress.adc.utils.d.e("hit cdn " + JSON.toJSONString(sVar.toString()) + " url = " + str);
                        }
                        return new as.b("text/html", str3, d0VarExecute.e, InitSecurityBridge.BLANK_STRING, i0.p(sVar), inputStreamI0);
                    }
                }
            } catch (Throwable th) {
                Object obj = Result.constructor-impl(kotlin.g.a(th));
                return (as.b) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        return null;
    }
}
