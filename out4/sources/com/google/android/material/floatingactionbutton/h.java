package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import oj1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h {
    public static final h2.a E = aj1.a.c;
    public static final int[] F = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_enabled};
    public static final int[] K = new int[0];

    @Nullable
    public j D;

    @Nullable
    public com.google.android.material.shape.a a;

    @Nullable
    public MaterialShapeDrawable b;

    @Nullable
    public Drawable c;

    @Nullable
    public com.google.android.material.floatingactionbutton.c d;

    @Nullable
    public LayerDrawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;

    @Nullable
    public aj1.h l;

    @Nullable
    public aj1.h m;

    @Nullable
    public Animator n;

    @Nullable
    public aj1.h o;

    @Nullable
    public aj1.h p;
    public float q;
    public int s;
    public ArrayList<Animator.AnimatorListener> u;
    public ArrayList<Animator.AnimatorListener> v;
    public ArrayList<e> w;
    public final FloatingActionButton x;
    public final FloatingActionButton.b y;
    public boolean g = true;
    public float r = 1.0f;
    public int t = 0;
    public final Rect z = new Rect();
    public final RectF A = new RectF();
    public final RectF B = new RectF();
    public final Matrix C = new Matrix();

    public class a extends aj1.g {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            h.this.r = f;
            float[] fArr = this.a;
            matrix.getValues(fArr);
            float[] fArr2 = this.b;
            matrix2.getValues(fArr2);
            for (int i = 0; i < 9; i++) {
                float f2 = fArr2[i];
                float f3 = fArr[i];
                fArr2[i] = androidx.appcompat.graphics.drawable.a.a(f2, f3, f, f3);
            }
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    public class b extends g {
        @Override // com.google.android.material.floatingactionbutton.h.g
        public final float a() {
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public class c extends g {
        public final /* synthetic */ k e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(k kVar) {
            super(kVar);
            this.e = kVar;
        }

        @Override // com.google.android.material.floatingactionbutton.h.g
        public final float a() {
            k kVar = this.e;
            return kVar.h + kVar.i;
        }
    }

    public class d extends g {
        public final /* synthetic */ k e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(kVar);
            this.e = kVar;
        }

        @Override // com.google.android.material.floatingactionbutton.h.g
        public final float a() {
            k kVar = this.e;
            return kVar.h + kVar.j;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public class f extends g {
        public final /* synthetic */ k e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(kVar);
            this.e = kVar;
        }

        @Override // com.google.android.material.floatingactionbutton.h.g
        public final float a() {
            return this.e.h;
        }
    }

    public abstract class g extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;
        public float c;
        public final /* synthetic */ k d;

        public g(k kVar) {
            this.d = kVar;
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f = (int) this.c;
            MaterialShapeDrawable materialShapeDrawable = this.d.b;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.setElevation(f);
            }
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            boolean z = this.a;
            k kVar = this.d;
            if (!z) {
                MaterialShapeDrawable materialShapeDrawable = kVar.b;
                this.b = materialShapeDrawable == null ? BitmapDescriptorFactory.HUE_RED : materialShapeDrawable.getElevation();
                this.c = a();
                this.a = true;
            }
            float f = this.b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.c - f)) + f);
            MaterialShapeDrawable materialShapeDrawable2 = kVar.b;
            if (materialShapeDrawable2 != null) {
                materialShapeDrawable2.setElevation(animatedFraction);
            }
        }
    }

    public h(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.x = floatingActionButton;
        this.y = bVar;
        com.google.android.material.internal.g gVar = new com.google.android.material.internal.g();
        k kVar = (k) this;
        gVar.a(F, c(new d(kVar)));
        gVar.a(G, c(new c(kVar)));
        gVar.a(H, c(new c(kVar)));
        gVar.a(I, c(new c(kVar)));
        gVar.a(J, c(new f(kVar)));
        gVar.a(K, c(new b(kVar)));
        this.q = floatingActionButton.getRotation();
    }

    @NonNull
    public static ValueAnimator c(@NonNull g gVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(E);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(gVar);
        valueAnimator.addUpdateListener(gVar);
        valueAnimator.setFloatValues(BitmapDescriptorFactory.HUE_RED, 1.0f);
        return valueAnimator;
    }

    public final void a(float f2, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.x.getDrawable();
        if (drawable == null || this.s == 0) {
            return;
        }
        RectF rectF = this.A;
        RectF rectF2 = this.B;
        rectF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f3 = this.s;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f3, f3);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f4 = this.s / 2.0f;
        matrix.postScale(f2, f2, f4, f4);
    }

    @NonNull
    public final AnimatorSet b(@NonNull aj1.h hVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.x;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        hVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        hVar.f("scale").a(objectAnimatorOfFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            i iVar = new i();
            iVar.a = new FloatEvaluator();
            objectAnimatorOfFloat2.setEvaluator(iVar);
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        hVar.f("scale").a(objectAnimatorOfFloat3);
        if (i == 26) {
            i iVar2 = new i();
            iVar2.a = new FloatEvaluator();
            objectAnimatorOfFloat3.setEvaluator(iVar2);
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.C;
        a(f4, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new aj1.f(), new a(), new Matrix(matrix));
        hVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        aj1.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    public float d() {
        throw null;
    }

    public void e(@NonNull Rect rect) {
        int sizeDimension = this.f ? (this.k - this.x.getSizeDimension()) / 2 : 0;
        float fD = this.g ? d() + this.j : BitmapDescriptorFactory.HUE_RED;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fD));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fD * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void f(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        throw null;
    }

    public void g() {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i(int[] iArr) {
        throw null;
    }

    public void j(float f2, float f3, float f4) {
        throw null;
    }

    public final void k() {
        ArrayList<e> arrayList = this.w;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void l(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            p1.a.b.h(drawable, mj1.a.b(colorStateList));
        }
    }

    public final void m(@NonNull com.google.android.material.shape.a aVar) {
        this.a = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(aVar);
        }
        Object obj = this.c;
        if (obj instanceof p) {
            ((p) obj).setShapeAppearanceModel(aVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.d;
        if (cVar != null) {
            cVar.o = aVar;
            cVar.invalidateSelf();
        }
    }

    public boolean n() {
        throw null;
    }

    public void o() {
        throw null;
    }

    public final void p() {
        Rect rect = this.z;
        e(rect);
        androidx.core.util.g.d(this.e, "Didn't initialize content background");
        boolean zN = n();
        FloatingActionButton.b bVar = this.y;
        if (zN) {
            super/*android.widget.ImageButton*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.e;
            if (layerDrawable != null) {
                super/*android.widget.ImageButton*/.setBackgroundDrawable(layerDrawable);
            } else {
                bVar.getClass();
            }
        }
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.shadowPadding.set(i, i2, i3, i4);
        floatingActionButton.setPadding(floatingActionButton.i + i, floatingActionButton.i + i2, floatingActionButton.i + i3, floatingActionButton.i + i4);
    }
}
