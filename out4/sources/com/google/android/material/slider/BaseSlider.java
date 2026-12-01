package com.google.android.material.slider;

import ag0.i;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.taobao.windvane.extra.uc.m;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import aq0.a0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.n;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.data.Message;
import com.taobao.analysis.v3.Constants;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import oj1.f;
import oj1.j;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends com.google.android.material.slider.a<S>, T extends com.google.android.material.slider.b<S>> extends View {
    static final int DEF_STYLE_RES = 2131952967;
    static final int UNIT_PX = 0;
    static final int UNIT_VALUE = 1;
    public final int A;
    public float B;
    public MotionEvent C;
    public int C0;
    public boolean D;
    public float E;
    public float F;
    public ArrayList<Float> G;
    public int H;
    public int I;
    public float J;
    public float[] K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;

    @NonNull
    public ColorStateList Q;

    @NonNull
    public ColorStateList R;

    @NonNull
    public ColorStateList S;

    @NonNull
    public ColorStateList T;

    @NonNull
    public ColorStateList V;

    @NonNull
    public final MaterialShapeDrawable W;

    @NonNull
    public final Paint a;

    @NonNull
    public final Paint b;

    @NonNull
    public final Paint c;
    public float c0;

    @NonNull
    public final Paint d;

    @NonNull
    public final Paint e;

    @NonNull
    public final Paint f;

    @NonNull
    public final e g;
    public final AccessibilityManager h;
    public BaseSlider<S, L, T>.d i;

    @NonNull
    public final a j;

    @NonNull
    public final ArrayList k;

    @NonNull
    public final ArrayList l;

    @NonNull
    public final ArrayList m;
    public boolean n;
    public ValueAnimator o;
    public ValueAnimator p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public int u;
    public int v;
    public int w;
    public final int x;
    public int y;
    public int z;

    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        public float a;
        public float b;
        public ArrayList<Float> c;
        public float d;
        public boolean e;

        public static class a implements Parcelable.Creator<SliderState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SliderState createFromParcel(@NonNull Parcel parcel) {
                SliderState sliderState = new SliderState(parcel);
                sliderState.a = parcel.readFloat();
                sliderState.b = parcel.readFloat();
                ArrayList<Float> arrayList = new ArrayList<>();
                sliderState.c = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                sliderState.d = parcel.readFloat();
                sliderState.e = parcel.createBooleanArray()[0];
                return sliderState;
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }
    }

    public class a {
        public final /* synthetic */ AttributeSet a;
        public final /* synthetic */ int b;

        public a(AttributeSet attributeSet, int i) {
            this.a = attributeSet;
            this.b = i;
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseSlider baseSlider = BaseSlider.this;
            Iterator it = baseSlider.k.iterator();
            while (it.hasNext()) {
                ((rj1.a) it.next()).setRevealFraction(fFloatValue);
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.k(baseSlider);
        }
    }

    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            BaseSlider baseSlider = BaseSlider.this;
            for (rj1.a aVar : baseSlider.k) {
                ViewGroup viewGroupC = s.c(baseSlider);
                (viewGroupC == null ? null : new p(viewGroupC)).a.remove(aVar);
            }
        }
    }

    public class d implements Runnable {
        public int a = -1;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseSlider.this.g.q(this.a, 4);
        }
    }

    public static class e extends c2.a {
        public final BaseSlider<?, ?, ?> n;
        public final Rect o;

        public e(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.o = new Rect();
            this.n = baseSlider;
        }

        public final int f(float f, float f2) {
            int i = 0;
            while (true) {
                BaseSlider<?, ?, ?> baseSlider = this.n;
                if (i >= baseSlider.getValues().size()) {
                    return -1;
                }
                Rect rect = this.o;
                baseSlider.updateBoundsForVirturalViewId(i, rect);
                if (rect.contains((int) f, (int) f2)) {
                    return i;
                }
                i++;
            }
        }

        public final void g(ArrayList arrayList) {
            for (int i = 0; i < this.n.getValues().size(); i++) {
                arrayList.add(Integer.valueOf(i));
            }
        }

        public final boolean l(int i, int i2, Bundle bundle) {
            BaseSlider<?, ?, ?> baseSlider = this.n;
            if (!baseSlider.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !BaseSlider.access$600(baseSlider, i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    return false;
                }
                baseSlider.p();
                baseSlider.postInvalidate();
                h(i);
                return true;
            }
            float fAccess$800 = BaseSlider.access$800(baseSlider, 20);
            if (i2 == 8192) {
                fAccess$800 = -fAccess$800;
            }
            if (baseSlider.isRtl()) {
                fAccess$800 = -fAccess$800;
            }
            float fFloatValue = baseSlider.getValues().get(i).floatValue() + fAccess$800;
            float valueFrom = baseSlider.getValueFrom();
            float valueTo = baseSlider.getValueTo();
            if (fFloatValue < valueFrom) {
                fFloatValue = valueFrom;
            } else if (fFloatValue > valueTo) {
                fFloatValue = valueTo;
            }
            if (!BaseSlider.access$600(baseSlider, i, fFloatValue)) {
                return false;
            }
            baseSlider.p();
            baseSlider.postInvalidate();
            h(i);
            return true;
        }

        public final void n(int i, w wVar) {
            String string;
            wVar.b(w.a.o);
            BaseSlider<?, ?, ?> baseSlider = this.n;
            List<Float> values = baseSlider.getValues();
            float fFloatValue = values.get(i).floatValue();
            float valueFrom = baseSlider.getValueFrom();
            float valueTo = baseSlider.getValueTo();
            if (baseSlider.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    wVar.a(Message.FLAG_REQ_BIT2);
                }
                if (fFloatValue < valueTo) {
                    wVar.a(Message.FLAG_ERR);
                }
            }
            wVar.a.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
            wVar.j(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (baseSlider.getContentDescription() != null) {
                sb.append(baseSlider.getContentDescription());
                sb.append(Constants.Symbol.COMMA);
            }
            if (values.size() > 1) {
                if (i == baseSlider.getValues().size() - 1) {
                    string = baseSlider.getContext().getString(2131889356);
                } else {
                    string = i == 0 ? baseSlider.getContext().getString(2131889357) : "";
                }
                sb.append(string);
                sb.append(baseSlider.e(fFloatValue));
            }
            wVar.n(sb.toString());
            Rect rect = this.o;
            baseSlider.updateBoundsForVirturalViewId(i, rect);
            wVar.h(rect);
        }
    }

    public BaseSlider(@NonNull Context context) {
        this(context, null);
    }

    public static rj1.a access$000(Context context, TypedArray typedArray) {
        int resourceId;
        int resourceId2 = typedArray.getResourceId(8, 2131952998);
        rj1.a aVar = new rj1.a(context, resourceId2);
        TypedArray typedArrayD = n.d(aVar.y, null, com.aliexpress.app.d.O3, 0, resourceId2, new int[0]);
        Context context2 = aVar.y;
        aVar.H = context2.getResources().getDimensionPixelSize(2131166230);
        com.google.android.material.shape.a.C0032a c0032aF = aVar.getShapeAppearanceModel().f();
        c0032aF.k = aVar.m();
        aVar.setShapeAppearanceModel(c0032aF.a());
        aVar.setText(typedArrayD.getText(5));
        aVar.setTextAppearance((!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new lj1.d(context2, resourceId));
        aVar.setFillColor(ColorStateList.valueOf(typedArrayD.getColor(6, o1.a.c(o1.a.e(lj1.b.b(context2, 2130968949, rj1.a.class.getCanonicalName()), 153), o1.a.e(lj1.b.b(context2, R.attr.colorBackground, rj1.a.class.getCanonicalName()), 229)))));
        aVar.setStrokeColor(ColorStateList.valueOf(lj1.b.b(context2, 2130968962, rj1.a.class.getCanonicalName())));
        aVar.D = typedArrayD.getDimensionPixelSize(1, 0);
        aVar.E = typedArrayD.getDimensionPixelSize(3, 0);
        aVar.F = typedArrayD.getDimensionPixelSize(4, 0);
        aVar.G = typedArrayD.getDimensionPixelSize(2, 0);
        typedArrayD.recycle();
        return aVar;
    }

    public static /* synthetic */ boolean access$600(BaseSlider baseSlider, int i, float f) {
        return baseSlider.o(f, i);
    }

    public static float access$800(BaseSlider baseSlider, int i) {
        float f = baseSlider.J;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            f = 1.0f;
        }
        float f2 = (baseSlider.F - baseSlider.E) / f;
        float f3 = i;
        return f2 <= f3 ? f : Math.round(f2 / f3) * f;
    }

    private float[] getActiveRange() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.G.size() == 1) {
            fFloatValue2 = this.E;
        }
        float fK = k(fFloatValue2);
        float fK2 = k(fFloatValue);
        return isRtl() ? new float[]{fK2, fK} : new float[]{fK, fK2};
    }

    private float getValueOfTouchPosition() {
        double dRound;
        float f = this.c0;
        float f2 = this.J;
        if (f2 > BitmapDescriptorFactory.HUE_RED) {
            int i = (int) ((this.F - this.E) / f2);
            dRound = ((double) Math.round(f * i)) / ((double) i);
        } else {
            dRound = f;
        }
        if (isRtl()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.F;
        float f4 = this.E;
        return (float) ((dRound * ((double) (f3 - f4))) + ((double) f4));
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.c0;
        if (isRtl()) {
            f = 1.0f - f;
        }
        float f2 = this.F;
        float f3 = this.E;
        return androidx.appcompat.graphics.drawable.a.a(f2, f3, f, f3);
    }

    private void setValuesInternal(@NonNull ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.G.size() == arrayList.size() && this.G.equals(arrayList)) {
            return;
        }
        this.G = arrayList;
        this.P = true;
        this.I = 0;
        p();
        ArrayList arrayList2 = this.k;
        if (arrayList2.size() > this.G.size()) {
            List<rj1.a> listSubList = arrayList2.subList(this.G.size(), arrayList2.size());
            for (rj1.a aVar : listSubList) {
                WeakHashMap weakHashMap = ViewCompat.a;
                if (ViewCompat.g.b(this)) {
                    ViewGroup viewGroupC = s.c(this);
                    p pVar = viewGroupC == null ? null : new p(viewGroupC);
                    if (pVar != null) {
                        pVar.a.remove(aVar);
                        ViewGroup viewGroupC2 = s.c(this);
                        if (viewGroupC2 == null) {
                            aVar.getClass();
                        } else {
                            viewGroupC2.removeOnLayoutChangeListener(aVar.B);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.G.size()) {
            a aVar2 = this.j;
            BaseSlider baseSlider = BaseSlider.this;
            TypedArray typedArrayD = n.d(baseSlider.getContext(), aVar2.a, com.aliexpress.app.d.r3, aVar2.b, DEF_STYLE_RES, new int[0]);
            rj1.a aVarAccess$000 = access$000(baseSlider.getContext(), typedArrayD);
            typedArrayD.recycle();
            arrayList2.add(aVarAccess$000);
            WeakHashMap weakHashMap2 = ViewCompat.a;
            if (ViewCompat.g.b(this)) {
                aVarAccess$000.setRelativeToView(s.c(this));
            }
        }
        int i = arrayList2.size() == 1 ? 0 : 1;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((rj1.a) it.next()).setStrokeWidth(i);
        }
        c();
        postInvalidate();
    }

    public final int a() {
        return this.x + (this.u == 1 ? ((rj1.a) this.k.get(0)).getIntrinsicHeight() : 0);
    }

    public void addOnChangeListener(@Nullable L l) {
        this.l.add(l);
    }

    public void addOnSliderTouchListener(@NonNull T t) {
        this.m.add(t);
    }

    public final ValueAnimator b(boolean z) {
        float fFloatValue = z ? BitmapDescriptorFactory.HUE_RED : 1.0f;
        ValueAnimator valueAnimator = z ? this.p : this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : BitmapDescriptorFactory.HUE_RED);
        valueAnimatorOfFloat.setDuration(z ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z ? aj1.a.e : aj1.a.c);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    public final void c() {
        for (com.google.android.material.slider.a aVar : this.l) {
            Iterator<Float> it = this.G.iterator();
            while (it.hasNext()) {
                it.next().getClass();
                aVar.a();
            }
        }
    }

    public void clearOnChangeListeners() {
        this.l.clear();
    }

    public void clearOnSliderTouchListeners() {
        this.m.clear();
    }

    public final void d() {
        if (this.n) {
            this.n = false;
            ValueAnimator valueAnimatorB = b(false);
            this.p = valueAnimatorB;
            this.o = null;
            valueAnimatorB.addListener(new c());
            this.p.start();
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return this.g.d(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(f(this.V));
        this.b.setColor(f(this.T));
        this.e.setColor(f(this.S));
        this.f.setColor(f(this.R));
        for (rj1.a aVar : this.k) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        MaterialShapeDrawable materialShapeDrawable = this.W;
        if (materialShapeDrawable.isStateful()) {
            materialShapeDrawable.setState(getDrawableState());
        }
        Paint paint = this.d;
        paint.setColor(f(this.Q));
        paint.setAlpha(63);
    }

    public final String e(float f) {
        if (hasLabelFormatter()) {
            throw null;
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    @ColorInt
    public final int f(@NonNull ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    @VisibleForTesting
    public void forceDrawCompatHalo(boolean z) {
        this.N = z;
    }

    public final boolean g() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return ((c2.a) this.g).h;
    }

    public int getActiveThumbIndex() {
        return this.H;
    }

    public int getFocusedThumbIndex() {
        return this.I;
    }

    @Dimension
    public int getHaloRadius() {
        return this.z;
    }

    @NonNull
    public ColorStateList getHaloTintList() {
        return this.Q;
    }

    public int getLabelBehavior() {
        return this.u;
    }

    public float getMinSeparation() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    public float getStepSize() {
        return this.J;
    }

    public float getThumbElevation() {
        return this.W.getElevation();
    }

    @Dimension
    public int getThumbRadius() {
        return this.y;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.W.getStrokeColor();
    }

    public float getThumbStrokeWidth() {
        return this.W.getStrokeWidth();
    }

    @NonNull
    public ColorStateList getThumbTintList() {
        return this.W.getFillColor();
    }

    @NonNull
    public ColorStateList getTickActiveTintList() {
        return this.R;
    }

    @NonNull
    public ColorStateList getTickInactiveTintList() {
        return this.S;
    }

    @NonNull
    public ColorStateList getTickTintList() {
        if (this.S.equals(this.R)) {
            return this.R;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @NonNull
    public ColorStateList getTrackActiveTintList() {
        return this.T;
    }

    @Dimension
    public int getTrackHeight() {
        return this.v;
    }

    @NonNull
    public ColorStateList getTrackInactiveTintList() {
        return this.V;
    }

    @Dimension
    public int getTrackSidePadding() {
        return this.w;
    }

    @NonNull
    public ColorStateList getTrackTintList() {
        if (this.V.equals(this.T)) {
            return this.T;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @Dimension
    public int getTrackWidth() {
        return this.M;
    }

    public float getValueFrom() {
        return this.E;
    }

    public float getValueTo() {
        return this.F;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.G);
    }

    public final void h() {
        if (this.J <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        q();
        int iMin = Math.min((int) (((this.F - this.E) / this.J) + 1.0f), (this.M / (this.v * 2)) + 1);
        float[] fArr = this.K;
        if (fArr == null || fArr.length != iMin * 2) {
            this.K = new float[iMin * 2];
        }
        float f = this.M / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.K;
            fArr2[i] = ((i / 2) * f) + this.w;
            fArr2[i + 1] = a();
        }
    }

    public boolean hasLabelFormatter() {
        return false;
    }

    public final boolean i(int i) {
        int i2 = this.I;
        long j = ((long) i2) + ((long) i);
        long size = this.G.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.I = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.H != -1) {
            this.H = i3;
        }
        p();
        postInvalidate();
        return true;
    }

    public final boolean isRtl() {
        WeakHashMap weakHashMap = ViewCompat.a;
        return ViewCompat.e.d(this) == 1;
    }

    public boolean isTickVisible() {
        return this.L;
    }

    public final void j(int i) {
        if (isRtl()) {
            i = i == Integer.MIN_VALUE ? NetworkUtil.UNAVAILABLE : -i;
        }
        i(i);
    }

    public final float k(float f) {
        float f2 = this.E;
        float f3 = (f - f2) / (this.F - f2);
        return isRtl() ? 1.0f - f3 : f3;
    }

    public final void l() {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((com.google.android.material.slider.b) it.next()).b();
        }
    }

    public final void m(rj1.a aVar, float f) {
        aVar.setText(e(f));
        int iK = (this.w + ((int) (k(f) * this.M))) - (aVar.getIntrinsicWidth() / 2);
        int iA = a() - (this.A + this.y);
        aVar.setBounds(iK, iA - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iK, iA);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.b.c(s.c(this), this, rect);
        aVar.setBounds(rect);
        ViewGroup viewGroupC = s.c(this);
        (viewGroupC == null ? null : new p(viewGroupC)).a.add(aVar);
    }

    public final boolean n() {
        return this.N || !(getBackground() instanceof RippleDrawable);
    }

    public final boolean o(float f, int i) {
        if (Math.abs(f - this.G.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        float f2 = this.J;
        float fA = BitmapDescriptorFactory.HUE_RED;
        float minSeparation = f2 == BitmapDescriptorFactory.HUE_RED ? getMinSeparation() : BitmapDescriptorFactory.HUE_RED;
        if (this.C0 == 0) {
            if (minSeparation != BitmapDescriptorFactory.HUE_RED) {
                float f3 = (minSeparation - this.w) / this.M;
                float f4 = this.E;
                fA = androidx.appcompat.graphics.drawable.a.a(f4, this.F, f3, f4);
            }
            minSeparation = fA;
        }
        if (isRtl()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        float fFloatValue = i2 >= this.G.size() ? this.F : this.G.get(i2).floatValue() - minSeparation;
        int i3 = i - 1;
        float fFloatValue2 = i3 < 0 ? this.E : minSeparation + this.G.get(i3).floatValue();
        if (f < fFloatValue2) {
            f = fFloatValue2;
        } else if (f > fFloatValue) {
            f = fFloatValue;
        }
        this.G.set(i, Float.valueOf(f));
        this.I = i;
        for (com.google.android.material.slider.a aVar : this.l) {
            this.G.get(i).getClass();
            aVar.a();
        }
        AccessibilityManager accessibilityManager = this.h;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            BaseSlider<S, L, T>.d dVar = this.i;
            if (dVar == null) {
                this.i = new d();
            } else {
                removeCallbacks(dVar);
            }
            BaseSlider<S, L, T>.d dVar2 = this.i;
            dVar2.a = i;
            postDelayed(dVar2, 200L);
        }
        return true;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((rj1.a) it.next()).setRelativeToView(s.c(this));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.d dVar = this.i;
        if (dVar != null) {
            removeCallbacks(dVar);
        }
        this.n = false;
        for (rj1.a aVar : this.k) {
            ViewGroup viewGroupC = s.c(this);
            p pVar = viewGroupC == null ? null : new p(viewGroupC);
            if (pVar != null) {
                pVar.a.remove(aVar);
                ViewGroup viewGroupC2 = s.c(this);
                if (viewGroupC2 == null) {
                    aVar.getClass();
                } else {
                    viewGroupC2.removeOnLayoutChangeListener(aVar.B);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.P) {
            q();
            h();
        }
        super.onDraw(canvas);
        int iA = a();
        int i = this.M;
        float[] activeRange = getActiveRange();
        int i2 = this.w;
        float f = i;
        float f2 = (activeRange[1] * f) + i2;
        float f3 = i2 + i;
        Paint paint = this.a;
        if (f2 < f3) {
            float f4 = iA;
            canvas.drawLine(f2, f4, f3, f4, paint);
        }
        float f5 = this.w;
        float f6 = (activeRange[0] * f) + f5;
        if (f6 > f5) {
            float f7 = iA;
            canvas.drawLine(f5, f7, f6, f7, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.E) {
            int i3 = this.M;
            float[] activeRange2 = getActiveRange();
            float f8 = this.w;
            float f9 = i3;
            float f10 = (activeRange2[1] * f9) + f8;
            float f11 = (activeRange2[0] * f9) + f8;
            float f12 = iA;
            canvas.drawLine(f11, f12, f10, f12, this.b);
        }
        if (this.L && this.J > BitmapDescriptorFactory.HUE_RED) {
            float[] activeRange3 = getActiveRange();
            int iRound = Math.round(activeRange3[0] * ((this.K.length / 2) - 1));
            int iRound2 = Math.round(activeRange3[1] * ((this.K.length / 2) - 1));
            float[] fArr = this.K;
            int i4 = iRound * 2;
            Paint paint2 = this.e;
            canvas.drawPoints(fArr, 0, i4, paint2);
            int i5 = iRound2 * 2;
            canvas.drawPoints(this.K, i4, i5 - i4, this.f);
            float[] fArr2 = this.K;
            canvas.drawPoints(fArr2, i5, fArr2.length - i5, paint2);
        }
        if ((this.D || isFocused()) && isEnabled()) {
            int i6 = this.M;
            if (n()) {
                int iK = (int) ((k(this.G.get(this.I).floatValue()) * i6) + this.w);
                if (Build.VERSION.SDK_INT < 28) {
                    int i7 = this.z;
                    canvas.clipRect(iK - i7, iA - i7, iK + i7, i7 + iA, Region.Op.UNION);
                }
                canvas.drawCircle(iK, iA, this.z, this.d);
            }
            if (this.H != -1 && this.u != 2) {
                if (!this.n) {
                    this.n = true;
                    ValueAnimator valueAnimatorB = b(true);
                    this.o = valueAnimatorB;
                    this.p = null;
                    valueAnimatorB.start();
                }
                ArrayList arrayList = this.k;
                Iterator it = arrayList.iterator();
                for (int i8 = 0; i8 < this.G.size() && it.hasNext(); i8++) {
                    if (i8 != this.I) {
                        m((rj1.a) it.next(), this.G.get(i8).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.G.size())));
                }
                m((rj1.a) it.next(), this.G.get(this.I).floatValue());
            }
        }
        int i9 = this.M;
        if (!isEnabled()) {
            Iterator<Float> it2 = this.G.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle((k(it2.next().floatValue()) * i9) + this.w, iA, this.y, this.c);
            }
        }
        for (Float f13 : this.G) {
            canvas.save();
            int iK2 = this.w + ((int) (k(f13.floatValue()) * i9));
            int i10 = this.y;
            canvas.translate(iK2 - i10, iA - i10);
            this.W.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @Nullable Rect rect) {
        super.onFocusChanged(z, i, rect);
        e eVar = this.g;
        if (!z) {
            this.H = -1;
            d();
            eVar.a(this.I);
            return;
        }
        if (i == 1) {
            i(NetworkUtil.UNAVAILABLE);
        } else if (i == 2) {
            i(Integer.MIN_VALUE);
        } else if (i == 17) {
            j(NetworkUtil.UNAVAILABLE);
        } else if (i == 66) {
            j(Integer.MIN_VALUE);
        }
        eVar.p(this.I);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @NonNull KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.G.size() == 1) {
            this.H = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.H == -1) {
            if (i != 61) {
                if (i == 66) {
                    this.H = this.I;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i == 81) {
                    i(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i == 69) {
                    i(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case 21:
                            j(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            j(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.H = this.I;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    i(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(i(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(i(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        boolean zIsLongPress = this.O | keyEvent.isLongPress();
        this.O = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f = this.J;
            fRound = f != BitmapDescriptorFactory.HUE_RED ? f : 1.0f;
            float f2 = (this.F - this.E) / fRound;
            float f3 = 20;
            if (f2 > f3) {
                fRound *= Math.round(f2 / f3);
            }
        } else {
            float f4 = this.J;
            if (f4 != BitmapDescriptorFactory.HUE_RED) {
                fRound = f4;
            }
        }
        if (i == 21) {
            if (!isRtl()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 22) {
            if (isRtl()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i == 70 || i == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (o(fValueOf.floatValue() + this.G.get(this.H).floatValue(), this.H)) {
                p();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return i(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return i(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.H = -1;
        d();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, @NonNull KeyEvent keyEvent) {
        this.O = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.t + (this.u == 1 ? ((rj1.a) this.k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.E = sliderState.a;
        this.F = sliderState.b;
        setValuesInternal(sliderState.c);
        this.J = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
        c();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.E;
        sliderState.b = this.F;
        sliderState.c = new ArrayList<>(this.G);
        sliderState.d = this.J;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.M = Math.max(i - (this.w * 2), 0);
        h();
        p();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (isEnabled()) {
            float x = motionEvent.getX();
            float f = (x - this.w) / this.M;
            this.c0 = f;
            float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, f);
            this.c0 = fMax;
            this.c0 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i = this.q;
                if (actionMasked == 1) {
                    this.D = false;
                    MotionEvent motionEvent2 = this.C;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        float f2 = i;
                        if (Math.abs(this.C.getX() - motionEvent.getX()) <= f2 && Math.abs(this.C.getY() - motionEvent.getY()) <= f2 && pickActiveThumb()) {
                            l();
                        }
                    }
                    if (this.H != -1) {
                        o(getValueOfTouchPosition(), this.H);
                        this.H = -1;
                        Iterator it = this.m.iterator();
                        while (it.hasNext()) {
                            ((com.google.android.material.slider.b) it.next()).a();
                        }
                    }
                    d();
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.D) {
                        if (!g() || Math.abs(x - this.B) >= i) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            l();
                        }
                    }
                    if (pickActiveThumb()) {
                        this.D = true;
                        o(getValueOfTouchPosition(), this.H);
                        p();
                        invalidate();
                    }
                }
            } else {
                this.B = x;
                if (!g()) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (pickActiveThumb()) {
                        requestFocus();
                        this.D = true;
                        o(getValueOfTouchPosition(), this.H);
                        p();
                        invalidate();
                        l();
                    }
                }
            }
            setPressed(this.D);
            this.C = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    public final void p() {
        if (n() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iK = (int) ((k(this.G.get(this.I).floatValue()) * this.M) + this.w);
            int iA = a();
            int i = this.z;
            p1.a.b.f(background, iK - i, iA - i, iK + i, iA + i);
        }
    }

    public boolean pickActiveThumb() {
        if (this.H == -1) {
            float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
            float fK = (k(valueOfTouchPositionAbsolute) * this.M) + this.w;
            this.H = 0;
            float fAbs = Math.abs(this.G.get(0).floatValue() - valueOfTouchPositionAbsolute);
            for (int i = 1; i < this.G.size(); i++) {
                float fAbs2 = Math.abs(this.G.get(i).floatValue() - valueOfTouchPositionAbsolute);
                float fK2 = (k(this.G.get(i).floatValue()) * this.M) + this.w;
                if (Float.compare(fAbs2, fAbs) > 1) {
                    break;
                }
                boolean z = !isRtl() ? fK2 - fK >= BitmapDescriptorFactory.HUE_RED : fK2 - fK <= BitmapDescriptorFactory.HUE_RED;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.H = i;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fK2 - fK) < this.q) {
                            this.H = -1;
                            return false;
                        }
                        if (z) {
                            this.H = i;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.H == -1) {
                return false;
            }
        }
        return true;
    }

    public final void q() {
        if (this.P) {
            float f = this.E;
            float f2 = this.F;
            if (f >= f2) {
                throw new IllegalStateException(m.a("valueFrom(", Float.toString(this.E), ") must be smaller than valueTo(", Float.toString(this.F), ")"));
            }
            if (f2 <= f) {
                throw new IllegalStateException(m.a("valueTo(", Float.toString(this.F), ") must be greater than valueFrom(", Float.toString(this.E), ")"));
            }
            if (this.J > BitmapDescriptorFactory.HUE_RED && !r(f2)) {
                throw new IllegalStateException(a0.b(i.c("The stepSize(", Float.toString(this.J), ") must be 0, or a factor of the valueFrom(", Float.toString(this.E), ")-valueTo("), Float.toString(this.F), ") range"));
            }
            for (Float f3 : this.G) {
                if (f3.floatValue() < this.E || f3.floatValue() > this.F) {
                    throw new IllegalStateException(a0.b(i.c("Slider value(", Float.toString(f3.floatValue()), ") must be greater or equal to valueFrom(", Float.toString(this.E), "), and lower or equal to valueTo("), Float.toString(this.F), ")"));
                }
                if (this.J > BitmapDescriptorFactory.HUE_RED && !r(f3.floatValue())) {
                    throw new IllegalStateException(android.taobao.windvane.jsbridge.a.a(i.c("Value(", Float.toString(f3.floatValue()), ") must be equal to valueFrom(", Float.toString(this.E), ") plus a multiple of stepSize("), Float.toString(this.J), ") when using stepSize(", Float.toString(this.J), ")"));
                }
            }
            if (this.J != BitmapDescriptorFactory.HUE_RED) {
                float f4 = this.F;
                int i = (((int) f4) > f4 ? 1 : (((int) f4) == f4 ? 0 : -1));
            }
            this.P = false;
        }
    }

    public final boolean r(float f) {
        double dDoubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.E))).divide(new BigDecimal(Float.toString(this.J)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public void removeOnChangeListener(@NonNull L l) {
        this.l.remove(l);
    }

    public void removeOnSliderTouchListener(@NonNull T t) {
        this.m.remove(t);
    }

    public void setActiveThumbIndex(int i) {
        this.H = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.G.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.I = i;
        this.g.p(i);
        postInvalidate();
    }

    public void setHaloRadius(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME) @Dimension int i) {
        if (i == this.z) {
            return;
        }
        this.z = i;
        Drawable background = getBackground();
        if (n() || !(background instanceof RippleDrawable)) {
            postInvalidate();
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) background;
        int i2 = this.z;
        if (Build.VERSION.SDK_INT >= 23) {
            rippleDrawable.setRadius(i2);
            return;
        }
        try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(rippleDrawable, Integer.valueOf(i2));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            throw new IllegalStateException("Couldn't set RippleDrawable radius", e2);
        }
    }

    public void setHaloRadiusResource(@DimenRes int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.Q)) {
            return;
        }
        this.Q = colorStateList;
        Drawable background = getBackground();
        if (!n() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        Paint paint = this.d;
        paint.setColor(f(colorStateList));
        paint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.u != i) {
            this.u = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(@Nullable com.google.android.material.slider.c cVar) {
    }

    public void setSeparationUnit(int i) {
        this.C0 = i;
    }

    public void setStepSize(float f) {
        if (f < BitmapDescriptorFactory.HUE_RED) {
            String string = Float.toString(f);
            String string2 = Float.toString(this.E);
            throw new IllegalArgumentException(a0.b(i.c("The stepSize(", string, ") must be 0, or a factor of the valueFrom(", string2, ")-valueTo("), Float.toString(this.F), ") range"));
        }
        if (this.J != f) {
            this.J = f;
            this.P = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.W.setElevation(f);
    }

    public void setThumbElevationResource(@DimenRes int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME) @Dimension int i) {
        if (i == this.y) {
            return;
        }
        this.y = i;
        this.w = this.r + Math.max(i - this.s, 0);
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.g.c(this)) {
            this.M = Math.max(getWidth() - (this.w * 2), 0);
            h();
        }
        MaterialShapeDrawable materialShapeDrawable = this.W;
        new oj1.m();
        new oj1.m();
        new oj1.m();
        new oj1.m();
        f fVar = new f();
        f fVar2 = new f();
        f fVar3 = new f();
        f fVar4 = new f();
        float f = this.y;
        oj1.d dVarA = j.a(0);
        com.google.android.material.shape.a.C0032a.b(dVarA);
        com.google.android.material.shape.a.C0032a.b(dVarA);
        com.google.android.material.shape.a.C0032a.b(dVarA);
        com.google.android.material.shape.a.C0032a.b(dVarA);
        oj1.a aVar = new oj1.a(f);
        oj1.a aVar2 = new oj1.a(f);
        oj1.a aVar3 = new oj1.a(f);
        oj1.a aVar4 = new oj1.a(f);
        com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a();
        aVar5.a = dVarA;
        aVar5.b = dVarA;
        aVar5.c = dVarA;
        aVar5.d = dVarA;
        aVar5.e = aVar;
        aVar5.f = aVar2;
        aVar5.g = aVar3;
        aVar5.h = aVar4;
        aVar5.i = fVar;
        aVar5.j = fVar2;
        aVar5.k = fVar3;
        aVar5.l = fVar4;
        materialShapeDrawable.setShapeAppearanceModel(aVar5);
        int i2 = this.y * 2;
        materialShapeDrawable.setBounds(0, 0, i2, i2);
        postInvalidate();
    }

    public void setThumbRadiusResource(@DimenRes int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(@Nullable ColorStateList colorStateList) {
        this.W.setStrokeColor(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@ColorRes int i) {
        if (i != 0) {
            setThumbStrokeColor(AppCompatResources.getColorStateList(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.W.setStrokeWidth(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@DimenRes int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(@NonNull ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.W;
        if (colorStateList.equals(materialShapeDrawable.getFillColor())) {
            return;
        }
        materialShapeDrawable.setFillColor(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.R)) {
            return;
        }
        this.R = colorStateList;
        this.f.setColor(f(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.S)) {
            return;
        }
        this.S = colorStateList;
        this.e.setColor(f(colorStateList));
        invalidate();
    }

    public void setTickTintList(@NonNull ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.L != z) {
            this.L = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.T)) {
            return;
        }
        this.T = colorStateList;
        this.b.setColor(f(colorStateList));
        invalidate();
    }

    public void setTrackHeight(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME) @Dimension int i) {
        if (this.v != i) {
            this.v = i;
            this.a.setStrokeWidth(i);
            this.b.setStrokeWidth(this.v);
            this.e.setStrokeWidth(this.v / 2.0f);
            this.f.setStrokeWidth(this.v / 2.0f);
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.V)) {
            return;
        }
        this.V = colorStateList;
        this.a.setColor(f(colorStateList));
        invalidate();
    }

    public void setTrackTintList(@NonNull ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.E = f;
        this.P = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.F = f;
        this.P = true;
        postInvalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    public void updateBoundsForVirturalViewId(int i, Rect rect) {
        int iK = this.w + ((int) (k(getValues().get(i).floatValue()) * this.M));
        int iA = a();
        int i2 = this.y;
        rect.set(iK - i2, iA - i2, iK + i2, iA + i2);
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130970265);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2 = DEF_STYLE_RES;
        super(qj1.a.a(context, attributeSet, i, i2), attributeSet, i);
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = false;
        this.D = false;
        this.G = new ArrayList<>();
        this.H = -1;
        this.I = -1;
        this.J = BitmapDescriptorFactory.HUE_RED;
        this.L = true;
        this.O = false;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.W = materialShapeDrawable;
        this.C0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.t = resources.getDimensionPixelSize(2131166212);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166210);
        this.r = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        this.s = resources.getDimensionPixelSize(2131166208);
        this.x = resources.getDimensionPixelOffset(2131166211);
        this.A = resources.getDimensionPixelSize(2131166204);
        this.j = new a(attributeSet, i);
        int[] iArr = com.aliexpress.app.d.r3;
        n.a(context2, attributeSet, i, i2);
        n.b(context2, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.E = typedArrayObtainStyledAttributes.getFloat(3, BitmapDescriptorFactory.HUE_RED);
        this.F = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.E));
        this.J = typedArrayObtainStyledAttributes.getFloat(2, BitmapDescriptorFactory.HUE_RED);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(18);
        int i3 = zHasValue ? 18 : 20;
        int i4 = zHasValue ? 18 : 19;
        ColorStateList colorStateListA = lj1.c.a(context2, typedArrayObtainStyledAttributes, i3);
        setTrackInactiveTintList(colorStateListA == null ? AppCompatResources.getColorStateList(context2, 2131100446) : colorStateListA);
        ColorStateList colorStateListA2 = lj1.c.a(context2, typedArrayObtainStyledAttributes, i4);
        setTrackActiveTintList(colorStateListA2 == null ? AppCompatResources.getColorStateList(context2, 2131100443) : colorStateListA2);
        materialShapeDrawable.setFillColor(lj1.c.a(context2, typedArrayObtainStyledAttributes, 9));
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            setThumbStrokeColor(lj1.c.a(context2, typedArrayObtainStyledAttributes, 12));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(13, BitmapDescriptorFactory.HUE_RED));
        ColorStateList colorStateListA3 = lj1.c.a(context2, typedArrayObtainStyledAttributes, 5);
        setHaloTintList(colorStateListA3 == null ? AppCompatResources.getColorStateList(context2, 2131100444) : colorStateListA3);
        this.L = typedArrayObtainStyledAttributes.getBoolean(17, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(14);
        int i5 = zHasValue2 ? 14 : 16;
        int i6 = zHasValue2 ? 14 : 15;
        ColorStateList colorStateListA4 = lj1.c.a(context2, typedArrayObtainStyledAttributes, i5);
        setTickInactiveTintList(colorStateListA4 == null ? AppCompatResources.getColorStateList(context2, 2131100445) : colorStateListA4);
        ColorStateList colorStateListA5 = lj1.c.a(context2, typedArrayObtainStyledAttributes, i6);
        setTickActiveTintList(colorStateListA5 == null ? AppCompatResources.getColorStateList(context2, 2131100442) : colorStateListA5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(10, BitmapDescriptorFactory.HUE_RED));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(21, 0));
        this.u = typedArrayObtainStyledAttributes.getInt(7, 0);
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        materialShapeDrawable.setShadowCompatibilityMode(2);
        this.q = ViewConfiguration.get(context2).getScaledTouchSlop();
        e eVar = new e(this);
        this.g = eVar;
        ViewCompat.p(this, eVar);
        this.h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public void setValues(@NonNull List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }
}
