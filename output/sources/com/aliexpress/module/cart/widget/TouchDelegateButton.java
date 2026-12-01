package com.aliexpress.module.cart.widget;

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
    public final int f29650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29657h;

    public TouchDelegateButton(Context context) {
        super(context);
        this.f29650a = 0;
        this.f29651b = 0;
        this.f29652c = 0;
        this.f29653d = 0;
        this.f29654e = -1;
        this.f29655f = -1;
        this.f29656g = -1;
        this.f29657h = -1;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964723776")) {
            iSurgeon.surgeon$dispatch("-1964723776", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        super.onLayout(z12, i12, i13, i14, i15);
        if (i12 == this.f29654e && i13 == this.f29657h && i14 == this.f29655f && i15 == this.f29656g) {
            return;
        }
        this.f29654e = i12;
        this.f29657h = i13;
        this.f29655f = i14;
        this.f29656g = i15;
        View view = (View) getParent();
        if (getContext() != null) {
            boolean zP = com.aliexpress.service.utils.a.p(getContext());
            int i16 = this.f29650a;
            int i17 = this.f29651b;
            int i18 = this.f29653d;
            int i19 = this.f29652c;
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
        this.f29650a = 0;
        this.f29651b = 0;
        this.f29652c = 0;
        this.f29653d = 0;
        this.f29654e = -1;
        this.f29655f = -1;
        this.f29656g = -1;
        this.f29657h = -1;
        try {
            if (isInEditMode() || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.P3)) == null) {
                return;
            }
            ISurgeon iSurgeon = $surgeonFlag;
            float dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, InstrumentAPI.support(iSurgeon, "597969098") ? ((Integer) iSurgeon.surgeon$dispatch("597969098", new Object[]{this, context, Float.valueOf(25.0f)})).intValue() : (int) ((25.0f * context.getResources().getDisplayMetrics().density) + 0.5f));
            this.f29650a = (int) typedArrayObtainStyledAttributes.getDimension(1, dimension);
            this.f29651b = (int) typedArrayObtainStyledAttributes.getDimension(3, dimension);
            this.f29652c = (int) typedArrayObtainStyledAttributes.getDimension(2, dimension);
            this.f29653d = (int) typedArrayObtainStyledAttributes.getDimension(4, dimension);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception unused) {
        }
    }
}
