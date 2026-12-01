package com.aliexpress.android.aeflash.health;

import android.content.Context;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.health.manager.HealthManager;
import com.aliexpress.module.update.service.IUpdateService;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final p a = new p();

    @JvmStatic
    public static final void b(@NotNull Context context, @NotNull LinkedHashMap linkedHashMap) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555562572")) {
            iSurgeon.surgeon$dispatch("-555562572", new Object[]{context, linkedHashMap});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        String str = "unknown";
        if (serviceInstance == null || (string = Integer.valueOf(serviceInstance.getDeviceLevel()).toString()) == null) {
            string = "unknown";
        }
        linkedHashMap.put("device_level", string);
        if (serviceInstance != null && (string2 = Integer.valueOf(serviceInstance.getDeviceScore()).toString()) != null) {
            str = string2;
        }
        linkedHashMap.put("device_score", str);
        long jB = dh0.t.b(context);
        long jA = dh0.t.a(context);
        linkedHashMap.put("total_mem", String.valueOf(jB));
        linkedHashMap.put("avail_mem", String.valueOf(jA));
        linkedHashMap.put("cpu_abi", a.a());
        linkedHashMap.put("perf_level", String.valueOf(HealthManager.a.e()));
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957136857")) {
            return (String) iSurgeon.surgeon$dispatch("1957136857", new Object[]{this});
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        kotlin.jvm.internal.i.e(strArr, "SUPPORTED_ABIS");
        String str = (String) kotlin.collections.o.p(0, strArr);
        return str == null ? "unknown" : str;
    }
}
