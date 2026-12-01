package ds;

import android.webkit.URLUtil;
import as.f;
import as.g;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.o;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.kr.anc.tab.v;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import or.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDevToolInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevToolInterceptor.kt\ncom/aliexpress/adc/webview/impl/intercept/DevToolInterceptor\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,243:1\n107#2:244\n79#2,22:245\n215#3,2:267\n*S KotlinDebug\n*F\n+ 1 DevToolInterceptor.kt\ncom/aliexpress/adc/webview/impl/intercept/DevToolInterceptor\n*L\n91#1:244\n91#1:245,22\n121#1:267,2\n*E\n"})
public final class d implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public a a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final as.e a;

        @Nullable
        public final f b;
        public final long c;
        public final long d;

        public a(@Nullable as.e eVar, @Nullable f fVar, long j, long j2) {
            this.a = eVar;
            this.b = fVar;
            this.c = j;
            this.d = j2;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1524411796") ? ((Long) iSurgeon.surgeon$dispatch("1524411796", new Object[]{this})).longValue() : this.d;
        }

        @Nullable
        public final as.e b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1730017118") ? (as.e) iSurgeon.surgeon$dispatch("1730017118", new Object[]{this}) : this.a;
        }

        @Nullable
        public final f c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-622049536") ? (f) iSurgeon.surgeon$dispatch("-622049536", new Object[]{this}) : this.b;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-644928659") ? ((Long) iSurgeon.surgeon$dispatch("-644928659", new Object[]{this})).longValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-818741133")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-818741133", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "213662250")) {
                return ((Integer) iSurgeon.surgeon$dispatch("213662250", new Object[]{this})).intValue();
            }
            as.e eVar = this.a;
            int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
            f fVar = this.b;
            int iHashCode2 = fVar != null ? fVar.hashCode() : 0;
            long j = this.c;
            int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.d;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1500504858")) {
                return (String) iSurgeon.surgeon$dispatch("1500504858", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DevInfoItem(request=");
            sb.append(this.a);
            sb.append(", response=");
            sb.append(this.b);
            sb.append(", startTime=");
            sb.append(this.c);
            sb.append(", endTime=");
            return androidx.appcompat.view.menu.a.b(sb, this.d, ')');
        }
    }

    public static or.e c(JSONArray jSONArray, int i, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-749917510") ? (or.e) iSurgeon.surgeon$dispatch("-749917510", new Object[]{jSONArray, Integer.valueOf(i), str, map}) : h.b(jSONArray.getString(i), str, map);
    }

    public static or.e d(String str, as.e eVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597453056")) {
            return (or.e) iSurgeon.surgeon$dispatch("-1597453056", new Object[]{str, eVar, map});
        }
        i.f(eVar, "$request");
        return h.b(str, eVar.getMethod(), map);
    }

    public static void e(g gVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038929792")) {
            iSurgeon.surgeon$dispatch("2038929792", new Object[]{jSONObject, gVar});
        } else {
            i.f(gVar, "$view");
            gVar.evaluateJavaScript(o.a(jSONObject));
        }
    }

    @Override // ds.e
    public final void a(@NotNull g gVar, @NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627433406")) {
            iSurgeon.surgeon$dispatch("-627433406", new Object[]{this, gVar, str});
            return;
        }
        i.f(gVar, "view");
        a aVar = this.a;
        if (aVar != null) {
            try {
                lq.a aVarE = ir.c.a().e();
                if (aVarE != null && aVarE.f()) {
                    f(gVar, aVar);
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x028e  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:115:0x0301  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f  */
    /* JADX WARN: Code duplicated, block: B:123:0x032f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0347  */
    /* JADX WARN: Code duplicated, block: B:136:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x028c A[EDGE_INSN: B:141:0x028c->B:105:0x028c BREAK  A[LOOP:0: B:92:0x026b->B:142:0x026b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x020e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0223  */
    /* JADX WARN: Code duplicated, block: B:78:0x0226  */
    /* JADX WARN: Code duplicated, block: B:79:0x022b  */
    /* JADX WARN: Code duplicated, block: B:81:0x022e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0233  */
    /* JADX WARN: Code duplicated, block: B:89:0x0245  */
    /* JADX WARN: Code duplicated, block: B:91:0x025b  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x026f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0271  */
    /* JADX WARN: Code duplicated, block: B:98:0x027e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0280  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [as.f] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [as.b] */
    @Override // ds.e
    @Nullable
    public final f b(@NotNull g gVar, @NotNull final String str, @NotNull final as.e eVar) {
        lq.a aVarE;
        long j;
        ?? bVar;
        Object obj;
        Object obj2;
        Throwable th;
        or.e eVar2;
        List<String> list;
        byte[] bArrA;
        Map<String, List<String>> headers;
        ISurgeon iSurgeon;
        HashMap map;
        Map map2;
        String lowerCase;
        List<String> value;
        String strN;
        String str2;
        String str3;
        int length;
        int i;
        boolean z;
        int i2;
        boolean z2;
        Map<String, List<String>> headers2;
        Object obj3;
        Object obj4;
        String string;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-605416209")) {
            return (f) iSurgeon2.surgeon$dispatch("-605416209", new Object[]{this, gVar, str, eVar});
        }
        i.f(gVar, "view");
        i.f(eVar, "request");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon3, "473676093") ? ((Boolean) iSurgeon3.surgeon$dispatch("473676093", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_dev_tools", true) && (aVarE = ir.c.a().e()) != null && aVarE.f())) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Map<String, String> requestHeaders = eVar.getRequestHeaders();
        i.e(requestHeaders, "finalRequestHeaders");
        requestHeaders.put("user-agent", gVar.getUserAgentString());
        lq.a aVarE2 = ir.c.a().e();
        if (aVarE2 != null) {
            Map<String, JSONArray> mapE = aVarE2.e();
            i.e(mapE, "devToolsHandler.proxyMap");
            if (mapE.containsKey(str)) {
                final JSONArray jSONArray = mapE.get(str);
                final String method = eVar.getMethod();
                i.e(method, "request.method");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1538197945")) {
                    j = jCurrentTimeMillis;
                    obj3 = (f) iSurgeon4.surgeon$dispatch("1538197945", new Object[]{this, jSONArray, method, requestHeaders});
                } else if (jSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int size = jSONArray.size();
                    final int i3 = 0;
                    while (i3 < size) {
                        int i4 = size;
                        Future futureB = iq.c.b(new Callable() { // from class: ds.c
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return d.c(jSONArray, i3, method, requestHeaders);
                            }
                        });
                        i.e(futureB, "post(Callable {\n        …     )\n                })");
                        arrayList.add(futureB);
                        i3++;
                        size = i4;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                    }
                    j = jCurrentTimeMillis;
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1060067445")) {
                        string = (String) iSurgeon5.surgeon$dispatch("1060067445", new Object[]{this, arrayList, 3});
                    } else {
                        StringBuilder sb = new StringBuilder();
                        try {
                            int size2 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                int i6 = size2;
                                int i7 = i5;
                                or.e eVar3 = (or.e) ((Future) arrayList.get(i5)).get(3, TimeUnit.SECONDS);
                                if (eVar3 != null) {
                                    byte[] bArrA2 = eVar3.a();
                                    i.e(bArrA2, "response.byteData");
                                    Charset charset = StandardCharsets.UTF_8;
                                    i.e(charset, "UTF_8");
                                    sb.append(new String(bArrA2, charset));
                                }
                                i5 = i7 + 1;
                                size2 = i6;
                            }
                            obj4 = Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            obj4 = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        Throwable th3 = Result.exceptionOrNull-impl(obj4);
                        if (th3 != null) {
                            com.aliexpress.adc.utils.d.j("DevToolInterceptor", th3);
                        }
                        string = sb.toString();
                        i.e(string, "resBuilder.toString()");
                    }
                    Charset charset2 = StandardCharsets.UTF_8;
                    i.e(charset2, "UTF_8");
                    byte[] bytes = string.getBytes(charset2);
                    i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    as.b bVar2 = new as.b("text/javascript", charset2.toString(), new ByteArrayInputStream(bytes));
                    HashMap map3 = new HashMap();
                    map3.put("content-type", "application/javascript");
                    map3.put("Access-Control-Allow-Origin", "*");
                    bVar2.f(map3);
                    bVar2.g(200, "UnKnownState");
                    obj3 = bVar2;
                } else {
                    j = jCurrentTimeMillis;
                    obj3 = null;
                }
                bVar = obj3;
            }
            if (bVar == 0 && URLUtil.isNetworkUrl(str)) {
                Future futureB2 = iq.c.b(new Callable() { // from class: ds.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return d.d(str, eVar, requestHeaders);
                    }
                });
                i.e(futureB2, "post(Callable {\n        …         )\n            })");
                try {
                    obj = futureB2.get();
                    try {
                        obj2 = Result.constructor-impl(l.a);
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = Result.constructor-impl(kotlin.g.a(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                    obj = null;
                }
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    com.aliexpress.adc.utils.d.k(th);
                }
                eVar2 = (or.e) obj;
                if (eVar2 != null || (headers2 = eVar2.getHeaders()) == null) {
                    list = null;
                } else {
                    list = headers2.get("content-type");
                }
                if (eVar2 != null) {
                    bArrA = eVar2.a();
                } else {
                    bArrA = null;
                }
                if (eVar2 != null) {
                    headers = eVar2.getHeaders();
                } else {
                    headers = null;
                }
                if (obj != null && list != null && bArrA != null && headers != null) {
                    if (list.isEmpty()) {
                        bVar = new as.b(null, StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bArrA));
                    } else {
                        str2 = list.get(0);
                        i.e(str2, "mineTypes[0]");
                        if (w.u(str2, "html", false)) {
                            str3 = new String(bArrA, kotlin.text.d.b);
                            length = str3.length() - 1;
                            i = 0;
                            z = false;
                            while (i <= length) {
                                if (z) {
                                    i2 = length;
                                } else {
                                    i2 = i;
                                }
                                if (i.h(str3.charAt(i2), 32) <= 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z) {
                                    if (!z2) {
                                        break;
                                    }
                                    length--;
                                } else if (z2) {
                                    i++;
                                } else {
                                    z = true;
                                }
                            }
                            byte[] bytes2 = ah1.e.c(length, 1, i, str3).getBytes(kotlin.text.d.b);
                            i.e(bytes2, "this as java.lang.String).getBytes(charset)");
                            as.b bVar3 = new as.b("text/html", StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bytes2));
                            this.a = new a(eVar, bVar3, j, System.currentTimeMillis());
                            bVar = bVar3;
                        } else {
                            bVar = new as.b(null, StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bArrA));
                        }
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-403473947")) {
                        map2 = (Map) iSurgeon.surgeon$dispatch("-403473947", new Object[]{this, headers});
                    } else {
                        map = new HashMap();
                        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                            value = entry.getValue();
                            if (value != null || (strN = y.N(value, ", ", (String) null, (String) null, (kv1.l) null, 62)) == null) {
                                strN = InitSecurityBridge.BLANK_STRING;
                            }
                            map.put(entry.getKey(), strN);
                        }
                        if (!map.containsKey("Access-Control-Allow-Origin")) {
                            Locale locale = Locale.ROOT;
                            i.e(locale, "ROOT");
                            lowerCase = "Access-Control-Allow-Origin".toLowerCase(locale);
                            i.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                            if (!map.containsKey(lowerCase)) {
                                map.put("Access-Control-Allow-Origin", "*");
                            }
                        }
                        map2 = map;
                    }
                    bVar.f(map2);
                }
            }
            f(gVar, new a(eVar, bVar, j, System.currentTimeMillis()));
            return bVar;
        }
        j = jCurrentTimeMillis;
        bVar = 0;
        if (bVar == 0) {
            Future futureB3 = iq.c.b(new Callable() { // from class: ds.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return d.d(str, eVar, requestHeaders);
                }
            });
            i.e(futureB3, "post(Callable {\n        …         )\n            })");
            obj = futureB3.get();
            obj2 = Result.constructor-impl(l.a);
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                com.aliexpress.adc.utils.d.k(th);
            }
            eVar2 = (or.e) obj;
            if (eVar2 != null) {
                list = null;
            } else {
                list = null;
            }
            if (eVar2 != null) {
                bArrA = eVar2.a();
            } else {
                bArrA = null;
            }
            if (eVar2 != null) {
                headers = eVar2.getHeaders();
            } else {
                headers = null;
            }
            if (obj != null) {
                if (list.isEmpty()) {
                    str2 = list.get(0);
                    i.e(str2, "mineTypes[0]");
                    if (w.u(str2, "html", false)) {
                        str3 = new String(bArrA, kotlin.text.d.b);
                        length = str3.length() - 1;
                        i = 0;
                        z = false;
                        while (i <= length) {
                            if (z) {
                                i2 = i;
                            } else {
                                i2 = length;
                            }
                            if (i.h(str3.charAt(i2), 32) <= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z) {
                                if (!z2) {
                                    break;
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                z = true;
                            } else {
                                i++;
                            }
                        }
                        byte[] bytes3 = ah1.e.c(length, 1, i, str3).getBytes(kotlin.text.d.b);
                        i.e(bytes3, "this as java.lang.String).getBytes(charset)");
                        as.b bVar4 = new as.b("text/html", StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bytes3));
                        this.a = new a(eVar, bVar4, j, System.currentTimeMillis());
                        bVar = bVar4;
                    } else {
                        bVar = new as.b(null, StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bArrA));
                    }
                } else {
                    bVar = new as.b(null, StandardCharsets.UTF_8.toString(), new ByteArrayInputStream(bArrA));
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-403473947")) {
                    map2 = (Map) iSurgeon.surgeon$dispatch("-403473947", new Object[]{this, headers});
                } else {
                    map = new HashMap();
                    while (r0.hasNext()) {
                        value = entry.getValue();
                        if (value != null) {
                            strN = InitSecurityBridge.BLANK_STRING;
                        } else {
                            strN = InitSecurityBridge.BLANK_STRING;
                        }
                        map.put(entry.getKey(), strN);
                    }
                    if (!map.containsKey("Access-Control-Allow-Origin")) {
                        Locale locale2 = Locale.ROOT;
                        i.e(locale2, "ROOT");
                        lowerCase = "Access-Control-Allow-Origin".toLowerCase(locale2);
                        i.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        if (!map.containsKey(lowerCase)) {
                            map.put("Access-Control-Allow-Origin", "*");
                        }
                    }
                    map2 = map;
                }
                bVar.f(map2);
            }
        }
        f(gVar, new a(eVar, bVar, j, System.currentTimeMillis()));
        return bVar;
    }

    public final void f(g gVar, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033721416")) {
            iSurgeon.surgeon$dispatch("-1033721416", new Object[]{this, gVar, aVar});
            return;
        }
        as.e eVarB = aVar.b();
        f fVarC = aVar.c();
        if (eVarB == null || fVarC == null) {
            return;
        }
        String string = eVarB.getUrl().toString();
        i.e(string, "request.url.toString()");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("timestamp", Long.valueOf(aVar.d()));
        jSONObject2.put("type", "Document");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("method", eVarB.getMethod());
        jSONObject3.put(DialogData.ActionBtn.ACTION_URL, string);
        jSONObject3.put("headers", eVarB.getRequestHeaders());
        jSONObject2.put("request", jSONObject3);
        jSONObject.put("requestWillBeSent", jSONObject2);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("timestamp", Long.valueOf(aVar.a()));
        jSONObject4.put("type", "Document");
        JSONObject jSONObject5 = new JSONObject();
        Map<String, String> mapA = fVarC.a();
        jSONObject5.put(INoCaptchaComponent.status, Integer.valueOf(fVarC.getStatusCode()));
        jSONObject5.put(DialogData.ActionBtn.ACTION_URL, string);
        jSONObject5.put("headers", mapA);
        jSONObject4.put("response", jSONObject5);
        jSONObject.put("responseReceived", jSONObject4);
        TaskUtil.l(new v(jSONObject, gVar, 1));
    }
}
