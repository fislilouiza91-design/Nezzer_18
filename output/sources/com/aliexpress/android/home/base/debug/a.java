package com.aliexpress.android.home.base.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f20765a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static LinkedHashMap<String, String> f20766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static LinkedHashMap<String, String> f20767c;

    @NotNull
    public final LinkedHashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243989699")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("-1243989699", new Object[]{this});
        }
        LinkedHashMap<String, String> linkedHashMap = f20766b;
        return linkedHashMap == null ? new LinkedHashMap<>() : linkedHashMap;
    }

    public final void b(int i12, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990291839")) {
            iSurgeon.surgeon$dispatch("1990291839", new Object[]{this, Integer.valueOf(i12), str, str2});
            return;
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            if (i12 == 0) {
                if (f20767c == null) {
                    f20767c = new LinkedHashMap<>();
                }
                LinkedHashMap<String, String> linkedHashMap = f20767c;
                if (linkedHashMap == null) {
                    return;
                }
                String strValueOf = String.valueOf(str);
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put(strValueOf, str2);
                return;
            }
            if (i12 != 1) {
                return;
            }
            if (f20766b == null) {
                f20766b = new LinkedHashMap<>();
            }
            LinkedHashMap<String, String> linkedHashMap2 = f20766b;
            if (linkedHashMap2 == null) {
                return;
            }
            String strValueOf2 = String.valueOf(str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap2.put(strValueOf2, str2);
        }
    }
}
