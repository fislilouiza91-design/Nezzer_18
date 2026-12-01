package com.aliexpress.android.globalhouyiadapter.preloader;

import aj1.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull String str, @Nullable IOException iOException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144485904")) {
            iSurgeon.surgeon$dispatch("2144485904", new Object[]{this, str, iOException});
            return;
        }
        i.f(str, "fileName");
        HashMap map = new HashMap();
        map.put("reason", iOException.getMessage());
        map.put("fileName", str);
        ke.i.t("HouyiPreloader", "downloadFileFailed", map);
    }

    public final void b(long j, @NotNull String str, @Nullable File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060806734")) {
            iSurgeon.surgeon$dispatch("-2060806734", new Object[]{this, file, str, Long.valueOf(j)});
            return;
        }
        i.f(str, "fileName");
        if (new Random().nextInt(ErrorInfo.SUB_CODE_BASE) == 0) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("popTrackTag", "true", "fileName", str);
            mapA.put("duration", String.valueOf(j));
            j.d("HouyiPreloader", "downloadFileSuccess", mapA);
        }
    }
}
