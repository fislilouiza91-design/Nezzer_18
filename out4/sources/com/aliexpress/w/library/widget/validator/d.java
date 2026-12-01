package com.aliexpress.w.library.widget.validator;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Regex b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d(@NotNull String str, @NotNull String str2) {
        super(str2);
        i.f(str2, "errorText");
        this.b = new Regex(str);
    }

    @Override // com.aliexpress.w.library.widget.validator.a
    public final boolean b(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291073646")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1291073646", new Object[]{this, context, str})).booleanValue();
        }
        return !this.b.matches(str);
    }
}
