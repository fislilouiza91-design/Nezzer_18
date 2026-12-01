package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyEmailEditText extends SkyAutoCompleteTextViewWithClear {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
    }

    public SkyEmailEditText(Context context) {
        super(context);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499346979")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1499346979", new Object[]{this, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 == 4) {
            keyEvent.getAction();
        }
        return super.onKeyPreIme(i12, keyEvent);
    }

    public void setOnSoftKeyBoardHiddenListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738994842")) {
            iSurgeon.surgeon$dispatch("738994842", new Object[]{this, aVar});
        }
    }

    public SkyEmailEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SkyEmailEditText(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
