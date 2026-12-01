package com.aliexpress.android.moduleaisku.repo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import e70.a;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuWarehouseCacheKey {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AISkuWarehouseCacheKey a = new AISkuWarehouseCacheKey();

    @Nullable
    public final String a(@Nullable String str, @Nullable String str2) {
        String strS;
        String str3;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306360726")) {
            return (String) iSurgeon.surgeon$dispatch("306360726", new Object[]{this, str, str2});
        }
        if (!a.a.c()) {
            return str;
        }
        if (str != null) {
            try {
                String strC = c(str2);
                if (strC != null) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bytes = strC.getBytes(d.b);
                    i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    i.e(bArrDigest, "getInstance(\"SHA-256\").d…yteArray(Charsets.UTF_8))");
                    strS = o.s(bArrDigest, new l<Byte, CharSequence>() { // from class: com.aliexpress.android.moduleaisku.repo.AISkuWarehouseCacheKey$append$1$1$suffix$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @NotNull
                        public final CharSequence invoke(byte b) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon2, "-1371851393") ? (CharSequence) iSurgeon2.surgeon$dispatch("-1371851393", new Object[]{this, Byte.valueOf(b)}) : String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return invoke(((Number) obj2).byteValue());
                        }
                    });
                    if (strS == null) {
                        strS = "none";
                    }
                } else {
                    strS = "none";
                }
                str3 = str + "_warehouse_v1_" + strS;
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            str3 = null;
        }
        obj = Result.constructor-impl(str3);
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean b(@Nullable String str, @NotNull String str2) {
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704870722")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1704870722", new Object[]{this, str, str2})).booleanValue();
        }
        i.f(str2, "rawRootJson");
        if (!a.a.c()) {
            return true;
        }
        try {
            String strC = c(str);
            if (strC != null) {
                JSONObject object = JSON.parseObject(str2);
                if (!strC.equals((object == null || (jSONObject = object.getJSONObject("result")) == null || (jSONObject2 = jSONObject.getJSONObject("global")) == null || (jSONObject3 = jSONObject2.getJSONObject("bizContext")) == null || (jSONObject4 = jSONObject3.getJSONObject("pdpBuyParams")) == null) ? null : jSONObject4.getString("branchCode"))) {
                    z = false;
                }
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final String c(String str) throws UnsupportedEncodingException {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044194860")) {
            return (String) iSurgeon.surgeon$dispatch("1044194860", new Object[]{this, str});
        }
        if (str == null || w.E(str)) {
            return null;
        }
        if (!t.t(w.a0(str).toString(), "{", false)) {
            str = URLDecoder.decode(str, "UTF-8");
        }
        JSONObject object = JSON.parseObject(str);
        if (object == null || (string = object.getString("warehouseCode")) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }
}
