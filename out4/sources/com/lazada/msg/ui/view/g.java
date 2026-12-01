package com.lazada.msg.ui.view;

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
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import oj1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ViewGroup a;

    @Nullable
    public final ViewGroup b;

    @NonNull
    public com.google.android.material.shape.a d;
    public float e;

    @Nullable
    public ColorStateList f;

    @Dimension
    public float h;
    public final RectF i;
    public final RectF j;
    public final Paint k;
    public final Paint l;

    @Nullable
    public MaterialShapeDrawable n;

    @NonNull
    public final Path o;

    @NonNull
    public final n c = new n();
    public int g = 0;
    public final Path m = new Path();

    public interface a {
        void onUpdateShapeMask(int i, int i2);
    }

    public class b extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Rect a = new Rect();

        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1795588330")) {
                iSurgeon.surgeon$dispatch("1795588330", new Object[]{this, view, outline});
                return;
            }
            g gVar = g.this;
            if (gVar.d == null) {
                return;
            }
            if (gVar.n == null) {
                gVar.n = new MaterialShapeDrawable(gVar.d);
            }
            RectF rectF = gVar.j;
            Rect rect = this.a;
            rectF.round(rect);
            gVar.n.setBounds(rect);
            gVar.n.getOutline(outline);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NonNull ViewGroup viewGroup, @Nullable a aVar, @NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        this.a = viewGroup;
        this.b = (ViewGroup) aVar;
        Paint paint = new Paint();
        this.l = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.i = new RectF();
        this.j = new RectF();
        this.o = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.m3, i, i2);
        this.f = typedArrayObtainStyledAttributes.getColorStateList(3);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.e = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.h);
        paint.setStrokeWidth(this.h);
        this.d = com.google.android.material.shape.a.b(context, attributeSet, i, i2).a();
        c(viewGroup.getDrawableState());
        viewGroup.setOutlineProvider(new b());
    }

    public final void a(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550155188")) {
            iSurgeon.surgeon$dispatch("-1550155188", new Object[]{this, canvas});
        } else {
            canvas.drawPath(this.o, this.l);
        }
    }

    public final void b(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087272819")) {
            iSurgeon.surgeon$dispatch("-2087272819", new Object[]{this, canvas});
        } else {
            if (this.h <= BitmapDescriptorFactory.HUE_RED || this.g == 0) {
                return;
            }
            canvas.drawPath(this.m, this.k);
        }
    }

    public final boolean c(@NonNull int[] iArr) {
        int colorForState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793765082")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1793765082", new Object[]{this, iArr})).booleanValue();
        }
        ColorStateList colorStateList = this.f;
        if (colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor())) == this.g) {
            return false;
        }
        this.g = colorForState;
        this.k.setColor(colorForState);
        return true;
    }

    public final void d(@NonNull com.google.android.material.shape.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436079469")) {
            iSurgeon.surgeon$dispatch("1436079469", new Object[]{this, aVar});
            return;
        }
        this.d = aVar;
        MaterialShapeDrawable materialShapeDrawable = this.n;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(aVar);
        }
        ViewGroup viewGroup = this.a;
        h(viewGroup.getWidth(), viewGroup.getHeight());
        viewGroup.invalidate();
        viewGroup.invalidateOutline();
    }

    public final void e(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916344815")) {
            iSurgeon.surgeon$dispatch("1916344815", new Object[]{this, Float.valueOf(f)});
            return;
        }
        if (this.e != f) {
            this.e = f;
            ViewGroup viewGroup = this.a;
            h(viewGroup.getWidth(), viewGroup.getHeight());
            viewGroup.invalidate();
            viewGroup.invalidateOutline();
        }
    }

    public final void f(@Nullable ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004000905")) {
            iSurgeon.surgeon$dispatch("1004000905", new Object[]{this, colorStateList});
            return;
        }
        this.f = colorStateList;
        ViewGroup viewGroup = this.a;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(viewGroup.getDrawableState(), colorStateList.getDefaultColor()) : 0;
        if (colorForState == this.g) {
            return;
        }
        this.g = colorForState;
        this.k.setColor(colorForState);
        viewGroup.invalidate();
    }

    public final void g(@Dimension float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771348872")) {
            iSurgeon.surgeon$dispatch("-1771348872", new Object[]{this, Float.valueOf(f)});
            return;
        }
        if (this.h != f) {
            this.h = f;
            this.k.setStrokeWidth(f);
            this.l.setStrokeWidth(f);
            ViewGroup viewGroup = this.a;
            h(viewGroup.getWidth(), viewGroup.getHeight());
            viewGroup.invalidate();
            viewGroup.invalidateOutline();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, com.lazada.msg.ui.view.g$a] */
    @SuppressLint({"RestrictedApi"})
    public final void h(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475992494")) {
            iSurgeon.surgeon$dispatch("-1475992494", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        ?? r0 = this.b;
        if (r0 != 0) {
            r0.onUpdateShapeMask(i, i2);
        }
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = this.h;
        float f2 = f != BitmapDescriptorFactory.HUE_RED ? f * 0.5f : BitmapDescriptorFactory.HUE_RED;
        RectF rectF = this.i;
        float f3 = i;
        float f4 = i2;
        rectF.set(f2, f2, f3 - f2, f4 - f2);
        com.google.android.material.shape.a aVar = this.d;
        float f5 = this.e;
        Path path = this.m;
        this.c.a(aVar, f5, rectF, null, path);
        Path path2 = this.o;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.j;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f3, f4);
        path2.addRect(rectF2, Path.Direction.CCW);
        this.a.setClipToOutline(this.d.e(rectF2));
    }
}
