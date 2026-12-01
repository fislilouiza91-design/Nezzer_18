package com.alibaba.global.payment.ui.widgets;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHolderNameLayout f12310a;

    public a0(CardHolderNameLayout cardHolderNameLayout) {
        this.f12310a = cardHolderNameLayout;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412868741")) {
            iSurgeon.surgeon$dispatch("412868741", new Object[]{this, editable});
            return;
        }
        CardHolderNameLayout cardHolderNameLayout = this.f12310a;
        if (cardHolderNameLayout.f11998g == null || editable == null) {
            return;
        }
        AddCardView.e((AddCardView) ((a) cardHolderNameLayout.f11998g).f12309a, editable.toString());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228222686")) {
            iSurgeon.surgeon$dispatch("228222686", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949369470")) {
            iSurgeon.surgeon$dispatch("949369470", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
        }
    }
}
