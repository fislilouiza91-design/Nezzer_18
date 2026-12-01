package com.lazada.msg.ui.component.translationpanel;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationPanel a;

    public f(TranslationPanel translationPanel) {
        this.a = translationPanel;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665235639")) {
            iSurgeon.surgeon$dispatch("-1665235639", new Object[]{this, editable});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(editable.toString());
        TranslationPanel translationPanel = this.a;
        if (zIsEmpty) {
            translationPanel.setEditTextStatus(false);
        } else {
            translationPanel.setEditTextStatus(true);
        }
        if (Spannable.class.isInstance(editable)) {
            try {
                com.lazada.msg.ui.util.j.a(translationPanel.f.getContext(), editable, translationPanel.emojiPatten);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134996838")) {
            iSurgeon.surgeon$dispatch("-134996838", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952643130")) {
            iSurgeon.surgeon$dispatch("952643130", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
