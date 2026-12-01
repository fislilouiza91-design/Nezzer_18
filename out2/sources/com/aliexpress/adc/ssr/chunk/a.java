package com.aliexpress.adc.ssr.chunk;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.util.MD5Util;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0024a a = new C0024a();

    /* JADX INFO: renamed from: com.aliexpress.adc.ssr.chunk.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nChunkCacheKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChunkCacheKey.kt\ncom/aliexpress/adc/ssr/chunk/ChunkCacheKey$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,81:1\n125#2:82\n152#2,3:83\n*S KotlinDebug\n*F\n+ 1 ChunkCacheKey.kt\ncom/aliexpress/adc/ssr/chunk/ChunkCacheKey$Companion\n*L\n50#1:82\n50#1:83,3\n*E\n"})
    public static final class C0024a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull String str) {
            String strB;
            l.a aVarA;
            l.a aVarA2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-18151549")) {
                return (String) iSurgeon.surgeon$dispatch("-18151549", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            try {
                Uri uri = Uri.parse(str);
                er.a aVar = er.a.a;
                kotlin.jvm.internal.i.e(uri, "uri");
                String strP = aVar.p(uri);
                boolean zIsEmpty = TextUtils.isEmpty(strP);
                C0024a c0024a = a.a;
                if (zIsEmpty) {
                    strB = c0024a.b(uri);
                } else {
                    strB = c0024a.b(uri) + strP;
                }
                l.a aVarB = new l.a().b("buildCacheKey");
                if (aVarB != null && (aVarA = aVarB.a(strB, "key")) != null && (aVarA2 = aVarA.a(MD5Util.md5(strB), "result")) != null) {
                    aVarA2.d();
                }
                String strMd5 = MD5Util.md5(strB);
                kotlin.jvm.internal.i.e(strMd5, "md5(key)");
                return strMd5;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                String strMd6 = MD5Util.md5(str);
                kotlin.jvm.internal.i.e(strMd6, "md5(url)");
                return strMd6;
            }
        }

        public final String b(Uri uri) {
            String str = InitSecurityBridge.BLANK_STRING;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-645973226")) {
                return (String) iSurgeon.surgeon$dispatch("-645973226", new Object[]{this, uri});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String appLanguage = tg0.i.e().getAppLanguage();
            kotlin.jvm.internal.i.e(appLanguage, "getInstance().appLanguage");
            linkedHashMap.put("aeLocale", appLanguage);
            String strG = tg0.e.q().g();
            kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
            linkedHashMap.put("aeRegion", strG);
            String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
            kotlin.jvm.internal.i.e(appCurrencyCode, "getInstance().appCurrencyCode");
            linkedHashMap.put("aeCurrency", appCurrencyCode);
            linkedHashMap.put("device", "native");
            linkedHashMap.put("aeDevice", "app");
            linkedHashMap.put("env", ((za0.g) k.d(za0.g.class)).h().isOnline() ? "ONLINE" : "PREPUB");
            String strH = er.a.a.h(uri);
            if (strH.length() > 0) {
                linkedHashMap.put("biz", strH);
            }
            try {
                String queryParameter = uri.getQueryParameter("wh_pid");
                if (queryParameter != null) {
                    str = queryParameter;
                }
                if (TextUtils.isEmpty(str)) {
                    String string = uri.buildUpon().clearQuery().build().toString();
                    kotlin.jvm.internal.i.e(string, "uri.buildUpon().clearQuery().build().toString()");
                    str = string;
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            TreeMap treeMap = new TreeMap(linkedHashMap);
            ArrayList arrayList = new ArrayList(treeMap.size());
            for (Map.Entry entry : treeMap.entrySet()) {
                arrayList.add(((String) entry.getKey()) + '=' + ((String) entry.getValue()));
            }
            return com.aliexpress.adc.utils.f.b(Uri.encode(str)) + '/' + y.N(arrayList, "/", (String) null, (String) null, (kv1.l) null, 62);
        }
    }
}
