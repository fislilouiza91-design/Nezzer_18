package com.aliexpress.w.library.widget.validator;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nValidators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Validators.kt\ncom/aliexpress/w/library/widget/validator/AbsValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public abstract class a implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f41048a;

    public a(@NotNull String errorText) {
        i.f(errorText, "errorText");
        this.f41048a = errorText;
    }

    @Override // com.aliexpress.w.library.widget.validator.f
    @Nullable
    public final CharSequence a(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1470257777")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-1470257777", new Object[]{this, context, str});
        }
        if (!b(context, str)) {
            return null;
        }
        String str2 = this.f41048a;
        return str2 == null ? context.getString(-1) : str2;
    }

    public abstract boolean b(@NotNull Context context, @Nullable String str);
}
