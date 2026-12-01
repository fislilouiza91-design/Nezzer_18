package com.aliexpress.sky.user.widgets;

import android.content.Context;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyTextInputLayout extends TextInputLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public SkyTextInputLayout(Context context) {
        super(context);
    }

    public void setErrorMovementMethod(MovementMethod movementMethod) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366330923")) {
            iSurgeon.surgeon$dispatch("-1366330923", new Object[]{this, movementMethod});
            return;
        }
        View viewFindViewById = findViewById(2131366777);
        if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setMovementMethod(movementMethod);
        }
    }

    public SkyTextInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SkyTextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
