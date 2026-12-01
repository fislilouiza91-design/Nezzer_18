package com.aliexpress.android.aeflash.config;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.monitor.page.PageType;
import java.util.HashSet;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final HashSet<String> b = new HashSet<>();

    @NotNull
    public static final HashSet<String> c = new HashSet<>();

    @NotNull
    public static final HashSet<String> d = new HashSet<>();

    @NotNull
    public static final HashSet<String> e = new HashSet<>();

    static {
        new HashSet().add("MainActivity");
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
        if (b.contains(simpleName)) {
            return PageType.WEEX;
        }
        if (c.contains(simpleName)) {
            return PageType.H5;
        }
        if (d.contains(simpleName)) {
            return PageType.LIGHTAPP;
        }
        return e.contains(simpleName) ? PageType.DX : PageType.NATIVE;
    }
}
