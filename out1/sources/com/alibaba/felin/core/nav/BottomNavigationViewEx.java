package com.alibaba.felin.core.nav;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarItemView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class BottomNavigationViewEx extends BottomNavigationView {
    private boolean animationRecord;
    private BottomNavigationItemView[] mButtons;
    private int mItemHeight;
    private float mLargeLabelSize;
    private BottomNavigationMenuView mMenuView;
    private c mMyOnNavigationItemSelectedListener;
    private b mPageChangeListener;
    private float mScaleDownFactor;
    private float mScaleUpFactor;
    private float mShiftAmount;
    private float mSmallLabelSize;
    private ViewPager mViewPager;
    private boolean textVisibility;
    private boolean visibilityHeightRecord;
    private boolean visibilityTextSizeRecord;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f9747a;

        public a(ImageView imageView) {
            this.f9747a = imageView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomNavigationViewEx bottomNavigationViewEx = BottomNavigationViewEx.this;
            bottomNavigationViewEx.setItemHeight(bottomNavigationViewEx.mItemHeight - this.f9747a.getMeasuredHeight());
        }
    }

    public static class b implements ViewPager.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<BottomNavigationViewEx> f9749a;

        public b(BottomNavigationViewEx bottomNavigationViewEx) {
            this.f9749a = new WeakReference<>(bottomNavigationViewEx);
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            try {
                BottomNavigationViewEx bottomNavigationViewEx = this.f9749a.get();
                if (bottomNavigationViewEx != null) {
                    bottomNavigationViewEx.setCurrentItem(i10);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public static class c implements BottomNavigationView.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BottomNavigationView.b f9750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<ViewPager> f9751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f9752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseIntArray f9753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f9754e = -1;

        public c(ViewPager viewPager, BottomNavigationViewEx bottomNavigationViewEx, boolean z10, BottomNavigationView.b bVar) {
            this.f9751b = new WeakReference<>(viewPager);
            this.f9750a = bVar;
            this.f9752c = z10;
            try {
                Menu menu = bottomNavigationViewEx.getMenu();
                int size = menu.size();
                this.f9753d = new SparseIntArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    this.f9753d.put(menu.getItem(i10).getItemId(), i10);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        public final boolean a(@NonNull MenuItem menuItem) {
            ViewPager viewPager;
            SparseIntArray sparseIntArray = this.f9753d;
            try {
                int i10 = sparseIntArray.get(menuItem.getItemId());
                if (this.f9754e == i10) {
                    return true;
                }
                BottomNavigationView.b bVar = this.f9750a;
                if ((bVar != null && !bVar.a(menuItem)) || (viewPager = this.f9751b.get()) == null) {
                    return false;
                }
                viewPager.setCurrentItem(sparseIntArray.get(menuItem.getItemId()), this.f9752c);
                this.f9754e = i10;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return true;
        }
    }

    public BottomNavigationViewEx(Context context) {
        super(context);
        this.textVisibility = true;
        init();
    }

    public static int dp2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private BottomNavigationMenuView getBottomNavigationMenuView() {
        if (this.mMenuView == null) {
            this.mMenuView = (BottomNavigationMenuView) getField(BottomNavigationView.class, this, "menuView");
        }
        return this.mMenuView;
    }

    private <T> T getField(Class cls, Object obj, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return (T) declaredField.get(obj);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
            return null;
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    private static int getFontHeight(float f10) {
        Paint paint = new Paint();
        paint.setTextSize(f10);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return ((int) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2;
    }

    private void init() {
    }

    private void refreshTextViewVisibility() {
        if (this.textVisibility) {
            try {
                getBottomNavigationMenuView();
                NavigationBarItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
                int currentItem = getCurrentItem();
                for (NavigationBarItemView navigationBarItemView : bottomNavigationItemViews) {
                    TextView textView = (TextView) getField(navigationBarItemView.getClass(), navigationBarItemView, "largeLabel");
                    TextView textView2 = (TextView) getField(navigationBarItemView.getClass(), navigationBarItemView, "smallLabel");
                    textView.clearAnimation();
                    textView2.clearAnimation();
                    boolean zBooleanValue = ((Boolean) getField(navigationBarItemView.getClass(), navigationBarItemView, "isShifting")).booleanValue();
                    boolean z10 = navigationBarItemView.getItemPosition() == currentItem;
                    if (zBooleanValue) {
                        if (z10) {
                            textView.setVisibility(0);
                        } else {
                            textView.setVisibility(4);
                        }
                        textView2.setVisibility(4);
                    } else if (z10) {
                        textView.setVisibility(0);
                        textView2.setVisibility(4);
                    } else {
                        textView.setVisibility(4);
                        textView2.setVisibility(0);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void setField(Class cls, Object obj, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public void enableAnimation(boolean z10) {
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            for (BottomNavigationItemView bottomNavigationItemView : getBottomNavigationItemViews()) {
                TextView textView = (TextView) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "largeLabel");
                TextView textView2 = (TextView) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "smallLabel");
                if (!z10) {
                    if (!this.animationRecord) {
                        this.animationRecord = true;
                        this.mShiftAmount = ((Float) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "shiftAmount")).floatValue();
                        this.mScaleUpFactor = ((Float) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleUpFactor")).floatValue();
                        this.mScaleDownFactor = ((Float) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleDownFactor")).floatValue();
                        this.mLargeLabelSize = textView.getTextSize();
                        this.mSmallLabelSize = textView2.getTextSize();
                    }
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "shiftAmount", 0);
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleUpFactor", 1);
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleDownFactor", 1);
                    textView.setTextSize(0, this.mSmallLabelSize);
                } else {
                    if (!this.animationRecord) {
                        return;
                    }
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "shiftAmount", Float.valueOf(this.mShiftAmount));
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleUpFactor", Float.valueOf(this.mScaleUpFactor));
                    setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "scaleDownFactor", Float.valueOf(this.mScaleDownFactor));
                    textView.setTextSize(0, this.mLargeLabelSize);
                }
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void enableItemShiftingMode(boolean z10) {
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            for (BottomNavigationItemView bottomNavigationItemView : getBottomNavigationItemViews()) {
                setField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "isShifting", Boolean.valueOf(z10));
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void enableShiftingMode(boolean z10) {
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(false);
            setField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "isShifting", Boolean.valueOf(z10));
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public BottomNavigationItemView getBottomNavigationItemView(int i10) {
        return getBottomNavigationItemViews()[i10];
    }

    public BottomNavigationItemView[] getBottomNavigationItemViews() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.mButtons;
        if (bottomNavigationItemViewArr != null) {
            return bottomNavigationItemViewArr;
        }
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        BottomNavigationItemView[] bottomNavigationItemViewArr2 = (BottomNavigationItemView[]) getField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "buttons");
        this.mButtons = bottomNavigationItemViewArr2;
        return bottomNavigationItemViewArr2;
    }

    public int getCurrentItem() {
        try {
            BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
            Menu menu = getMenu();
            for (int i10 = 0; i10 < bottomNavigationItemViews.length; i10++) {
                if (menu.getItem(i10).isChecked()) {
                    return i10;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return 0;
    }

    public ImageView getIconAt(int i10) {
        return (ImageView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i10), "icon");
    }

    public int getItemBackgroundResource() {
        try {
            return super/*com.google.android.material.navigation.NavigationBarView*/.getItemBackgroundResource();
        } catch (Exception unused) {
            return 0;
        }
    }

    public int getItemCount() {
        BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
        if (bottomNavigationItemViews == null) {
            return 0;
        }
        return bottomNavigationItemViews.length;
    }

    public int getItemHeight() {
        BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
        return ((Integer) getField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight")).intValue();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        try {
            return super/*com.google.android.material.navigation.NavigationBarView*/.getItemIconTintList();
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        try {
            return super/*com.google.android.material.navigation.NavigationBarView*/.getItemTextColor();
        } catch (Exception unused) {
            return null;
        }
    }

    public TextView getLargeLabelAt(int i10) {
        return (TextView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i10), "largeLabel");
    }

    public int getMenuItemPosition(MenuItem menuItem) {
        try {
            int itemId = menuItem.getItemId();
            Menu menu = getMenu();
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (menu.getItem(i10).getItemId() == itemId) {
                    return i10;
                }
            }
            return -1;
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    public BottomNavigationView.b getOnNavigationItemSelectedListener() {
        return (BottomNavigationView.b) getField(BottomNavigationView.class, this, "selectedListener");
    }

    public int getSelectedItemId() {
        try {
            return super/*com.google.android.material.navigation.NavigationBarView*/.getSelectedItemId();
        } catch (Exception unused) {
            return 0;
        }
    }

    public TextView getSmallLabelAt(int i10) {
        return (TextView) getField(BottomNavigationItemView.class, getBottomNavigationItemView(i10), "smallLabel");
    }

    public void inflateMenu(int i10) {
        try {
            super/*com.google.android.material.navigation.NavigationBarView*/.inflateMenu(i10);
        } catch (Throwable unused) {
        }
    }

    public void resetBottomNavItems() {
        try {
            this.mButtons = null;
            this.mMenuView = null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setCurrentItem(int i10) {
        if (i10 < 0 || i10 >= getMaxItemCount()) {
            StringBuilder sb2 = new StringBuilder("item is out of bounds, we expected 0 - ");
            sb2.append(getMaxItemCount() - 1);
            sb2.append(". Actually ");
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            ((View.OnClickListener) getField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "onClickListener")).onClick(getBottomNavigationItemViews()[i10]);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setIconMarginTop(int i10, int i11) {
        try {
            setField(BottomNavigationItemView.class, getBottomNavigationItemView(i10), "defaultMargin", Integer.valueOf(i11));
            this.mMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setIconSize(float f10, float f11) {
        try {
            int itemCount = getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                setIconSizeAt(i10, f10, f11);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIconSizeAt(int i10, float f10, float f11) {
        try {
            ImageView iconAt = getIconAt(i10);
            ViewGroup.LayoutParams layoutParams = iconAt.getLayoutParams();
            layoutParams.width = dp2px(getContext(), f10);
            layoutParams.height = dp2px(getContext(), f11);
            iconAt.setLayoutParams(layoutParams);
            this.mMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setIconTintList(int i10, ColorStateList colorStateList) {
        try {
            getBottomNavigationItemView(i10).setIconTintList(colorStateList);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setIconVisibility(boolean z10) {
        ImageView imageView;
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            BottomNavigationItemView[] bottomNavigationItemViews = getBottomNavigationItemViews();
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViews) {
                ((ImageView) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "icon")).setVisibility(z10 ? 0 : 4);
            }
            if (!z10) {
                if (!this.visibilityHeightRecord) {
                    this.visibilityHeightRecord = true;
                    this.mItemHeight = getItemHeight();
                }
                BottomNavigationItemView bottomNavigationItemView2 = bottomNavigationItemViews[0];
                if (bottomNavigationItemView2 != null && (imageView = (ImageView) getField(bottomNavigationItemView2.getClass(), bottomNavigationItemView2, "icon")) != null) {
                    imageView.post(new a(imageView));
                }
            } else if (!this.visibilityHeightRecord) {
                return;
            } else {
                setItemHeight(this.mItemHeight);
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setIconsMarginTop(int i10) {
        for (int i11 = 0; i11 < getItemCount(); i11++) {
            try {
                setIconMarginTop(i11, i10);
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
    }

    public void setItemBackground(int i10, int i11) {
        try {
            getBottomNavigationItemView(i10).setItemBackground(i11);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setItemBackgroundResource(int i10) {
        try {
            super/*com.google.android.material.navigation.NavigationBarView*/.setItemBackgroundResource(i10);
        } catch (Exception unused) {
        }
    }

    public void setItemHeight(int i10) {
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            setField(bottomNavigationMenuView.getClass(), bottomNavigationMenuView, "itemHeight", Integer.valueOf(i10));
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        try {
            super/*com.google.android.material.navigation.NavigationBarView*/.setItemIconTintList(colorStateList);
        } catch (Exception unused) {
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        try {
            super/*com.google.android.material.navigation.NavigationBarView*/.setItemTextColor(colorStateList);
        } catch (Exception unused) {
        }
    }

    public void setLargeTextSize(float f10) {
        try {
            int itemCount = getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                getLargeLabelAt(i10).setTextSize(f10);
            }
            this.mMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setOnNavigationItemSelectedListener(@Nullable BottomNavigationView.b bVar) {
        c cVar = this.mMyOnNavigationItemSelectedListener;
        if (cVar == null) {
            super.setOnNavigationItemSelectedListener(bVar);
        } else {
            cVar.f9750a = bVar;
        }
    }

    public void setSelectedItemId(int i10) {
        try {
            super/*com.google.android.material.navigation.NavigationBarView*/.setSelectedItemId(i10);
        } catch (Exception unused) {
        }
    }

    public void setSmallTextSize(float f10) {
        try {
            int itemCount = getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                getSmallLabelAt(i10).setTextSize(f10);
            }
            this.mMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setTextSize(float f10) {
        try {
            setLargeTextSize(f10);
            setSmallTextSize(f10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setTextTintList(int i10, ColorStateList colorStateList) {
        try {
            getBottomNavigationItemView(i10).setTextColor(colorStateList);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setTextVisibility(boolean z10) {
        this.textVisibility = z10;
        try {
            BottomNavigationMenuView bottomNavigationMenuView = getBottomNavigationMenuView();
            for (BottomNavigationItemView bottomNavigationItemView : getBottomNavigationItemViews()) {
                TextView textView = (TextView) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "largeLabel");
                TextView textView2 = (TextView) getField(bottomNavigationItemView.getClass(), bottomNavigationItemView, "smallLabel");
                if (!z10) {
                    if (!this.visibilityTextSizeRecord && !this.animationRecord) {
                        this.visibilityTextSizeRecord = true;
                        this.mLargeLabelSize = textView.getTextSize();
                        this.mSmallLabelSize = textView2.getTextSize();
                    }
                    textView.setTextSize(0, 0.0f);
                    textView2.setTextSize(0, 0.0f);
                } else {
                    if (!this.visibilityTextSizeRecord) {
                        break;
                    }
                    textView.setTextSize(0, this.mLargeLabelSize);
                    textView2.setTextSize(0, this.mSmallLabelSize);
                }
            }
            if (!z10) {
                if (!this.visibilityHeightRecord) {
                    this.visibilityHeightRecord = true;
                    this.mItemHeight = getItemHeight();
                }
                setItemHeight(this.mItemHeight - getFontHeight(this.mSmallLabelSize));
            } else if (!this.visibilityHeightRecord) {
                return;
            } else {
                setItemHeight(this.mItemHeight);
            }
            bottomNavigationMenuView.updateMenuView();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setTypeface(Typeface typeface, int i10) {
        int itemCount = getItemCount();
        for (int i11 = 0; i11 < itemCount; i11++) {
            getLargeLabelAt(i11).setTypeface(typeface, i10);
            getSmallLabelAt(i11).setTypeface(typeface, i10);
        }
        this.mMenuView.updateMenuView();
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        setupWithViewPager(viewPager, false);
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager, boolean z10) {
        b bVar;
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null && (bVar = this.mPageChangeListener) != null) {
            viewPager2.removeOnPageChangeListener(bVar);
        }
        if (viewPager == null) {
            this.mViewPager = null;
            super.setOnNavigationItemSelectedListener((BottomNavigationView.b) null);
            return;
        }
        this.mViewPager = viewPager;
        if (this.mPageChangeListener == null) {
            this.mPageChangeListener = new b(this);
        }
        viewPager.addOnPageChangeListener(this.mPageChangeListener);
        c cVar = new c(viewPager, this, z10, getOnNavigationItemSelectedListener());
        this.mMyOnNavigationItemSelectedListener = cVar;
        super.setOnNavigationItemSelectedListener(cVar);
    }

    public BottomNavigationViewEx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.textVisibility = true;
        init();
    }

    public void setTypeface(Typeface typeface) {
        int itemCount = getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            getLargeLabelAt(i10).setTypeface(typeface);
            getSmallLabelAt(i10).setTypeface(typeface);
        }
        this.mMenuView.updateMenuView();
    }

    public void enableShiftingMode(int i10, boolean z10) {
        try {
            getBottomNavigationItemView(i10).setShifting(z10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public BottomNavigationViewEx(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.textVisibility = true;
        init();
    }
}
