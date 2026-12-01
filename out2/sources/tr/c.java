package tr;

import anetwork.channel.statist.StatisticData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcImageService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcImageService.kt\ncom/aliexpress/adc/ssr/image/AdcImageService$loadImage$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n442#2:104\n392#2:105\n1238#3,4:106\n*S KotlinDebug\n*F\n+ 1 AdcImageService.kt\ncom/aliexpress/adc/ssr/image/AdcImageService$loadImage$1\n*L\n55#1:104\n55#1:105\n55#1:106,4\n*E\n"})
public final class c extends te.d<se.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ f0.a.a b;
    public final /* synthetic */ d c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Triple<Integer, Integer, Integer> e;
    public final /* synthetic */ String f;

    public c(f0.a.a aVar, d dVar, String str, Triple triple, String str2) {
        this.b = aVar;
        this.c = dVar;
        this.d = str;
        this.e = triple;
        this.f = str2;
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417494186")) {
            iSurgeon.surgeon$dispatch("417494186", new Object[]{str, str2});
        } else {
            i.f(str, "$imageUrl");
            a.a.b(str, str, true, false, i0.k(new Pair[]{new Pair("Referer", str2)}));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    public static void e(se.a aVar, String str, Triple triple, String str2) {
        boolean z;
        LinkedHashMap linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594653434")) {
            iSurgeon.surgeon$dispatch("594653434", new Object[]{aVar, str, triple, str2});
            return;
        }
        i.f(str2, "$imageUrl");
        byte[] bArr = aVar.a;
        if (bArr == null) {
            z = false;
        } else if (!(bArr.length == 0)) {
            z = true;
        } else {
            z = false;
        }
        Map map = aVar.b;
        if (map != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                i.e(value, "it.value");
                linkedHashMap2.put(key, !((Collection) value).isEmpty() ? (String) ((List) entry.getValue()).get(0) : InitSecurityBridge.BLANK_STRING);
            }
            linkedHashMap = i0.s(linkedHashMap2);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        linkedHashMap3.put("Referer", str);
        byte[] bArr2 = aVar.a;
        linkedHashMap3.put("size", String.valueOf(bArr2 != null ? Integer.valueOf(bArr2.length) : null));
        linkedHashMap3.put("originWidth", String.valueOf(((Number) triple.getFirst()).intValue()));
        linkedHashMap3.put("originHeight", String.valueOf(((Number) triple.getSecond()).intValue()));
        linkedHashMap3.put("underScore", String.valueOf(((Number) triple.getThird()).intValue()));
        linkedHashMap3.put("hasDivider", w.u(str2, "/", false) ? "1" : "0");
        linkedHashMap3.put("httpCode", String.valueOf(Integer.valueOf(aVar.d)));
        linkedHashMap3.put("cacheType", aVar.e == 1 ? "disk" : ManifestProperty.FetchType.NETWORK);
        if (aVar.f != null) {
            linkedHashMap3.put("imageType", "image/" + aVar.f);
        }
        ef.b bVar = aVar.c;
        if (bVar != null) {
            long j = bVar.a;
            if (j > 0) {
                linkedHashMap3.put("time", String.valueOf(bVar.f - j));
                linkedHashMap3.put("ioTime", String.valueOf(bVar.e - bVar.d));
                linkedHashMap3.put("ttfb", String.valueOf(bVar.b - bVar.a));
                long j2 = bVar.e;
                linkedHashMap3.put("processTime", String.valueOf(j2 > 0 ? bVar.f - j2 : 0L));
                Throwable th = bVar.o;
                if (th != null) {
                    linkedHashMap3.put("throwable", th.toString());
                }
                StatisticData statisticData = bVar.k;
                if (statisticData != null) {
                    linkedHashMap3.put("statisticData", statisticData.toString());
                }
            }
        }
        a aVar2 = a.a;
        ef.b bVar2 = aVar.c;
        aVar2.b(bVar2 != null ? bVar2.n : null, str2, true, z, linkedHashMap3);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1076081221")) {
            iSurgeon.surgeon$dispatch("-1076081221", new Object[]{this});
            return;
        }
        this.b.b();
        if (this.c.b) {
            a.a.d(new com.aliexpress.android.moduleaisku.ui.view.e(this.f, this.d, 3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    public final void c(Object obj) {
        final se.a aVar = (se.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135704809")) {
            iSurgeon.surgeon$dispatch("135704809", new Object[]{this, aVar});
            return;
        }
        f0.a.a aVar2 = this.b;
        byte[] bArr = aVar.a;
        if (bArr == null) {
            aVar2.b();
        } else {
            if (!(bArr.length == 0)) {
                aVar2.d(aVar.d, aVar.b);
                aVar2.a(bArr, bArr.length);
                aVar2.c();
            } else {
                aVar2.b();
            }
        }
        if (this.c.b) {
            a aVar3 = a.a;
            final Triple<Integer, Integer, Integer> triple = this.e;
            final String str = this.f;
            final String str2 = this.d;
            aVar3.d(new Runnable() { // from class: tr.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.e(aVar, str2, triple, str);
                }
            });
        }
    }
}
