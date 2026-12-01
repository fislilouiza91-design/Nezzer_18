package com.aliexpress.module.global.payment.wallet.widget;

import android.content.Context;
import android.text.Editable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nValidators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Validators.kt\ncom/aliexpress/module/global/payment/wallet/widget/AbsValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public abstract class a implements WalletInputLayout.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final CharSequence f31135a;

    public a(@NotNull CharSequence errorText) {
        i.f(errorText, "errorText");
        this.f31135a = errorText;
    }

    @Override // com.aliexpress.module.global.payment.wallet.widget.WalletInputLayout.a
    @Nullable
    public final CharSequence a(@NotNull Context context, @Nullable Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535368537")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-535368537", new Object[]{this, context, editable});
        }
        if (!b(context, editable)) {
            return null;
        }
        CharSequence charSequence = this.f31135a;
        return charSequence == null ? context.getString(-1) : charSequence;
    }

    public abstract boolean b(@NotNull Context context, @Nullable Editable editable);
}
