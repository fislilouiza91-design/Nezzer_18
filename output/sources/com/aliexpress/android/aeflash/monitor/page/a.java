package com.aliexpress.android.aeflash.monitor.page;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17605a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<Activity, AndroidPage> f17606b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList<String> f17607c = new ArrayList<>();

    @NotNull
    public final ArrayList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1376599542") ? (ArrayList) iSurgeon.surgeon$dispatch("1376599542", new Object[]{this}) : f17607c;
    }

    public final void b(@NotNull Activity activity, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623287023")) {
            iSurgeon.surgeon$dispatch("-623287023", new Object[]{this, activity, str});
            return;
        }
        AndroidPage androidPage = f17606b.get(activity);
        if (androidPage == null) {
            return;
        }
        androidPage.b(activity, str);
    }

    public final void c(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537493068")) {
            iSurgeon.surgeon$dispatch("1537493068", new Object[]{this, activity});
            return;
        }
        ConcurrentHashMap<Activity, AndroidPage> concurrentHashMap = f17606b;
        AndroidPage androidPage = concurrentHashMap.get(activity);
        if (androidPage == null) {
            return;
        }
        androidPage.c(activity);
        concurrentHashMap.remove(activity);
        f17607c.add(androidPage.f());
    }

    public final void d(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112056304")) {
            iSurgeon.surgeon$dispatch("1112056304", new Object[]{this, activity});
            return;
        }
        AndroidPage androidPage = f17606b.get(activity);
        if (androidPage == null) {
            return;
        }
        androidPage.d(activity);
    }

    public final void e(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383298907")) {
            iSurgeon.surgeon$dispatch("-383298907", new Object[]{this, activity});
            return;
        }
        ConcurrentHashMap<Activity, AndroidPage> concurrentHashMap = f17606b;
        AndroidPage androidPage = concurrentHashMap.get(activity);
        if (androidPage == null) {
            androidPage = new AndroidPage();
        }
        androidPage.e(activity);
        concurrentHashMap.put(activity, androidPage);
    }
}
