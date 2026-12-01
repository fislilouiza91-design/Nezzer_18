package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.a {
    public final String[] A;
    public float B;
    public final ColorStateList C;
    public final ClockHandView p;
    public final Rect q;
    public final RectF r;
    public final SparseArray<TextView> s;
    public final b t;
    public final int[] u;
    public final float[] v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.timepicker.ClockFaceView, com.google.android.material.timepicker.RadialViewGroup] */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ?? r0 = ClockFaceView.this;
            if (!r0.isShown()) {
                return true;
            }
            r0.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = ((r0.getHeight() / 2) - r0.p.b) - r0.w;
            if (height != r0.n) {
                r0.n = height;
                r0.c();
                int i = r0.n;
                ClockHandView clockHandView = r0.p;
                clockHandView.j = i;
                clockHandView.invalidate();
            }
            return true;
        }
    }

    public class b extends androidx.core.view.a {
        public b() {
        }

        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            int iIntValue = ((Integer) view.getTag(2131365013)).intValue();
            if (iIntValue > 0) {
                TextView textView = ClockFaceView.this.s.get(iIntValue - 1);
                if (Build.VERSION.SDK_INT >= 22) {
                    v1.c.a(textView, wVar.a);
                } else {
                    wVar.getClass();
                }
            }
            wVar.m(w.d.a(0, 1, iIntValue, 1, view.isSelected()));
        }
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969818);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float f) {
        if (Math.abs(this.B - f) > 0.001f) {
            this.B = f;
            d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        RadialGradient radialGradient;
        RectF rectF = this.p.e;
        int i = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.s;
            if (i >= sparseArray.size()) {
                return;
            }
            TextView textView = sparseArray.get(i);
            if (textView != null) {
                Rect rect = this.q;
                textView.getDrawingRect(rect);
                rect.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, rect);
                RectF rectF2 = this.r;
                rectF2.set(rect);
                if (RectF.intersects(rectF, rectF2)) {
                    radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.u, this.v, Shader.TileMode.CLAMP);
                } else {
                    radialGradient = null;
                }
                textView.getPaint().setShader(radialGradient);
                textView.invalidate();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.ViewGroup*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(w.c.a(1, this.A.length, 1, false).a);
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.z / Math.max(Math.max(this.x / displayMetrics.heightPixels, this.y / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = new Rect();
        this.r = new RectF();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.s = sparseArray;
        this.v = new float[]{BitmapDescriptorFactory.HUE_RED, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.X, i, 2131952989);
        Resources resources = getResources();
        ColorStateList colorStateListA = lj1.c.a(context, typedArrayObtainStyledAttributes, 1);
        this.C = colorStateListA;
        LayoutInflater.from(context).inflate(2131559942, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(2131364995);
        this.p = clockHandView;
        this.w = resources.getDimensionPixelSize(2131165990);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.u = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.a.add(this);
        int defaultColor = AppCompatResources.getColorStateList(context, 2131100451).getDefaultColor();
        ColorStateList colorStateListA2 = lj1.c.a(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.t = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.A = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i2 = 0; i2 < Math.max(this.A.length, size); i2++) {
            TextView textView = sparseArray.get(i2);
            if (i2 >= this.A.length) {
                removeView(textView);
                sparseArray.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(2131559941, (ViewGroup) this, false);
                    sparseArray.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.A[i2]);
                textView.setTag(2131365013, Integer.valueOf(i2));
                ViewCompat.p(textView, this.t);
                textView.setTextColor(this.C);
            }
        }
        this.x = resources.getDimensionPixelSize(2131166018);
        this.y = resources.getDimensionPixelSize(2131166019);
        this.z = resources.getDimensionPixelSize(2131165996);
    }
}
