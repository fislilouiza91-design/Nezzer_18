package com.aliexpress.module.shopcart.v3.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.aliexpress.service.utils.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TouchDelegateButton extends AppCompatButton {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37263h;

    public TouchDelegateButton(Context context) {
        super(context);
        this.f37256a = 0;
        this.f37257b = 0;
        this.f37258c = 0;
        this.f37259d = 0;
        this.f37260e = -1;
        this.f37261f = -1;
        this.f37262g = -1;
        this.f37263h = -1;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057190095")) {
            iSurgeon.surgeon$dispatch("-1057190095", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (i12 == this.f37260e && i13 == this.f37263h && i14 == this.f37261f && i15 == this.f37262g) {
            return;
        }
        this.f37260e = i12;
        this.f37263h = i13;
        this.f37261f = i14;
        this.f37262g = i15;
        View view = (View) getParent();
        if (getContext() != null) {
            boolean zP = a.p(getContext());
            int i16 = this.f37256a;
            int i17 = this.f37257b;
            int i18 = this.f37259d;
            int i19 = this.f37258c;
            if (zP) {
                view.setTouchDelegate(new TouchDelegate(new Rect(i12 - i19, i13 - i18, i17 + i14, i16 + i15), this));
            } else {
                view.setTouchDelegate(new TouchDelegate(new Rect(i12 - i17, i13 - i18, i19 + i14, i16 + i15), this));
            }
        }
    }

    public TouchDelegateButton(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f37256a = 0;
        this.f37257b = 0;
        this.f37258c = 0;
        this.f37259d = 0;
        this.f37260e = -1;
        this.f37261f = -1;
        this.f37262g = -1;
        this.f37263h = -1;
        if (isInEditMode() || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.P3)) == null) {
            return;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, InstrumentAPI.support(iSurgeon, "-2137781253") ? ((Integer) iSurgeon.surgeon$dispatch("-2137781253", new Object[]{this, context, Float.valueOf(25.0f)})).intValue() : (int) ((25.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        this.f37256a = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension);
        this.f37257b = (int) typedArrayObtainStyledAttributes.getDimension(3, dimension);
        this.f37258c = (int) typedArrayObtainStyledAttributes.getDimension(2, dimension);
        this.f37259d = (int) typedArrayObtainStyledAttributes.getDimension(4, dimension);
        typedArrayObtainStyledAttributes.recycle();
    }
}
