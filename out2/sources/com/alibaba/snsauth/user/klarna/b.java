package com.alibaba.snsauth.user.klarna;

import com.alibaba.aliexpress.featuremanager.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.monitor.d;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final AtomicReference<a> b = new AtomicReference<>(null);

    @Nullable
    public final a a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61780814")) {
            return (a) iSurgeon.surgeon$dispatch("-61780814", new Object[]{this});
        }
        AtomicReference<a> atomicReference = b;
        a aVar = atomicReference.get();
        if (aVar != null) {
            return aVar;
        }
        if (!b()) {
            System.err.println("AeKlarnaWrapperServiceFinder, isKlarnaModuleInstalled false, return null");
            return null;
        }
        synchronized (this) {
            try {
                if (atomicReference.get() == null) {
                    try {
                        Object objNewInstance = Class.forName("com.alibaba.aliexpress.feature.oidconlymodule.AeKlarnaWrapperServiceImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
                        if (objNewInstance == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.snsauth.user.klarna.AeKlarnaWrapperService");
                        }
                        obj = Result.constructor-impl((a) objNewInstance);
                        a aVar2 = Result.isSuccess-impl(obj) ? (a) obj : null;
                        Throwable th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            th.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("isAab", dh0.a.a() ? "1" : "0");
                            AtomicBoolean atomicBoolean = d.b;
                            d.a.a.getClass();
                            map.put("installType", android.taobao.windvane.connect.b.f);
                            tm.b.a("AeKlarnaWrapperService_load_failed", map);
                        }
                        if (aVar2 != null) {
                            AtomicReference<a> atomicReference2 = b;
                            while (!atomicReference2.compareAndSet(null, aVar2) && atomicReference2.get() == null) {
                            }
                            System.out.println((Object) "AeKlarnaWrapperServiceFinder, find AeKlarnaWrapperService instance successful");
                        } else {
                            System.err.println("AeKlarnaWrapperServiceFinder, cannot find AeKlarnaWrapperService instance");
                        }
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(g.a(th2));
                    }
                }
                l lVar = l.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return b.get();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514476625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-514476625", new Object[]{this})).booleanValue();
        }
        if (!dh0.a.a()) {
            return true;
        }
        p.a aVar = p.n;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        i.e(baseInitApplication, "getContext()");
        return aVar.a(baseInitApplication).k("oidcOnly");
    }
}
