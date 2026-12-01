package com.aliexpress.android.global.experiment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final Object a(@NotNull ConcurrentHashMap concurrentHashMap, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145286744")) {
            return iSurgeon.surgeon$dispatch("-145286744", new Object[]{concurrentHashMap, str, str2});
        }
        i.f(concurrentHashMap, "<this>");
        Object obj = concurrentHashMap.get(str);
        return obj == null ? concurrentHashMap.put(str, str2) : obj;
    }
}
