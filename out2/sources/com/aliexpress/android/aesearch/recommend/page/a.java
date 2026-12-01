package com.aliexpress.android.aesearch.recommend.page;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final Map<String, JSONObject> b;

    public a(int i, @NotNull Map<String, ? extends JSONObject> map) {
        i.f(map, "params");
        this.a = i;
        this.b = map;
    }

    @NotNull
    public final Map<String, JSONObject> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1815756363") ? (Map) iSurgeon.surgeon$dispatch("1815756363", new Object[]{this}) : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2040366662") ? ((Integer) iSurgeon.surgeon$dispatch("2040366662", new Object[]{this})).intValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612182791")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1612182791", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789376848") ? ((Integer) iSurgeon.surgeon$dispatch("-789376848", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621350060")) {
            return (String) iSurgeon.surgeon$dispatch("-1621350060", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HostRequestEvent(position=");
        sb.append(this.a);
        sb.append(", params=");
        return m.b(sb, this.b, ')');
    }
}
