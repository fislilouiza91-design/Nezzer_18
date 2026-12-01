package com.aliexpress.android.aeflash.config;

import android.app.Activity;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.monitor.page.PageType;
import java.util.HashSet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17366a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashSet<String> f17367b = new HashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final HashSet<String> f17368c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashSet<String> f17369d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final HashSet<String> f17370e = new HashSet<>();

    static {
        new HashSet().add(MainActivity.MY_LOG_TAG);
    }

    @NotNull
    public final String a(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038465653")) {
            return (String) iSurgeon.surgeon$dispatch("-2038465653", new Object[]{this, activity});
        }
        i.f(activity, "<this>");
        return activity.getClass().getSimpleName();
    }

    @NotNull
    public final PageType b(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569304221")) {
            return (PageType) iSurgeon.surgeon$dispatch("569304221", new Object[]{this, activity});
        }
        i.f(activity, "<this>");
        String simpleName = activity.getClass().getSimpleName();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1987552037")) {
            return (PageType) iSurgeon2.surgeon$dispatch("1987552037", new Object[]{this, simpleName});
        }
        if (f17367b.contains(simpleName)) {
            return PageType.WEEX;
        }
        if (f17368c.contains(simpleName)) {
            return PageType.H5;
        }
        if (f17369d.contains(simpleName)) {
            return PageType.LIGHTAPP;
        }
        return f17370e.contains(simpleName) ? PageType.DX : PageType.NATIVE;
    }
}
