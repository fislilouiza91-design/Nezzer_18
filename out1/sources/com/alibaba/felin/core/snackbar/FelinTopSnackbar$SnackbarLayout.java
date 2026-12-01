package com.alibaba.felin.core.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.aliexpress.app.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinTopSnackbar$SnackbarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f10065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10067d;

    public interface a {
    }

    public interface b {
    }

    public FelinTopSnackbar$SnackbarLayout(Context context) {
        this(context, null);
    }

    public final boolean a(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f10064a.getPaddingTop() == i11 && this.f10064a.getPaddingBottom() == i12) {
            return z10;
        }
        TextView textView = this.f10064a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.e.g(textView)) {
            ViewCompat.e.k(textView, ViewCompat.e.f(textView), i11, ViewCompat.e.e(textView), i12);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i11, textView.getPaddingRight(), i12);
        return true;
    }

    public void animateChildrenIn(int i10, int i11) {
        TextView textView = this.f10064a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        textView.setAlpha(0.0f);
        d1 d1VarA = ViewCompat.a(this.f10064a);
        d1VarA.a(1.0f);
        long j10 = i11;
        d1VarA.c(j10);
        long j11 = i10;
        d1VarA.f(j11);
        d1VarA.g();
        if (this.f10065b.getVisibility() == 0) {
            this.f10065b.setAlpha(0.0f);
            d1 d1VarA2 = ViewCompat.a(this.f10065b);
            d1VarA2.a(1.0f);
            d1VarA2.c(j10);
            d1VarA2.f(j11);
            d1VarA2.g();
        }
    }

    public void animateChildrenOut(int i10, int i11) {
        TextView textView = this.f10064a;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        textView.setAlpha(1.0f);
        d1 d1VarA = ViewCompat.a(this.f10064a);
        d1VarA.a(0.0f);
        long j10 = i11;
        d1VarA.c(j10);
        long j11 = i10;
        d1VarA.f(j11);
        d1VarA.g();
        if (this.f10065b.getVisibility() == 0) {
            this.f10065b.setAlpha(1.0f);
            d1 d1VarA2 = ViewCompat.a(this.f10065b);
            d1VarA2.a(0.0f);
            d1VarA2.c(j10);
            d1VarA2.f(j11);
            d1VarA2.g();
        }
    }

    public Button getActionView() {
        return this.f10065b;
    }

    public TextView getMessageView() {
        return this.f10064a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f10064a = (TextView) findViewById(2131366459);
        this.f10065b = (Button) findViewById(2131366458);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        super.onMeasure(i10, i11);
        if (this.f10066c > 0) {
            int measuredWidth = getMeasuredWidth();
            int i13 = this.f10066c;
            if (measuredWidth > i13) {
                i10 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                super.onMeasure(i10, i11);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(2131165571);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(2131165570);
        boolean z10 = this.f10064a.getLayout().getLineCount() > 1;
        if (!z10 || (i12 = this.f10067d) <= 0 || this.f10065b.getMeasuredWidth() <= i12) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setOnAttachStateChangeListener(a aVar) {
    }

    public void setOnLayoutChangeListener(b bVar) {
    }

    public FelinTopSnackbar$SnackbarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.s3);
        this.f10066c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f10067d = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.s(this, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        LayoutInflater.from(context).inflate(2131559249, this);
        WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
        ViewCompat.g.f(this, 1);
    }
}
