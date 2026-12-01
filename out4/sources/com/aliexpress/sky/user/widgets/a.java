package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnFocusChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EmailAutoCompleteEditText a;

    public a(EmailAutoCompleteEditText emailAutoCompleteEditText) {
        this.a = emailAutoCompleteEditText;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.widget.EditText, com.aliexpress.sky.user.widgets.EmailAutoCompleteEditText] */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355931937")) {
            iSurgeon.surgeon$dispatch("1355931937", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            ?? r5 = this.a;
            String string = r5.getText().toString();
            if ("".equals(string)) {
                return;
            }
            r5.performFiltering(string, 0);
        }
    }
}
