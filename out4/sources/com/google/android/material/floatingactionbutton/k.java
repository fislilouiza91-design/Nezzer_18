package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(21)
public final class k extends h {

    public static class a extends MaterialShapeDrawable {
        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final float d() {
        return this.x.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void e(@NonNull Rect rect) {
        if (FloatingActionButton.this.compatPadding) {
            super.e(rect);
            return;
        }
        if (this.f) {
            FloatingActionButton floatingActionButton = this.x;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i = this.k;
            if (sizeDimension < i) {
                int sizeDimension2 = (i - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void f(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        com.google.android.material.shape.a aVar = this.a;
        aVar.getClass();
        a aVar2 = new a(aVar);
        this.b = aVar2;
        aVar2.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        MaterialShapeDrawable materialShapeDrawable = this.b;
        FloatingActionButton floatingActionButton = this.x;
        materialShapeDrawable.h(floatingActionButton.getContext());
        if (i > 0) {
            Context context = floatingActionButton.getContext();
            com.google.android.material.shape.a aVar3 = this.a;
            aVar3.getClass();
            c cVar = new c(aVar3);
            int iB = ContextCompat.b(context, 2131100125);
            int iB2 = ContextCompat.b(context, 2131100124);
            int iB3 = ContextCompat.b(context, 2131100122);
            int iB4 = ContextCompat.b(context, 2131100123);
            cVar.i = iB;
            cVar.j = iB2;
            cVar.k = iB3;
            cVar.l = iB4;
            float f = i;
            if (cVar.h != f) {
                cVar.h = f;
                cVar.b.setStrokeWidth(f * 1.3333f);
                cVar.n = true;
                cVar.invalidateSelf();
            }
            if (colorStateList != null) {
                cVar.m = colorStateList.getColorForState(cVar.getState(), cVar.m);
            }
            cVar.p = colorStateList;
            cVar.n = true;
            cVar.invalidateSelf();
            this.d = cVar;
            c cVar2 = this.d;
            cVar2.getClass();
            MaterialShapeDrawable materialShapeDrawable2 = this.b;
            materialShapeDrawable2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{cVar2, materialShapeDrawable2});
        } else {
            this.d = null;
            layerDrawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(mj1.a.b(colorStateList2), layerDrawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void g() {
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void h() {
        p();
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void i(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.x;
            if (!floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(BitmapDescriptorFactory.HUE_RED);
                floatingActionButton.setTranslationZ(BitmapDescriptorFactory.HUE_RED);
                return;
            }
            floatingActionButton.setElevation(this.h);
            if (floatingActionButton.isPressed()) {
                floatingActionButton.setTranslationZ(this.j);
            } else if (floatingActionButton.isFocused() || floatingActionButton.isHovered()) {
                floatingActionButton.setTranslationZ(this.i);
            } else {
                floatingActionButton.setTranslationZ(BitmapDescriptorFactory.HUE_RED);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.floatingactionbutton.h
    public final void j(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.x;
        if (i == 21) {
            floatingActionButton.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(h.F, q(f, f3));
            stateListAnimator.addState(h.G, q(f, f2));
            stateListAnimator.addState(h.H, q(f, f2));
            stateListAnimator.addState(h.I, q(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, BitmapDescriptorFactory.HUE_RED).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(h.E);
            stateListAnimator.addState(h.J, animatorSet);
            stateListAnimator.addState(h.K, q(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED));
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (n()) {
            p();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void l(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(mj1.a.b(colorStateList));
        } else {
            super.l(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final boolean n() {
        if (FloatingActionButton.this.compatPadding) {
            return true;
        }
        return this.f && this.x.getSizeDimension() < this.k;
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void o() {
    }

    @NonNull
    public final AnimatorSet q(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.x;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(h.E);
        return animatorSet;
    }
}
