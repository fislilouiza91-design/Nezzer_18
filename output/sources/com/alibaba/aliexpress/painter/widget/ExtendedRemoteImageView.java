package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExtendedRemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @ViewDebug.ExportedProperty(category = "ae")
    public int C;

    @ViewDebug.ExportedProperty(category = "ae")
    public int D;

    public ExtendedRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = 1;
        this.D = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176482723")) {
            iSurgeon.surgeon$dispatch("1176482723", new Object[]{this, context, attributeSet});
            return;
        }
        setFadeIn(false);
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25030h4, 0, 0);
        this.C = typedArrayObtainStyledAttributes.getInt(12, 0);
        this.D = typedArrayObtainStyledAttributes.getInt(11, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getH() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1038630638") ? ((Integer) iSurgeon.surgeon$dispatch("1038630638", new Object[]{this})).intValue() : this.D;
    }

    public int getW() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1039077503") ? ((Integer) iSurgeon.surgeon$dispatch("1039077503", new Object[]{this})).intValue() : this.C;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i12, int i13) {
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689982974")) {
            iSurgeon.surgeon$dispatch("1689982974", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        setMeasuredDimension(View.getDefaultSize(0, i12), View.getDefaultSize(0, i13));
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, UCCore.VERIFY_POLICY_QUICK);
        int i15 = this.C;
        super.onMeasure(iMakeMeasureSpec, (i15 == 0 || (i14 = this.D) == 0) ? iMakeMeasureSpec : View.MeasureSpec.makeMeasureSpec(((int) (((double) (measuredWidth * i14)) * 1.0d)) / i15, UCCore.VERIFY_POLICY_QUICK));
    }

    public void setWH(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114291638")) {
            iSurgeon.surgeon$dispatch("-114291638", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.C = i12;
        this.D = i13;
        requestLayout();
    }
}
