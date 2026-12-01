package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.d;
import com.google.android.material.internal.e;
import com.google.android.material.internal.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;
import lj1.c;
import oj1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    public static final int[] j = {R.attr.state_checked};
    public static final int[] k = {-16842910};

    @NonNull
    public final d d;
    public final e e;
    public final int f;
    public final int[] g;
    public SupportMenuInflater h;
    public final com.google.android.material.navigation.b i;
    b listener;

    public class a implements androidx.appcompat.view.menu.b.a {
        public a() {
        }

        public final boolean onMenuItemSelected(androidx.appcompat.view.menu.b bVar, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        public final void onMenuModeChange(androidx.appcompat.view.menu.b bVar) {
        }
    }

    public interface b {
    }

    public NavigationView(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.h == null) {
            this.h = new SupportMenuInflater(getContext());
        }
        return this.h;
    }

    @Nullable
    public final ColorStateList a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(2130968955, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = k;
        return new ColorStateList(new int[][]{iArr, j, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i2, defaultColor});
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
    public void addHeaderView(@NonNull View view) {
        e eVar = this.e;
        eVar.b.addView(view);
        MenuView menuView = eVar.a;
        menuView.setPadding(0, 0, 0, menuView.getPaddingBottom());
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.e.f.b;
    }

    public int getHeaderCount() {
        return this.e.b.getChildCount();
    }

    public View getHeaderView(int i) {
        return this.e.b.getChildAt(i);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.e.l;
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.e.m;
    }

    @Dimension
    public int getItemIconPadding() {
        return this.e.n;
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.e.k;
    }

    public int getItemMaxLines() {
        return this.e.r;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.e.j;
    }

    @NonNull
    public Menu getMenu() {
        return this.d;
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
    public View inflateHeaderView(@LayoutRes int i) {
        e eVar = this.e;
        View viewInflate = eVar.g.inflate(i, (ViewGroup) eVar.b, false);
        eVar.b.addView(viewInflate);
        MenuView menuView = eVar.a;
        menuView.setPadding(0, 0, 0, menuView.getPaddingBottom());
        return viewInflate;
    }

    public void inflateMenu(int i) {
        e eVar = this.e;
        e.c cVar = eVar.f;
        if (cVar != null) {
            cVar.c = true;
        }
        getMenuInflater().inflate(i, this.d);
        e.c cVar2 = eVar.f;
        if (cVar2 != null) {
            cVar2.c = false;
        }
        eVar.updateMenuView(false);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.d(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.i);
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
    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onInsetsChanged(@NonNull WindowInsetsCompat windowInsetsCompat) {
        e eVar = this.e;
        eVar.getClass();
        int iD = windowInsetsCompat.d();
        if (eVar.s != iD) {
            eVar.s = iD;
            int i = (eVar.b.getChildCount() == 0 && eVar.q) ? eVar.s : 0;
            MenuView menuView = eVar.a;
            menuView.setPadding(0, i, 0, menuView.getPaddingBottom());
        }
        MenuView menuView2 = eVar.a;
        menuView2.setPadding(0, menuView2.getPaddingTop(), 0, windowInsetsCompat.a());
        ViewCompat.b(eVar.b, windowInsetsCompat);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.f;
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), i3), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.d.u(savedState.menuState);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, com.google.android.material.navigation.NavigationView$SavedState] */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ?? savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.menuState = bundle;
        this.d.w(bundle);
        return savedState;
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
    public void removeHeaderView(@NonNull View view) {
        e eVar = this.e;
        eVar.b.removeView(view);
        if (eVar.b.getChildCount() == 0) {
            MenuView menuView = eVar.a;
            menuView.setPadding(0, eVar.s, 0, menuView.getPaddingBottom());
        }
    }

    public void setCheckedItem(@IdRes int i) {
        MenuItemImpl menuItemImplFindItem = this.d.findItem(i);
        if (menuItemImplFindItem != null) {
            this.e.f.q(menuItemImplFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        j.b(this, f);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        e eVar = this.e;
        eVar.l = drawable;
        eVar.updateMenuView(false);
    }

    public void setItemBackgroundResource(@DrawableRes int i) {
        setItemBackground(ContextCompat.c.b(getContext(), i));
    }

    public void setItemHorizontalPadding(@Dimension int i) {
        e eVar = this.e;
        eVar.m = i;
        eVar.updateMenuView(false);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        e eVar = this.e;
        eVar.m = dimensionPixelSize;
        eVar.updateMenuView(false);
    }

    public void setItemIconPadding(@Dimension int i) {
        e eVar = this.e;
        eVar.n = i;
        eVar.updateMenuView(false);
    }

    public void setItemIconPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        e eVar = this.e;
        eVar.n = dimensionPixelSize;
        eVar.updateMenuView(false);
    }

    public void setItemIconSize(@Dimension int i) {
        e eVar = this.e;
        if (eVar.o != i) {
            eVar.o = i;
            eVar.p = true;
            eVar.updateMenuView(false);
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        e eVar = this.e;
        eVar.k = colorStateList;
        eVar.updateMenuView(false);
    }

    public void setItemMaxLines(int i) {
        e eVar = this.e;
        eVar.r = i;
        eVar.updateMenuView(false);
    }

    public void setItemTextAppearance(@StyleRes int i) {
        e eVar = this.e;
        eVar.h = i;
        eVar.i = true;
        eVar.updateMenuView(false);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        e eVar = this.e;
        eVar.j = colorStateList;
        eVar.updateMenuView(false);
    }

    public void setNavigationItemSelectedListener(@Nullable b bVar) {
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
    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        e eVar = this.e;
        if (eVar != null) {
            eVar.u = i;
            MenuView menuView = eVar.a;
            if (menuView != null) {
                menuView.setOverScrollMode(i);
            }
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @Nullable
        public Bundle menuState;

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

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.menuState = parcel.readBundle(classLoader);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.menuState);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969969);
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
    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        ColorStateList colorStateListA;
        int resourceId;
        boolean z;
        super(qj1.a.a(context, attributeSet, i, 2131952862), attributeSet, i);
        e eVar = new e();
        this.e = eVar;
        this.g = new int[2];
        Context context2 = getContext();
        d dVar = new d(context2);
        this.d = dVar;
        int[] iArr = com.aliexpress.app.d.H2;
        n.a(context2, attributeSet, i, 2131952862);
        n.b(context2, attributeSet, iArr, i, 2131952862, new int[0]);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i, 2131952862);
        if (tintTypedArrayObtainStyledAttributes.hasValue(0)) {
            Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(0);
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.q(this, drawable);
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            com.google.android.material.shape.a aVarA = com.google.android.material.shape.a.b(context2, attributeSet, i, 2131952862).a();
            Drawable background = getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(aVarA);
            if (background instanceof ColorDrawable) {
                materialShapeDrawable.setFillColor(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            materialShapeDrawable.h(context2);
            WeakHashMap weakHashMap2 = ViewCompat.a;
            ViewCompat.d.q(this, materialShapeDrawable);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
            setElevation(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
        }
        setFitsSystemWindows(tintTypedArrayObtainStyledAttributes.getBoolean(1, false));
        this.f = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        if (tintTypedArrayObtainStyledAttributes.hasValue(9)) {
            colorStateListA = tintTypedArrayObtainStyledAttributes.getColorStateList(9);
        } else {
            colorStateListA = a(R.attr.textColorSecondary);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(18)) {
            resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(18, 0);
            z = true;
        } else {
            resourceId = 0;
            z = false;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(8)) {
            setItemIconSize(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0));
        }
        ColorStateList colorStateList = tintTypedArrayObtainStyledAttributes.hasValue(19) ? tintTypedArrayObtainStyledAttributes.getColorStateList(19) : null;
        if (!z && colorStateList == null) {
            colorStateList = a(R.attr.textColorPrimary);
        }
        Drawable drawable2 = tintTypedArrayObtainStyledAttributes.getDrawable(5);
        if (drawable2 == null && (tintTypedArrayObtainStyledAttributes.hasValue(11) || tintTypedArrayObtainStyledAttributes.hasValue(12))) {
            MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(com.google.android.material.shape.a.a(getContext(), tintTypedArrayObtainStyledAttributes.getResourceId(11, 0), tintTypedArrayObtainStyledAttributes.getResourceId(12, 0), new oj1.a(0)).a());
            materialShapeDrawable2.setFillColor(c.b(getContext(), tintTypedArrayObtainStyledAttributes, 13));
            drawable2 = new InsetDrawable((Drawable) materialShapeDrawable2, tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0), tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(17, 0), tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0), tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(6)) {
            eVar.m = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            eVar.updateMenuView(false);
        }
        int dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        setItemMaxLines(tintTypedArrayObtainStyledAttributes.getInt(10, 1));
        ((androidx.appcompat.view.menu.b) dVar).e = new a();
        eVar.e = 1;
        eVar.initForMenu(context2, dVar);
        eVar.k = colorStateListA;
        eVar.updateMenuView(false);
        int overScrollMode = getOverScrollMode();
        eVar.u = overScrollMode;
        MenuView menuView = eVar.a;
        if (menuView != null) {
            menuView.setOverScrollMode(overScrollMode);
        }
        if (z) {
            eVar.h = resourceId;
            eVar.i = true;
            eVar.updateMenuView(false);
        }
        eVar.j = colorStateList;
        eVar.updateMenuView(false);
        eVar.l = drawable2;
        eVar.updateMenuView(false);
        eVar.n = dimensionPixelSize;
        eVar.updateMenuView(false);
        dVar.b(eVar);
        addView((View) eVar.getMenuView(this));
        if (tintTypedArrayObtainStyledAttributes.hasValue(20)) {
            inflateMenu(tintTypedArrayObtainStyledAttributes.getResourceId(20, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(4)) {
            inflateHeaderView(tintTypedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        this.i = new com.google.android.material.navigation.b(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.i);
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItemImpl menuItemImplFindItem = this.d.findItem(menuItem.getItemId());
        if (menuItemImplFindItem != null) {
            this.e.f.q(menuItemImplFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
