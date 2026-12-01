package com.ahe.android.hybridengine;

import android.os.Looper;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class h0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal<k0> f5164g = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHERuntimeContext f5165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AHEEngineConfig f5167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f5168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AHERenderOptions f5169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<View> f5170f;

    public final k0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180240264")) {
            return (k0) iSurgeon.surgeon$dispatch("1180240264", new Object[]{this});
        }
        ThreadLocal<k0> threadLocal = f5164g;
        k0 k0Var = threadLocal.get();
        if (k0Var != null && this.f5167c.f() == k0Var.c().f()) {
            return k0Var;
        }
        UUID.randomUUID().toString();
        k0 k0Var2 = new k0(this.f5168d, false);
        threadLocal.set(k0Var2);
        return k0Var2;
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056844396")) {
            iSurgeon.surgeon$dispatch("-1056844396", new Object[]{this});
            return;
        }
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(Looper.getMainLooper());
            if (obj instanceof ThreadLocal) {
                ((ThreadLocal) obj).set(Looper.getMainLooper());
            }
            b();
        } catch (Throwable unused) {
        }
    }
}
