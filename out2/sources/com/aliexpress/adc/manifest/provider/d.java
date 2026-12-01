package com.aliexpress.adc.manifest.provider;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.j;
import com.aliexpress.module.navigation.ahe.m;
import com.aliexpress.module.navigation.ahe.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPresetManifestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresetManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/PresetManifestProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n215#2,2:182\n1855#3,2:184\n*S KotlinDebug\n*F\n+ 1 PresetManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/PresetManifestProvider\n*L\n91#1:182,2\n120#1:184,2\n*E\n"})
public final class d implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public ab0.c a;

    @Nullable
    public volatile JSONObject b;

    @NotNull
    public String c;

    public static void d(d dVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35187016")) {
            iSurgeon.surgeon$dispatch("-35187016", new Object[]{dVar, str});
            return;
        }
        i.f(dVar, "this$0");
        j.a aVar = j.a;
        i.e(str, "configValue");
        String strA = aVar.a(str);
        if (TextUtils.equals(strA, dVar.c)) {
            return;
        }
        dVar.c = strA;
        dVar.h(str, false, false);
        ab0.c cVar = dVar.a;
        if (cVar != null) {
            cVar.putString("pha_manifest_preset", str);
        }
    }

    public static void e(d dVar, String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584118210")) {
            iSurgeon.surgeon$dispatch("-1584118210", new Object[]{str, dVar});
            return;
        }
        i.f(dVar, "this$0");
        JSONObject object = JSON.parseObject(str);
        if (object != null) {
            dVar.b = object;
        } else {
            dVar.b = new JSONObject();
        }
        JSONObject jSONObject2 = dVar.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1159399469")) {
            iSurgeon2.surgeon$dispatch("-1159399469", new Object[]{dVar, jSONObject2});
            return;
        }
        if (jSONObject2 == null) {
            return;
        }
        for (Map.Entry entry : jSONObject2.entrySet()) {
            try {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("cached_resources")) != null) {
                    if (jSONObject.containsKey("js") && (jSONArray = jSONObject.getJSONArray("js")) != null) {
                        List<String> listG = dVar.g(jSONArray);
                        UprManager.a.f("prefetch js (" + str2 + ')', listG);
                    }
                    if (jSONObject.containsKey("css")) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("css");
                        i.e(jSONArray2, "cssPrefetchArray");
                        List<String> listG2 = dVar.g(jSONArray2);
                        UprManager.a.f("prefetch css (" + str2 + ')', listG2);
                    }
                    Result.constructor-impl(l.a);
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final boolean a(@NotNull Uri uri) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944233407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("944233407", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (this.b != null) {
            try {
                String strJ = er.a.a.j(uri);
                if (strJ != null && !TextUtils.isEmpty(strJ) && (jSONObject = this.b) != null && (jSONObject2 = jSONObject.getJSONObject(strJ)) != null && (jSONArray = jSONObject2.getJSONArray("pages")) != null && jSONArray.size() != 0) {
                    Object obj = jSONArray.get(0);
                    if (obj instanceof JSONObject) {
                        return !TextUtils.isEmpty(((JSONObject) obj).getString("document"));
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return false;
            }
        }
        return false;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final nq.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "99793441") ? (nq.a) iSurgeon.surgeon$dispatch("99793441", new Object[]{this}) : b.a.b(this);
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758908177")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1758908177", new Object[]{this, str});
        }
        i.f(str, "key");
        try {
            JSONObject jSONObjectF = f();
            Object obj = jSONObjectF != null ? jSONObjectF.get(str) : null;
            if (obj instanceof JSONObject) {
                return (JSONObject) obj;
            }
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final JSONObject f() {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477453128")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1477453128", new Object[]{this});
        }
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return jSONObject;
        }
        ab0.c cVar = this.a;
        if (cVar != null && (string = cVar.getString("pha_manifest_preset", null)) != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                h(string, true, true);
                com.aliexpress.adc.utils.d.h("[manifest] sync init cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.box-impl(obj);
        }
        return this.b;
    }

    public final List<String> g(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271661503")) {
            return (List) iSurgeon.surgeon$dispatch("-271661503", new Object[]{this, jSONArray});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : jSONArray) {
            try {
                if ((obj instanceof String) && !TextUtils.isEmpty((CharSequence) obj)) {
                    arrayList.add(obj);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return arrayList;
    }

    public final synchronized void h(String str, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848260611")) {
            iSurgeon.surgeon$dispatch("-1848260611", new Object[]{this, str, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (str == null) {
            this.b = new JSONObject();
        } else {
            Runnable mVar = new m(str, this, 2);
            if (z2) {
                mVar.run();
            } else if (z) {
                TaskUtil.a.g(mVar, "manifest#init");
            } else {
                TaskUtil.h(mVar, "manifest#update");
            }
        }
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final void init() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565908710")) {
            iSurgeon.surgeon$dispatch("-565908710", new Object[]{this});
            return;
        }
        ab0.c cVar = new ab0.c(com.aidc.immortal.a.a, "pha_manifest_preset");
        this.a = cVar;
        String string = cVar.getString("pha_manifest_preset", null);
        if (string != null) {
            try {
                com.aliexpress.service.utils.l.c("UPRManager", "manifest from init:".concat(string), new Object[0]);
                h(string, true, false);
                this.c = j.a.a(string);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.box-impl(obj);
        }
        zg0.a.e("pha_manifest_preset", new n(this));
    }
}
