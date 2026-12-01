package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final PromoApplyIntent a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-642216627")) {
            return (PromoApplyIntent) iSurgeon.surgeon$dispatch("-642216627", new Object[]{str, str2});
        }
        String string = str != null ? w.X(str).toString() : null;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = str2 != null ? w.X(str2).toString() : null;
        if (string2 != null) {
            str3 = string2;
        }
        if (string.length() > 0 && string.equals(str3)) {
            return PromoApplyIntent.SKIP;
        }
        if (string.length() == 0 && str3.length() == 0) {
            return PromoApplyIntent.SKIP;
        }
        return str3.length() == 0 ? PromoApplyIntent.REMOVE : PromoApplyIntent.APPLY;
    }
}
