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
import oj1.d;
import oj1.e;
import oj1.f;
import oj1.j;
import oj1.l;
import oj1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l f45701m = new l(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f45702a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f45703b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f45704c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f45705d = new m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public oj1.c f45706e = new oj1.a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public oj1.c f45707f = new oj1.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public oj1.c f45708g = new oj1.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public oj1.c f45709h = new oj1.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f45710i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f45711j = new f();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f45712k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f45713l = new f();

    /* JADX INFO: renamed from: com.google.android.material.shape.a$a, reason: collision with other inner class name */
    public static final class C0377a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public d f45714a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public d f45715b = new m();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public d f45716c = new m();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public d f45717d = new m();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public oj1.c f45718e = new oj1.a(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public oj1.c f45719f = new oj1.a(0.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NonNull
        public oj1.c f45720g = new oj1.a(0.0f);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        public oj1.c f45721h = new oj1.a(0.0f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        public f f45722i = new f();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public f f45723j = new f();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NonNull
        public f f45724k = new f();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        public f f45725l = new f();

        public static float b(d dVar) {
            if (dVar instanceof m) {
                return -1.0f;
            }
            boolean z12 = dVar instanceof e;
            return -1.0f;
        }

        @NonNull
        public final a a() {
            a aVar = new a();
            aVar.f45702a = this.f45714a;
            aVar.f45703b = this.f45715b;
            aVar.f45704c = this.f45716c;
            aVar.f45705d = this.f45717d;
            aVar.f45706e = this.f45718e;
            aVar.f45707f = this.f45719f;
            aVar.f45708g = this.f45720g;
            aVar.f45709h = this.f45721h;
            aVar.f45710i = this.f45722i;
            aVar.f45711j = this.f45723j;
            aVar.f45712k = this.f45724k;
            aVar.f45713l = this.f45725l;
            return aVar;
        }

        @NonNull
        public final void c(@Dimension float f12) {
            this.f45718e = new oj1.a(f12);
            this.f45719f = new oj1.a(f12);
            this.f45720g = new oj1.a(f12);
            this.f45721h = new oj1.a(f12);
        }
    }

    @NonNull
    public static C0377a a(Context context, @StyleRes int i12, @StyleRes int i13, @NonNull oj1.c cVar) {
        if (i13 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i12);
            i12 = i13;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i12, com.aliexpress.app.d.f25051l3);
        try {
            int i14 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i15 = typedArrayObtainStyledAttributes.getInt(3, i14);
            int i16 = typedArrayObtainStyledAttributes.getInt(4, i14);
            int i17 = typedArrayObtainStyledAttributes.getInt(2, i14);
            int i18 = typedArrayObtainStyledAttributes.getInt(1, i14);
            oj1.c cVarD = d(typedArrayObtainStyledAttributes, 5, cVar);
            oj1.c cVarD2 = d(typedArrayObtainStyledAttributes, 8, cVarD);
            oj1.c cVarD3 = d(typedArrayObtainStyledAttributes, 9, cVarD);
            oj1.c cVarD4 = d(typedArrayObtainStyledAttributes, 7, cVarD);
            oj1.c cVarD5 = d(typedArrayObtainStyledAttributes, 6, cVarD);
            C0377a c0377a = new C0377a();
            d dVarA = j.a(i15);
            c0377a.f45714a = dVarA;
            C0377a.b(dVarA);
            c0377a.f45718e = cVarD2;
            d dVarA2 = j.a(i16);
            c0377a.f45715b = dVarA2;
            C0377a.b(dVarA2);
            c0377a.f45719f = cVarD3;
            d dVarA3 = j.a(i17);
            c0377a.f45716c = dVarA3;
            C0377a.b(dVarA3);
            c0377a.f45720g = cVarD4;
            d dVarA4 = j.a(i18);
            c0377a.f45717d = dVarA4;
            C0377a.b(dVarA4);
            c0377a.f45721h = cVarD5;
            return c0377a;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static C0377a b(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i12, @StyleRes int i13) {
        return c(context, attributeSet, i12, i13, new oj1.a(0));
    }

    @NonNull
    public static C0377a c(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i12, @StyleRes int i13, @NonNull oj1.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25070p2, i12, i13);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    @NonNull
    public static oj1.c d(TypedArray typedArray, int i12, @NonNull oj1.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i12);
        if (typedValuePeekValue != null) {
            int i13 = typedValuePeekValue.type;
            if (i13 == 5) {
                return new oj1.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i13 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean e(@NonNull RectF rectF) {
        boolean z12 = this.f45713l.getClass().equals(f.class) && this.f45711j.getClass().equals(f.class) && this.f45710i.getClass().equals(f.class) && this.f45712k.getClass().equals(f.class);
        float fA = this.f45706e.a(rectF);
        return z12 && ((this.f45707f.a(rectF) > fA ? 1 : (this.f45707f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f45709h.a(rectF) > fA ? 1 : (this.f45709h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f45708g.a(rectF) > fA ? 1 : (this.f45708g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f45703b instanceof m) && (this.f45702a instanceof m) && (this.f45704c instanceof m) && (this.f45705d instanceof m));
    }

    @NonNull
    public final C0377a f() {
        C0377a c0377a = new C0377a();
        c0377a.f45714a = new m();
        c0377a.f45715b = new m();
        c0377a.f45716c = new m();
        c0377a.f45717d = new m();
        c0377a.f45718e = new oj1.a(0.0f);
        c0377a.f45719f = new oj1.a(0.0f);
        c0377a.f45720g = new oj1.a(0.0f);
        c0377a.f45721h = new oj1.a(0.0f);
        c0377a.f45722i = new f();
        c0377a.f45723j = new f();
        c0377a.f45724k = new f();
        new f();
        c0377a.f45714a = this.f45702a;
        c0377a.f45715b = this.f45703b;
        c0377a.f45716c = this.f45704c;
        c0377a.f45717d = this.f45705d;
        c0377a.f45718e = this.f45706e;
        c0377a.f45719f = this.f45707f;
        c0377a.f45720g = this.f45708g;
        c0377a.f45721h = this.f45709h;
        c0377a.f45722i = this.f45710i;
        c0377a.f45723j = this.f45711j;
        c0377a.f45724k = this.f45712k;
        c0377a.f45725l = this.f45713l;
        return c0377a;
    }

    @NonNull
    public final a g(float f12) {
        C0377a c0377aF = f();
        c0377aF.c(f12);
        return c0377aF.a();
    }
}
