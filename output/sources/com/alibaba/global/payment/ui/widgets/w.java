package com.alibaba.global.payment.ui.widgets;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardCvvLayout f14604a;

    public w(CardCvvLayout cardCvvLayout) {
        this.f14604a = cardCvvLayout;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908198969")) {
            iSurgeon.surgeon$dispatch("-908198969", new Object[]{this, editable});
            return;
        }
        CardCvvLayout cardCvvLayout = this.f14604a;
        if (cardCvvLayout.f14087j == null || editable == null) {
            return;
        }
        cardCvvLayout.f14087j.a(editable.toString());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494287580")) {
            iSurgeon.surgeon$dispatch("1494287580", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349023876")) {
            iSurgeon.surgeon$dispatch("-1349023876", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }
}
