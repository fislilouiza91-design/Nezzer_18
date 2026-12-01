package ur;

import android.annotation.SuppressLint;
import android.net.Uri;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.h;
import anetwork.channel.k;
import com.alibaba.aliexpresshd.home.ui.s;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends y3.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: ur.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nAdcNetworkProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcNetworkProxy.kt\ncom/aliexpress/adc/ssr/net/AdcNetworkProxy$MonitorCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
    public static final class C0219a implements g0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g0.c a;

        @NotNull
        public final String b;

        public C0219a(@NotNull g0.c cVar, @NotNull String str) {
            this.a = cVar;
            this.b = str;
        }

        public static void a(C0219a c0219a, Map map) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954397112")) {
                iSurgeon.surgeon$dispatch("1954397112", new Object[]{c0219a, map});
                return;
            }
            i.f(c0219a, "this$0");
            String str = c0219a.b;
            try {
                Uri uri = Uri.parse(str);
                i.e(uri, "parse(url)");
                obj = Result.constructor-impl(er.a.m(uri));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = InitSecurityBridge.BLANK_STRING;
            }
            com.aliexpress.adc.monitor.g.c.c(str, (String) obj, com.aliexpress.adc.ssr.chunk.b.d.c("eagleeye-traceid", map), false);
        }

        public final void onDataReceived(@Nullable h hVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2011386895")) {
                iSurgeon.surgeon$dispatch("-2011386895", new Object[]{this, hVar, obj});
            } else {
                this.a.onDataReceived(hVar, obj);
            }
        }

        public final void onFinished(@Nullable anetwork.channel.g gVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "642862750")) {
                iSurgeon.surgeon$dispatch("642862750", new Object[]{this, gVar, obj});
            } else {
                this.a.onFinished(gVar, obj);
            }
        }

        @SuppressLint({"UseKtx"})
        public final boolean onResponseCode(int i, @Nullable Map<String, List<String>> map, @Nullable Object obj) {
            int i2 = 4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "414623656")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("414623656", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
            }
            boolean zR = i == 404;
            if (!zR && i == 302) {
                zR = er.a.r(com.aliexpress.adc.ssr.chunk.b.d.a(map));
            }
            if (zR) {
                TaskUtil.h(new com.aliexpress.adc.prefetch.html.d(this, map, i2), "report404Page");
            }
            return this.a.onResponseCode(i, map, obj);
        }
    }

    @SourceDebugExtension({"SMAP\nAdcNetworkProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcNetworkProxy.kt\ncom/aliexpress/adc/ssr/net/AdcNetworkProxy$RecorderCallback\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n442#2:147\n392#2:148\n1238#3,4:149\n*S KotlinDebug\n*F\n+ 1 AdcNetworkProxy.kt\ncom/aliexpress/adc/ssr/net/AdcNetworkProxy$RecorderCallback\n*L\n114#1:147\n114#1:148\n114#1:149,4\n*E\n"})
    public static final class b implements g0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g0.c a;

        @NotNull
        public final String b;

        @Nullable
        public final String c;

        @NotNull
        public final l.b d;
        public int e;

        @Nullable
        public Map<String, List<String>> f;

        public b(@NotNull g0.c cVar, @NotNull String str, @Nullable String str2) {
            this.a = cVar;
            this.b = str;
            this.c = str2;
            l.b bVar = new l.b();
            this.d = bVar;
            l.b bVarF = bVar.f("loadImageOrigin");
            if (bVarF != null) {
                bVarF.a(str, DialogData.ActionBtn.ACTION_URL);
            }
        }

        public static void a(b bVar, DefaultFinishEvent defaultFinishEvent) {
            LinkedHashMap linkedHashMap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-538675705")) {
                iSurgeon.surgeon$dispatch("-538675705", new Object[]{bVar, defaultFinishEvent});
                return;
            }
            i.f(bVar, "this$0");
            Map<String, List<String>> map = bVar.f;
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map.size()));
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap2.put(entry.getKey(), !((Collection) entry.getValue()).isEmpty() ? (String) ((List) entry.getValue()).get(0) : InitSecurityBridge.BLANK_STRING);
                }
                linkedHashMap = i0.s(linkedHashMap2);
            } else {
                linkedHashMap = new LinkedHashMap();
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            linkedHashMap3.put("Referer", bVar.c);
            linkedHashMap3.put("size", String.valueOf(bVar.e));
            linkedHashMap3.put("cacheType", ManifestProperty.FetchType.NETWORK);
            if (defaultFinishEvent != null) {
                linkedHashMap3.put("httpCode", String.valueOf(defaultFinishEvent.getHttpCode()));
                linkedHashMap3.put("desc", defaultFinishEvent.getDesc());
            }
            int httpCode = defaultFinishEvent != null ? defaultFinishEvent.getHttpCode() : 0;
            boolean z = bVar.e > 0 && httpCode >= 200 && httpCode < 300;
            tr.a aVar = tr.a.a;
            String str = bVar.b;
            aVar.b(str, str, false, z, linkedHashMap3);
        }

        public final void onDataReceived(@Nullable h hVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-143709007")) {
                iSurgeon.surgeon$dispatch("-143709007", new Object[]{this, hVar, obj});
            } else {
                this.e = hVar != null ? hVar.getTotal() : 0;
                this.a.onDataReceived(hVar, obj);
            }
        }

        public final void onFinished(@Nullable anetwork.channel.g gVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "583229278")) {
                iSurgeon.surgeon$dispatch("583229278", new Object[]{this, gVar, obj});
                return;
            }
            tr.a.a.d(new s(this, (DefaultFinishEvent) gVar, 1));
            this.a.onFinished(gVar, obj);
            this.d.d();
        }

        public final boolean onResponseCode(int i, @Nullable Map<String, List<String>> map, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1704488680")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1704488680", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
            }
            this.f = map;
            this.d.g("onResourceReady");
            return this.a.onResponseCode(i, map, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    @NotNull
    public final Future a(@Nullable k kVar, @Nullable Object obj, @Nullable anetwork.channel.i iVar) {
        boolean zBooleanValue;
        Object next;
        boolean zBooleanValue2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340211165")) {
            return (Future) iSurgeon.surgeon$dispatch("-340211165", new Object[]{this, kVar, obj, null, iVar});
        }
        if (kVar != null && (iVar instanceof android.taobao.windvane.extra.uc.a.b)) {
            android.taobao.windvane.extra.uc.a.b bVar = (android.taobao.windvane.extra.uc.a.b) iVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "699337152")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("699337152", new Object[]{this, bVar})).booleanValue();
            } else {
                zBooleanValue = bVar.b() && AdcConfigManager.a.e("enable_network_monitor", true);
            }
            if (zBooleanValue) {
                String strJ = kVar.j();
                i.e(strJ, "request.urlString");
                return super/*anetwork.channel.aidl.adapter.b*/.a(kVar, obj, new C0219a((g0.c) iVar, strJ));
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1579303462")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1579303462", new Object[]{this, kVar})).booleanValue();
            } else if (tr.f.d()) {
                String strJ2 = kVar.j();
                i.e(strJ2, "request.urlString");
                if (!tr.f.c(strJ2)) {
                    zBooleanValue2 = false;
                }
            } else {
                zBooleanValue2 = false;
            }
            if (zBooleanValue2) {
                tr.a.a.c(kVar.j());
                kVar.addHeader("Pragma", "akamai-x-cache-on, akamai-x-cache-remote-on");
                List headers = kVar.getHeaders();
                i.e(headers, "request.headers");
                Iterator it = headers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(((anetwork.channel.a) next).getName(), "Referer"));
                anetwork.channel.a aVar = (anetwork.channel.a) next;
                String value = aVar != null ? aVar.getValue() : null;
                String strJ3 = kVar.j();
                i.e(strJ3, "request.urlString");
                return super/*anetwork.channel.aidl.adapter.b*/.a(kVar, obj, new b((g0.c) iVar, strJ3, value));
            }
        }
        return super/*anetwork.channel.aidl.adapter.b*/.a(kVar, obj, iVar);
    }
}
