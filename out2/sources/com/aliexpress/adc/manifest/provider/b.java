package com.aliexpress.adc.manifest.provider;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean a(@NotNull b bVar, @NotNull Uri uri, @Nullable JSONObject jSONObject) {
            JSONObject jSONObject2;
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1335081442")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1335081442", new Object[]{bVar, uri, jSONObject})).booleanValue();
            }
            i.f(uri, "uri");
            try {
                String strK = er.a.a.k(uri.toString());
                if (strK != null && !TextUtils.isEmpty(strK) && jSONObject != null && (jSONObject2 = jSONObject.getJSONObject(strK)) != null && (jSONArray = jSONObject2.getJSONArray("pages")) != null && jSONArray.size() != 0) {
                    Object obj = jSONArray.get(0);
                    if (obj instanceof JSONObject) {
                        return !TextUtils.isEmpty(((JSONObject) obj).getString("document"));
                    }
                }
                return false;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return false;
            }
        }

        @Nullable
        public static nq.a b(@NotNull d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "430632095")) {
                return (nq.a) iSurgeon.surgeon$dispatch("430632095", new Object[]{dVar});
            }
            return null;
        }

        public static void c(@NotNull b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1042602562")) {
                iSurgeon.surgeon$dispatch("-1042602562", new Object[]{bVar});
            }
        }
    }

    boolean a(@NotNull Uri uri);

    @Nullable
    nq.a b();

    @Nullable
    JSONObject c(@NotNull String str);

    void init();
}
