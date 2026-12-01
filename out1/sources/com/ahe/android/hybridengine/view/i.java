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
    public float f5486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f5490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f5491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5492g = false;

    public final void a(View view, Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320277746")) {
            iSurgeon.surgeon$dispatch("320277746", new Object[]{this, view, canvas});
            return;
        }
        float f10 = this.f5486a;
        if (f10 == this.f5488c && f10 == this.f5487b && f10 == this.f5489d) {
            float fMin = Math.min(this.f5486a, Math.min(view.getWidth(), view.getHeight()) / 2);
            this.f5486a = fMin;
            this.f5487b = fMin;
            this.f5488c = fMin;
            this.f5489d = fMin;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-7113740")) {
            iSurgeon2.surgeon$dispatch("-7113740", new Object[]{this, view, canvas});
        } else if (this.f5486a > 0.0f) {
            Path path = new Path();
            path.moveTo(0.0f, this.f5486a);
            path.lineTo(0.0f, 0.0f);
            path.lineTo(this.f5486a, 0.0f);
            float f11 = this.f5486a * 2.0f;
            path.arcTo(new RectF(0.0f, 0.0f, f11, f11), -90.0f, -90.0f);
            path.close();
            canvas.drawPath(path, this.f5490e);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1246941319")) {
            iSurgeon3.surgeon$dispatch("-1246941319", new Object[]{this, view, canvas});
        } else if (this.f5487b > 0.0f) {
            int width = view.getWidth();
            Path path2 = new Path();
            float f12 = width;
            path2.moveTo(f12 - this.f5487b, 0.0f);
            path2.lineTo(f12, 0.0f);
            path2.lineTo(f12, this.f5487b);
            float f13 = this.f5487b * 2.0f;
            path2.arcTo(new RectF(f12 - f13, 0.0f, f12, f13), 0.0f, -90.0f);
            path2.close();
            canvas.drawPath(path2, this.f5490e);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1612166386")) {
            iSurgeon4.surgeon$dispatch("-1612166386", new Object[]{this, view, canvas});
        } else if (this.f5488c > 0.0f) {
            int height = view.getHeight();
            Path path3 = new Path();
            float f14 = height;
            path3.moveTo(0.0f, f14 - this.f5488c);
            path3.lineTo(0.0f, f14);
            path3.lineTo(this.f5488c, f14);
            float f15 = this.f5488c * 2.0f;
            path3.arcTo(new RectF(0.0f, f14 - f15, f15, f14), 90.0f, 90.0f);
            path3.close();
            canvas.drawPath(path3, this.f5490e);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "536034207")) {
            iSurgeon5.surgeon$dispatch("536034207", new Object[]{this, view, canvas});
        } else if (this.f5489d > 0.0f) {
            int height2 = view.getHeight();
            int width2 = view.getWidth();
            Path path4 = new Path();
            float f16 = width2;
            float f17 = height2;
            path4.moveTo(f16 - this.f5489d, f17);
            path4.lineTo(f16, f17);
            path4.lineTo(f16, f17 - this.f5489d);
            float f18 = this.f5489d * 2.0f;
            path4.arcTo(new RectF(f16 - f18, f17 - f18, f16, f17), 0.0f, 90.0f);
            path4.close();
            canvas.drawPath(path4, this.f5490e);
        }
        canvas.restore();
    }

    public final void b(View view, Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683152537")) {
            iSurgeon.surgeon$dispatch("-1683152537", new Object[]{this, view, canvas});
        } else {
            canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), this.f5491f, 31);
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
        return InstrumentAPI.support(iSurgeon, "1267093984") ? ((Boolean) iSurgeon.surgeon$dispatch("1267093984", new Object[]{this})).booleanValue() : this.f5492g;
    }

    public final void e(View view, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071240621")) {
            iSurgeon.surgeon$dispatch("-1071240621", new Object[]{this, view, Float.valueOf(f10)});
        } else {
            f(view, f10, f10, f10, f10);
        }
    }

    public final void f(View view, float f10, float f11, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695956851")) {
            iSurgeon.surgeon$dispatch("-1695956851", new Object[]{this, view, Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        this.f5486a = f10;
        this.f5487b = f11;
        this.f5488c = f12;
        this.f5489d = f13;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "741744448")) {
            iSurgeon2.surgeon$dispatch("741744448", new Object[]{this, view});
            return;
        }
        if (c()) {
            float f14 = this.f5486a;
            float f15 = this.f5487b;
            if (f14 == f15) {
                float f16 = this.f5488c;
                if (f14 == f16 && f16 == this.f5489d) {
                    view.setOutlineProvider(new b((int) f14));
                    view.setClipToOutline(true);
                    this.f5492g = true;
                    return;
                }
            }
            if (f14 == f15 && this.f5488c == 0.0f && this.f5489d == 0.0f) {
                view.setOutlineProvider(new d((int) f14));
                view.setClipToOutline(true);
                this.f5492g = true;
                return;
            }
            float f17 = this.f5488c;
            float f18 = this.f5489d;
            if (f17 == f18 && f14 == 0.0f && f15 == 0.0f) {
                view.setOutlineProvider(new e((int) f17));
                view.setClipToOutline(true);
                this.f5492g = true;
                return;
            } else if (f14 == f17 && f15 == 0.0f && f18 == 0.0f) {
                view.setOutlineProvider(new g((int) f14));
                view.setClipToOutline(true);
                this.f5492g = true;
                return;
            } else if (f15 == f18 && f14 == 0.0f && f17 == 0.0f) {
                view.setOutlineProvider(new h((int) f15));
                view.setClipToOutline(true);
                this.f5492g = true;
                return;
            }
        }
        Paint paint = new Paint();
        this.f5490e = paint;
        paint.setColor(-1);
        this.f5490e.setAntiAlias(true);
        this.f5490e.setStyle(Paint.Style.FILL);
        this.f5490e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.f5491f = paint2;
        paint2.setXfermode(null);
    }
}
