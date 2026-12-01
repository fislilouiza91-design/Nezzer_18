package com.aliexpress.component.monitor.launch;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.t;
import com.taobao.monitor.impl.util.ProcessUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppLauncherMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final AppLauncherMonitor a = new AppLauncherMonitor();
    public static long b = -1;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/component/monitor/launch/AppLauncherMonitor$LaunchNode;", InitSecurityBridge.BLANK_STRING, "component-monitor_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface LaunchNode {
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325089730")) {
            return (String) iSurgeon.surgeon$dispatch("-325089730", new Object[]{this});
        }
        return null;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323346367")) {
            ((Long) iSurgeon.surgeon$dispatch("323346367", new Object[]{this})).getClass();
        }
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-821227292") ? ((Long) iSurgeon.surgeon$dispatch("-821227292", new Object[]{this})).longValue() : b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-27245180") ? (String) iSurgeon.surgeon$dispatch("-27245180", new Object[]{this}) : "com.alibaba.aliexpresshd.NotificationDispatcherActivity";
    }

    public final void e(@NotNull BaseInitApplication baseInitApplication, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602467849")) {
            iSurgeon.surgeon$dispatch("602467849", new Object[]{this, baseInitApplication, Boolean.valueOf(z)});
            return;
        }
        i.f(baseInitApplication, "application");
        if (!t.a) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1630987148")) {
                iSurgeon2.surgeon$dispatch("-1630987148", new Object[]{this});
            } else if (Build.VERSION.SDK_INT >= 24) {
                b = (Process.getStartUptimeMillis() + TimeUtils.currentTimeMillis()) - SystemClock.uptimeMillis();
            } else {
                long processStartSystemTime = ProcessUtils.getProcessStartSystemTime();
                if (processStartSystemTime != -1) {
                    b = TimeUtils.currentTimeMillis() - (System.currentTimeMillis() - processStartSystemTime);
                } else {
                    b = TimeUtils.currentTimeMillis() - Process.getElapsedCpuTime();
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "758297742")) {
                iSurgeon3.surgeon$dispatch("758297742", new Object[]{this});
            } else {
                SystemClock.uptimeMillis();
            }
        }
        baseInitApplication.registerActivityLifecycleCallbacks(new d());
    }

    public final void f(int i, int i2, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856013733")) {
            iSurgeon.surgeon$dispatch("856013733", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2)});
        }
        switch (i) {
            case 1:
                AppLauncherDispatcher.a.e();
                break;
            case 2:
                AppLauncherDispatcher.a.c();
                break;
            case 3:
                AppLauncherDispatcher.a.a();
                break;
            case 4:
                AppLauncherDispatcher.a.b();
                break;
            case 5:
                AppLauncherDispatcher.a.d();
                break;
            case 6:
                if (3 == i2) {
                    AppLauncherDispatcher.a.f(i2, str);
                }
                break;
        }
    }
}
