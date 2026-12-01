package fz;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final JSONArray b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @Nullable
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    public e(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        i.f(jSONObject, "jarvisContext");
        i.f(jSONArray, "cells");
        i.f(str4, "deviceLevel");
        i.f(str5, "appVersion");
        this.a = jSONObject;
        this.b = jSONArray;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = "backToHome";
        this.i = str6;
        this.j = str7;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1855676669") ? (String) iSurgeon.surgeon$dispatch("1855676669", new Object[]{this}) : this.g;
    }

    @NotNull
    public final JSONArray b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-615340961") ? (JSONArray) iSurgeon.surgeon$dispatch("-615340961", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-530551874") ? (String) iSurgeon.surgeon$dispatch("-530551874", new Object[]{this}) : this.f;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1468846842") ? (JSONObject) iSurgeon.surgeon$dispatch("-1468846842", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436154760") ? (String) iSurgeon.surgeon$dispatch("-436154760", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1332885947")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1332885947", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && i.a(this.c, eVar.c) && i.a(this.d, eVar.d) && i.a(this.e, eVar.e) && i.a(this.f, eVar.f) && i.a(this.g, eVar.g) && i.a(this.h, eVar.h) && i.a(this.i, eVar.i) && i.a(this.j, eVar.j);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "648543489") ? (String) iSurgeon.surgeon$dispatch("648543489", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1430043728") ? (String) iSurgeon.surgeon$dispatch("-1430043728", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1888475582") ? (String) iSurgeon.surgeon$dispatch("1888475582", new Object[]{this}) : this.h;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300352370")) {
            return ((Integer) iSurgeon.surgeon$dispatch("300352370", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        int iA2 = d1.a(d1.a(d1.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h);
        String str2 = this.i;
        int iHashCode = (iA2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032594380") ? (String) iSurgeon.surgeon$dispatch("1032594380", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1662896432") ? (String) iSurgeon.surgeon$dispatch("1662896432", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518532398")) {
            return (String) iSurgeon.surgeon$dispatch("-518532398", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DaiSortInput(jarvisContext=");
        sb.append(this.a);
        sb.append(", cells=");
        sb.append(this.b);
        sb.append(", utdid=");
        sb.append(this.c);
        sb.append(", networkType=");
        sb.append(this.d);
        sb.append(", userId=");
        sb.append(this.e);
        sb.append(", deviceLevel=");
        sb.append(this.f);
        sb.append(", appVersion=");
        sb.append(this.g);
        sb.append(", triggerAction=");
        sb.append(this.h);
        sb.append(", sessionId=");
        sb.append(this.i);
        sb.append(", traceId=");
        return z0.b(sb, this.j, ')');
    }
}
