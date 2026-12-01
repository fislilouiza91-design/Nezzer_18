package cj1;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.MaterialShapeDrawable;
import oj1.e;
import oj1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c {
    public static final int[] s = {R.attr.state_checked};
    public static final double t = Math.cos(Math.toRadians(45.0d));

    @NonNull
    public final MaterialCardView a;

    @NonNull
    public final MaterialShapeDrawable c;

    @NonNull
    public final MaterialShapeDrawable d;

    @Dimension
    public int e;

    @Dimension
    public int f;

    @Dimension
    public int g;

    @Nullable
    public Drawable h;

    @Nullable
    public Drawable i;

    @Nullable
    public ColorStateList j;

    @Nullable
    public ColorStateList k;

    @Nullable
    public com.google.android.material.shape.a l;

    @Nullable
    public ColorStateList m;

    @Nullable
    public RippleDrawable n;

    @Nullable
    public LayerDrawable o;

    @Nullable
    public MaterialShapeDrawable p;
    public boolean r;

    @NonNull
    public final Rect b = new Rect();
    public boolean q = false;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i) {
        this.a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i, 2131952912);
        this.c = materialShapeDrawable;
        materialShapeDrawable.h(materialCardView.getContext());
        materialShapeDrawable.setShadowColor(-12303292);
        com.google.android.material.shape.a.C0032a c0032aF = materialShapeDrawable.getShapeAppearanceModel().f();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, d.P, i, 2131952015);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            c0032aF.c(typedArrayObtainStyledAttributes.getDimension(3, BitmapDescriptorFactory.HUE_RED));
        }
        this.d = new MaterialShapeDrawable();
        f(c0032aF.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(oj1.d dVar, float f) {
        if (dVar instanceof m) {
            return (float) ((1.0d - t) * ((double) f));
        }
        return dVar instanceof e ? f / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    public final float a() {
        oj1.d dVar = this.l.a;
        MaterialShapeDrawable materialShapeDrawable = this.c;
        return Math.max(Math.max(b(dVar, materialShapeDrawable.getTopLeftCornerResolvedSize()), b(this.l.b, materialShapeDrawable.getTopRightCornerResolvedSize())), Math.max(b(this.l.c, materialShapeDrawable.getBottomRightCornerResolvedSize()), b(this.l.d, materialShapeDrawable.getBottomLeftCornerResolvedSize())));
    }

    @NonNull
    public final LayerDrawable c() {
        if (this.n == null) {
            this.p = new MaterialShapeDrawable(this.l);
            this.n = new RippleDrawable(this.j, null, this.p);
        }
        if (this.o == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = this.i;
            if (drawable != null) {
                stateListDrawable.addState(s, drawable);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.n, this.d, stateListDrawable});
            this.o = layerDrawable;
            layerDrawable.setId(2, 2131365119);
        }
        return this.o;
    }

    @NonNull
    public final b d(Drawable drawable) {
        int iCeil;
        int i;
        MaterialCardView materialCardView = this.a;
        if (materialCardView.getUseCompatPadding()) {
            float maxCardElevation = materialCardView.getMaxCardElevation() * 1.5f;
            boolean zG = g();
            float fA = BitmapDescriptorFactory.HUE_RED;
            int iCeil2 = (int) Math.ceil(maxCardElevation + (zG ? a() : BitmapDescriptorFactory.HUE_RED));
            float maxCardElevation2 = materialCardView.getMaxCardElevation();
            if (g()) {
                fA = a();
            }
            iCeil = (int) Math.ceil(maxCardElevation2 + fA);
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new b(drawable, iCeil, i, iCeil, i);
    }

    public final void e(@Nullable Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            Drawable drawableD = p1.a.d(drawable.mutate());
            this.i = drawableD;
            p1.a.b.h(drawableD, this.k);
        }
        if (this.o != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = this.i;
            if (drawable2 != null) {
                stateListDrawable.addState(s, drawable2);
            }
            this.o.setDrawableByLayerId(2131365119, stateListDrawable);
        }
    }

    public final void f(@NonNull com.google.android.material.shape.a aVar) {
        this.l = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.c;
        materialShapeDrawable.setShapeAppearanceModel(aVar);
        materialShapeDrawable.setShadowBitmapDrawingEnable(!materialShapeDrawable.a.a.e(materialShapeDrawable.getBoundsAsRectF()));
        MaterialShapeDrawable materialShapeDrawable2 = this.d;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(aVar);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.p;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(aVar);
        }
    }

    public final boolean g() {
        MaterialCardView materialCardView = this.a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        MaterialShapeDrawable materialShapeDrawable = this.c;
        return materialShapeDrawable.a.a.e(materialShapeDrawable.getBoundsAsRectF()) && materialCardView.getUseCompatPadding();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final void h() {
        boolean z;
        MaterialCardView materialCardView = this.a;
        if (materialCardView.getPreventCornerOverlap()) {
            MaterialShapeDrawable materialShapeDrawable = this.c;
            if (materialShapeDrawable.a.a.e(materialShapeDrawable.getBoundsAsRectF())) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        float cardViewRadius = BitmapDescriptorFactory.HUE_RED;
        float fA = (z || g()) ? a() : BitmapDescriptorFactory.HUE_RED;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        materialCardView.setAncestorContentPadding(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.FrameLayout, com.google.android.material.card.MaterialCardView] */
    public final void i() {
        boolean z = this.q;
        ?? r1 = this.a;
        if (!z) {
            r1.setBackgroundInternal(d(this.c));
        }
        r1.setForeground(d(this.h));
    }
}
