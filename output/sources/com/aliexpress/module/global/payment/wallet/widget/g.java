package com.aliexpress.module.global.payment.wallet.widget;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletInputEditText f31139a;

    public g(WalletInputEditText walletInputEditText) {
        this.f31139a = walletInputEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@NotNull Editable s12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1912384830")) {
            iSurgeon.surgeon$dispatch("1912384830", new Object[]{this, s12});
        } else {
            i.f(s12, "s");
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@NotNull CharSequence s12, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393632315")) {
            iSurgeon.surgeon$dispatch("-393632315", new Object[]{this, s12, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            i.f(s12, "s");
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@NotNull CharSequence s12, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189727973")) {
            iSurgeon.surgeon$dispatch("189727973", new Object[]{this, s12, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        i.f(s12, "s");
        WalletInputEditText walletInputEditText = this.f31139a;
        walletInputEditText.d(walletInputEditText, walletInputEditText.hasFocus(), s12);
    }
}
