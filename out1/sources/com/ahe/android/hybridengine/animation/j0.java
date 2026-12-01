package com.ahe.android.hybridengine.animation;

import com.ahe.android.hybridengine.animation.color.CSSColorParseHelper;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final Object a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017079138")) {
            return iSurgeon.surgeon$dispatch("1017079138", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, Constants.DefType.DEF_TYPE_COLOR);
        try {
            CSSColorParseHelper cSSColorParseHelper = CSSColorParseHelper.f4943a;
            if (cSSColorParseHelper.b(str)) {
                return Integer.valueOf(cSSColorParseHelper.e(str));
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
