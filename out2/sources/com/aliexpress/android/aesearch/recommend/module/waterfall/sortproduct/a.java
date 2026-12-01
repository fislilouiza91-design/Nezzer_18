package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final String a(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128071547")) {
            return (String) iSurgeon.surgeon$dispatch("2128071547", new Object[]{this, jSONObject});
        }
        StringBuilder sb = new StringBuilder();
        String string = jSONObject.getString("bizArgs");
        if (string != null) {
            sb.append("utlogMap=");
            sb.append(string);
        }
        String string2 = jSONObject.getString("itemFeature");
        if (string2 != null) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append("jarvisMap=");
            sb.append(string2);
        }
        String string3 = sb.toString();
        i.e(string3, "sb.toString()");
        return string3;
    }

    public final void b(@Nullable SortProductModule sortProductModule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527486458")) {
            iSurgeon.surgeon$dispatch("527486458", new Object[]{this, sortProductModule});
        } else {
            b.a.a(sortProductModule, new String[0]);
        }
    }

    public final void c(@Nullable SortProductModule sortProductModule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351111301")) {
            iSurgeon.surgeon$dispatch("-351111301", new Object[]{this, sortProductModule});
        } else {
            b.a.b(sortProductModule, new String[0]);
        }
    }

    public final void d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955793391")) {
            iSurgeon.surgeon$dispatch("1955793391", new Object[]{this, str, str2, str3});
        } else {
            i.f(str3, "bizArgs");
            b.a.c(str, str2, str3);
        }
    }

    public final void e(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999628541")) {
            iSurgeon.surgeon$dispatch("999628541", new Object[]{this, str, str2, str3});
        } else {
            i.f(str3, "bizArgs");
            b.a.d(str, str2, str3);
        }
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032748687")) {
            iSurgeon.surgeon$dispatch("-1032748687", new Object[]{this, str, str2, str3});
        } else {
            i.f(str3, "bizArgs");
            b.a.e(str, str2, str3);
        }
    }
}
