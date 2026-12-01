package com.aliexpress.android.home.base.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.config.IAppConfig;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static LinkedHashMap<String, String> b;

    @Nullable
    public static LinkedHashMap<String, String> c;

    @NotNull
    public final LinkedHashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243989699")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("-1243989699", new Object[]{this});
        }
        LinkedHashMap<String, String> linkedHashMap = b;
        return linkedHashMap == null ? new LinkedHashMap<>() : linkedHashMap;
    }

    public final void b(int i, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990291839")) {
            iSurgeon.surgeon$dispatch("1990291839", new Object[]{this, Integer.valueOf(i), str, str2});
            return;
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            if (i == 0) {
                if (c == null) {
                    c = new LinkedHashMap<>();
                }
                LinkedHashMap<String, String> linkedHashMap = c;
                if (linkedHashMap == null) {
                    return;
                }
                String strValueOf = String.valueOf(str);
                if (str2 == null) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(strValueOf, str2);
                return;
            }
            if (i != 1) {
                return;
            }
            if (b == null) {
                b = new LinkedHashMap<>();
            }
            LinkedHashMap<String, String> linkedHashMap2 = b;
            if (linkedHashMap2 == null) {
                return;
            }
            String strValueOf2 = String.valueOf(str);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMap2.put(strValueOf2, str2);
        }
    }
}
