package z6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends e7.a<PointF> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Path f17401o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e7.a<PointF> f17402p;

    public h(com.airbnb.lottie.d dVar, e7.a<PointF> aVar) {
        super(dVar, aVar.f13047b, aVar.f13048c, aVar.f13049d, aVar.f13050e, aVar.f13051f);
        this.f17402p = aVar;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        T t7 = this.f13048c;
        T t10 = this.f13047b;
        boolean z10 = (t7 == 0 || t10 == 0 || !((PointF) t10).equals(((PointF) t7).x, ((PointF) t7).y)) ? false : true;
        T t11 = this.f13048c;
        if (t11 == 0 || z10) {
            return;
        }
        PointF pointF = (PointF) t10;
        PointF pointF2 = (PointF) t11;
        e7.a<PointF> aVar = this.f17402p;
        PointF pointF3 = aVar.f13058m;
        PointF pointF4 = aVar.f13059n;
        PathMeasure pathMeasure = d7.i.f12838a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF3.x + pointF.x;
            float f11 = pointF.y + pointF3.y;
            float f12 = pointF2.x;
            float f13 = f12 + pointF4.x;
            float f14 = pointF2.y;
            path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        }
        this.f17401o = path;
    }
}
