package vx0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153394808")) {
            iSurgeon.surgeon$dispatch("153394808", new Object[]{application, "https://www.aliexpress.com/ssr/300001696/ZfKpDYCbiZ?disableNav=YES&pha_manifest=ssr&_immersiveMode=true"});
        }
    }
}
