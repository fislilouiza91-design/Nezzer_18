package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnFocusChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmailAutoCompleteEditText f40322a;

    public a(EmailAutoCompleteEditText emailAutoCompleteEditText) {
        this.f40322a = emailAutoCompleteEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355931937")) {
            iSurgeon.surgeon$dispatch("1355931937", new Object[]{this, view, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            EmailAutoCompleteEditText emailAutoCompleteEditText = this.f40322a;
            String string = emailAutoCompleteEditText.getText().toString();
            if ("".equals(string)) {
                return;
            }
            emailAutoCompleteEditText.performFiltering(string, 0);
        }
    }
}
