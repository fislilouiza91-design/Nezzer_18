package com.aliexpress.module.cart.biz.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w f29170a = new w();

    @NotNull
    public final <T> String a(@Nullable Map<String, ? extends T> map) {
        T t7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778340459")) {
            return (String) iSurgeon.surgeon$dispatch("-778340459", new Object[]{this, map});
        }
        return (map == null || (t7 = map.get("siteType")) == null) ? "default" : t7.toString();
    }
}
