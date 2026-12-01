package com.ahe.android.hybridengine.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f7593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f7594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7595g = false;

    public final void a(View view, Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320277746")) {
            iSurgeon.surgeon$dispatch("320277746", new Object[]{this, view, canvas});
            return;
        }
        float f12 = this.f7589a;
        if (f12 == this.f7591c && f12 == this.f7590b && f12 == this.f7592d) {
            float fMin = Math.min(this.f7589a, Math.min(view.getWidth(), view.getHeight()) / 2);
            this.f7589a = fMin;
            this.f7590b = fMin;
            this.f7591c = fMin;
            this.f7592d = fMin;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-7113740")) {
            iSurgeon2.surgeon$dispatch("-7113740", new Object[]{this, view, canvas});
        } else if (this.f7589a > 0.0f) {
            Path path = new Path();
            path.moveTo(0.0f, this.f7589a);
            path.lineTo(0.0f, 0.0f);
            path.lineTo(this.f7589a, 0.0f);
            float f13 = this.f7589a * 2.0f;
            path.arcTo(new RectF(0.0f, 0.0f, f13, f13), -90.0f, -90.0f);
            path.close();
            canvas.drawPath(path, this.f7593e);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1246941319")) {
            iSurgeon3.surgeon$dispatch("-1246941319", new Object[]{this, view, canvas});
        } else if (this.f7590b > 0.0f) {
            int width = view.getWidth();
            Path path2 = new Path();
            float f14 = width;
            path2.moveTo(f14 - this.f7590b, 0.0f);
            path2.lineTo(f14, 0.0f);
            path2.lineTo(f14, this.f7590b);
            float f15 = this.f7590b * 2.0f;
            path2.arcTo(new RectF(f14 - f15, 0.0f, f14, f15), 0.0f, -90.0f);
            path2.close();
            canvas.drawPath(path2, this.f7593e);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1612166386")) {
            iSurgeon4.surgeon$dispatch("-1612166386", new Object[]{this, view, canvas});
        } else if (this.f7591c > 0.0f) {
            int height = view.getHeight();
            Path path3 = new Path();
            float f16 = height;
            path3.moveTo(0.0f, f16 - this.f7591c);
            path3.lineTo(0.0f, f16);
            path3.lineTo(this.f7591c, f16);
            float f17 = this.f7591c * 2.0f;
            path3.arcTo(new RectF(0.0f, f16 - f17, f17, f16), 90.0f, 90.0f);
            path3.close();
            canvas.drawPath(path3, this.f7593e);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "536034207")) {
            iSurgeon5.surgeon$dispatch("536034207", new Object[]{this, view, canvas});
        } else if (this.f7592d > 0.0f) {
            int height2 = view.getHeight();
            int width2 = view.getWidth();
            Path path4 = new Path();
            float f18 = width2;
            float f19 = height2;
            path4.moveTo(f18 - this.f7592d, f19);
            path4.lineTo(f18, f19);
            path4.lineTo(f18, f19 - this.f7592d);
            float f22 = this.f7592d * 2.0f;
            path4.arcTo(new RectF(f18 - f22, f19 - f22, f18, f19), 0.0f, 90.0f);
            path4.close();
            canvas.drawPath(path4, this.f7593e);
        }
        canvas.restore();
    }

    public final void b(View view, Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683152537")) {
            iSurgeon.surgeon$dispatch("-1683152537", new Object[]{this, view, canvas});
        } else {
            canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), this.f7594f, 31);
        }
    }

    public boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856433480")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1856433480", new Object[]{this})).booleanValue();
        }
        return Build.VERSION.SDK_INT >= 22;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267093984") ? ((Boolean) iSurgeon.surgeon$dispatch("1267093984", new Object[]{this})).booleanValue() : this.f7595g;
    }

    public final void e(View view, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071240621")) {
            iSurgeon.surgeon$dispatch("-1071240621", new Object[]{this, view, Float.valueOf(f12)});
        } else {
            f(view, f12, f12, f12, f12);
        }
    }

    public final void f(View view, float f12, float f13, float f14, float f15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695956851")) {
            iSurgeon.surgeon$dispatch("-1695956851", new Object[]{this, view, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15)});
            return;
        }
        this.f7589a = f12;
        this.f7590b = f13;
        this.f7591c = f14;
        this.f7592d = f15;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "741744448")) {
            iSurgeon2.surgeon$dispatch("741744448", new Object[]{this, view});
            return;
        }
        if (c()) {
            float f16 = this.f7589a;
            float f17 = this.f7590b;
            if (f16 == f17) {
                float f18 = this.f7591c;
                if (f16 == f18 && f18 == this.f7592d) {
                    view.setOutlineProvider(new b((int) f16));
                    view.setClipToOutline(true);
                    this.f7595g = true;
                    return;
                }
            }
            if (f16 == f17 && this.f7591c == 0.0f && this.f7592d == 0.0f) {
                view.setOutlineProvider(new d((int) f16));
                view.setClipToOutline(true);
                this.f7595g = true;
                return;
            }
            float f19 = this.f7591c;
            float f22 = this.f7592d;
            if (f19 == f22 && f16 == 0.0f && f17 == 0.0f) {
                view.setOutlineProvider(new e((int) f19));
                view.setClipToOutline(true);
                this.f7595g = true;
                return;
            } else if (f16 == f19 && f17 == 0.0f && f22 == 0.0f) {
                view.setOutlineProvider(new g((int) f16));
                view.setClipToOutline(true);
                this.f7595g = true;
                return;
            } else if (f17 == f22 && f16 == 0.0f && f19 == 0.0f) {
                view.setOutlineProvider(new h((int) f17));
                view.setClipToOutline(true);
                this.f7595g = true;
                return;
            }
        }
        Paint paint = new Paint();
        this.f7593e = paint;
        paint.setColor(-1);
        this.f7593e.setAntiAlias(true);
        this.f7593e.setStyle(Paint.Style.FILL);
        this.f7593e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.f7594f = paint2;
        paint2.setXfermode(null);
    }
}
