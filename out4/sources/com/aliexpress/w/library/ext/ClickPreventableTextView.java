package com.aliexpress.w.library.ext;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ClickPreventableTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean mLinkHitFlag;

    public ClickPreventableTextView(Context context) {
        super(context);
        this.mLinkHitFlag = false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036803871")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1036803871", new Object[]{this, motionEvent})).booleanValue();
        }
        this.mLinkHitFlag = false;
        super/*android.widget.TextView*/.onTouchEvent(motionEvent);
        return this.mLinkHitFlag;
    }

    public ClickPreventableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLinkHitFlag = false;
    }

    public ClickPreventableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLinkHitFlag = false;
    }
}
