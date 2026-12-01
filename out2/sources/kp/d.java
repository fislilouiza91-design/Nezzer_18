package kp;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.DataPrefetchApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.monitor.g;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import cr.e;
import cr.f;
import cr.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, cr.a> a = new ConcurrentHashMap<>();

    @NotNull
    public final CopyOnWriteArraySet<String> b = new CopyOnWriteArraySet<>();

    @NotNull
    public final ConcurrentHashMap<String, List<f>> c = new ConcurrentHashMap<>();

    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    public static void f(Uri uri, d dVar, String str, Long l) {
        h hVar;
        JSONArray jSONArrayD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360780484")) {
            iSurgeon.surgeon$dispatch("1360780484", new Object[]{uri, dVar, str, l});
            return;
        }
        i.f(uri, "$uri");
        i.f(dVar, "this$0");
        i.f(str, "$manifestUrl");
        ManifestModel manifestModelH = ManifestManager.c.b().h(uri);
        if (manifestModelH == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "890088652")) {
            hVar = (h) iSurgeon2.surgeon$dispatch("890088652", new Object[]{dVar, manifestModelH, uri});
        } else {
            h hVar2 = new h(ir.c.a().d().a(uri, new JSONObject(gp.a.a.a()), manifestModelH.customDataSource));
            JSONArray jSONArray = manifestModelH.customDataSource;
            if (jSONArray != null && !jSONArray.isEmpty()) {
                for (Object obj : manifestModelH.customDataSource) {
                    if (obj instanceof JSONObject) {
                        hVar2.a(((JSONObject) obj).getString("key"));
                    }
                }
            }
            hVar = hVar2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-312358947")) {
            jSONArrayD = (JSONArray) iSurgeon3.surgeon$dispatch("-312358947", new Object[]{dVar, manifestModelH, hVar});
        } else {
            JSONArray realDataPrefetches = manifestModelH.getFirstPage().getRealDataPrefetches();
            JSONArray jSONArrayD2 = realDataPrefetches != null ? hVar.d(realDataPrefetches) : null;
            if (jSONArrayD2 == null) {
                JSON json = manifestModelH.dataPrefetch;
                if (json instanceof JSONArray) {
                    i.d(json, "null cannot be cast to non-null type com.alibaba.fastjson.JSONArray");
                    jSONArrayD = hVar.d((JSONArray) json);
                } else {
                    jSONArrayD = jSONArrayD2;
                }
            } else {
                jSONArrayD = jSONArrayD2;
            }
        }
        if (jSONArrayD == null) {
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("isManualPrefetch", "true", "manifestUrl", str);
        int size = jSONArrayD.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject = jSONArrayD.getJSONObject(i);
            if (jSONObject != null) {
                g.c.f(str, "start");
                dVar.j(jSONObject, l, mapA);
            }
        }
    }

    public static final void g(d dVar, String str) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828334826")) {
            iSurgeon.surgeon$dispatch("-828334826", new Object[]{dVar, str});
            return;
        }
        List<f> listRemove = dVar.c.remove(str);
        if (listRemove == null) {
            return;
        }
        Iterator<f> it = listRemove.iterator();
        while (it.hasNext()) {
            it.next().b(ADCErrorType.NETWORK_ERROR);
        }
    }

    public static final void h(d dVar, String str, cr.a aVar) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960345476")) {
            iSurgeon.surgeon$dispatch("1960345476", new Object[]{dVar, str, aVar});
            return;
        }
        com.aliexpress.adc.utils.d.f("get pending callback " + str);
        List<f> listRemove = dVar.c.remove(str);
        if (listRemove == null) {
            return;
        }
        dVar.a.remove(str);
        Iterator<f> it = listRemove.iterator();
        while (it.hasNext()) {
            it.next().a(aVar);
        }
        com.aliexpress.adc.utils.d.f("fire callback " + str);
    }

    @Override // cr.e
    public final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1209846360") ? ((Boolean) iSurgeon.surgeon$dispatch("-1209846360", new Object[]{this, str})).booleanValue() : this.b.contains(str);
    }

    @Override // cr.e
    public final void b(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470997461")) {
            iSurgeon.surgeon$dispatch("1470997461", new Object[]{this, jSONArray, null});
            return;
        }
        if (i()) {
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    j(jSONObject, null, null);
                }
            }
        }
    }

    @Override // cr.e
    public final void c(@Nullable final Long l, @NotNull final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2039731977")) {
            iSurgeon.surgeon$dispatch("-2039731977", new Object[]{this, str, l});
            return;
        }
        i.f(str, "manifestUrl");
        if (i()) {
            final Uri uriB = x.b(str);
            if (er.a.q(uriB)) {
                TaskUtil.f(new Runnable() { // from class: kp.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.f(uriB, this, str, l);
                    }
                }, DataPrefetchApi.NAME);
            }
        }
    }

    @Override // cr.e
    public final void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126164593")) {
            iSurgeon.surgeon$dispatch("-126164593", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Override // cr.e
    public final boolean containsKey(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046419029")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2046419029", new Object[]{this, str})).booleanValue();
        }
        cr.a aVar = this.a.get(str);
        return (aVar == null || aVar.f()) ? false : true;
    }

    @Override // cr.e
    public final void d(@NotNull String str, @NotNull DataPrefetchApi.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508667910")) {
            iSurgeon.surgeon$dispatch("-508667910", new Object[]{this, str, bVar});
            return;
        }
        if (!a(str) && containsKey(str)) {
            cr.a aVarE = e(str);
            if (aVarE != null) {
                bVar.a(aVarE);
                return;
            } else {
                bVar.b(ADCErrorType.NETWORK_ERROR);
                return;
            }
        }
        ConcurrentHashMap<String, List<f>> concurrentHashMap = this.c;
        List<f> arrayList = concurrentHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        com.aliexpress.adc.utils.d.f("add pending callback ".concat(str));
        arrayList.add(bVar);
        concurrentHashMap.put(str, arrayList);
    }

    @Override // cr.e
    @Nullable
    public final cr.a e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974896318")) {
            return (cr.a) iSurgeon.surgeon$dispatch("974896318", new Object[]{this, str});
        }
        cr.a aVarRemove = this.a.remove(str);
        if (aVarRemove == null || aVarRemove.f()) {
            return null;
        }
        return aVarRemove;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "925344067") ? ((Boolean) iSurgeon.surgeon$dispatch("925344067", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_data_prefetches_v2", true);
    }

    public final void j(JSONObject jSONObject, Long l, HashMap map) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1833767471")) {
            iSurgeon.surgeon$dispatch("-1833767471", new Object[]{this, jSONObject, l, map});
            return;
        }
        if (i()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1582621663")) {
                string = (String) iSurgeon2.surgeon$dispatch("-1582621663", new Object[]{this, jSONObject});
            } else {
                string = jSONObject.getString("key");
                if (TextUtils.isEmpty(string)) {
                    string = InitSecurityBridge.BLANK_STRING;
                } else {
                    i.e(string, "prefetchKey");
                }
            }
            String str = string;
            CopyOnWriteArraySet<String> copyOnWriteArraySet = this.b;
            if (copyOnWriteArraySet.contains(str) || this.a.containsKey(str)) {
                com.aliexpress.adc.utils.d.f("data prefetch with key = " + str + " has been send.");
                return;
            }
            com.aliexpress.adc.utils.d.f("real start request " + str);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("prefetchKey", str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            copyOnWriteArraySet.add(str);
            new zq.c().b(jSONObject, new b(str, jCurrentTimeMillis, this, l, map), new c(this, str));
        }
    }
}
