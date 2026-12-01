package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.taobao.accs.data.Message;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.ItemView {
    public static final int[] n = {R.attr.state_checked};
    boolean checkable;
    public int e;
    public boolean f;
    public final CheckedTextView g;
    public FrameLayout h;
    public MenuItemImpl i;
    public ColorStateList j;
    public boolean k;
    public Drawable l;
    public final a m;

    public class a extends androidx.core.view.a {
        public a() {
        }

        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            wVar.i(NavigationMenuItemView.this.checkable);
        }
    }

    public NavigationMenuItemView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.h == null) {
                this.h = (FrameLayout) ((ViewStub) findViewById(2131363072)).inflate();
            }
            this.h.removeAllViews();
            this.h.addView(view);
        }
    }

    public MenuItemImpl getItemData() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initialize(@NonNull MenuItemImpl menuItemImpl, int i) {
        StateListDrawable stateListDrawable;
        this.i = menuItemImpl;
        if (menuItemImpl.getItemId() > 0) {
            setId(menuItemImpl.getItemId());
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(2130968946, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(n, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.q(this, stateListDrawable);
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.setTooltipText(this, menuItemImpl.getTooltipText());
        CharSequence title = this.i.getTitle();
        CheckedTextView checkedTextView = this.g;
        if (title == null && this.i.getIcon() == null && this.i.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.h.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.h.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super/*android.view.ViewGroup*/.onCreateDrawableState(i + 1);
        MenuItemImpl menuItemImpl = this.i;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.i.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n);
        }
        return iArrOnCreateDrawableState;
    }

    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.g.setCompoundDrawables(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.checkable != z) {
            this.checkable = z;
            this.m.sendAccessibilityEvent(this.g, Message.FLAG_RET);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.g.setChecked(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.k) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = p1.a.d(drawable).mutate();
                p1.a.b.h(drawable, this.j);
            }
            int i = this.e;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f) {
            if (this.l == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = androidx.core.content.res.a.a;
                Drawable drawableA = androidx.core.content.res.a.a.a(resources, 2131233433, theme);
                this.l = drawableA;
                if (drawableA != null) {
                    int i2 = this.e;
                    drawableA.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.l;
        }
        TextViewCompat.b.e(this.g, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setIconPadding(int i) {
        this.g.setCompoundDrawablePadding(i);
    }

    public void setIconSize(@Dimension int i) {
        this.e = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.k = colorStateList != null;
        MenuItemImpl menuItemImpl = this.i;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.g.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f = z;
    }

    public void setShortcut(boolean z, char c) {
    }

    public void setTextAppearance(int i) {
        TextViewCompat.f(this.g, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.g.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.g.setText(charSequence);
    }

    public boolean showsIcon() {
        return true;
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a aVar = new a();
        this.m = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131559068, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(2131165556));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(2131363073);
        this.g = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.p(checkedTextView, aVar);
    }
}
