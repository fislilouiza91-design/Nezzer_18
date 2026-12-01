package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BaseAETabLayout extends TabLayout {
    public boolean u;
    public int v;

    public static class a implements ViewGroup.OnHierarchyChangeListener {
        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            TextView textView;
            if (!(view2 instanceof TabLayout.TabView)) {
                if (view2 instanceof TextView) {
                    view2.setBackground(new b((TextView) view2));
                    return;
                }
                return;
            }
            TabLayout.TabView tabView = (TabLayout.TabView) view2;
            int i = 0;
            tabView.setClipToPadding(false);
            tabView.setClipChildren(false);
            while (true) {
                if (i >= tabView.getChildCount()) {
                    textView = null;
                    break;
                }
                View childAt = tabView.getChildAt(i);
                if (childAt instanceof TextView) {
                    textView = (TextView) childAt;
                    break;
                }
                i++;
            }
            if (textView != null) {
                view2.setBackground(new b(textView));
            } else {
                tabView.setOnHierarchyChangeListener(this);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            TextView textView;
            if (view2 instanceof TabLayout.TabView) {
                TabLayout.TabView tabView = (TabLayout.TabView) view2;
                tabView.setOnHierarchyChangeListener(null);
                int i = 0;
                while (true) {
                    if (i >= tabView.getChildCount()) {
                        textView = null;
                        break;
                    }
                    View childAt = tabView.getChildAt(i);
                    if (childAt instanceof TextView) {
                        textView = (TextView) childAt;
                        break;
                    }
                    i++;
                }
                if (textView != null) {
                    view2.setBackground(null);
                }
            }
        }
    }

    public static class b extends Drawable {
        public final WeakReference<TextView> a;
        public boolean b = false;
        public Typeface c = null;

        public b(TextView textView) {
            this.a = new WeakReference<>(textView);
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(@NonNull Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean onStateChange(@NonNull int[] iArr) {
            boolean z;
            TextView textView = this.a.get();
            if (textView != null) {
                int length = iArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    if (iArr[i] == 16842913) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z != this.b) {
                    TextPaint paint = textView.getPaint();
                    if (z) {
                        Typeface typeface = paint.getTypeface();
                        this.c = typeface;
                        paint.setTypeface(Typeface.create(typeface, 1));
                    } else {
                        paint.setTypeface(this.c);
                    }
                    this.b = z;
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public BaseAETabLayout(@NonNull Context context) {
        super(context);
        this.u = true;
        this.v = 0;
        h(context, null, 0);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void addTab(@NonNull TabLayout.h hVar, int i, boolean z) {
        super.addTab(hVar, i, z);
        if (this.u && this.mode == 2 && this.tabGravity == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) hVar.h.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.weight = 1.0f;
        }
    }

    public final void g() {
        int i;
        if (this.mode != 1 || (i = this.v) <= 0) {
            return;
        }
        int iMax = Math.max(0, i - this.tabPaddingStart);
        int iMax2 = Math.max(0, this.v - this.tabPaddingEnd);
        TabLayout.g gVar = this.slidingTabIndicator;
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.e.k(gVar, iMax, 0, iMax2, 0);
    }

    public final void h(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.F, i, 0);
        this.u = typedArrayObtainStyledAttributes.getBoolean(3, false);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        if (dimensionPixelSize > 0) {
            np1.a aVar = new np1.a();
            aVar.setSize(dimensionPixelSize, -1);
            setSelectedTabIndicator(aVar);
            this.slidingTabIndicator.b(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(4, false)) {
            this.slidingTabIndicator.setOnHierarchyChangeListener(new a());
        }
        typedArrayObtainStyledAttributes.recycle();
        g();
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setInlineLabel(boolean z) {
        super.setInlineLabel(z);
        g();
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabGravity(int i) {
        super.setTabGravity(i);
        g();
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void setTabMode(int i) {
        super.setTabMode(i);
        g();
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void updateTabViews(boolean z) {
        super.updateTabViews(z);
        if (this.u && this.mode == 2 && this.tabGravity == 0) {
            for (int i = 0; i < this.slidingTabIndicator.getChildCount(); i++) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.slidingTabIndicator.getChildAt(i).getLayoutParams();
                layoutParams.width = -2;
                layoutParams.weight = 1.0f;
            }
        }
    }

    public BaseAETabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = true;
        this.v = 0;
        h(context, attributeSet, 0);
    }

    public BaseAETabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = true;
        this.v = 0;
        h(context, attributeSet, i);
    }
}
