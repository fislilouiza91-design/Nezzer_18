package com.aliexpress.service.nav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f39255a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, List<b>> f39256b = new HashMap<>();

    public final void a(@NotNull String activityName, @NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935565442")) {
            iSurgeon.surgeon$dispatch("-935565442", new Object[]{this, activityName, arrayList});
            return;
        }
        i.f(activityName, "activityName");
        HashMap<String, List<b>> map = f39256b;
        if (map.containsKey(activityName)) {
            return;
        }
        map.put(activityName, arrayList);
    }

    @Nullable
    public final List<b> b(@NotNull String activityName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589343278")) {
            return (List) iSurgeon.surgeon$dispatch("-1589343278", new Object[]{this, activityName});
        }
        i.f(activityName, "activityName");
        HashMap<String, List<b>> map = f39256b;
        if (map.containsKey(activityName)) {
            return map.get(activityName);
        }
        return null;
    }
}
