package com.aliexpress.sky.user.widgets.verifyPhoneNumWidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import c71.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class VerifyCodeCustomEditText extends AppCompatEditText {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;

    public VerifyCodeCustomEditText(Context context) {
        super(context);
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691565709")) {
            iSurgeon.surgeon$dispatch("-691565709", new Object[]{this});
        } else {
            this.a = new a(null, true);
        }
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391435373")) {
            return (InputConnection) iSurgeon.surgeon$dispatch("1391435373", new Object[]{this, editorInfo});
        }
        this.a.setTarget(super.onCreateInputConnection(editorInfo));
        return this.a;
    }

    public VerifyCodeCustomEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public VerifyCodeCustomEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
