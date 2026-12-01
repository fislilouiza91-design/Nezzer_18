package com.aliexpress.sky.user.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756095122")) {
            return (String) iSurgeon.surgeon$dispatch("1756095122", new Object[0]);
        }
        q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
        if (bVarA == null) {
            return "US";
        }
        String countryCode = bVarA.getCountryCode();
        return !TextUtils.isEmpty(countryCode) ? countryCode : "US";
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324849348") ? (String) iSurgeon.surgeon$dispatch("324849348", new Object[0]) : com.aliexpress.sky.user.manager.c0.g().l().getConfig("register_legal", "country", "KR");
    }

    public static boolean c(String str, String str2) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756477612")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("756477612", new Object[]{str, str2})).booleanValue();
        }
        JSONArray array = null;
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1983035776")) {
                config = (String) iSurgeon2.surgeon$dispatch("-1983035776", new Object[]{"country_diversity", str, null});
            } else {
                q61.a aVarL = com.aliexpress.sky.user.manager.c0.g().l();
                config = aVarL == null ? null : aVarL.getConfig("country_diversity", str, null);
            }
            array = JSON.parseArray(config);
        } catch (Exception e) {
            dm.j.a("ConfigUtil_isCountryHit1", e);
        }
        if (array != null) {
            return array.contains(a());
        }
        try {
            JSONArray array2 = JSON.parseArray(str2);
            if (array2 != null) {
                return array2.contains(a());
            }
        } catch (Exception e2) {
            dm.j.a("ConfigUtil_isCountryHit2", e2);
        }
        return false;
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1880001586") ? ((Boolean) iSurgeon.surgeon$dispatch("-1880001586", new Object[0])).booleanValue() : Boolean.parseBoolean(com.aliexpress.sky.user.manager.c0.g().l().getConfig("ae_register_location", "enable_register_location", "true"));
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1481620068") ? ((Boolean) iSurgeon.surgeon$dispatch("1481620068", new Object[0])).booleanValue() : Boolean.parseBoolean(com.aliexpress.sky.user.manager.c0.g().l().getConfig("ae_forget_password", "enable_use_v2", "true"));
    }
}
