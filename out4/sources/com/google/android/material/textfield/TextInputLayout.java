package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.q;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.s;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.taobao.accs.data.Message;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import m1.m0;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TextInputLayout extends LinearLayout {
    public static final int BOX_BACKGROUND_FILLED = 1;
    public static final int BOX_BACKGROUND_NONE = 0;
    public static final int BOX_BACKGROUND_OUTLINE = 2;
    public static final int END_ICON_CLEAR_TEXT = 2;
    public static final int END_ICON_CUSTOM = -1;
    public static final int END_ICON_DROPDOWN_MENU = 3;
    public static final int END_ICON_NONE = 0;
    public static final int END_ICON_PASSWORD_TOGGLE = 1;
    public boolean A;

    @Nullable
    public MaterialShapeDrawable B;

    @Nullable
    public MaterialShapeDrawable C;
    public int C0;

    @NonNull
    public com.google.android.material.shape.a D;
    public final int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;

    @ColorInt
    public int L;

    @ColorInt
    public int M;
    public final Rect N;
    public final Rect O;
    public final RectF P;
    public Typeface Q;

    @NonNull
    public final CheckableImageButton R;
    public View.OnLongClickListener R0;
    public ColorStateList S;
    public final LinkedHashSet<f> S0;
    public boolean T;
    public int T0;
    public final SparseArray<m> U0;
    public PorterDuff.Mode V;

    @NonNull
    public final CheckableImageButton V0;
    public boolean W;
    public final LinkedHashSet<g> W0;
    public ColorStateList X0;
    public boolean Y0;
    public PorterDuff.Mode Z0;

    @NonNull
    public final FrameLayout a;
    public boolean a1;

    @NonNull
    public final LinearLayout b;

    @Nullable
    public ColorDrawable b1;

    @NonNull
    public final LinearLayout c;

    @Nullable
    public ColorDrawable c0;
    public int c1;
    final com.google.android.material.internal.a collapsingTextHelper;
    boolean counterEnabled;

    @NonNull
    public final FrameLayout d;
    public Drawable d1;
    public CharSequence e;
    public View.OnLongClickListener e1;
    EditText editText;
    public int f;
    public View.OnLongClickListener f1;
    public int g;

    @NonNull
    public final CheckableImageButton g1;
    public final n h;
    public ColorStateList h1;
    public int i;
    public ColorStateList i1;
    public boolean j;
    public ColorStateList j1;

    @Nullable
    public AppCompatTextView k;

    @ColorInt
    public int k1;
    public int l;

    @ColorInt
    public int l1;
    public int m;

    @ColorInt
    public int m1;
    public CharSequence n;
    public ColorStateList n1;
    public boolean o;

    @ColorInt
    public int o1;
    public AppCompatTextView p;

    @ColorInt
    public int p1;

    @Nullable
    public ColorStateList q;

    @ColorInt
    public int q1;
    public int r;

    @ColorInt
    public int r1;

    @Nullable
    public ColorStateList s;

    @ColorInt
    public int s1;

    @Nullable
    public ColorStateList t;
    public boolean t1;

    @Nullable
    public CharSequence u;
    public boolean u1;

    @NonNull
    public final AppCompatTextView v;
    public boolean v1;

    @Nullable
    public CharSequence w;
    public ValueAnimator w1;

    @NonNull
    public final AppCompatTextView x;
    public boolean x1;
    public boolean y;
    public boolean y1;
    public CharSequence z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BoxBackgroundMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface EndIconMode {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @Nullable
        public CharSequence a;
        public boolean b;

        @Nullable
        public CharSequence c;

        @Nullable
        public CharSequence d;

        @Nullable
        public CharSequence e;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.a = (CharSequence) creator.createFromParcel(parcel);
            this.b = parcel.readInt() == 1;
            this.c = (CharSequence) creator.createFromParcel(parcel);
            this.d = (CharSequence) creator.createFromParcel(parcel);
            this.e = (CharSequence) creator.createFromParcel(parcel);
        }

        @NonNull
        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.a) + " hint=" + ((Object) this.c) + " helperText=" + ((Object) this.d) + " placeholderText=" + ((Object) this.e) + "}";
        }

        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.a, parcel, i);
            parcel.writeInt(this.b ? 1 : 0);
            TextUtils.writeToParcel(this.c, parcel, i);
            TextUtils.writeToParcel(this.d, parcel, i);
            TextUtils.writeToParcel(this.e, parcel, i);
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.updateLabelState(!textInputLayout.y1);
            if (textInputLayout.counterEnabled) {
                textInputLayout.updateCounter(editable.length());
            }
            if (textInputLayout.o) {
                textInputLayout.o(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.V0.performClick();
            textInputLayout.V0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextInputLayout.this.editText.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.collapsingTextHelper.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {
        public final TextInputLayout a;

        public e(@NonNull TextInputLayout textInputLayout) {
            this.a = textInputLayout;
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            TextInputLayout textInputLayout = this.a;
            EditText editText = textInputLayout.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = textInputLayout.getHint();
            CharSequence error = textInputLayout.getError();
            CharSequence placeholderText = textInputLayout.getPlaceholderText();
            int counterMaxLength = textInputLayout.getCounterMaxLength();
            CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zIsHintExpanded = textInputLayout.isHintExpanded();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            if (!zIsEmpty) {
                wVar.r(text);
            } else if (!TextUtils.isEmpty(string)) {
                wVar.r(string);
                if (!zIsHintExpanded && placeholderText != null) {
                    wVar.r(string + AVFSCacheConstants.COMMA_SEP + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                wVar.r(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    wVar.q(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + AVFSCacheConstants.COMMA_SEP + string;
                    }
                    wVar.r(string);
                }
                if (i >= 26) {
                    m0.b(wVar.a, zIsEmpty);
                } else {
                    wVar.g(4, zIsEmpty);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            wVar.a.setMaxTextLength(counterMaxLength);
            if (z) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                wVar.a.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(2131366778);
            }
        }
    }

    public interface f {
        void a(@NonNull TextInputLayout textInputLayout);
    }

    public interface g {
        void a(@NonNull TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(@NonNull CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = p1.a.d(drawable).mutate();
            if (z) {
                p1.a.b.h(drawable, colorStateList);
            }
            if (z2) {
                p1.a.b.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private m getEndIconDelegate() {
        SparseArray<m> sparseArray = this.U0;
        m mVar = sparseArray.get(this.T0);
        return mVar != null ? mVar : sparseArray.get(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    @Nullable
    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        ?? r0 = this.g1;
        if (r0.getVisibility() == 0) {
            return r0;
        }
        if (this.T0 == 0 || !isEndIconVisible()) {
            return null;
        }
        return this.V0;
    }

    public static void h(@NonNull ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                h((ViewGroup) childAt, z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(@NonNull CheckableImageButton checkableImageButton, @Nullable View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean zA = ViewCompat.c.a(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zA || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z);
        ViewCompat.d.s(checkableImageButton, z2 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        boolean z;
        boolean z2;
        if (this.editText != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.T0 != 3) {
            boolean z3 = editText instanceof TextInputEditText;
        }
        this.editText = editText;
        setMinWidth(this.f);
        setMaxWidth(this.g);
        f();
        setTextInputAccessibilityDelegate(new e(this));
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        Typeface typeface = this.editText.getTypeface();
        lj1.a aVar2 = aVar.A;
        if (aVar2 != null) {
            aVar2.c = true;
        }
        if (aVar.w != typeface) {
            aVar.w = typeface;
            z = true;
        } else {
            z = false;
        }
        lj1.a aVar3 = aVar.z;
        if (aVar3 != null) {
            aVar3.c = true;
        }
        if (aVar.x != typeface) {
            aVar.x = typeface;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            aVar.i(false);
        }
        com.google.android.material.internal.a aVar4 = this.collapsingTextHelper;
        float textSize = this.editText.getTextSize();
        if (aVar4.m != textSize) {
            aVar4.m = textSize;
            aVar4.i(false);
        }
        int gravity = this.editText.getGravity();
        this.collapsingTextHelper.l((gravity & (-113)) | 48);
        com.google.android.material.internal.a aVar5 = this.collapsingTextHelper;
        if (aVar5.k != gravity) {
            aVar5.k = gravity;
            aVar5.i(false);
        }
        this.editText.addTextChangedListener(new a());
        if (this.i1 == null) {
            this.i1 = this.editText.getHintTextColors();
        }
        if (this.y) {
            if (TextUtils.isEmpty(this.z)) {
                CharSequence hint = this.editText.getHint();
                this.e = hint;
                setHint(hint);
                this.editText.setHint((CharSequence) null);
            }
            this.A = true;
        }
        if (this.k != null) {
            updateCounter(this.editText.getText().length());
        }
        updateEditTextBackground();
        this.h.b();
        this.b.bringToFront();
        this.c.bringToFront();
        this.d.bringToFront();
        this.g1.bringToFront();
        Iterator<f> it = this.S0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        p();
        s();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        n(false, true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setErrorIconVisible(boolean z) {
        this.g1.setVisibility(z ? 0 : 8);
        this.d.setVisibility(z ? 8 : 0);
        s();
        if (this.T0 != 0) {
            return;
        }
        l();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.z)) {
            return;
        }
        this.z = charSequence;
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (charSequence == null || !TextUtils.equals(aVar.B, charSequence)) {
            aVar.B = charSequence;
            aVar.C = null;
            Bitmap bitmap = aVar.F;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.F = null;
            }
            aVar.i(false);
        }
        if (this.t1) {
            return;
        }
        g();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.o == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.p = appCompatTextView;
            appCompatTextView.setId(2131366780);
            AppCompatTextView appCompatTextView2 = this.p;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.g.f(appCompatTextView2, 1);
            setPlaceholderTextAppearance(this.r);
            setPlaceholderTextColor(this.q);
            View view = this.p;
            if (view != null) {
                this.a.addView(view);
                this.p.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView3 = this.p;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setVisibility(8);
            }
            this.p = null;
        }
        this.o = z;
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        MaterialShapeDrawable materialShapeDrawable = this.B;
        if (materialShapeDrawable == null) {
            return;
        }
        materialShapeDrawable.setShapeAppearanceModel(this.D);
        if (this.G == 2 && (i2 = this.I) > -1 && (i3 = this.L) != 0) {
            MaterialShapeDrawable materialShapeDrawable2 = this.B;
            materialShapeDrawable2.setStrokeWidth(i2);
            materialShapeDrawable2.setStrokeColor(ColorStateList.valueOf(i3));
        }
        int iC = this.M;
        if (this.G == 1) {
            iC = o1.a.c(this.M, fj1.a.c(getContext(), 2130968962, 0));
        }
        this.M = iC;
        this.B.setFillColor(ColorStateList.valueOf(iC));
        if (this.T0 == 3) {
            this.editText.getBackground().invalidateSelf();
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.C;
        if (materialShapeDrawable3 != null) {
            if (this.I > -1 && (i = this.L) != 0) {
                materialShapeDrawable3.setFillColor(ColorStateList.valueOf(i));
            }
            invalidate();
        }
        invalidate();
    }

    public void addOnEditTextAttachedListener(@NonNull f fVar) {
        this.S0.add(fVar);
        if (this.editText != null) {
            fVar.a(this);
        }
    }

    public void addOnEndIconChangedListener(@NonNull g gVar) {
        this.W0.add(gVar);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        m();
        setEditText((EditText) view);
    }

    @VisibleForTesting
    public void animateToExpansionFraction(float f2) {
        if (this.collapsingTextHelper.c == f2) {
            return;
        }
        if (this.w1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.w1 = valueAnimator;
            valueAnimator.setInterpolator(aj1.a.b);
            this.w1.setDuration(167L);
            this.w1.addUpdateListener(new d());
        }
        this.w1.setFloatValues(this.collapsingTextHelper.c, f2);
        this.w1.start();
    }

    public final void b() {
        c(this.V0, this.Y0, this.X0, this.a1, this.Z0);
    }

    public void clearOnEditTextAttachedListeners() {
        this.S0.clear();
    }

    public void clearOnEndIconChangedListeners() {
        this.W0.clear();
    }

    @VisibleForTesting
    public boolean cutoutIsOpen() {
        return e() && !((com.google.android.material.textfield.g) this.B).y.isEmpty();
    }

    public final int d() {
        if (!this.y) {
            return 0;
        }
        int i = this.G;
        if (i == 0 || i == 1) {
            com.google.android.material.internal.a aVar = this.collapsingTextHelper;
            TextPaint textPaint = aVar.L;
            textPaint.setTextSize(aVar.n);
            textPaint.setTypeface(aVar.w);
            textPaint.setLetterSpacing(aVar.W);
            return (int) (-textPaint.ascent());
        }
        if (i != 2) {
            return 0;
        }
        com.google.android.material.internal.a aVar2 = this.collapsingTextHelper;
        TextPaint textPaint2 = aVar2.L;
        textPaint2.setTextSize(aVar2.n);
        textPaint2.setTypeface(aVar2.w);
        textPaint2.setLetterSpacing(aVar2.W);
        return (int) ((-textPaint2.ascent()) / 2.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i) {
        EditText editText = this.editText;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.e != null) {
            boolean z = this.A;
            this.A = false;
            CharSequence hint = editText.getHint();
            this.editText.setHint(this.e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.editText.setHint(hint);
                this.A = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.editText) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.y1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.y1 = false;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.y) {
            this.collapsingTextHelper.e(canvas);
        }
        MaterialShapeDrawable materialShapeDrawable = this.C;
        if (materialShapeDrawable != null) {
            Rect bounds = materialShapeDrawable.getBounds();
            bounds.top = bounds.bottom - this.I;
            this.C.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.x1) {
            return;
        }
        this.x1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        if (aVar != null) {
            aVar.I = drawableState;
            ColorStateList colorStateList2 = aVar.p;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = aVar.o) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                aVar.i(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.editText != null) {
            WeakHashMap weakHashMap = ViewCompat.a;
            updateLabelState(ViewCompat.g.c(this) && isEnabled());
        }
        updateEditTextBackground();
        updateTextInputBoxState();
        if (z) {
            invalidate();
        }
        this.x1 = false;
    }

    public final boolean e() {
        return this.y && !TextUtils.isEmpty(this.z) && (this.B instanceof com.google.android.material.textfield.g);
    }

    public final void f() {
        int i = this.G;
        if (i == 0) {
            this.B = null;
            this.C = null;
        } else if (i == 1) {
            this.B = new MaterialShapeDrawable(this.D);
            this.C = new MaterialShapeDrawable();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(com.alibaba.fastjson.serializer.b.c(this.G, " is illegal; only @BoxBackgroundMode constants are supported.", new StringBuilder()));
            }
            if (!this.y || (this.B instanceof com.google.android.material.textfield.g)) {
                this.B = new MaterialShapeDrawable(this.D);
            } else {
                this.B = new com.google.android.material.textfield.g(this.D);
            }
            this.C = null;
        }
        EditText editText = this.editText;
        if (editText != null && this.B != null && editText.getBackground() == null && this.G != 0) {
            EditText editText2 = this.editText;
            MaterialShapeDrawable materialShapeDrawable = this.B;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.q(editText2, materialShapeDrawable);
        }
        updateTextInputBoxState();
        if (this.G == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.H = getResources().getDimensionPixelSize(2131166008);
            } else if (lj1.c.e(getContext())) {
                this.H = getResources().getDimensionPixelSize(2131166007);
            }
        }
        if (this.editText != null && this.G == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText3 = this.editText;
                WeakHashMap weakHashMap2 = ViewCompat.a;
                ViewCompat.e.k(editText3, ViewCompat.e.f(editText3), getResources().getDimensionPixelSize(2131166006), ViewCompat.e.e(this.editText), getResources().getDimensionPixelSize(2131166005));
            } else if (lj1.c.e(getContext())) {
                EditText editText4 = this.editText;
                WeakHashMap weakHashMap3 = ViewCompat.a;
                ViewCompat.e.k(editText4, ViewCompat.e.f(editText4), getResources().getDimensionPixelSize(2131166004), ViewCompat.e.e(this.editText), getResources().getDimensionPixelSize(2131166003));
            }
        }
        if (this.G != 0) {
            m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    public final void g() {
        float f2;
        float fB;
        float f3;
        float fB2;
        int i;
        float fB3;
        int i2;
        if (e()) {
            RectF rectF = this.P;
            com.google.android.material.internal.a aVar = this.collapsingTextHelper;
            int width = this.editText.getWidth();
            int gravity = this.editText.getGravity();
            boolean zC = aVar.c(aVar.B);
            aVar.D = zC;
            Rect rect = aVar.i;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zC) {
                        i2 = rect.left;
                        f3 = i2;
                    } else {
                        f2 = rect.right;
                        fB = aVar.b();
                    }
                } else if (zC) {
                    f2 = rect.right;
                    fB = aVar.b();
                } else {
                    i2 = rect.left;
                    f3 = i2;
                }
                rectF.left = f3;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (aVar.D) {
                        fB3 = aVar.b();
                        fB2 = fB3 + f3;
                    } else {
                        i = rect.right;
                        fB2 = i;
                    }
                } else if (aVar.D) {
                    i = rect.right;
                    fB2 = i;
                } else {
                    fB3 = aVar.b();
                    fB2 = fB3 + f3;
                }
                rectF.right = fB2;
                TextPaint textPaint = aVar.L;
                textPaint.setTextSize(aVar.n);
                textPaint.setTypeface(aVar.w);
                textPaint.setLetterSpacing(aVar.W);
                textPaint.ascent();
                float f4 = rectF.left;
                float f5 = this.E;
                rectF.left = f4 - f5;
                rectF.right += f5;
                int i3 = this.I;
                this.F = i3;
                rectF.top = BitmapDescriptorFactory.HUE_RED;
                rectF.bottom = i3;
                rectF.offset(-getPaddingLeft(), BitmapDescriptorFactory.HUE_RED);
                com.google.android.material.textfield.g gVar = (com.google.android.material.textfield.g) this.B;
                gVar.getClass();
                gVar.l(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f2 = width / 2.0f;
            fB = aVar.b() / 2.0f;
            f3 = f2 - fB;
            rectF.left = f3;
            rectF.top = rect.top;
            if (gravity != 17) {
                fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
            } else {
                fB2 = (width / 2.0f) + (aVar.b() / 2.0f);
            }
            rectF.right = fB2;
            TextPaint textPaint2 = aVar.L;
            textPaint2.setTextSize(aVar.n);
            textPaint2.setTypeface(aVar.w);
            textPaint2.setLetterSpacing(aVar.W);
            textPaint2.ascent();
            float f6 = rectF.left;
            float f7 = this.E;
            rectF.left = f6 - f7;
            rectF.right += f7;
            int i4 = this.I;
            this.F = i4;
            rectF.top = BitmapDescriptorFactory.HUE_RED;
            rectF.bottom = i4;
            rectF.offset(-getPaddingLeft(), BitmapDescriptorFactory.HUE_RED);
            com.google.android.material.textfield.g gVar2 = (com.google.android.material.textfield.g) this.B;
            gVar2.getClass();
            gVar2.l(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.editText;
        if (editText == null) {
            return super.getBaseline();
        }
        return d() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i = this.G;
        if (i == 1 || i == 2) {
            return this.B;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.M;
    }

    public int getBoxBackgroundMode() {
        return this.G;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.B.getBottomLeftCornerResolvedSize();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.B.getBottomRightCornerResolvedSize();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.B.getTopRightCornerResolvedSize();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.B.getTopLeftCornerResolvedSize();
    }

    public int getBoxStrokeColor() {
        return this.m1;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.n1;
    }

    public int getBoxStrokeWidth() {
        return this.J;
    }

    public int getBoxStrokeWidthFocused() {
        return this.K;
    }

    public int getCounterMaxLength() {
        return this.i;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.counterEnabled && this.j && (appCompatTextView = this.k) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.s;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.s;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.i1;
    }

    @Nullable
    public EditText getEditText() {
        return this.editText;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.V0.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.V0.getDrawable();
    }

    public int getEndIconMode() {
        return this.T0;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.V0;
    }

    @Nullable
    public CharSequence getError() {
        n nVar = this.h;
        if (nVar.k) {
            return nVar.j;
        }
        return null;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.h.m;
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.h.l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.g1.getDrawable();
    }

    @VisibleForTesting
    public final int getErrorTextCurrentColor() {
        AppCompatTextView appCompatTextView = this.h.l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHelperText() {
        n nVar = this.h;
        if (nVar.q) {
            return nVar.p;
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.h.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    @Nullable
    public CharSequence getHint() {
        if (this.y) {
            return this.z;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        TextPaint textPaint = aVar.L;
        textPaint.setTextSize(aVar.n);
        textPaint.setTypeface(aVar.w);
        textPaint.setLetterSpacing(aVar.W);
        return -textPaint.ascent();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        com.google.android.material.internal.a aVar = this.collapsingTextHelper;
        return aVar.f(aVar.p);
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.j1;
    }

    @Px
    public int getMaxWidth() {
        return this.g;
    }

    @Px
    public int getMinWidth() {
        return this.f;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.V0.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.V0.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.o) {
            return this.n;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.r;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.q;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.u;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.v.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.v;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.R.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.R.getDrawable();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.w;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.x.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.x;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = p1.a.d(drawable).mutate();
        p1.a.b.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public boolean isCounterEnabled() {
        return this.counterEnabled;
    }

    public boolean isEndIconCheckable() {
        return this.V0.isCheckable();
    }

    public boolean isEndIconVisible() {
        return this.d.getVisibility() == 0 && this.V0.getVisibility() == 0;
    }

    public boolean isErrorEnabled() {
        return this.h.k;
    }

    public boolean isExpandedHintEnabled() {
        return this.u1;
    }

    @VisibleForTesting
    public final boolean isHelperTextDisplayed() {
        n nVar = this.h;
        return (nVar.h != 2 || nVar.r == null || TextUtils.isEmpty(nVar.p)) ? false : true;
    }

    public boolean isHelperTextEnabled() {
        return this.h.q;
    }

    public boolean isHintAnimationEnabled() {
        return this.v1;
    }

    public boolean isHintEnabled() {
        return this.y;
    }

    @VisibleForTesting
    public final boolean isHintExpanded() {
        return this.t1;
    }

    @Deprecated
    public boolean isPasswordVisibilityToggleEnabled() {
        return this.T0 == 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isProvidingHint() {
        return this.A;
    }

    public boolean isStartIconCheckable() {
        return this.R.isCheckable();
    }

    public boolean isStartIconVisible() {
        return this.R.getVisibility() == 0;
    }

    public final void k() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.k;
        if (appCompatTextView != null) {
            setTextAppearanceCompatWithErrorFallback(appCompatTextView, this.j ? this.l : this.m);
            if (!this.j && (colorStateList2 = this.s) != null) {
                this.k.setTextColor(colorStateList2);
            }
            if (!this.j || (colorStateList = this.t) == null) {
                return;
            }
            this.k.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    public final boolean l() {
        boolean z;
        if (this.editText == null) {
            return false;
        }
        boolean z2 = true;
        if (getStartIconDrawable() != null || this.u != null) {
            LinearLayout linearLayout = this.b;
            if (linearLayout.getMeasuredWidth() > 0) {
                int measuredWidth = linearLayout.getMeasuredWidth() - this.editText.getPaddingLeft();
                if (this.c0 == null || this.C0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.c0 = colorDrawable;
                    this.C0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = TextViewCompat.b.a(this.editText);
                Drawable drawable = drawableArrA[0];
                ColorDrawable colorDrawable2 = this.c0;
                if (drawable != colorDrawable2) {
                    TextViewCompat.b.e(this.editText, colorDrawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.c0 != null) {
                Drawable[] drawableArrA2 = TextViewCompat.b.a(this.editText);
                TextViewCompat.b.e(this.editText, (Drawable) null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.c0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.c0 != null) {
            Drawable[] drawableArrA3 = TextViewCompat.b.a(this.editText);
            TextViewCompat.b.e(this.editText, (Drawable) null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.c0 = null;
            z = true;
        } else {
            z = false;
        }
        if ((this.g1.getVisibility() == 0 || ((this.T0 != 0 && isEndIconVisible()) || this.w != null)) && this.c.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.x.getMeasuredWidth() - this.editText.getPaddingRight();
            AppCompatImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = q.c((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()) + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] drawableArrA4 = TextViewCompat.b.a(this.editText);
            ColorDrawable colorDrawable3 = this.b1;
            if (colorDrawable3 != null && this.c1 != measuredWidth2) {
                this.c1 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.b.e(this.editText, drawableArrA4[0], drawableArrA4[1], this.b1, drawableArrA4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.b1 = colorDrawable4;
                this.c1 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = drawableArrA4[2];
            ColorDrawable colorDrawable5 = this.b1;
            if (drawable2 != colorDrawable5) {
                this.d1 = drawable2;
                TextViewCompat.b.e(this.editText, drawableArrA4[0], drawableArrA4[1], colorDrawable5, drawableArrA4[3]);
                return true;
            }
        } else if (this.b1 != null) {
            Drawable[] drawableArrA5 = TextViewCompat.b.a(this.editText);
            if (drawableArrA5[2] == this.b1) {
                TextViewCompat.b.e(this.editText, drawableArrA5[0], drawableArrA5[1], this.d1, drawableArrA5[3]);
            } else {
                z2 = z;
            }
            this.b1 = null;
            return z2;
        }
        return z;
    }

    public final void m() {
        if (this.G != 1) {
            FrameLayout frameLayout = this.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iD = d();
            if (iD != layoutParams.topMargin) {
                layoutParams.topMargin = iD;
                frameLayout.requestLayout();
            }
        }
    }

    public final void n(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.editText;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.editText;
        boolean z4 = editText2 != null && editText2.hasFocus();
        n nVar = this.h;
        boolean zE = nVar.e();
        ColorStateList colorStateList2 = this.i1;
        if (colorStateList2 != null) {
            this.collapsingTextHelper.k(colorStateList2);
            com.google.android.material.internal.a aVar = this.collapsingTextHelper;
            ColorStateList colorStateList3 = this.i1;
            if (aVar.o != colorStateList3) {
                aVar.o = colorStateList3;
                aVar.i(false);
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList4 = this.i1;
            int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(new int[]{-16842910}, this.s1) : this.s1;
            this.collapsingTextHelper.k(ColorStateList.valueOf(colorForState));
            com.google.android.material.internal.a aVar2 = this.collapsingTextHelper;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (aVar2.o != colorStateListValueOf) {
                aVar2.o = colorStateListValueOf;
                aVar2.i(false);
            }
        } else if (zE) {
            com.google.android.material.internal.a aVar3 = this.collapsingTextHelper;
            AppCompatTextView appCompatTextView2 = nVar.l;
            aVar3.k(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.j && (appCompatTextView = this.k) != null) {
            this.collapsingTextHelper.k(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.j1) != null) {
            this.collapsingTextHelper.k(colorStateList);
        }
        if (z3 || !this.u1 || (isEnabled() && z4)) {
            if (z2 || this.t1) {
                ValueAnimator valueAnimator = this.w1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.w1.cancel();
                }
                if (z && this.v1) {
                    animateToExpansionFraction(1.0f);
                } else {
                    this.collapsingTextHelper.n(1.0f);
                }
                this.t1 = false;
                if (e()) {
                    g();
                }
                EditText editText3 = this.editText;
                o(editText3 != null ? editText3.getText().length() : 0);
                q();
                t();
                return;
            }
            return;
        }
        if (z2 || !this.t1) {
            ValueAnimator valueAnimator2 = this.w1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.w1.cancel();
            }
            if (z && this.v1) {
                animateToExpansionFraction(BitmapDescriptorFactory.HUE_RED);
            } else {
                this.collapsingTextHelper.n(BitmapDescriptorFactory.HUE_RED);
            }
            if (e() && !((com.google.android.material.textfield.g) this.B).y.isEmpty() && e()) {
                ((com.google.android.material.textfield.g) this.B).l(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            }
            this.t1 = true;
            AppCompatTextView appCompatTextView3 = this.p;
            if (appCompatTextView3 != null && this.o) {
                appCompatTextView3.setText(null);
                this.p.setVisibility(4);
            }
            q();
            t();
        }
    }

    public final void o(int i) {
        if (i != 0 || this.t1) {
            AppCompatTextView appCompatTextView = this.p;
            if (appCompatTextView == null || !this.o) {
                return;
            }
            appCompatTextView.setText(null);
            this.p.setVisibility(4);
            return;
        }
        AppCompatTextView appCompatTextView2 = this.p;
        if (appCompatTextView2 == null || !this.o) {
            return;
        }
        appCompatTextView2.setText(this.n);
        this.p.setVisibility(0);
        this.p.bringToFront();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.editText;
        if (editText != null) {
            Rect rect = this.N;
            com.google.android.material.internal.b.a(this, editText, rect);
            MaterialShapeDrawable materialShapeDrawable = this.C;
            if (materialShapeDrawable != null) {
                int i5 = rect.bottom;
                materialShapeDrawable.setBounds(rect.left, i5 - this.K, rect.right, i5);
            }
            if (this.y) {
                com.google.android.material.internal.a aVar = this.collapsingTextHelper;
                float textSize = this.editText.getTextSize();
                if (aVar.m != textSize) {
                    aVar.m = textSize;
                    aVar.i(false);
                }
                int gravity = this.editText.getGravity();
                this.collapsingTextHelper.l((gravity & (-113)) | 48);
                com.google.android.material.internal.a aVar2 = this.collapsingTextHelper;
                if (aVar2.k != gravity) {
                    aVar2.k = gravity;
                    aVar2.i(false);
                }
                com.google.android.material.internal.a aVar3 = this.collapsingTextHelper;
                if (this.editText == null) {
                    throw new IllegalStateException();
                }
                WeakHashMap weakHashMap = ViewCompat.a;
                boolean z2 = ViewCompat.e.d(this) == 1;
                int i6 = rect.bottom;
                Rect rect2 = this.O;
                rect2.bottom = i6;
                int i7 = this.G;
                AppCompatTextView appCompatTextView = this.v;
                if (i7 == 1) {
                    int compoundPaddingLeft = this.editText.getCompoundPaddingLeft() + rect.left;
                    if (this.u != null && !z2) {
                        compoundPaddingLeft = (compoundPaddingLeft - appCompatTextView.getMeasuredWidth()) + appCompatTextView.getPaddingLeft();
                    }
                    rect2.left = compoundPaddingLeft;
                    rect2.top = rect.top + this.H;
                    int compoundPaddingRight = rect.right - this.editText.getCompoundPaddingRight();
                    if (this.u != null && z2) {
                        compoundPaddingRight += appCompatTextView.getMeasuredWidth() - appCompatTextView.getPaddingRight();
                    }
                    rect2.right = compoundPaddingRight;
                } else if (i7 != 2) {
                    int compoundPaddingLeft2 = this.editText.getCompoundPaddingLeft() + rect.left;
                    if (this.u != null && !z2) {
                        compoundPaddingLeft2 = (compoundPaddingLeft2 - appCompatTextView.getMeasuredWidth()) + appCompatTextView.getPaddingLeft();
                    }
                    rect2.left = compoundPaddingLeft2;
                    rect2.top = getPaddingTop();
                    int compoundPaddingRight2 = rect.right - this.editText.getCompoundPaddingRight();
                    if (this.u != null && z2) {
                        compoundPaddingRight2 += appCompatTextView.getMeasuredWidth() - appCompatTextView.getPaddingRight();
                    }
                    rect2.right = compoundPaddingRight2;
                } else {
                    rect2.left = this.editText.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - d();
                    rect2.right = rect.right - this.editText.getPaddingRight();
                }
                aVar3.getClass();
                int i8 = rect2.left;
                int i9 = rect2.top;
                int i10 = rect2.right;
                int i11 = rect2.bottom;
                Rect rect3 = aVar3.i;
                if (rect3.left != i8 || rect3.top != i9 || rect3.right != i10 || rect3.bottom != i11) {
                    rect3.set(i8, i9, i10, i11);
                    aVar3.J = true;
                    aVar3.h();
                }
                com.google.android.material.internal.a aVar4 = this.collapsingTextHelper;
                if (this.editText == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = aVar4.L;
                textPaint.setTextSize(aVar4.m);
                textPaint.setTypeface(aVar4.x);
                textPaint.setLetterSpacing(aVar4.X);
                float f2 = -textPaint.ascent();
                rect2.left = this.editText.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.G != 1 || this.editText.getMinLines() > 1) ? rect.top + this.editText.getCompoundPaddingTop() : (int) (rect.centerY() - (f2 / 2.0f));
                rect2.right = rect.right - this.editText.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.G != 1 || this.editText.getMinLines() > 1) ? rect.bottom - this.editText.getCompoundPaddingBottom() : (int) (rect2.top + f2);
                rect2.bottom = compoundPaddingBottom;
                int i12 = rect2.left;
                int i13 = rect2.top;
                int i14 = rect2.right;
                Rect rect4 = aVar4.h;
                if (rect4.left != i12 || rect4.top != i13 || rect4.right != i14 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i12, i13, i14, compoundPaddingBottom);
                    aVar4.J = true;
                    aVar4.h();
                }
                this.collapsingTextHelper.i(false);
                if (!e() || this.t1) {
                    return;
                }
                g();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        EditText editText;
        int iMax;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.editText != null && this.editText.getMeasuredHeight() < (iMax = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            this.editText.setMinimumHeight(iMax);
            z = true;
        }
        boolean zL = l();
        if (z || zL) {
            this.editText.post(new c());
        }
        if (this.p != null && (editText = this.editText) != null) {
            this.p.setGravity(editText.getGravity());
            this.p.setPadding(this.editText.getCompoundPaddingLeft(), this.editText.getCompoundPaddingTop(), this.editText.getCompoundPaddingRight(), this.editText.getCompoundPaddingBottom());
        }
        p();
        s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.a);
        if (savedState.b) {
            this.V0.post(new b());
        }
        setHint(savedState.c);
        setHelperText(savedState.d);
        setPlaceholderText(savedState.e);
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, com.google.android.material.textfield.TextInputLayout$SavedState] */
    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        if (this.h.e()) {
            savedState.a = getError();
        }
        savedState.b = this.T0 != 0 && this.V0.isChecked();
        savedState.c = getHint();
        savedState.d = getHelperText();
        savedState.e = getPlaceholderText();
        return savedState;
    }

    public final void p() {
        int iF;
        if (this.editText == null) {
            return;
        }
        if (isStartIconVisible()) {
            iF = 0;
        } else {
            EditText editText = this.editText;
            WeakHashMap weakHashMap = ViewCompat.a;
            iF = ViewCompat.e.f(editText);
        }
        AppCompatTextView appCompatTextView = this.v;
        int compoundPaddingTop = this.editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131166012);
        int compoundPaddingBottom = this.editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = ViewCompat.a;
        ViewCompat.e.k(appCompatTextView, iF, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    @Deprecated
    public void passwordVisibilityToggleRequested(boolean z) {
        if (this.T0 == 1) {
            AppCompatImageButton appCompatImageButton = this.V0;
            appCompatImageButton.performClick();
            if (z) {
                appCompatImageButton.jumpDrawablesToCurrentState();
            }
        }
    }

    public final void q() {
        this.v.setVisibility((this.u == null || isHintExpanded()) ? 8 : 0);
        l();
    }

    public final void r(boolean z, boolean z2) {
        int defaultColor = this.n1.getDefaultColor();
        int colorForState = this.n1.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.n1.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.L = colorForState2;
        } else if (z2) {
            this.L = colorForState;
        } else {
            this.L = defaultColor;
        }
    }

    public void refreshEndIconDrawableState() {
        i(this.V0, this.X0);
    }

    public void refreshErrorIconDrawableState() {
        i(this.g1, this.h1);
    }

    public void refreshStartIconDrawableState() {
        i(this.R, this.S);
    }

    public void removeOnEditTextAttachedListener(@NonNull f fVar) {
        this.S0.remove(fVar);
    }

    public void removeOnEndIconChangedListener(@NonNull g gVar) {
        this.W0.remove(gVar);
    }

    public final void s() {
        int iE;
        if (this.editText == null) {
            return;
        }
        if (isEndIconVisible() || this.g1.getVisibility() == 0) {
            iE = 0;
        } else {
            EditText editText = this.editText;
            WeakHashMap weakHashMap = ViewCompat.a;
            iE = ViewCompat.e.e(editText);
        }
        AppCompatTextView appCompatTextView = this.x;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131166012);
        int paddingTop = this.editText.getPaddingTop();
        int paddingBottom = this.editText.getPaddingBottom();
        WeakHashMap weakHashMap2 = ViewCompat.a;
        ViewCompat.e.k(appCompatTextView, dimensionPixelSize, paddingTop, iE, paddingBottom);
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.M != i) {
            this.M = i;
            this.o1 = i;
            this.q1 = i;
            this.r1 = i;
            a();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.b(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.o1 = defaultColor;
        this.M = defaultColor;
        this.p1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.q1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.r1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        a();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.G) {
            return;
        }
        this.G = i;
        if (this.editText != null) {
            f();
        }
    }

    public void setBoxCornerRadii(float f2, float f3, float f4, float f5) {
        MaterialShapeDrawable materialShapeDrawable = this.B;
        if (materialShapeDrawable != null && materialShapeDrawable.getTopLeftCornerResolvedSize() == f2 && this.B.getTopRightCornerResolvedSize() == f3 && this.B.getBottomRightCornerResolvedSize() == f5 && this.B.getBottomLeftCornerResolvedSize() == f4) {
            return;
        }
        com.google.android.material.shape.a.C0032a c0032aF = this.D.f();
        c0032aF.e = new oj1.a(f2);
        c0032aF.f = new oj1.a(f3);
        c0032aF.g = new oj1.a(f5);
        c0032aF.h = new oj1.a(f4);
        this.D = c0032aF.a();
        a();
    }

    public void setBoxCornerRadiiResources(@DimenRes int i, @DimenRes int i2, @DimenRes int i3, @DimenRes int i4) {
        setBoxCornerRadii(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i4), getContext().getResources().getDimension(i3));
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.m1 != i) {
            this.m1 = i;
            updateTextInputBoxState();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.k1 = colorStateList.getDefaultColor();
            this.s1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.l1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.m1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.m1 != colorStateList.getDefaultColor()) {
            this.m1 = colorStateList.getDefaultColor();
        }
        updateTextInputBoxState();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.n1 != colorStateList) {
            this.n1 = colorStateList;
            updateTextInputBoxState();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.J = i;
        updateTextInputBoxState();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.K = i;
        updateTextInputBoxState();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.counterEnabled != z) {
            n nVar = this.h;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.k = appCompatTextView;
                appCompatTextView.setId(2131366775);
                Typeface typeface = this.Q;
                if (typeface != null) {
                    this.k.setTypeface(typeface);
                }
                this.k.setMaxLines(1);
                nVar.a(this.k, 2);
                q.h((ViewGroup.MarginLayoutParams) this.k.getLayoutParams(), getResources().getDimensionPixelOffset(2131166225));
                k();
                if (this.k != null) {
                    EditText editText = this.editText;
                    updateCounter(editText == null ? 0 : editText.getText().length());
                }
            } else {
                nVar.h(this.k, 2);
                this.k = null;
            }
            this.counterEnabled = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.i != i) {
            if (i > 0) {
                this.i = i;
            } else {
                this.i = -1;
            }
            if (!this.counterEnabled || this.k == null) {
                return;
            }
            EditText editText = this.editText;
            updateCounter(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.l != i) {
            this.l = i;
            k();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            k();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.m != i) {
            this.m = i;
            k();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.s != colorStateList) {
            this.s = colorStateList;
            k();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.i1 = colorStateList;
        this.j1 = colorStateList;
        if (this.editText != null) {
            updateLabelState(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        h(this, z);
        super.setEnabled(z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setEndIconActivated(boolean z) {
        this.V0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.V0.setCheckable(z);
    }

    public void setEndIconContentDescription(@StringRes int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(@DrawableRes int i) {
        setEndIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.T0;
        this.T0 = i;
        Iterator<g> it = this.W0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i2);
        }
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.G)) {
            getEndIconDelegate().a();
            b();
        } else {
            throw new IllegalStateException("The current box background mode " + this.G + " is not supported by the end icon mode " + i);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.e1;
        ?? r1 = this.V0;
        r1.setOnClickListener(onClickListener);
        j(r1, onLongClickListener);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.e1 = onLongClickListener;
        ?? r0 = this.V0;
        r0.setOnLongClickListener(onLongClickListener);
        j(r0, onLongClickListener);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.X0 != colorStateList) {
            this.X0 = colorStateList;
            this.Y0 = true;
            b();
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.Z0 != mode) {
            this.Z0 = mode;
            this.a1 = true;
            b();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setEndIconVisible(boolean z) {
        if (isEndIconVisible() != z) {
            this.V0.setVisibility(z ? 0 : 8);
            s();
            l();
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        n nVar = this.h;
        if (!nVar.k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            nVar.g();
            return;
        }
        nVar.c();
        nVar.j = charSequence;
        nVar.l.setText(charSequence);
        int i = nVar.h;
        if (i != 1) {
            nVar.i = 1;
        }
        nVar.j(i, nVar.i, nVar.i(nVar.l, charSequence));
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        n nVar = this.h;
        nVar.m = charSequence;
        AppCompatTextView appCompatTextView = nVar.l;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.k == z) {
            return;
        }
        nVar.c();
        TextInputLayout textInputLayout = nVar.b;
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.a);
            nVar.l = appCompatTextView;
            appCompatTextView.setId(2131366777);
            nVar.l.setTextAlignment(5);
            Typeface typeface = nVar.u;
            if (typeface != null) {
                nVar.l.setTypeface(typeface);
            }
            int i = nVar.n;
            nVar.n = i;
            AppCompatTextView appCompatTextView2 = nVar.l;
            if (appCompatTextView2 != null) {
                textInputLayout.setTextAppearanceCompatWithErrorFallback(appCompatTextView2, i);
            }
            ColorStateList colorStateList = nVar.o;
            nVar.o = colorStateList;
            AppCompatTextView appCompatTextView3 = nVar.l;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = nVar.m;
            nVar.m = charSequence;
            AppCompatTextView appCompatTextView4 = nVar.l;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            nVar.l.setVisibility(4);
            AppCompatTextView appCompatTextView5 = nVar.l;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.g.f(appCompatTextView5, 1);
            nVar.a(nVar.l, 0);
        } else {
            nVar.g();
            nVar.h(nVar.l, 0);
            nVar.l = null;
            textInputLayout.updateEditTextBackground();
            textInputLayout.updateTextInputBoxState();
        }
        nVar.k = z;
    }

    public void setErrorIconDrawable(@DrawableRes int i) {
        setErrorIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
        refreshErrorIconDrawableState();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f1;
        ?? r1 = this.g1;
        r1.setOnClickListener(onClickListener);
        j(r1, onLongClickListener);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f1 = onLongClickListener;
        ?? r0 = this.g1;
        r0.setOnLongClickListener(onLongClickListener);
        j(r0, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.h1 = colorStateList;
        AppCompatImageButton appCompatImageButton = this.g1;
        Drawable drawable = appCompatImageButton.getDrawable();
        if (drawable != null) {
            drawable = p1.a.d(drawable).mutate();
            p1.a.b.h(drawable, colorStateList);
        }
        if (appCompatImageButton.getDrawable() != drawable) {
            appCompatImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatImageButton appCompatImageButton = this.g1;
        Drawable drawable = appCompatImageButton.getDrawable();
        if (drawable != null) {
            drawable = p1.a.d(drawable).mutate();
            p1.a.b.i(drawable, mode);
        }
        if (appCompatImageButton.getDrawable() != drawable) {
            appCompatImageButton.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        n nVar = this.h;
        nVar.n = i;
        TextView textView = nVar.l;
        if (textView != null) {
            nVar.b.setTextAppearanceCompatWithErrorFallback(textView, i);
        }
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.o = colorStateList;
        AppCompatTextView appCompatTextView = nVar.l;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.u1 != z) {
            this.u1 = z;
            updateLabelState(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (isHelperTextEnabled()) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!isHelperTextEnabled()) {
            setHelperTextEnabled(true);
        }
        n nVar = this.h;
        nVar.c();
        nVar.p = charSequence;
        nVar.r.setText(charSequence);
        int i = nVar.h;
        if (i != 2) {
            nVar.i = 2;
        }
        nVar.j(i, nVar.i, nVar.i(nVar.r, charSequence));
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.t = colorStateList;
        AppCompatTextView appCompatTextView = nVar.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.q == z) {
            return;
        }
        nVar.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.a);
            nVar.r = appCompatTextView;
            appCompatTextView.setId(2131366778);
            nVar.r.setTextAlignment(5);
            Typeface typeface = nVar.u;
            if (typeface != null) {
                nVar.r.setTypeface(typeface);
            }
            nVar.r.setVisibility(4);
            AppCompatTextView appCompatTextView2 = nVar.r;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.g.f(appCompatTextView2, 1);
            int i = nVar.s;
            nVar.s = i;
            AppCompatTextView appCompatTextView3 = nVar.r;
            if (appCompatTextView3 != null) {
                TextViewCompat.f(appCompatTextView3, i);
            }
            ColorStateList colorStateList = nVar.t;
            nVar.t = colorStateList;
            AppCompatTextView appCompatTextView4 = nVar.r;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            nVar.a(nVar.r, 1);
        } else {
            nVar.c();
            int i2 = nVar.h;
            if (i2 == 2) {
                nVar.i = 0;
            }
            nVar.j(i2, nVar.i, nVar.i(nVar.r, null));
            nVar.h(nVar.r, 1);
            nVar.r = null;
            TextInputLayout textInputLayout = nVar.b;
            textInputLayout.updateEditTextBackground();
            textInputLayout.updateTextInputBoxState();
        }
        nVar.q = z;
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        n nVar = this.h;
        nVar.s = i;
        AppCompatTextView appCompatTextView = nVar.r;
        if (appCompatTextView != null) {
            TextViewCompat.f(appCompatTextView, i);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.y) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(Message.FLAG_RET);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.v1 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.y) {
            this.y = z;
            if (z) {
                CharSequence hint = this.editText.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.z)) {
                        setHint(hint);
                    }
                    this.editText.setHint((CharSequence) null);
                }
                this.A = true;
            } else {
                this.A = false;
                if (!TextUtils.isEmpty(this.z) && TextUtils.isEmpty(this.editText.getHint())) {
                    this.editText.setHint(this.z);
                }
                setHintInternal(null);
            }
            if (this.editText != null) {
                m();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.collapsingTextHelper.j(i);
        this.j1 = this.collapsingTextHelper.p;
        if (this.editText != null) {
            updateLabelState(false);
            m();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.j1 != colorStateList) {
            if (this.i1 == null) {
                this.collapsingTextHelper.k(colorStateList);
            }
            this.j1 = colorStateList;
            if (this.editText != null) {
                updateLabelState(false);
            }
        }
    }

    public void setMaxWidth(@Px int i) {
        this.g = i;
        EditText editText = this.editText;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(@DimenRes int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(@Px int i) {
        this.f = i;
        EditText editText = this.editText;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(@DimenRes int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.T0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.X0 = colorStateList;
        this.Y0 = true;
        b();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.Z0 = mode;
        this.a1 = true;
        b();
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.o && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.o) {
                setPlaceholderTextEnabled(true);
            }
            this.n = charSequence;
        }
        EditText editText = this.editText;
        o(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(@StyleRes int i) {
        this.r = i;
        AppCompatTextView appCompatTextView = this.p;
        if (appCompatTextView != null) {
            TextViewCompat.f(appCompatTextView, i);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.q != colorStateList) {
            this.q = colorStateList;
            AppCompatTextView appCompatTextView = this.p;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.u = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.v.setText(charSequence);
        q();
    }

    public void setPrefixTextAppearance(@StyleRes int i) {
        TextViewCompat.f(this.v, i);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.v.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.R.setCheckable(z);
    }

    public void setStartIconContentDescription(@StringRes int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i) {
        setStartIconDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.R0;
        ?? r1 = this.R;
        r1.setOnClickListener(onClickListener);
        j(r1, onLongClickListener);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.R0 = onLongClickListener;
        ?? r0 = this.R;
        r0.setOnLongClickListener(onLongClickListener);
        j(r0, onLongClickListener);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            this.T = true;
            c(this.R, true, colorStateList, this.W, this.V);
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.V != mode) {
            this.V = mode;
            this.W = true;
            c(this.R, this.T, this.S, true, mode);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setStartIconVisible(boolean z) {
        if (isStartIconVisible() != z) {
            this.R.setVisibility(z ? 0 : 8);
            p();
            l();
        }
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.x.setText(charSequence);
        t();
    }

    public void setSuffixTextAppearance(@StyleRes int i) {
        TextViewCompat.f(this.x, i);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.x.setTextColor(colorStateList);
    }

    public void setTextAppearanceCompatWithErrorFallback(@NonNull TextView textView, @StyleRes int i) {
        try {
            TextViewCompat.f(textView, i);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        TextViewCompat.f(textView, 2131952468);
        textView.setTextColor(ContextCompat.b(getContext(), 2131100118));
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText = this.editText;
        if (editText != null) {
            ViewCompat.p(editText, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        boolean z;
        if (typeface != this.Q) {
            this.Q = typeface;
            com.google.android.material.internal.a aVar = this.collapsingTextHelper;
            lj1.a aVar2 = aVar.A;
            boolean z2 = true;
            if (aVar2 != null) {
                aVar2.c = true;
            }
            if (aVar.w != typeface) {
                aVar.w = typeface;
                z = true;
            } else {
                z = false;
            }
            lj1.a aVar3 = aVar.z;
            if (aVar3 != null) {
                aVar3.c = true;
            }
            if (aVar.x != typeface) {
                aVar.x = typeface;
            } else {
                z2 = false;
            }
            if (z || z2) {
                aVar.i(false);
            }
            n nVar = this.h;
            if (typeface != nVar.u) {
                nVar.u = typeface;
                AppCompatTextView appCompatTextView = nVar.l;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = nVar.r;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.k;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        AppCompatTextView appCompatTextView = this.x;
        int visibility = appCompatTextView.getVisibility();
        boolean z = (this.w == null || isHintExpanded()) ? false : true;
        appCompatTextView.setVisibility(z ? 0 : 8);
        if (visibility != appCompatTextView.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        l();
    }

    public void updateCounter(int i) {
        boolean z = this.j;
        int i2 = this.i;
        String string = null;
        if (i2 == -1) {
            this.k.setText(String.valueOf(i));
            this.k.setContentDescription(null);
            this.j = false;
        } else {
            this.j = i > i2;
            Context context = getContext();
            this.k.setContentDescription(context.getString(this.j ? 2131887215 : 2131887214, Integer.valueOf(i), Integer.valueOf(this.i)));
            if (z != this.j) {
                k();
            }
            u1.a aVarC = u1.a.c();
            AppCompatTextView appCompatTextView = this.k;
            String string2 = getContext().getString(2131887216, Integer.valueOf(i), Integer.valueOf(this.i));
            aVarC.getClass();
            if (string2 != null) {
                u1.j.e eVar = u1.j.a;
                string = aVarC.d(string2).toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.editText == null || z == this.j) {
            return;
        }
        updateLabelState(false);
        updateTextInputBoxState();
        updateEditTextBackground();
    }

    public void updateEditTextBackground() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.editText;
        if (editText == null || this.G != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (DrawableUtils.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        n nVar = this.h;
        if (nVar.e()) {
            AppCompatTextView appCompatTextView2 = nVar.l;
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1, PorterDuff.Mode.SRC_IN));
        } else if (this.j && (appCompatTextView = this.k) != null) {
            background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            p1.a.a(background);
            this.editText.refreshDrawableState();
        }
    }

    public void updateLabelState(boolean z) {
        n(z, false);
    }

    public void updateTextInputBoxState() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.B == null || this.G == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.editText) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.editText) != null && editText.isHovered());
        boolean zIsEnabled = isEnabled();
        n nVar = this.h;
        if (!zIsEnabled) {
            this.L = this.s1;
        } else if (nVar.e()) {
            if (this.n1 != null) {
                r(z2, z3);
            } else {
                AppCompatTextView appCompatTextView2 = nVar.l;
                this.L = appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1;
            }
        } else if (!this.j || (appCompatTextView = this.k) == null) {
            if (z2) {
                this.L = this.m1;
            } else if (z3) {
                this.L = this.l1;
            } else {
                this.L = this.k1;
            }
        } else if (this.n1 != null) {
            r(z2, z3);
        } else {
            this.L = appCompatTextView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null && nVar.k && nVar.e()) {
            z = true;
        }
        setErrorIconVisible(z);
        refreshErrorIconDrawableState();
        refreshStartIconDrawableState();
        refreshEndIconDrawableState();
        m endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof h) {
            if (!nVar.e() || getEndIconDrawable() == null) {
                b();
            } else {
                Drawable drawableMutate = p1.a.d(getEndIconDrawable()).mutate();
                AppCompatTextView appCompatTextView3 = nVar.l;
                p1.a.b.g(drawableMutate, appCompatTextView3 != null ? appCompatTextView3.getCurrentTextColor() : -1);
                this.V0.setImageDrawable(drawableMutate);
            }
        }
        if (z2 && isEnabled()) {
            this.I = this.K;
        } else {
            this.I = this.J;
        }
        if (this.G == 2 && e() && !this.t1 && this.F != this.I) {
            if (e()) {
                ((com.google.android.material.textfield.g) this.B).l(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            }
            g();
        }
        if (this.G == 1) {
            if (!isEnabled()) {
                this.M = this.p1;
            } else if (z3 && !z2) {
                this.M = this.r1;
            } else if (z2) {
                this.M = this.q1;
            } else {
                this.M = this.o1;
            }
        }
        a();
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130970457);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.V0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.V0.setImageDrawable(drawable);
        refreshEndIconDrawableState();
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.R.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.R.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            refreshStartIconDrawableState();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v36, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    /* JADX WARN: Type inference failed for: r5v23, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        super(qj1.a.a(context, attributeSet, i, 2131952867), attributeSet, i);
        this.f = -1;
        this.g = -1;
        this.h = new n(this);
        this.N = new Rect();
        this.O = new Rect();
        this.P = new RectF();
        this.S0 = new LinkedHashSet<>();
        this.T0 = 0;
        SparseArray<m> sparseArray = new SparseArray<>();
        this.U0 = sparseArray;
        this.W0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.collapsingTextHelper = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.c = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = aj1.a.a;
        aVar.N = linearInterpolator;
        aVar.i(false);
        aVar.M = linearInterpolator;
        aVar.i(false);
        aVar.l(8388659);
        int[] iArr = com.aliexpress.app.d.I3;
        com.google.android.material.internal.n.a(context2, attributeSet, i, 2131952867);
        com.google.android.material.internal.n.b(context2, attributeSet, iArr, i, 2131952867, 20, 18, 33, 38, 42);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i, 2131952867);
        this.y = tintTypedArrayObtainStyledAttributes.getBoolean(41, true);
        setHint(tintTypedArrayObtainStyledAttributes.getText(4));
        this.v1 = tintTypedArrayObtainStyledAttributes.getBoolean(40, true);
        this.u1 = tintTypedArrayObtainStyledAttributes.getBoolean(35, true);
        if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
            i2 = -1;
            setMinWidth(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        } else {
            i2 = -1;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(2, i2));
        }
        this.D = com.google.android.material.shape.a.b(context2, attributeSet, i, 2131952867).a();
        this.E = context2.getResources().getDimensionPixelOffset(2131166222);
        this.H = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(7, 0);
        this.J = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(14, context2.getResources().getDimensionPixelSize(2131166223));
        this.K = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(15, context2.getResources().getDimensionPixelSize(2131166224));
        this.I = this.J;
        float dimension = tintTypedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        float dimension2 = tintTypedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension3 = tintTypedArrayObtainStyledAttributes.getDimension(8, -1.0f);
        float dimension4 = tintTypedArrayObtainStyledAttributes.getDimension(9, -1.0f);
        com.google.android.material.shape.a.C0032a c0032aF = this.D.f();
        if (dimension >= BitmapDescriptorFactory.HUE_RED) {
            c0032aF.e = new oj1.a(dimension);
        }
        if (dimension2 >= BitmapDescriptorFactory.HUE_RED) {
            c0032aF.f = new oj1.a(dimension2);
        }
        if (dimension3 >= BitmapDescriptorFactory.HUE_RED) {
            c0032aF.g = new oj1.a(dimension3);
        }
        if (dimension4 >= BitmapDescriptorFactory.HUE_RED) {
            c0032aF.h = new oj1.a(dimension4);
        }
        this.D = c0032aF.a();
        ColorStateList colorStateListB = lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 5);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.o1 = defaultColor;
            this.M = defaultColor;
            if (colorStateListB.isStateful()) {
                this.p1 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.q1 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.r1 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.q1 = this.o1;
                ColorStateList colorStateList = AppCompatResources.getColorStateList(context2, 2131100797);
                this.p1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.r1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            i3 = 0;
        } else {
            i3 = 0;
            this.M = 0;
            this.o1 = 0;
            this.p1 = 0;
            this.q1 = 0;
            this.r1 = 0;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateList2 = tintTypedArrayObtainStyledAttributes.getColorStateList(1);
            this.j1 = colorStateList2;
            this.i1 = colorStateList2;
        }
        ColorStateList colorStateListB2 = lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 12);
        this.m1 = tintTypedArrayObtainStyledAttributes.getColor(12, i3);
        this.k1 = ContextCompat.b(context2, 2131100820);
        this.s1 = ContextCompat.b(context2, 2131100821);
        this.l1 = ContextCompat.b(context2, 2131100824);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(13)) {
            setBoxStrokeErrorColor(lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 13));
        }
        if (tintTypedArrayObtainStyledAttributes.getResourceId(42, -1) != -1) {
            setHintTextAppearance(tintTypedArrayObtainStyledAttributes.getResourceId(42, 0));
        }
        int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(33, 0);
        CharSequence text = tintTypedArrayObtainStyledAttributes.getText(28);
        boolean z = tintTypedArrayObtainStyledAttributes.getBoolean(29, false);
        ?? r7 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(2131559069, (ViewGroup) linearLayout2, false);
        this.g1 = r7;
        r7.setId(2131366766);
        r7.setVisibility(8);
        if (lj1.c.e(context2)) {
            q.h((ViewGroup.MarginLayoutParams) r7.getLayoutParams(), 0);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(30)) {
            setErrorIconDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(30));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(31)) {
            setErrorIconTintList(lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 31));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(32)) {
            setErrorIconTintMode(s.e(tintTypedArrayObtainStyledAttributes.getInt(32, -1), null));
        }
        r7.setContentDescription(getResources().getText(2131887844));
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.s((View) r7, 2);
        r7.setClickable(false);
        r7.setPressable(false);
        r7.setFocusable(false);
        int resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(38, 0);
        boolean z2 = tintTypedArrayObtainStyledAttributes.getBoolean(37, false);
        CharSequence text2 = tintTypedArrayObtainStyledAttributes.getText(36);
        int resourceId3 = tintTypedArrayObtainStyledAttributes.getResourceId(50, 0);
        CharSequence text3 = tintTypedArrayObtainStyledAttributes.getText(49);
        int resourceId4 = tintTypedArrayObtainStyledAttributes.getResourceId(53, 0);
        CharSequence text4 = tintTypedArrayObtainStyledAttributes.getText(52);
        int resourceId5 = tintTypedArrayObtainStyledAttributes.getResourceId(63, 0);
        CharSequence text5 = tintTypedArrayObtainStyledAttributes.getText(62);
        boolean z3 = tintTypedArrayObtainStyledAttributes.getBoolean(16, false);
        setCounterMaxLength(tintTypedArrayObtainStyledAttributes.getInt(17, -1));
        this.m = tintTypedArrayObtainStyledAttributes.getResourceId(20, 0);
        this.l = tintTypedArrayObtainStyledAttributes.getResourceId(18, 0);
        ?? r5 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(2131559070, (ViewGroup) linearLayout, false);
        this.R = r5;
        r5.setVisibility(8);
        if (lj1.c.e(context2)) {
            q.g((ViewGroup.MarginLayoutParams) r5.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (tintTypedArrayObtainStyledAttributes.hasValue(59)) {
            setStartIconDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(59));
            if (tintTypedArrayObtainStyledAttributes.hasValue(58)) {
                setStartIconContentDescription(tintTypedArrayObtainStyledAttributes.getText(58));
            }
            setStartIconCheckable(tintTypedArrayObtainStyledAttributes.getBoolean(57, true));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(60)) {
            setStartIconTintList(lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 60));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(61)) {
            setStartIconTintMode(s.e(tintTypedArrayObtainStyledAttributes.getInt(61, -1), null));
        }
        setBoxBackgroundMode(tintTypedArrayObtainStyledAttributes.getInt(6, 0));
        ?? r2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(2131559069, (ViewGroup) frameLayout2, false);
        this.V0 = r2;
        frameLayout2.addView(r2);
        r2.setVisibility(8);
        if (lj1.c.e(context2)) {
            q.h((ViewGroup.MarginLayoutParams) r2.getLayoutParams(), 0);
        }
        sparseArray.append(-1, new com.google.android.material.textfield.f(this));
        sparseArray.append(0, new o(this));
        sparseArray.append(1, new p(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new h(this));
        if (tintTypedArrayObtainStyledAttributes.hasValue(25)) {
            setEndIconMode(tintTypedArrayObtainStyledAttributes.getInt(25, 0));
            if (tintTypedArrayObtainStyledAttributes.hasValue(24)) {
                setEndIconDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(24));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(23)) {
                setEndIconContentDescription(tintTypedArrayObtainStyledAttributes.getText(23));
            }
            setEndIconCheckable(tintTypedArrayObtainStyledAttributes.getBoolean(22, true));
        } else if (tintTypedArrayObtainStyledAttributes.hasValue(46)) {
            setEndIconMode(tintTypedArrayObtainStyledAttributes.getBoolean(46, false) ? 1 : 0);
            setEndIconDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(45));
            setEndIconContentDescription(tintTypedArrayObtainStyledAttributes.getText(44));
            if (tintTypedArrayObtainStyledAttributes.hasValue(47)) {
                setEndIconTintList(lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 47));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(48)) {
                setEndIconTintMode(s.e(tintTypedArrayObtainStyledAttributes.getInt(48, -1), null));
            }
        }
        if (!tintTypedArrayObtainStyledAttributes.hasValue(46)) {
            if (tintTypedArrayObtainStyledAttributes.hasValue(26)) {
                setEndIconTintList(lj1.c.b(context2, tintTypedArrayObtainStyledAttributes, 26));
            }
            if (tintTypedArrayObtainStyledAttributes.hasValue(27)) {
                setEndIconTintMode(s.e(tintTypedArrayObtainStyledAttributes.getInt(27, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.v = appCompatTextView;
        appCompatTextView.setId(2131366781);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        ViewCompat.g.f(appCompatTextView, 1);
        linearLayout.addView(r5);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.x = appCompatTextView2;
        appCompatTextView2.setId(2131366782);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        ViewCompat.g.f(appCompatTextView2, 1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(r7);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(z2);
        setHelperText(text2);
        setHelperTextTextAppearance(resourceId2);
        setErrorEnabled(z);
        setErrorTextAppearance(resourceId);
        setErrorContentDescription(text);
        setCounterTextAppearance(this.m);
        setCounterOverflowTextAppearance(this.l);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setPrefixText(text4);
        setPrefixTextAppearance(resourceId4);
        setSuffixText(text5);
        setSuffixTextAppearance(resourceId5);
        if (tintTypedArrayObtainStyledAttributes.hasValue(34)) {
            setErrorTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(34));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(39)) {
            setHelperTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(39));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(43)) {
            setHintTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(43));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(21));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(19)) {
            setCounterOverflowTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(19));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(51)) {
            setPlaceholderTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(51));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(54)) {
            setPrefixTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(54));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(64)) {
            setSuffixTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(64));
        }
        setCounterEnabled(z3);
        setEnabled(tintTypedArrayObtainStyledAttributes.getBoolean(0, true));
        tintTypedArrayObtainStyledAttributes.recycle();
        ViewCompat.d.s(this, 2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 26 || i4 < 26) {
            return;
        }
        ViewCompat.l.l(this, 1);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.g1.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.h.k);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.V0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.V0.setImageDrawable(drawable);
    }

    public void setHint(@StringRes int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
