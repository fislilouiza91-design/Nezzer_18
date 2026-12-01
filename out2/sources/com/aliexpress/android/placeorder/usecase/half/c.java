package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiErrorPagePresentation;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final SemiErrorPagePresentation a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063248578")) {
            return (SemiErrorPagePresentation) iSurgeon.surgeon$dispatch("1063248578", new Object[]{this, str, str2});
        }
        if (str == null || w.E(str)) {
            return SemiErrorPagePresentation.HIDDEN;
        }
        return (str2 == null || w.E(str2)) ? SemiErrorPagePresentation.IMAGE_TEXT_ONLY : SemiErrorPagePresentation.FULL;
    }
}
