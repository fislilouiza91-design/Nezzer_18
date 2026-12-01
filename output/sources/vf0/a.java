package vf0;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.android.abtest.internal.bucketing.DefaultVariationSet;
import com.aliexpress.android.abtest.v2.e;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.framework.antiseptic.aeabtest.RollbackManager;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DefaultVariationSet f71458a = new DefaultVariationSet();

    /* JADX INFO: renamed from: vf0.a$a, reason: collision with other inner class name */
    public static class C1015a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f71459a = new a();
    }

    public static a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1103457515") ? (a) iSurgeon.surgeon$dispatch("1103457515", new Object[0]) : C1015a.f71459a;
    }

    @Override // vf0.c
    @Nullable
    public final VariationSet a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250602722")) {
            return (VariationSet) iSurgeon.surgeon$dispatch("1250602722", new Object[]{this, "page@3", str, null, null});
        }
        try {
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("activate(-component-module-attributes-pageObject)");
            HashMap map = new HashMap();
            if (map.get("Country") == null) {
                map.put("Country", g());
            }
            if (map.get("Language") == null) {
                map.put("Language ", f());
            }
            if (map.get("Currency") == null) {
                map.put("Currency", e());
            }
            VariationSet variationSetC = e.c("page@3", str, map);
            TimeTracer.b(timeRecordA);
            return variationSetC;
        } catch (Exception e12) {
            l.d("a", e12, new Object[0]);
            HashMap map2 = new HashMap();
            map2.put("message", e12.getMessage());
            i("a".concat("_activate_2"), map2);
            return f71458a;
        }
    }

    @Override // vf0.c
    @Nullable
    public final VariationSet b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736256209")) {
            return (VariationSet) iSurgeon.surgeon$dispatch("-736256209", new Object[]{this, str, str2});
        }
        try {
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("activate(-component-module)");
            HashMap map = new HashMap();
            map.put("Country", g());
            map.put("Language ", f());
            map.put("Currency", e());
            VariationSet variationSetC = e.c(str, str2, map);
            TimeTracer.b(timeRecordA);
            return variationSetC;
        } catch (Exception e12) {
            l.d("a", e12, new Object[0]);
            HashMap map2 = new HashMap();
            map2.put("message", e12.getMessage());
            i("a".concat("_activate_1"), map2);
            return f71458a;
        }
    }

    @Override // vf0.c
    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96011917")) {
            iSurgeon.surgeon$dispatch("96011917", new Object[]{this, str});
            return;
        }
        try {
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("activateServer");
            if (RollbackManager.f27401e.d()) {
                e.d(str);
            }
            TimeTracer.b(timeRecordA);
        } catch (Exception e12) {
            l.d("a", e12, new Object[0]);
            HashMap map = new HashMap();
            map.put("message", e12.getMessage());
            i("a".concat("_activateServer_1"), map);
        }
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197224464")) {
            return (String) iSurgeon.surgeon$dispatch("197224464", new Object[]{this});
        }
        za0.e eVar = (za0.e) k.d(za0.e.class);
        return eVar != null ? eVar.getAppCurrencyCode() : "";
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "554705994")) {
            return (String) iSurgeon.surgeon$dispatch("554705994", new Object[]{this});
        }
        za0.e eVar = (za0.e) k.d(za0.e.class);
        return eVar != null ? eVar.getAppLanguage() : "";
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349324972")) {
            return (String) iSurgeon.surgeon$dispatch("-349324972", new Object[]{this});
        }
        za0.e eVar = (za0.e) k.d(za0.e.class);
        return eVar != null ? eVar.getCountryCode() : "";
    }

    public final void i(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241817038")) {
            iSurgeon.surgeon$dispatch("1241817038", new Object[]{this, str, map});
            return;
        }
        wf0.b bVar = (wf0.b) k.d(wf0.b.class);
        if (bVar != null) {
            bVar.a(str, map);
        }
    }
}
