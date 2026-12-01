package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.adc.cache.c
    @Nullable
    public final byte[] a(@NotNull String str) {
        t0.a zCacheResourceResponse;
        InputStream inputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577316439")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1577316439", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-1083714616") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1083714616", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_zcache", true)) || com.aliexpress.adc.utils.h.e(str) || !c(str) || (zCacheResourceResponse = r0.d.getZCacheResourceResponse(str)) == null || (inputStream = zCacheResourceResponse.inputStream) == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        kotlin.io.a.a(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.i.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // com.aliexpress.adc.cache.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123771656")) {
            iSurgeon.surgeon$dispatch("2123771656", new Object[]{this});
        } else {
            c.a.b(this);
        }
    }

    @Override // com.aliexpress.adc.cache.c
    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506922807")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-506922807", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return r0.d.isLocalVisit(str);
    }
}
