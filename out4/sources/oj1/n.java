package oj1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {
    public final com.google.android.material.shape.c[] a = new com.google.android.material.shape.c[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final com.google.android.material.shape.c g = new com.google.android.material.shape.c();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    public static class a {
        public static final n a = new n();
    }

    public n() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new com.google.android.material.shape.c();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a(com.google.android.material.shape.a aVar, float f, RectF rectF, MaterialShapeDrawable.a aVar2, @NonNull Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        com.google.android.material.shape.c[] cVarArr;
        int i;
        float[] fArr;
        f fVar;
        c cVar;
        d dVar;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            matrixArr = this.c;
            matrixArr2 = this.b;
            cVarArr = this.a;
            fArr = this.h;
            if (i2 >= 4) {
                break;
            }
            if (i2 == 1) {
                cVar = aVar.g;
            } else if (i2 != 2) {
                cVar = i2 != 3 ? aVar.f : aVar.e;
            } else {
                cVar = aVar.h;
            }
            if (i2 == 1) {
                dVar = aVar.c;
            } else if (i2 != 2) {
                dVar = i2 != 3 ? aVar.b : aVar.a;
            } else {
                dVar = aVar.d;
            }
            com.google.android.material.shape.c cVar2 = cVarArr[i2];
            dVar.getClass();
            dVar.a(cVar2, f, cVar.a(rectF));
            int i3 = i2 + 1;
            float f2 = i3 * 90;
            matrixArr2[i2].reset();
            PointF pointF = this.d;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f2);
            com.google.android.material.shape.c cVar3 = cVarArr[i2];
            fArr[0] = cVar3.c;
            fArr[1] = cVar3.d;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr[i2].preRotate(f2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            com.google.android.material.shape.c cVar4 = cVarArr[i4];
            fArr[0] = cVar4.a;
            fArr[1] = cVar4.b;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            cVarArr[i4].c(matrixArr2[i4], path);
            if (aVar2 != null) {
                com.google.android.material.shape.c cVar5 = cVarArr[i4];
                Matrix matrix = matrixArr2[i4];
                MaterialShapeDrawable materialShapeDrawable = MaterialShapeDrawable.this;
                materialShapeDrawable.d.set(i4, cVar5.i);
                cVar5.b(cVar5.f);
                materialShapeDrawable.b[i4] = new com.google.android.material.shape.b(new ArrayList(cVar5.h), new Matrix(matrix));
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            com.google.android.material.shape.c cVar6 = cVarArr[i4];
            fArr[0] = cVar6.c;
            fArr[1] = cVar6.d;
            matrixArr2[i4].mapPoints(fArr);
            com.google.android.material.shape.c cVar7 = cVarArr[i6];
            float f3 = cVar7.a;
            float[] fArr2 = this.i;
            fArr2[0] = f3;
            fArr2[1] = cVar7.b;
            matrixArr2[i6].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr2;
            com.google.android.material.shape.c[] cVarArr2 = cVarArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, BitmapDescriptorFactory.HUE_RED);
            com.google.android.material.shape.c cVar8 = cVarArr2[i4];
            fArr[0] = cVar8.c;
            fArr[1] = cVar8.d;
            matrixArr3[i4].mapPoints(fArr);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            com.google.android.material.shape.c cVar9 = this.g;
            cVar9.f(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 270.0f, BitmapDescriptorFactory.HUE_RED);
            if (i4 == 1) {
                fVar = aVar.k;
            } else if (i4 != 2) {
                fVar = i4 != 3 ? aVar.j : aVar.i;
            } else {
                fVar = aVar.l;
            }
            fVar.b(fMax, fAbs, f, cVar9);
            Path path4 = this.j;
            path4.reset();
            cVar9.c(matrixArr[i4], path4);
            if (this.l && (fVar.a() || b(path4, i4) || b(path4, i6))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = cVar9.a;
                fArr[1] = cVar9.b;
                matrixArr[i4].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                cVar9.c(matrixArr[i4], path2);
            } else {
                cVar9.c(matrixArr[i4], path);
            }
            if (aVar2 != null) {
                Matrix matrix2 = matrixArr[i4];
                MaterialShapeDrawable materialShapeDrawable2 = MaterialShapeDrawable.this;
                materialShapeDrawable2.d.set(i4 + 4, cVar9.i);
                cVar9.b(cVar9.f);
                materialShapeDrawable2.c[i4] = new com.google.android.material.shape.b(new ArrayList(cVar9.h), new Matrix(matrix2));
            }
            i4 = i5;
            cVarArr = cVarArr2;
            matrixArr2 = matrixArr3;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    @RequiresApi(19)
    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].c(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
