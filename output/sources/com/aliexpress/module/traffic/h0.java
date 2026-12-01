package com.aliexpress.module.traffic;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962170909")) {
            return ((Long) iSurgeon.surgeon$dispatch("-962170909", new Object[]{this})).longValue();
        }
        try {
            Context contextB = b0.c().b();
            PackageInfo packageInfo = contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.firstInstallTime;
            }
            return 0L;
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
            aj1.j.g("TrafficPackage_getPackageFirstInstallTime", map);
            com.aliexpress.service.utils.l.d("Traffic.Traffic", th2, new Object[0]);
            return 0L;
        }
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104383569")) {
            return ((Long) iSurgeon.surgeon$dispatch("-2104383569", new Object[]{this})).longValue();
        }
        try {
            Context contextB = b0.c().b();
            PackageInfo packageInfo = contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.lastUpdateTime;
            }
            return 0L;
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
            aj1.j.g("TrafficPackage_getPackageLastUpdateTime", map);
            com.aliexpress.service.utils.l.d("Traffic.Traffic", th2, new Object[0]);
            return 0L;
        }
    }
}
