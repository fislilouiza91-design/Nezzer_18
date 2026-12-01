package com.google.android.material.transformation;

import aj1.d;
import aj1.e;
import aj1.h;
import aj1.i;
import aj1.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.braintreepayments.api.d1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;
    public final RectF e;
    public final int[] f;
    public float g;
    public float h;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(boolean z, View view, View view2) {
            this.a = z;
            this.b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            this.b.setVisibility(4);
            View view = this.c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.a) {
                this.b.setVisibility(0);
                View view = this.c;
                view.setAlpha(BitmapDescriptorFactory.HUE_RED);
                view.setVisibility(4);
            }
        }
    }

    public static class b {

        @Nullable
        public h a;
        public j b;
    }

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }

    @NonNull
    public static Pair A(float f, float f2, boolean z, @NonNull b bVar) {
        i iVarF;
        i iVarF2;
        if (f == BitmapDescriptorFactory.HUE_RED || f2 == BitmapDescriptorFactory.HUE_RED) {
            iVarF = bVar.a.f("translationXLinear");
            iVarF2 = bVar.a.f("translationYLinear");
        } else if ((!z || f2 >= BitmapDescriptorFactory.HUE_RED) && (z || f2 <= BitmapDescriptorFactory.HUE_RED)) {
            iVarF = bVar.a.f("translationXCurveDownwards");
            iVarF2 = bVar.a.f("translationYCurveDownwards");
        } else {
            iVarF = bVar.a.f("translationXCurveUpwards");
            iVarF2 = bVar.a.f("translationYCurveUpwards");
        }
        return new Pair(iVarF, iVarF2);
    }

    public static float D(@NonNull b bVar, @NonNull i iVar, float f) {
        long j = iVar.a;
        i iVarF = bVar.a.f("expansion");
        return aj1.a.a(f, BitmapDescriptorFactory.HUE_RED, iVar.b().getInterpolation((((iVarF.a + iVarF.b) + 17) - j) / iVar.b));
    }

    public final float B(@NonNull View view, @NonNull View view2, @NonNull j jVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        E(rectF, view);
        rectF.offset(this.g, this.h);
        E(rectF2, view2);
        jVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + BitmapDescriptorFactory.HUE_RED;
    }

    public final float C(@NonNull View view, @NonNull View view2, @NonNull j jVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.e;
        E(rectF, view);
        rectF.offset(this.g, this.h);
        E(rectF2, view2);
        jVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + BitmapDescriptorFactory.HUE_RED;
    }

    public final void E(RectF rectF, @NonNull View view) {
        rectF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, view.getWidth(), view.getHeight());
        int[] iArr = this.f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b F(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    public final boolean b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @CallSuper
    public final void c(@NonNull CoordinatorLayout.d dVar) {
        if (dVar.h == 0) {
            dVar.h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x0333  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    public final AnimatorSet z(@NonNull View view, @NonNull View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        AnimatorSet animatorSetA;
        com.google.android.material.circularreveal.b bVar;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarF = F(view2.getContext(), z);
        if (z) {
            this.g = view.getTranslationX();
            this.h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap weakHashMap = ViewCompat.a;
        float fI = ViewCompat.i.i(view2) - ViewCompat.i.i(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, BitmapDescriptorFactory.HUE_RED);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        bVarF.a.f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.d;
        float fB = B(view, view2, bVarF.b);
        float fC = C(view, view2, bVarF.b);
        Pair pairA = A(fB, fC, z, bVarF);
        i iVar = (i) pairA.first;
        i iVar2 = (i) pairA.second;
        RectF rectF2 = this.e;
        Rect rect = this.c;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fB);
                view2.setTranslationY(-fC);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, BitmapDescriptorFactory.HUE_RED);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, BitmapDescriptorFactory.HUE_RED);
            float fD = D(bVarF, iVar, -fB);
            float fD2 = D(bVarF, iVar2, -fC);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            E(rectF2, view2);
            rectF2.offset(fD, fD2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fB);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fC);
        }
        iVar.a(objectAnimatorOfFloat2);
        iVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fB2 = B(view, view2, bVarF.b);
        float fC2 = C(view, view2, bVarF.b);
        Pair pairA2 = A(fB2, fC2, z, bVarF);
        i iVar3 = (i) pairA2.first;
        i iVar4 = (i) pairA2.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fB2 = this.g;
        }
        float f = fC2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fB2);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            f = this.h;
        }
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, f);
        iVar3.a(objectAnimatorOfFloat7);
        iVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z3 = view2 instanceof com.google.android.material.circularreveal.b;
        if (z3 && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.b bVar2 = (com.google.android.material.circularreveal.b) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z) {
                    if (!z2) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, e.a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, e.a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(view2));
                bVarF.a.f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(bVar2, drawable);
                arrayList = arrayList3;
                arrayList.add(bVar3);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z3) {
            com.google.android.material.circularreveal.b bVar4 = (com.google.android.material.circularreveal.b) view2;
            j jVar = bVarF.b;
            E(rectF, view);
            rectF.offset(this.g, this.h);
            E(rectF2, view2);
            rectF2.offset(-B(view, view2, jVar), BitmapDescriptorFactory.HUE_RED);
            float fCenterX = rectF.centerX() - rectF2.left;
            j jVar2 = bVarF.b;
            E(rectF, view);
            rectF.offset(this.g, this.h);
            E(rectF2, view2);
            rectF2.offset(BitmapDescriptorFactory.HUE_RED, -C(view, view2, jVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            ((FloatingActionButton) view).getContentRect(rect);
            float fWidth2 = rect.width() / 2.0f;
            i iVarF = bVarF.a.f("expansion");
            if (z) {
                if (!z2) {
                    bVar4.setRevealInfo(new com.google.android.material.circularreveal.b.d(fCenterX, fCenterY, fWidth2));
                }
                if (z2) {
                    fWidth2 = bVar4.getRevealInfo().c;
                }
                animatorSetA = com.google.android.material.circularreveal.a.a(bVar4, fCenterX, fCenterY, d1.a(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetA.addListener(new c(bVar4));
                long j = iVarF.a;
                int i = (int) fCenterX;
                int i2 = (int) fCenterY;
                if (j > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i, i2, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                bVar = bVar4;
            } else {
                float f2 = bVar4.getRevealInfo().c;
                animatorSetA = com.google.android.material.circularreveal.a.a(bVar4, fCenterX, fCenterY, fWidth2);
                long j2 = iVarF.a;
                int i3 = (int) fCenterX;
                int i4 = (int) fCenterY;
                com.google.android.material.circularreveal.b bVar5 = bVar4;
                long jMax = 0;
                if (j2 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i3, i4, f2, f2);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j2);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                androidx.collection.h<String, i> hVar = bVarF.a.a;
                int i5 = 0;
                for (int size = hVar.size(); i5 < size; size = size) {
                    i iVar5 = (i) hVar.valueAt(i5);
                    jMax = Math.max(jMax, iVar5.a + iVar5.b);
                    i5++;
                    bVar5 = bVar5;
                }
                bVar = bVar5;
                long j3 = iVarF.a + iVarF.b;
                if (j3 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i3, i4, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j3);
                    animatorCreateCircularReveal3.setDuration(jMax - j3);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
            }
            iVarF.a(animatorSetA);
            arrayList2.add(animatorSetA);
            arrayList.add(new ej1.a(bVar));
        }
        if (z3) {
            com.google.android.material.circularreveal.b bVar6 = (com.google.android.material.circularreveal.b) view2;
            WeakHashMap weakHashMap2 = ViewCompat.a;
            ColorStateList colorStateListG = ViewCompat.i.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i6 = 16777215 & colorForState;
            if (z) {
                if (!z2) {
                    bVar6.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(bVar6, com.google.android.material.circularreveal.b.c.a, i6);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(bVar6, com.google.android.material.circularreveal.b.c.a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(aj1.c.a);
            bVarF.a.f("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        if (view2 instanceof ViewGroup) {
            boolean z4 = view2 instanceof com.google.android.material.circularreveal.b;
            View viewFindViewById = view2.findViewById(2131365120);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof TransformationChildLayout) || (view2 instanceof TransformationChildCard)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup != null) {
                if (z) {
                    if (!z2) {
                        d.a.set(viewGroup, Float.valueOf(BitmapDescriptorFactory.HUE_RED));
                    }
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, d.a, 1.0f);
                } else {
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, d.a, BitmapDescriptorFactory.HUE_RED);
                }
                bVarF.a.f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        aj1.b.a(animatorSet, arrayList2);
        animatorSet.addListener(new a(z, view2, view));
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList.get(i7));
        }
        return animatorSet;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new int[2];
    }
}
