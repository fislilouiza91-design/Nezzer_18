package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.aliexpress.app.d;
import com.aliexpress.framework.base.AEBasicDrawerActivity;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinScrimInsetsScrollView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f10313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f10314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f10315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f10316d;

    public interface a {
    }

    public FelinScrimInsetsScrollView(Context context) {
        super(context);
        this.f10315c = new Rect();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.T0, i10, 0);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.f10313a = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f10314b == null || this.f10313a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        int i10 = this.f10314b.top;
        Rect rect = this.f10315c;
        rect.set(0, 0, width, i10);
        this.f10313a.setBounds(rect);
        this.f10313a.draw(canvas);
        rect.set(0, height - this.f10314b.bottom, width, height);
        this.f10313a.setBounds(rect);
        this.f10313a.draw(canvas);
        Rect rect2 = this.f10314b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f10313a.setBounds(rect);
        this.f10313a.draw(canvas);
        Rect rect3 = this.f10314b;
        rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
        this.f10313a.setBounds(rect);
        this.f10313a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        this.f10314b = new Rect(rect);
        setWillNotDraw(this.f10313a == null);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(this);
        AEBasicDrawerActivity.l lVar = this.f10316d;
        if (lVar != null) {
            lVar.a(rect);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f10313a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f10313a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setOnInsetsCallback(a aVar) {
        this.f10316d = aVar;
    }

    public FelinScrimInsetsScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10315c = new Rect();
        a(context, attributeSet, 0);
    }

    public FelinScrimInsetsScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10315c = new Rect();
        a(context, attributeSet, i10);
    }
}
