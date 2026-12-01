package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import oj1.d;
import oj1.e;
import oj1.f;
import oj1.j;
import oj1.l;
import oj1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {
    public static final l m = new l(0.5f);
    public d a = new m();
    public d b = new m();
    public d c = new m();
    public d d = new m();
    public oj1.c e = new oj1.a(BitmapDescriptorFactory.HUE_RED);
    public oj1.c f = new oj1.a(BitmapDescriptorFactory.HUE_RED);
    public oj1.c g = new oj1.a(BitmapDescriptorFactory.HUE_RED);
    public oj1.c h = new oj1.a(BitmapDescriptorFactory.HUE_RED);
    public f i = new f();
    public f j = new f();
    public f k = new f();
    public f l = new f();

    /* JADX INFO: renamed from: com.google.android.material.shape.a$a, reason: collision with other inner class name */
    public static final class C0032a {

        @NonNull
        public d a = new m();

        @NonNull
        public d b = new m();

        @NonNull
        public d c = new m();

        @NonNull
        public d d = new m();

        @NonNull
        public oj1.c e = new oj1.a(BitmapDescriptorFactory.HUE_RED);

        @NonNull
        public oj1.c f = new oj1.a(BitmapDescriptorFactory.HUE_RED);

        @NonNull
        public oj1.c g = new oj1.a(BitmapDescriptorFactory.HUE_RED);

        @NonNull
        public oj1.c h = new oj1.a(BitmapDescriptorFactory.HUE_RED);

        @NonNull
        public f i = new f();

        @NonNull
        public f j = new f();

        @NonNull
        public f k = new f();

        @NonNull
        public f l = new f();

        public static float b(d dVar) {
            if (dVar instanceof m) {
                return -1.0f;
            }
            boolean z = dVar instanceof e;
            return -1.0f;
        }

        @NonNull
        public final a a() {
            a aVar = new a();
            aVar.a = this.a;
            aVar.b = this.b;
            aVar.c = this.c;
            aVar.d = this.d;
            aVar.e = this.e;
            aVar.f = this.f;
            aVar.g = this.g;
            aVar.h = this.h;
            aVar.i = this.i;
            aVar.j = this.j;
            aVar.k = this.k;
            aVar.l = this.l;
            return aVar;
        }

        @NonNull
        public final void c(@Dimension float f) {
            this.e = new oj1.a(f);
            this.f = new oj1.a(f);
            this.g = new oj1.a(f);
            this.h = new oj1.a(f);
        }
    }

    @NonNull
    public static C0032a a(Context context, @StyleRes int i, @StyleRes int i2, @NonNull oj1.c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, com.aliexpress.app.d.l3);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            oj1.c cVarD = d(typedArrayObtainStyledAttributes, 5, cVar);
            oj1.c cVarD2 = d(typedArrayObtainStyledAttributes, 8, cVarD);
            oj1.c cVarD3 = d(typedArrayObtainStyledAttributes, 9, cVarD);
            oj1.c cVarD4 = d(typedArrayObtainStyledAttributes, 7, cVarD);
            oj1.c cVarD5 = d(typedArrayObtainStyledAttributes, 6, cVarD);
            C0032a c0032a = new C0032a();
            d dVarA = j.a(i4);
            c0032a.a = dVarA;
            C0032a.b(dVarA);
            c0032a.e = cVarD2;
            d dVarA2 = j.a(i5);
            c0032a.b = dVarA2;
            C0032a.b(dVarA2);
            c0032a.f = cVarD3;
            d dVarA3 = j.a(i6);
            c0032a.c = dVarA3;
            C0032a.b(dVarA3);
            c0032a.g = cVarD4;
            d dVarA4 = j.a(i7);
            c0032a.d = dVarA4;
            C0032a.b(dVarA4);
            c0032a.h = cVarD5;
            return c0032a;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static C0032a b(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        return c(context, attributeSet, i, i2, new oj1.a(0));
    }

    @NonNull
    public static C0032a c(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, @NonNull oj1.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.p2, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    @NonNull
    public static oj1.c d(TypedArray typedArray, int i, @NonNull oj1.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new oj1.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean e(@NonNull RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof m) && (this.a instanceof m) && (this.c instanceof m) && (this.d instanceof m));
    }

    @NonNull
    public final C0032a f() {
        C0032a c0032a = new C0032a();
        c0032a.a = new m();
        c0032a.b = new m();
        c0032a.c = new m();
        c0032a.d = new m();
        c0032a.e = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        c0032a.f = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        c0032a.g = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        c0032a.h = new oj1.a(BitmapDescriptorFactory.HUE_RED);
        c0032a.i = new f();
        c0032a.j = new f();
        c0032a.k = new f();
        new f();
        c0032a.a = this.a;
        c0032a.b = this.b;
        c0032a.c = this.c;
        c0032a.d = this.d;
        c0032a.e = this.e;
        c0032a.f = this.f;
        c0032a.g = this.g;
        c0032a.h = this.h;
        c0032a.i = this.i;
        c0032a.j = this.j;
        c0032a.k = this.k;
        c0032a.l = this.l;
        return c0032a;
    }

    @NonNull
    public final a g(float f) {
        C0032a c0032aF = f();
        c0032aF.c(f);
        return c0032aF.a();
    }
}
