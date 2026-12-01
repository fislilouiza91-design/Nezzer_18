package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    @Override // com.aliexpress.adc.cache.c
    @Nullable
    public final byte[] a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379943805")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1379943805", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        String str2 = this.a.get(d(str));
        if (str2 == null) {
            return null;
        }
        byte[] bytes = str2.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // com.aliexpress.adc.cache.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991569118")) {
            iSurgeon.surgeon$dispatch("-1991569118", new Object[]{this});
        } else {
            c.a.b(this);
        }
    }

    @Override // com.aliexpress.adc.cache.c
    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964460131")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1964460131", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.a.containsKey(d(str));
    }

    @NotNull
    public final String d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784945018") ? (String) iSurgeon.surgeon$dispatch("784945018", new Object[]{this, str}) : c.a.a(this, str);
    }
}
