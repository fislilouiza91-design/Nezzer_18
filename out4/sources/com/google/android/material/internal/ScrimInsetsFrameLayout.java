package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ScrimInsetsFrameLayout extends FrameLayout {
    public final Rect a;
    public boolean b;
    public boolean c;

    @Nullable
    Drawable insetForeground;
    Rect insets;

    public class a implements g0 {
        public a() {
        }

        public final WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.insets == null) {
                scrimInsetsFrameLayout.insets = new Rect();
            }
            scrimInsetsFrameLayout.insets.set(windowInsetsCompat.b(), windowInsetsCompat.d(), windowInsetsCompat.c(), windowInsetsCompat.a());
            scrimInsetsFrameLayout.onInsetsChanged(windowInsetsCompat);
            WindowInsetsCompat.k kVar = windowInsetsCompat.a;
            scrimInsetsFrameLayout.setWillNotDraw(kVar.j().equals(o1.b.e) || scrimInsetsFrameLayout.insetForeground == null);
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.k(scrimInsetsFrameLayout);
            return kVar.c();
        }
    }

    public ScrimInsetsFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.insets == null || this.insetForeground == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z = this.b;
        Rect rect = this.a;
        if (z) {
            rect.set(0, 0, width, this.insets.top);
            this.insetForeground.setBounds(rect);
            this.insetForeground.draw(canvas);
        }
        if (this.c) {
            rect.set(0, height - this.insets.bottom, width, height);
            this.insetForeground.setBounds(rect);
            this.insetForeground.draw(canvas);
        }
        Rect rect2 = this.insets;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.insetForeground.setBounds(rect);
        this.insetForeground.draw(canvas);
        Rect rect3 = this.insets;
        rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
        this.insetForeground.setBounds(rect);
        this.insetForeground.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.insetForeground;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.insetForeground;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void onInsetsChanged(WindowInsetsCompat windowInsetsCompat) {
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.c = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.b = z;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.insetForeground = drawable;
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.b = true;
        this.c = true;
        TypedArray typedArrayD = n.d(context, attributeSet, com.aliexpress.app.d.f3, i, 2131952863, new int[0]);
        this.insetForeground = typedArrayD.getDrawable(0);
        typedArrayD.recycle();
        setWillNotDraw(true);
        a aVar = new a();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(this, aVar);
    }
}
