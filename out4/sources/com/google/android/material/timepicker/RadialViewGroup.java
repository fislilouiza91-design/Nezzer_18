package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;
import oj1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class RadialViewGroup extends ConstraintLayout {
    public final a m;
    public int n;
    public final MaterialShapeDrawable o;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RadialViewGroup.this.c();
        }
    }

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = ViewCompat.a;
            view.setId(ViewCompat.e.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.m;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if ("skip".equals(getChildAt(i2).getTag())) {
                i++;
            }
        }
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.d(this);
        float f = BitmapDescriptorFactory.HUE_RED;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != 2131362771 && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i4 = this.n;
                androidx.constraintlayout.widget.b.b bVar2 = bVar.h(id).d;
                bVar2.x = 2131362771;
                bVar2.y = i4;
                bVar2.z = f;
                f = (360.0f / (childCount - i)) + f;
            }
        }
        bVar.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFinishInflate() {
        super/*android.view.ViewGroup*/.onFinishInflate();
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.m;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    public final void setBackgroundColor(@ColorInt int i) {
        this.o.setFillColor(ColorStateList.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(2131559943, (ViewGroup) this);
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.o = materialShapeDrawable;
        materialShapeDrawable.setCornerSize(new l(0.5f));
        this.o.setFillColor(ColorStateList.valueOf(-1));
        MaterialShapeDrawable materialShapeDrawable2 = this.o;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.q(this, materialShapeDrawable2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.U2, i, 0);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.m = new a();
        typedArrayObtainStyledAttributes.recycle();
    }
}
