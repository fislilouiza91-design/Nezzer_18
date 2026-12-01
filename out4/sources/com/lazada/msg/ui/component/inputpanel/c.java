package com.lazada.msg.ui.component.inputpanel;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.j;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ InputPanel a;

    public c(InputPanel inputPanel) {
        this.a = inputPanel;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354655191")) {
            iSurgeon.surgeon$dispatch("-1354655191", new Object[]{this, editable});
            return;
        }
        String string = editable.toString();
        int length = string.trim().length();
        InputPanel inputPanel = this.a;
        if (length > 0) {
            inputPanel.b.setVisibility(0);
            inputPanel.b.setEnabled(true);
            if (Spannable.class.isInstance(editable)) {
                try {
                    j.a(inputPanel.a.getContext(), editable, inputPanel.emojiPatten);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            inputPanel.b.setVisibility(8);
            inputPanel.b.setEnabled(false);
        }
        MessageLog.d(InputPanel.TAG, "text:".concat(string));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636101190")) {
            iSurgeon.surgeon$dispatch("-1636101190", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990702426")) {
            iSurgeon.surgeon$dispatch("1990702426", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        Event<?> event = new Event<>(InputPanel.EVENT_INPUT_TEXT_CHANGED, charSequence.toString());
        event.arg0 = Integer.valueOf(i);
        event.arg1 = Integer.valueOf(i2);
        event.arg2 = Integer.valueOf(i3);
        this.a.dispatch(event);
    }
}
