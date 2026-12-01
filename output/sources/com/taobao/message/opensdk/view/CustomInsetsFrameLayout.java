package com.taobao.message.opensdk.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class CustomInsetsFrameLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int[] mInsets;

    public CustomInsetsFrameLayout(Context context) {
        super(context);
        this.mInsets = new int[4];
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855373669")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-855373669", new Object[]{this, rect})).booleanValue();
        }
        int[] iArr = this.mInsets;
        iArr[0] = rect.left;
        iArr[1] = rect.top;
        iArr[2] = rect.right;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        return super.fitSystemWindows(rect);
    }

    public final int[] getInsets() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-455953429") ? (int[]) iSurgeon.surgeon$dispatch("-455953429", new Object[]{this}) : this.mInsets;
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = new int[4];
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mInsets = new int[4];
    }
}
