package com.alibaba.global.payment.ui.widgets;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.shape.MaterialShapeDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ShapeableLinearLayout f12431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ShapeableLinearLayout f12432b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public com.google.android.material.shape.a f12434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public ColorStateList f12436f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Dimension
    public float f12438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f12439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f12440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f12441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f12442l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public MaterialShapeDrawable f12444n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Path f12445o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final oj1.n f12433c = new oj1.n();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12437g = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Path f12443m = new Path();

    public interface a {
        void onUpdateShapeMask(int i10, int i11);
    }

    public class b extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f12446a = new Rect();

        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-701634231")) {
                iSurgeon.surgeon$dispatch("-701634231", new Object[]{this, view, outline});
                return;
            }
            p1 p1Var = p1.this;
            if (p1Var.f12434d == null) {
                return;
            }
            if (p1Var.f12444n == null) {
                p1Var.f12444n = new MaterialShapeDrawable(p1Var.f12434d);
            }
            RectF rectF = p1Var.f12440j;
            Rect rect = this.f12446a;
            rectF.round(rect);
            p1Var.f12444n.setBounds(rect);
            p1Var.f12444n.getOutline(outline);
        }
    }

    public p1(@NonNull ShapeableLinearLayout shapeableLinearLayout, @Nullable ShapeableLinearLayout shapeableLinearLayout2, @NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        this.f12431a = shapeableLinearLayout;
        this.f12432b = shapeableLinearLayout2;
        Paint paint = new Paint();
        this.f12442l = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f12439i = new RectF();
        this.f12440j = new RectF();
        this.f12445o = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.m3, i10, i11);
        this.f12436f = typedArrayObtainStyledAttributes.getColorStateList(3);
        this.f12438h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f12435e = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f12441k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f12438h);
        paint.setStrokeWidth(this.f12438h);
        this.f12434d = com.google.android.material.shape.a.b(context, attributeSet, i10, i11).a();
        c(shapeableLinearLayout.getDrawableState());
        shapeableLinearLayout.setOutlineProvider(new b());
    }

    public final void a(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340497549")) {
            iSurgeon.surgeon$dispatch("1340497549", new Object[]{this, canvas});
        } else {
            canvas.drawPath(this.f12445o, this.f12442l);
        }
    }

    public final void b(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623616108")) {
            iSurgeon.surgeon$dispatch("1623616108", new Object[]{this, canvas});
        } else {
            if (this.f12438h <= 0.0f || this.f12437g == 0) {
                return;
            }
            canvas.drawPath(this.f12443m, this.f12441k);
        }
    }

    public final boolean c(@NonNull int[] iArr) {
        int colorForState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565236603")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1565236603", new Object[]{this, iArr})).booleanValue();
        }
        ColorStateList colorStateList = this.f12436f;
        if (colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor())) == this.f12437g) {
            return false;
        }
        this.f12437g = colorForState;
        this.f12441k.setColor(colorForState);
        return true;
    }

    public final void d(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084400844")) {
            iSurgeon.surgeon$dispatch("2084400844", new Object[]{this, aVar});
            return;
        }
        this.f12434d = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.f12444n;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(aVar);
        }
        ShapeableLinearLayout shapeableLinearLayout = this.f12431a;
        h(shapeableLinearLayout.getWidth(), shapeableLinearLayout.getHeight());
        shapeableLinearLayout.invalidate();
        shapeableLinearLayout.invalidateOutline();
    }

    public final void e(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608473008")) {
            iSurgeon.surgeon$dispatch("608473008", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        if (this.f12435e != f10) {
            this.f12435e = f10;
            ShapeableLinearLayout shapeableLinearLayout = this.f12431a;
            h(shapeableLinearLayout.getWidth(), shapeableLinearLayout.getHeight());
            shapeableLinearLayout.invalidate();
            shapeableLinearLayout.invalidateOutline();
        }
    }

    public final void f(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745686730")) {
            iSurgeon.surgeon$dispatch("1745686730", new Object[]{this, colorStateList});
            return;
        }
        this.f12436f = colorStateList;
        ShapeableLinearLayout shapeableLinearLayout = this.f12431a;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(shapeableLinearLayout.getDrawableState(), colorStateList.getDefaultColor()) : 0;
        if (colorForState == this.f12437g) {
            return;
        }
        this.f12437g = colorForState;
        this.f12441k.setColor(colorForState);
        shapeableLinearLayout.invalidate();
    }

    public final void g(@Dimension float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542820393")) {
            iSurgeon.surgeon$dispatch("-1542820393", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        if (this.f12438h != f10) {
            this.f12438h = f10;
            this.f12441k.setStrokeWidth(f10);
            this.f12442l.setStrokeWidth(f10);
            ShapeableLinearLayout shapeableLinearLayout = this.f12431a;
            h(shapeableLinearLayout.getWidth(), shapeableLinearLayout.getHeight());
            shapeableLinearLayout.invalidate();
            shapeableLinearLayout.invalidateOutline();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public final void h(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903456271")) {
            iSurgeon.surgeon$dispatch("-903456271", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ShapeableLinearLayout shapeableLinearLayout = this.f12432b;
        if (shapeableLinearLayout != null) {
            shapeableLinearLayout.onUpdateShapeMask(i10, i11);
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        float f10 = this.f12438h;
        float f11 = f10 != 0.0f ? f10 * 0.5f : 0.0f;
        RectF rectF = this.f12439i;
        float f12 = i10;
        float f13 = i11;
        rectF.set(f11, f11, f12 - f11, f13 - f11);
        com.google.android.material.shape.a aVar = this.f12434d;
        float f14 = this.f12435e;
        Path path = this.f12443m;
        this.f12433c.a(aVar, f14, rectF, (MaterialShapeDrawable.a) null, path);
        Path path2 = this.f12445o;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f12440j;
        rectF2.set(0.0f, 0.0f, f12, f13);
        path2.addRect(rectF2, Path.Direction.CCW);
        this.f12431a.setClipToOutline(this.f12434d.e(rectF2));
    }
}
