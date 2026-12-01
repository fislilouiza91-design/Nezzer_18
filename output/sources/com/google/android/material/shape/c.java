package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f45728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f45729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f45730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f45731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f45732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f45733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f45734g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f45735h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f45736i;

    public static class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0378c f45737b;

        public a(C0378c c0378c) {
            this.f45737b = c0378c;
        }

        @Override // com.google.android.material.shape.c.g
        public final void a(Matrix matrix, @NonNull nj1.a aVar, int i12, @NonNull Canvas canvas) {
            C0378c c0378c = this.f45737b;
            float f12 = c0378c.f45746f;
            float f13 = c0378c.f45747g;
            RectF rectF = new RectF(c0378c.f45742b, c0378c.f45743c, c0378c.f45744d, c0378c.f45745e);
            aVar.getClass();
            boolean z12 = f13 < 0.0f;
            Path path = aVar.f63123g;
            int[] iArr = nj1.a.f63115k;
            if (z12) {
                iArr[0] = 0;
                iArr[1] = aVar.f63122f;
                iArr[2] = aVar.f63121e;
                iArr[3] = aVar.f63120d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f12, f13);
                path.close();
                float f14 = -i12;
                rectF.inset(f14, f14);
                iArr[0] = 0;
                iArr[1] = aVar.f63120d;
                iArr[2] = aVar.f63121e;
                iArr[3] = aVar.f63122f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f15 = 1.0f - (i12 / fWidth);
            float[] fArr = nj1.a.f63116l;
            fArr[1] = f15;
            fArr[2] = ((1.0f - f15) / 2.0f) + f15;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = aVar.f63118b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF.height() / rectF.width());
            if (!z12) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f63124h);
            }
            canvas.drawArc(rectF, f12, f13, true, paint);
            canvas.restore();
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f45738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f45739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f45740d;

        public b(e eVar, float f12, float f13) {
            this.f45738b = eVar;
            this.f45739c = f12;
            this.f45740d = f13;
        }

        @Override // com.google.android.material.shape.c.g
        public final void a(Matrix matrix, @NonNull nj1.a aVar, int i12, @NonNull Canvas canvas) {
            e eVar = this.f45738b;
            float f12 = eVar.f45755c;
            float f13 = this.f45740d;
            float f14 = eVar.f45754b;
            float f15 = this.f45739c;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f12 - f13, f14 - f15), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(f15, f13);
            matrix2.preRotate(b());
            aVar.getClass();
            rectF.bottom += i12;
            rectF.offset(0.0f, -i12);
            int[] iArr = nj1.a.f63113i;
            iArr[0] = aVar.f63122f;
            iArr[1] = aVar.f63121e;
            iArr[2] = aVar.f63120d;
            Paint paint = aVar.f63119c;
            float f16 = rectF.left;
            paint.setShader(new LinearGradient(f16, rectF.top, f16, rectF.bottom, iArr, nj1.a.f63114j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }

        public final float b() {
            e eVar = this.f45738b;
            return (float) Math.toDegrees(Math.atan((eVar.f45755c - this.f45740d) / (eVar.f45754b - this.f45739c)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.shape.c$c, reason: collision with other inner class name */
    public static class C0378c extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f45741h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final float f45742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public final float f45743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final float f45744d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public final float f45745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f45746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f45747g;

        public C0378c(float f12, float f13, float f14, float f15) {
            this.f45742b = f12;
            this.f45743c = f13;
            this.f45744d = f14;
            this.f45745e = f15;
        }

        @Override // com.google.android.material.shape.c.f
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f45756a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f45741h;
            rectF.set(this.f45742b, this.f45743c, this.f45744d, this.f45745e);
            path.arcTo(rectF, this.f45746f, this.f45747g, false);
            path.transform(matrix);
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f45748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f45749c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f45750d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f45751e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f45752f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f45753g;

        @Override // com.google.android.material.shape.c.f
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f45756a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f45748b, this.f45749c, this.f45750d, this.f45751e, this.f45752f, this.f45753g);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f45754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f45755c;

        @Override // com.google.android.material.shape.c.f
        public final void a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f45756a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f45754b, this.f45755c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f45756a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f45757a = new Matrix();

        public abstract void a(Matrix matrix, nj1.a aVar, int i12, Canvas canvas);
    }

    public c() {
        f(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f12, float f13, float f14, float f15, float f16, float f17) {
        C0378c c0378c = new C0378c(f12, f13, f14, f15);
        c0378c.f45746f = f16;
        c0378c.f45747g = f17;
        this.f45734g.add(c0378c);
        a aVar = new a(c0378c);
        float f18 = f16 + f17;
        boolean z12 = f17 < 0.0f;
        if (z12) {
            f16 = (f16 + 180.0f) % 360.0f;
        }
        float f19 = z12 ? (180.0f + f18) % 360.0f : f18;
        b(f16);
        this.f45735h.add(aVar);
        this.f45732e = f19;
        double d12 = f18;
        this.f45730c = (((f14 - f12) / 2.0f) * ((float) Math.cos(Math.toRadians(d12)))) + ((f12 + f14) * 0.5f);
        this.f45731d = (((f15 - f13) / 2.0f) * ((float) Math.sin(Math.toRadians(d12)))) + ((f13 + f15) * 0.5f);
    }

    public final void b(float f12) {
        float f13 = this.f45732e;
        if (f13 == f12) {
            return;
        }
        float f14 = ((f12 - f13) + 360.0f) % 360.0f;
        if (f14 > 180.0f) {
            return;
        }
        float f15 = this.f45730c;
        float f16 = this.f45731d;
        C0378c c0378c = new C0378c(f15, f16, f15, f16);
        c0378c.f45746f = this.f45732e;
        c0378c.f45747g = f14;
        this.f45735h.add(new a(c0378c));
        this.f45732e = f12;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.f45734g;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ((f) arrayList.get(i12)).a(matrix, path);
        }
    }

    @RequiresApi(21)
    public final void d(float f12, float f13, float f14, float f15, float f16, float f17) {
        d dVar = new d();
        dVar.f45748b = f12;
        dVar.f45749c = f13;
        dVar.f45750d = f14;
        dVar.f45751e = f15;
        dVar.f45752f = f16;
        dVar.f45753g = f17;
        this.f45734g.add(dVar);
        this.f45736i = true;
        this.f45730c = f16;
        this.f45731d = f17;
    }

    public final void e(float f12, float f13) {
        e eVar = new e();
        eVar.f45754b = f12;
        eVar.f45755c = f13;
        this.f45734g.add(eVar);
        b bVar = new b(eVar, this.f45730c, this.f45731d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f45735h.add(bVar);
        this.f45732e = fB2;
        this.f45730c = f12;
        this.f45731d = f13;
    }

    public final void f(float f12, float f13, float f14, float f15) {
        this.f45728a = f12;
        this.f45729b = f13;
        this.f45730c = f12;
        this.f45731d = f13;
        this.f45732e = f14;
        this.f45733f = (f14 + f15) % 360.0f;
        this.f45734g.clear();
        this.f45735h.clear();
        this.f45736i = false;
    }
}
