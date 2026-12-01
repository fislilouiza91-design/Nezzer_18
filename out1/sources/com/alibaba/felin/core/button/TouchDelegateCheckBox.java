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
    public final int f9422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9429h;

    public TouchDelegateCheckBox(Context context) {
        super(context);
        this.f9422a = 0;
        this.f9423b = 0;
        this.f9424c = 0;
        this.f9425d = 0;
        this.f9426e = -1;
        this.f9427f = -1;
        this.f9428g = -1;
        this.f9429h = -1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (i10 == this.f9426e && i11 == this.f9429h && i12 == this.f9427f && i13 == this.f9428g) {
            return;
        }
        this.f9426e = i10;
        this.f9429h = i11;
        this.f9427f = i12;
        this.f9428g = i13;
        ((View) getParent()).setTouchDelegate(new TouchDelegate(new Rect(i10 - this.f9423b, i11 - this.f9425d, i12 + this.f9424c, i13 + this.f9422a), this));
    }

    public TouchDelegateCheckBox(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.f9422a = 0;
        this.f9423b = 0;
        this.f9424c = 0;
        this.f9425d = 0;
        this.f9426e = -1;
        this.f9427f = -1;
        this.f9428g = -1;
        this.f9429h = -1;
        if (isInEditMode() || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Q3)) == null) {
            return;
        }
        float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, (int) ((25.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
        this.f9422a = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension);
        this.f9423b = (int) typedArrayObtainStyledAttributes.getDimension(2, dimension);
        this.f9424c = (int) typedArrayObtainStyledAttributes.getDimension(3, dimension);
        this.f9425d = (int) typedArrayObtainStyledAttributes.getDimension(4, dimension);
        typedArrayObtainStyledAttributes.recycle();
    }
}
