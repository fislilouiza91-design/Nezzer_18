package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aliexpress.app.d;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vi.a f11715a;

    public static class LayoutParams extends LinearLayout.LayoutParams implements a.InterfaceC0126a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty(category = "layout", mapping = {@ViewDebug.IntToString(from = 0, to = ProtocolConst.VAL_CORNER_TYPE_BOTTOM), @ViewDebug.IntToString(from = 1, to = ProtocolConst.VAL_CORNER_TYPE_TOP)})
        public final int f11716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Drawable f11717b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25046k3);
            this.f11717b = typedArrayObtainStyledAttributes.getDrawable(0);
            this.f11716a = typedArrayObtainStyledAttributes.getInt(1, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.alibaba.felin.core.foreground.a.InterfaceC0126a
        public final Drawable a() {
            return this.f11717b;
        }

        @Override // com.alibaba.felin.core.foreground.a.InterfaceC0126a
        public final int b() {
            return this.f11716a;
        }
    }

    public MDLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vi.a aVar = this.f11715a;
        if (aVar != null) {
            aVar.a(canvas);
        }
        a.a(this, canvas);
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f12, float f13) {
        super.drawableHotspotChanged(f12, f13);
        vi.a aVar = this.f11715a;
        if (aVar != null) {
            aVar.d(f12, f13);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        vi.a aVar = this.f11715a;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        vi.a aVar = this.f11715a;
        if (aVar != null) {
            aVar.f71538f = true;
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        vi.a aVar = this.f11715a;
        return (aVar == null ? null : aVar.f71534b) == drawable || super.verifyDrawable(drawable);
    }

    public MDLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MDLinearLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25054m1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        this.f11715a = new vi.a(this, drawable);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        if (getOrientation() == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
