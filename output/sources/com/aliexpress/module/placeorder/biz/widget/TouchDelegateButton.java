package com.aliexpress.module.placeorder.biz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TouchDelegateButton extends AppCompatButton {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34454h;

    public TouchDelegateButton(Context context) {
        super(context);
        this.f34447a = 0;
        this.f34448b = 0;
        this.f34449c = 0;
        this.f34450d = 0;
        this.f34451e = -1;
        this.f34452f = -1;
        this.f34453g = -1;
        this.f34454h = -1;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157584172")) {
            iSurgeon.surgeon$dispatch("-1157584172", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (i12 == this.f34451e && i13 == this.f34454h && i14 == this.f34452f && i15 == this.f34453g) {
            return;
        }
        this.f34451e = i12;
        this.f34454h = i13;
        this.f34452f = i14;
        this.f34453g = i15;
        View view = (View) getParent();
        if (getContext() != null) {
            boolean zP = com.aliexpress.service.utils.a.p(getContext());
            int i16 = this.f34447a;
            int i17 = this.f34448b;
            int i18 = this.f34450d;
            int i19 = this.f34449c;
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
        this.f34447a = 0;
        this.f34448b = 0;
        this.f34449c = 0;
        this.f34450d = 0;
        this.f34451e = -1;
        this.f34452f = -1;
        this.f34453g = -1;
        this.f34454h = -1;
        if (isInEditMode() || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.P3)) == null) {
            return;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, InstrumentAPI.support(iSurgeon, "1835246814") ? ((Integer) iSurgeon.surgeon$dispatch("1835246814", new Object[]{this, context, Float.valueOf(25.0f)})).intValue() : (int) ((25.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        this.f34447a = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension);
        this.f34448b = (int) typedArrayObtainStyledAttributes.getDimension(3, dimension);
        this.f34449c = (int) typedArrayObtainStyledAttributes.getDimension(2, dimension);
        this.f34450d = (int) typedArrayObtainStyledAttributes.getDimension(4, dimension);
        typedArrayObtainStyledAttributes.recycle();
    }
}
