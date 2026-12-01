package z6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends e7.a<PointF> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Path f75202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e7.a<PointF> f75203p;

    public h(com.airbnb.lottie.d dVar, e7.a<PointF> aVar) {
        super(dVar, aVar.f51943b, aVar.f51944c, aVar.f51945d, aVar.f51946e, aVar.f51947f);
        this.f75203p = aVar;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        T t7 = this.f51944c;
        T t12 = this.f51943b;
        boolean z12 = (t7 == 0 || t12 == 0 || !((PointF) t12).equals(((PointF) t7).x, ((PointF) t7).y)) ? false : true;
        T t13 = this.f51944c;
        if (t13 == 0 || z12) {
            return;
        }
        PointF pointF = (PointF) t12;
        PointF pointF2 = (PointF) t13;
        e7.a<PointF> aVar = this.f75203p;
        PointF pointF3 = aVar.f51954m;
        PointF pointF4 = aVar.f51955n;
        PathMeasure pathMeasure = d7.i.f50968a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f12 = pointF3.x + pointF.x;
            float f13 = pointF.y + pointF3.y;
            float f14 = pointF2.x;
            float f15 = f14 + pointF4.x;
            float f16 = pointF2.y;
            path.cubicTo(f12, f13, f15, f16 + pointF4.y, f14, f16);
        }
        this.f75202o = path;
    }
}
