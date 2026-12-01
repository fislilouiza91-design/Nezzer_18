package com.aliexpress.android.placeorder.repo;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final JSONObject a;

    @Nullable
    public final String b;

    public j(JSONObject jSONObject, @Nullable String str) {
        this.a = jSONObject;
        this.b = str;
    }

    public final T a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-432357359") ? (T) iSurgeon.surgeon$dispatch("-432357359", new Object[]{this}) : (T) this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2117925439") ? (String) iSurgeon.surgeon$dispatch("-2117925439", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511201098")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1511201098", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof j) {
                j jVar = (j) obj;
                if (this.a.equals(jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996415233")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1996415233", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714269987")) {
            return (String) iSurgeon.surgeon$dispatch("714269987", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("NetResponse(data=");
        sb.append(this.a);
        sb.append(", traceId=");
        return z0.b(sb, this.b, ')');
    }
}
