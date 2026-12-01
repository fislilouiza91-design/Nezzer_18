package com.alibaba.aliexpress.painter.util;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f7972a = new a();

    @Deprecated(message = CodeInputView.EMPTY_TEXT)
    @Nullable
    public final Integer a(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-60886975") ? (Integer) iSurgeon.surgeon$dispatch("-60886975", new Object[]{this, num, 220}) : Integer.valueOf(Math.min((num.intValue() * 3) / 5, 220));
    }
}
