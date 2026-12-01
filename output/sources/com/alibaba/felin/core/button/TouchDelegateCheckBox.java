package com.alibaba.felin.core.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TouchDelegateCheckBox extends AppCompatCheckBox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11538h;

    public TouchDelegateCheckBox(Context context) {
        super(context);
        this.f11531a = 0;
        this.f11532b = 0;
        this.f11533c = 0;
        this.f11534d = 0;
        this.f11535e = -1;
        this.f11536f = -1;
        this.f11537g = -1;
        this.f11538h = -1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        if (i12 == this.f11535e && i13 == this.f11538h && i14 == this.f11536f && i15 == this.f11537g) {
            return;
        }
        this.f11535e = i12;
        this.f11538h = i13;
        this.f11536f = i14;
        this.f11537g = i15;
        ((View) getParent()).setTouchDelegate(new TouchDelegate(new Rect(i12 - this.f11532b, i13 - this.f11534d, i14 + this.f11533c, i15 + this.f11531a), this));
    }

    public TouchDelegateCheckBox(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f11531a = 0;
        this.f11532b = 0;
        this.f11533c = 0;
        this.f11534d = 0;
        this.f11535e = -1;
        this.f11536f = -1;
        this.f11537g = -1;
        this.f11538h = -1;
        if (isInEditMode() || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Q3)) == null) {
            return;
        }
        float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, (int) ((25.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        this.f11531a = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension);
        this.f11532b = (int) typedArrayObtainStyledAttributes.getDimension(2, dimension);
        this.f11533c = (int) typedArrayObtainStyledAttributes.getDimension(3, dimension);
        this.f11534d = (int) typedArrayObtainStyledAttributes.getDimension(4, dimension);
        typedArrayObtainStyledAttributes.recycle();
    }
}
