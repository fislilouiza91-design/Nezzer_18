package com.aliexpress.adc.manifest;

import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.controller.AppController;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.manifest.provider.AdcManifestProvider;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.newloginandregister.view.c0;
import iq.c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ManifestManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public static final Object d = f.a(LazyThreadSafetyMode.NONE, new kv1.a<ManifestManager>() { // from class: com.aliexpress.adc.manifest.ManifestManager$Companion$INSTANCE$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ManifestManager m17invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1080168898") ? (ManifestManager) iSurgeon.surgeon$dispatch("-1080168898", new Object[]{this}) : new ManifestManager();
        }
    });

    @NotNull
    public final ConcurrentHashMap<Integer, Future<ManifestModel>> a = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<Integer, ManifestProperty> b = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final ManifestModel a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "829956161")) {
                return (ManifestModel) iSurgeon.surgeon$dispatch("829956161", new Object[]{ManifestManager.c, str});
            }
            Object object = null;
            try {
                object = JSON.parseObject(str, ManifestModel.class);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            return (ManifestModel) object;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final ManifestManager b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-151671340") ? (ManifestManager) iSurgeon.surgeon$dispatch("-151671340", new Object[]{this}) : (ManifestManager) ManifestManager.d.getValue();
        }

        @Nullable
        public final JSONObject c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1270105971")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-1270105971", new Object[]{this, str});
            }
            i.f(str, "key");
            try {
                JSONObject jSONObjectC = AdcManifestProvider.a.c(str);
                if (jSONObjectC == null) {
                    return null;
                }
                return JSON.parseObject(jSONObjectC.toJSONString());
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
    }

    public interface b {
        void a(@Nullable ManifestModel manifestModel);
    }

    public static void a(ManifestManager manifestManager, int i, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227892495")) {
            iSurgeon.surgeon$dispatch("-1227892495", new Object[]{manifestManager, Integer.valueOf(i), bVar});
            return;
        }
        i.f(manifestManager, "this$0");
        ManifestModel manifestModelG = manifestManager.g(i);
        if (manifestModelG == null) {
            manifestModelG = manifestManager.c(i);
        }
        manifestManager.b.remove(Integer.valueOf(i));
        bVar.a(manifestModelG);
    }

    public static void b(ManifestManager manifestManager, int i, AppController.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283933086")) {
            iSurgeon.surgeon$dispatch("-1283933086", new Object[]{manifestManager, Integer.valueOf(i), aVar});
            return;
        }
        i.f(manifestManager, "this$0");
        ManifestModel manifestModelG = manifestManager.g(i);
        if (manifestModelG == null) {
            manifestModelG = manifestManager.c(i);
        }
        manifestManager.b.remove(Integer.valueOf(i));
        aVar.a(manifestModelG);
    }

    public final ManifestModel c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192992111")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("1192992111", new Object[]{this, Integer.valueOf(i)});
        }
        try {
            ManifestProperty manifestProperty = this.b.get(Integer.valueOf(i));
            String str = manifestProperty != null ? manifestProperty.e : null;
            if (str == null) {
                return null;
            }
            Uri uri = Uri.parse(str);
            i.e(uri, "parse(url)");
            return d(uri);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final ManifestModel d(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621630029")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("-621630029", new Object[]{this, uri});
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String string = uri.toString();
            i.e(string, "uri.toString()");
            jSONObject.put(DialogData.ActionBtn.ACTION_URL, string);
            jSONObject.put("path", string);
            jSONObject.put("manifest_preset", Boolean.TRUE);
            jSONArray.add(jSONObject);
            jSONObject2.put("pages", jSONArray);
            String jSONString = jSONObject2.toJSONString();
            i.e(jSONString, "manifestRes");
            return a.a(jSONString);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final void e(int i, @NotNull String str, @NotNull AppController.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787122428")) {
            iSurgeon.surgeon$dispatch("-1787122428", new Object[]{this, Integer.valueOf(i), str, aVar});
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            if (AdcConfigManager.a.e("adc_use_local_ssr_manifest", true) && er.a.a.L(str)) {
                ManifestProperty manifestProperty = new ManifestProperty();
                manifestProperty.e = str;
                Long lA = v.a();
                i.e(lA, "uptimeMillis()");
                manifestProperty.a = lA.longValue();
                Long lA2 = v.a();
                i.e(lA2, "uptimeMillis()");
                manifestProperty.c = lA2.longValue();
                ManifestModel manifestModelF = AdcManifestProvider.a.f(str);
                Long lA3 = v.a();
                i.e(lA3, "uptimeMillis()");
                manifestProperty.b = lA3.longValue();
                Long lA4 = v.a();
                i.e(lA4, "uptimeMillis()");
                manifestProperty.d = lA4.longValue();
                manifestProperty.f = ManifestProperty.FetchType.CONFIG;
                if (manifestModelF != null) {
                    manifestModelF.manifestProperty = manifestProperty;
                    aVar.a(manifestModelF);
                    return;
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        TaskUtil.f(new c0(this, i, 1, aVar), "manifest");
    }

    public final void f(final int i, @NotNull final b bVar) {
        ManifestModel manifestModelF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208315738")) {
            iSurgeon.surgeon$dispatch("-1208315738", new Object[]{this, Integer.valueOf(i), bVar});
            return;
        }
        try {
            if (AdcConfigManager.a.e("adc_use_local_ssr_manifest", true)) {
                ConcurrentHashMap<Integer, ManifestProperty> concurrentHashMap = this.b;
                ManifestProperty manifestProperty = concurrentHashMap.get(Integer.valueOf(i));
                String str = manifestProperty != null ? manifestProperty.e : null;
                if (str != null && str.length() != 0 && er.a.a.L(str) && (manifestModelF = AdcManifestProvider.a.f(str)) != null) {
                    concurrentHashMap.remove(Integer.valueOf(i));
                    bVar.a(manifestModelF);
                    return;
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        TaskUtil.f(new Runnable() { // from class: nq.b
            @Override // java.lang.Runnable
            public final void run() {
                ManifestManager.a(this.a, i, bVar);
            }
        }, "manifest");
    }

    public final ManifestModel g(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841623742")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("841623742", new Object[]{this, Integer.valueOf(i)});
        }
        ConcurrentHashMap<Integer, Future<ManifestModel>> concurrentHashMap = this.a;
        Future<ManifestModel> future = concurrentHashMap.get(Integer.valueOf(i));
        try {
            if (future == null) {
                Result.constructor-impl(l.a);
                return null;
            }
            ManifestModel manifestModel = future.get(3L, TimeUnit.SECONDS);
            concurrentHashMap.remove(Integer.valueOf(i));
            return manifestModel;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    @Nullable
    public final ManifestModel h(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167164674")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("167164674", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        try {
            String strI = i(uri);
            if (strI == null) {
                return null;
            }
            return j(strI);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final String i(Uri uri) {
        JSONObject jSONObjectC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144806862")) {
            return (String) iSurgeon.surgeon$dispatch("-1144806862", new Object[]{this, uri});
        }
        if ("true".equals(uri.getQueryParameter("pha"))) {
            return InitSecurityBridge.BLANK_STRING;
        }
        String strJ = er.a.a.j(uri);
        if (strJ == null || strJ.length() == 0 || (jSONObjectC = c.c(strJ)) == null) {
            return null;
        }
        if (jSONObjectC.getJSONArray("pages") == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("path", uri.toString());
            jSONObject.put("manifest_preset", Boolean.TRUE);
            JSONArray jSONArray = new JSONArray();
            jSONArray.add(jSONObject);
            jSONObjectC.put("pages", jSONArray);
        }
        return jSONObjectC.toJSONString();
    }

    public final ManifestModel j(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1279969040")) {
            return (ManifestModel) iSurgeon.surgeon$dispatch("-1279969040", new Object[]{this, str});
        }
        try {
            obj = Result.constructor-impl((ManifestModel) JSON.parseObject(str, ManifestModel.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            String strE = com.aliexpress.adc.utils.i.e(th2);
            i.e(strE, "getErrorMsg(it)");
            d.i("ManifestModelLoader", strE);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (ManifestModel) obj;
    }

    public final int k(@NotNull Uri uri, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986106024")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-986106024", new Object[]{this, uri, str})).intValue();
        }
        i.f(uri, "uri");
        if (str == null) {
            str = uri.toString();
            i.e(str, "uri.toString()");
        }
        if (AdcConfigManager.a.e("adc_use_local_ssr_manifest", true) && er.a.a.K(uri)) {
            return -1;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(System.currentTimeMillis());
        int iHashCode = sbA.toString().hashCode();
        ConcurrentHashMap<Integer, ManifestProperty> concurrentHashMap = this.b;
        ManifestProperty manifestProperty = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (manifestProperty == null) {
            manifestProperty = new ManifestProperty();
        }
        concurrentHashMap.put(Integer.valueOf(iHashCode), manifestProperty);
        Long lA = v.a();
        i.e(lA, "uptimeMillis()");
        manifestProperty.a = lA.longValue();
        manifestProperty.e = str;
        com.aliexpress.adc.manifest.a aVar = new com.aliexpress.adc.manifest.a();
        aVar.a = uri;
        aVar.b = iHashCode;
        aVar.c = concurrentHashMap;
        ConcurrentHashMap<Integer, Future<ManifestModel>> concurrentHashMap2 = this.a;
        if (concurrentHashMap2.containsKey(Integer.valueOf(iHashCode))) {
            d.h("Manifest hashcode exist.");
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Future<ManifestModel> futureB = c.b(aVar);
        i.e(futureB, "post(requestManifestTask)");
        concurrentHashMap2.put(numValueOf, futureB);
        return iHashCode;
    }
}
