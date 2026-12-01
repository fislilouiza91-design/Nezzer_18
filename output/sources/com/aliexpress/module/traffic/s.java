package com.aliexpress.module.traffic;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f38700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f38701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f38702d = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f38703a = new s();
    }

    public s() {
        Context contextB = za0.k.c().b();
        this.f38699a = contextB == null ? za0.k.c().a() : contextB;
        this.f38700b = new AtomicBoolean(false);
        this.f38701c = "";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903896755")) {
            iSurgeon.surgeon$dispatch("-903896755", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e("Traffic.HuaWeiAdInfoImpl", "startLoadAdid callThread: " + Thread.currentThread().getName(), new Object[0]);
        new r(this).start();
    }

    public static void a(s sVar) {
        AdvertisingIdClient.Info advertisingIdInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959533803")) {
            iSurgeon.surgeon$dispatch("-959533803", new Object[]{sVar});
            return;
        }
        Context context = sVar.f38699a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "726517466")) {
            advertisingIdInfo = (AdvertisingIdClient.Info) iSurgeon2.surgeon$dispatch("726517466", new Object[]{sVar, context});
        } else {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            } catch (Throwable th2) {
                HashMap map = new HashMap();
                androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
                aj1.j.g("HuaWeiAdInfoImpl_getOaidInfo", map);
                com.aliexpress.service.utils.l.b("Traffic.HuaWeiAdInfoImpl", "getOaidInfo error", th2, new Object[0]);
                advertisingIdInfo = null;
            }
        }
        sVar.f38701c = advertisingIdInfo != null ? advertisingIdInfo.getId() : "";
        sVar.f38700b.set(true);
        ke.i.f57711o = sVar.f38701c;
        sVar.f38702d.notifyAll();
        com.aliexpress.service.utils.l.e("Traffic.HuaWeiAdInfoImpl", "loadOaidLocked final mOaid: " + sVar.f38701c, new Object[0]);
    }

    public static s b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-396160816") ? (s) iSurgeon.surgeon$dispatch("-396160816", new Object[0]) : a.f38703a;
    }

    public final String c() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878600737")) {
            return (String) iSurgeon.surgeon$dispatch("878600737", new Object[]{this});
        }
        com.aliexpress.service.utils.l.e("Traffic.HuaWeiAdInfoImpl", "getOaid thread: " + Thread.currentThread().getName(), new Object[0]);
        if (this.f38700b.get()) {
            com.aliexpress.service.utils.l.e("Traffic.HuaWeiAdInfoImpl", "getOaid no lock mOaid: " + this.f38701c, new Object[0]);
            return this.f38701c;
        }
        synchronized (this.f38702d) {
            try {
                this.f38702d.wait();
            } catch (InterruptedException e12) {
                HashMap map = new HashMap();
                map.put("errorMsg", e12.getMessage() + "");
                aj1.j.g("HuaWeiAdInfoImpl_getOaid", map);
            }
            com.aliexpress.service.utils.l.e("Traffic.HuaWeiAdInfoImpl", "getOaid locked mOaid: " + this.f38701c, new Object[0]);
            str = this.f38701c;
        }
        return str;
    }
}
