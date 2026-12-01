package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.ViewCompat;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;
import m1.o0;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends m {
    public final a d;
    public final b e;
    public final c f;
    public final d g;

    @SuppressLint({"ClickableViewAccessibility"})
    public final e h;
    public boolean i;
    public boolean j;
    public long k;
    public StateListDrawable l;
    public MaterialShapeDrawable m;

    @Nullable
    public AccessibilityManager n;
    public ValueAnimator o;
    public ValueAnimator p;

    public class a extends com.google.android.material.internal.m {

        /* JADX INFO: renamed from: com.google.android.material.textfield.h$a$a, reason: collision with other inner class name */
        public class RunnableC0037a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView a;

            public RunnableC0037a(AutoCompleteTextView autoCompleteTextView) {
                this.a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean zIsPopupShowing = this.a.isPopupShowing();
                a aVar = a.this;
                h.this.g(zIsPopupShowing);
                h.this.i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // com.google.android.material.internal.m, android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            h hVar = h.this;
            EditText editText = hVar.a.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (hVar.n.isTouchExplorationEnabled() && h.f(autoCompleteTextView) && !hVar.c.hasFocus()) {
                autoCompleteTextView.dismissDropDown();
            }
            autoCompleteTextView.post(new RunnableC0037a(autoCompleteTextView));
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            h hVar = h.this;
            hVar.a.setEndIconActivated(z);
            if (z) {
                return;
            }
            hVar.g(false);
            hVar.i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e
        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull w wVar) {
            boolean zC;
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            if (!h.f(h.this.a.getEditText())) {
                wVar.j(Spinner.class.getName());
            }
            int i = Build.VERSION.SDK_INT;
            AccessibilityNodeInfo accessibilityNodeInfo = wVar.a;
            if (i >= 26) {
                zC = o0.c(accessibilityNodeInfo);
            } else {
                Bundle bundleA = w.b.a(accessibilityNodeInfo);
                zC = bundleA != null && (bundleA.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (zC) {
                wVar.q((String) null);
            }
        }

        public final void onPopulateAccessibilityEvent(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            h hVar = h.this;
            EditText editText = hVar.a.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (accessibilityEvent.getEventType() == 1 && hVar.n.isTouchExplorationEnabled() && !h.f(hVar.a.getEditText())) {
                h.d(hVar, autoCompleteTextView);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public final void a(@NonNull TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            if (!(editText instanceof AutoCompleteTextView)) {
                throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            }
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            h hVar = h.this;
            int boxBackgroundMode = hVar.a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(hVar.m);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(hVar.l);
            }
            if (!h.f(autoCompleteTextView)) {
                TextInputLayout textInputLayout2 = hVar.a;
                int boxBackgroundMode2 = textInputLayout2.getBoxBackgroundMode();
                MaterialShapeDrawable boxBackground = textInputLayout2.getBoxBackground();
                int iB = fj1.a.b(2130968946, autoCompleteTextView);
                int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode2 == 2) {
                    int iB2 = fj1.a.b(2130968962, autoCompleteTextView);
                    MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(boxBackground.getShapeAppearanceModel());
                    int iE = fj1.a.e(0.1f, iB, iB2);
                    materialShapeDrawable.setFillColor(new ColorStateList(iArr, new int[]{iE, 0}));
                    materialShapeDrawable.setTint(iB2);
                    ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iE, iB2});
                    MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(boxBackground.getShapeAppearanceModel());
                    materialShapeDrawable2.setTint(-1);
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable, materialShapeDrawable2), boxBackground});
                    WeakHashMap weakHashMap = ViewCompat.a;
                    ViewCompat.d.q(autoCompleteTextView, layerDrawable);
                } else if (boxBackgroundMode2 == 1) {
                    int boxBackgroundColor = textInputLayout2.getBoxBackgroundColor();
                    RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{fj1.a.e(0.1f, iB, boxBackgroundColor), boxBackgroundColor}), boxBackground, boxBackground);
                    WeakHashMap weakHashMap2 = ViewCompat.a;
                    ViewCompat.d.q(autoCompleteTextView, rippleDrawable);
                }
            }
            autoCompleteTextView.setOnTouchListener(new j(hVar, autoCompleteTextView));
            autoCompleteTextView.setOnFocusChangeListener(hVar.e);
            autoCompleteTextView.setOnDismissListener(new k(hVar));
            autoCompleteTextView.setThreshold(0);
            a aVar = hVar.d;
            autoCompleteTextView.removeTextChangedListener(aVar);
            autoCompleteTextView.addTextChangedListener(aVar);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (autoCompleteTextView.getKeyListener() == null) {
                AppCompatImageButton appCompatImageButton = hVar.c;
                WeakHashMap weakHashMap3 = ViewCompat.a;
                ViewCompat.d.s(appCompatImageButton, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(hVar.f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {
            public final /* synthetic */ AutoCompleteTextView a;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeTextChangedListener(h.this.d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public final void a(@NonNull TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == h.this.e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVar = h.this;
            h.d(hVar, (AutoCompleteTextView) hVar.a.getEditText());
        }
    }

    public h(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.d = new a();
        this.e = new b();
        this.f = new c(textInputLayout);
        this.g = new d();
        this.h = new e();
        this.i = false;
        this.j = false;
        this.k = Long.MAX_VALUE;
    }

    public static void d(h hVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            hVar.getClass();
            return;
        }
        hVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - hVar.k;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            hVar.i = false;
        }
        if (hVar.i) {
            hVar.i = false;
            return;
        }
        hVar.g(!hVar.j);
        if (!hVar.j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static boolean f(@NonNull EditText editText) {
        return editText.getKeyListener() != null;
    }

    @Override // com.google.android.material.textfield.m
    public final void a() {
        Context context = this.b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131166202);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2131166135);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(2131166137);
        MaterialShapeDrawable materialShapeDrawableE = e(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        MaterialShapeDrawable materialShapeDrawableE2 = e(BitmapDescriptorFactory.HUE_RED, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.m = materialShapeDrawableE;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.l = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, materialShapeDrawableE);
        this.l.addState(new int[0], materialShapeDrawableE2);
        Drawable drawable = AppCompatResources.getDrawable(context, 2131233143);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconDrawable(drawable);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(2131887852));
        textInputLayout.setEndIconOnClickListener(new f());
        textInputLayout.addOnEditTextAttachedListener(this.g);
        textInputLayout.addOnEndIconChangedListener(this.h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        LinearInterpolator linearInterpolator = aj1.a.a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new i(this));
        this.p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, BitmapDescriptorFactory.HUE_RED);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new i(this));
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new l(this));
        this.n = (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.m
    public final boolean b(int i) {
        return i != 0;
    }

    public final MaterialShapeDrawable e(float f2, float f3, float f4, int i) {
        oj1.m mVar = new oj1.m();
        oj1.m mVar2 = new oj1.m();
        oj1.m mVar3 = new oj1.m();
        oj1.m mVar4 = new oj1.m();
        oj1.f fVar = new oj1.f();
        oj1.f fVar2 = new oj1.f();
        oj1.f fVar3 = new oj1.f();
        oj1.f fVar4 = new oj1.f();
        oj1.a aVar = new oj1.a(f2);
        oj1.a aVar2 = new oj1.a(f2);
        oj1.a aVar3 = new oj1.a(f3);
        oj1.a aVar4 = new oj1.a(f3);
        com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a();
        aVar5.a = mVar;
        aVar5.b = mVar2;
        aVar5.c = mVar3;
        aVar5.d = mVar4;
        aVar5.e = aVar;
        aVar5.f = aVar2;
        aVar5.g = aVar4;
        aVar5.h = aVar3;
        aVar5.i = fVar;
        aVar5.j = fVar2;
        aVar5.k = fVar3;
        aVar5.l = fVar4;
        Paint paint = MaterialShapeDrawable.w;
        String simpleName = MaterialShapeDrawable.class.getSimpleName();
        Context context = this.b;
        int iB = lj1.b.b(context, 2130968962, simpleName);
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.h(context);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(iB));
        materialShapeDrawable.setElevation(f4);
        materialShapeDrawable.setShapeAppearanceModel(aVar5);
        MaterialShapeDrawable.b bVar = materialShapeDrawable.a;
        if (bVar.h == null) {
            bVar.h = new Rect();
        }
        materialShapeDrawable.a.h.set(0, i, 0, i);
        materialShapeDrawable.invalidateSelf();
        return materialShapeDrawable;
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            this.p.cancel();
            this.o.start();
        }
    }
}
