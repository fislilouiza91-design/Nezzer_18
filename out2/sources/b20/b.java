package b20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.srp.share.usecase.SearchListParamsUseCase$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> b = r.g(new String[]{"q", "osf"});

    @NotNull
    public static final Set<String> c = o.A(new String[]{"prePageExposureProducts", "prePageClickProducts", "prePageP4pProducts"});

    @NotNull
    public final l<String, Map<String, String>> a;

    public b() {
        this(null);
    }

    @NotNull
    public final Map<String, String> a(@NotNull nz.b bVar, int i, @NotNull Map<String, String> map, @NotNull Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954502944")) {
            return (Map) iSurgeon.surgeon$dispatch("1954502944", new Object[]{this, bVar, Integer.valueOf(i), map, map2});
        }
        i.f(bVar, ManifestProperty.FetchType.CONFIG);
        i.f(map, "overrideParams");
        i.f(map2, "accumulatedParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ISurgeon iSurgeon2 = $surgeonFlag;
        linkedHashMap.putAll((Map) this.a.invoke(InstrumentAPI.support(iSurgeon2, "-1486803740") ? (String) iSurgeon2.surgeon$dispatch("-1486803740", new Object[]{this, bVar, map}) : j.a.c(i0.m(bVar.d(), map))));
        linkedHashMap.putAll(bVar.d());
        for (Map.Entry<String, String> entry : c(bVar, map).entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value.length() > 0) {
                linkedHashMap.put(key, value);
            }
        }
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map2);
        linkedHashMap.put("page", String.valueOf(i));
        linkedHashMap.put("n", String.valueOf(bVar.g()));
        linkedHashMap.put("srcSence", bVar.i());
        return linkedHashMap;
    }

    @NotNull
    public final Map b(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214320383")) {
            return (Map) iSurgeon.surgeon$dispatch("214320383", new Object[]{this, linkedHashMap});
        }
        i.f(linkedHashMap, "params");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!c.contains((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    public final Map<String, String> c(nz.b bVar, Map<String, String> map) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995921262")) {
            return (Map) iSurgeon.surgeon$dispatch("1995921262", new Object[]{this, bVar, map});
        }
        String strH = map.get("q");
        if (strH == null) {
            strH = bVar.h();
        } else {
            if (strH.length() <= 0) {
                strH = null;
            }
            if (strH == null) {
                strH = bVar.h();
            }
        }
        Pair pair = new Pair("q", strH);
        String str = map.get("osf");
        if (str == null) {
            strE = bVar.e();
        } else {
            strE = str.length() > 0 ? str : null;
            if (strE == null) {
                strE = bVar.e();
            }
        }
        return i0.i(new Pair[]{pair, new Pair("osf", strE)});
    }

    @NotNull
    public final List<String> d(@NotNull nz.b bVar, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596852097")) {
            return (List) iSurgeon.surgeon$dispatch("-1596852097", new Object[]{this, bVar, map});
        }
        i.f(bVar, ManifestProperty.FetchType.CONFIG);
        i.f(map, "overrideParams");
        Map<String, String> mapC = c(bVar, map);
        List<String> list = b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = mapC.get((String) obj);
            if (str == null || str.length() == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final a e(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225256592")) {
            return (a) iSurgeon.surgeon$dispatch("225256592", new Object[]{this, map});
        }
        i.f(map, "params");
        String str = map.get("q");
        String string = str != null ? w.X(str).toString() : null;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() == 0) {
            return null;
        }
        String str3 = map.get("sellerId");
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        String str4 = map.get("osf");
        if (str4 != null) {
            str2 = str4;
        }
        return new a(string, str3, str2);
    }

    public b(Object obj) {
        this.a = new SearchListParamsUseCase$1(j.a);
    }
}
