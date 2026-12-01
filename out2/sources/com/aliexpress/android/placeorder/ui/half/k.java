package com.aliexpress.android.placeorder.ui.half;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TextView a;
    public final /* synthetic */ View b;

    public k(View view, TextView textView) {
        this.a = textView;
        this.b = view;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@Nullable Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539169412")) {
            iSurgeon.surgeon$dispatch("1539169412", new Object[]{this, editable});
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1700720065")) {
            iSurgeon.surgeon$dispatch("-1700720065", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504951903")) {
            iSurgeon.surgeon$dispatch("1504951903", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setEnabled(true);
        }
        if (textView != null) {
            textView.setSelected(!(charSequence == null || charSequence.length() == 0));
        }
        l.g(this.b, null);
    }
}
