package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1307d = {R.attr.colorBackground};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.cardview.widget.a f1308e = new androidx.cardview.widget.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1311c;
    final Rect mContentPadding;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f1312a;

        public a() {
        }

        public final void a(int i12, int i13, int i14, int i15) {
            CardView cardView = CardView.this;
            cardView.mShadowBounds.set(i12, i13, i14, i15);
            Rect rect = cardView.mContentPadding;
            CardView.super.setPadding(i12 + rect.left, i13 + rect.top, i14 + rect.right, i15 + rect.bottom);
        }
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return ((c) this.f1311c.f1312a).f1321h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    @Px
    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return ((c) this.f1311c.f1312a).f1318e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f1310b;
    }

    public float getRadius() {
        return ((c) this.f1311c.f1312a).f1314a;
    }

    public boolean getUseCompatPadding() {
        return this.f1309a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        c cVarA = androidx.cardview.widget.a.a(this.f1311c);
        if (colorStateList == null) {
            cVarA.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        cVarA.f1321h = colorStateList;
        cVarA.f1315b.setColor(colorStateList.getColorForState(cVarA.getState(), cVarA.f1321h.getDefaultColor()));
        cVarA.invalidateSelf();
    }

    public void setCardElevation(float f12) {
        CardView.this.setElevation(f12);
    }

    public void setContentPadding(@Px int i12, @Px int i13, @Px int i14, @Px int i15) {
        this.mContentPadding.set(i12, i13, i14, i15);
        f1308e.c(this.f1311c);
    }

    public void setMaxCardElevation(float f12) {
        f1308e.b(this.f1311c, f12);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i12) {
        this.mUserSetMinHeight = i12;
        super.setMinimumHeight(i12);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i12) {
        this.mUserSetMinWidth = i12;
        super.setMinimumWidth(i12);
    }

    @Override // android.view.View
    public void setPadding(int i12, int i13, int i14, int i15) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i12, int i13, int i14, int i15) {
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
    public void setPreventCornerOverlap(boolean z12) {
        if (z12 != this.f1310b) {
            this.f1310b = z12;
            androidx.cardview.widget.a aVar = f1308e;
            a aVar2 = this.f1311c;
            aVar.b(aVar2, ((c) aVar2.f1312a).f1318e);
        }
    }

    public void setRadius(float f12) {
        c cVar = (c) this.f1311c.f1312a;
        if (f12 == cVar.f1314a) {
            return;
        }
        cVar.f1314a = f12;
        cVar.b(null);
        cVar.invalidateSelf();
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
    public void setUseCompatPadding(boolean z12) {
        if (this.f1309a != z12) {
            this.f1309a = z12;
            androidx.cardview.widget.a aVar = f1308e;
            a aVar2 = this.f1311c;
            aVar.b(aVar2, ((c) aVar2.f1312a).f1318e);
        }
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130968870);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i12);
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        a aVar = new a();
        this.f1311c = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.P, i12, 2131952015);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f1307d);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(2131099981);
            } else {
                color = getResources().getColor(2131099980);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f1309a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f1310b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mUserSetMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        androidx.cardview.widget.a aVar2 = f1308e;
        c cVar = new c(colorStateListValueOf, dimension);
        aVar.f1312a = cVar;
        setBackgroundDrawable(cVar);
        setClipToOutline(true);
        setElevation(dimension2);
        aVar2.b(aVar, dimension3);
    }

    public void setCardBackgroundColor(@ColorInt int i12) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i12);
        c cVarA = androidx.cardview.widget.a.a(this.f1311c);
        if (colorStateListValueOf == null) {
            cVarA.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        cVarA.f1321h = colorStateListValueOf;
        cVarA.f1315b.setColor(colorStateListValueOf.getColorForState(cVarA.getState(), cVarA.f1321h.getDefaultColor()));
        cVarA.invalidateSelf();
    }
}
