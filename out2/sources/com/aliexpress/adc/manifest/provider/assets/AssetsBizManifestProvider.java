package com.aliexpress.adc.manifest.provider.assets;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.c;
import com.aliexpress.adc.manifest.provider.b;
import com.aliexpress.adc.manifest.provider.cache.ManifestCache;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.List;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAssetsBizManifestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsBizManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/assets/AssetsBizManifestProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1855#2,2:113\n*S KotlinDebug\n*F\n+ 1 AssetsBizManifestProvider.kt\ncom/aliexpress/adc/manifest/provider/assets/AssetsBizManifestProvider\n*L\n58#1:113,2\n*E\n"})
public final class AssetsBizManifestProvider implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final e<ManifestCache> b = f.b(new kv1.a<ManifestCache>() { // from class: com.aliexpress.adc.manifest.provider.assets.AssetsBizManifestProvider$Companion$manifestCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ManifestCache m19invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "963641428") ? (ManifestCache) iSurgeon.surgeon$dispatch("963641428", new Object[]{this}) : new ManifestCache();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ManifestCache a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "458868412") ? (ManifestCache) iSurgeon.surgeon$dispatch("458868412", new Object[]{this}) : (ManifestCache) AssetsBizManifestProvider.b.getValue();
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1448098384")) {
                iSurgeon.surgeon$dispatch("-1448098384", new Object[]{this, str});
                return;
            }
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            String strK = er.a.a.k(str);
            if (strK == null || strK.length() == 0) {
                d.o("startPrefetchManifest solution is null, url = ".concat(str));
                return;
            }
            JSONObject jSONObjectC = pq.a.a.c(str);
            if (jSONObjectC != null) {
                a().i(jSONObjectC, strK);
            }
        }
    }

    public static void d(AssetsBizManifestProvider assetsBizManifestProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904533794")) {
            iSurgeon.surgeon$dispatch("1904533794", new Object[]{assetsBizManifestProvider});
            return;
        }
        i.f(assetsBizManifestProvider, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-930031176")) {
            iSurgeon2.surgeon$dispatch("-930031176", new Object[]{assetsBizManifestProvider});
            return;
        }
        c cVar = c.d;
        if (cVar.r()) {
            List<String> listV = cVar.v();
            if (listV.isEmpty()) {
                d.o("checkPrefetchManifest, config url is null");
                return;
            }
            try {
                for (String str : listV) {
                    String strK = er.a.a.k(str);
                    if (strK != null && strK.length() != 0) {
                        a aVar = a;
                        if (aVar.a().a(strK)) {
                            d.o("checkPrefetchManifest, exist url = " + str);
                        } else {
                            d.o("checkPrefetchManifest, startPrefetchManifest url = " + str);
                            aVar.b(str);
                        }
                    }
                    d.o("checkPrefetchManifest, solution is null, url = " + str);
                    return;
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    @Override // com.aliexpress.adc.manifest.provider.b
    public final boolean a(@NotNull Uri uri) {
        boolean z;
        l lVar;
        boolean z2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443301241")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1443301241", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        try {
            String strJ = er.a.a.j(uri);
            if (strJ == null || TextUtils.isEmpty(strJ)) {
                return false;
            }
            try {
                JSONObject jSONObjectC = c(strJ);
                if (jSONObjectC == null || (jSONArray = jSONObjectC.getJSONArray("pages")) == null) {
                    lVar = null;
                    z2 = false;
                } else {
                    if (jSONArray.isEmpty()) {
                        z2 = false;
                    } else {
                        Object obj = jSONArray.get(0);
                        if (obj instanceof JSONObject) {
                            z2 = !TextUtils.isEmpty(((JSONObject) obj).getString("document"));
                        } else {
                            z2 = false;
                        }
                    }
                    try {
                        lVar = l.a;
                    } catch (Throwable th) {
                        z = z2;
                        th = th;
                        Result.constructor-impl(g.a(th));
                        return z;
                    }
                }
                Result.constructor-impl(lVar);
                return z2;
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
            return false;
        }
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final nq.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862031781")) {
            return (nq.a) iSurgeon.surgeon$dispatch("-862031781", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938906955")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1938906955", new Object[]{this, str});
        }
        i.f(str, "key");
        if (!c.d.s(str)) {
            return null;
        }
        ManifestCache.b bVarB = a.a().b(str);
        if (bVarB != null) {
            d.o("AssetsBizManifestProvider getManifestByKey success, key = ".concat(str));
        }
        if (bVarB != null) {
            return bVarB.b();
        }
        return null;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "365372628")) {
            iSurgeon.surgeon$dispatch("365372628", new Object[]{this});
            return;
        }
        b.a.c(this);
        a.a().f();
        TaskUtil.a.i(new com.alibaba.aliexpresshd.home.ui.e(this, 1), "AssetsBizManifestProvider#init");
    }
}
