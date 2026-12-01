package z6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f75208i;

    public j(List<e7.a<PointF>> list) {
        super(list);
        this.f75208i = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z6.a
    public final Object g(e7.a aVar, float f12) {
        T t7;
        T t12 = aVar.f51943b;
        if (t12 == 0 || (t7 = aVar.f51944c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t12;
        PointF pointF2 = (PointF) t7;
        e7.c<A> cVar = this.f75188e;
        if (cVar != 0) {
            aVar.f51947f.getClass();
            e();
            PointF pointF3 = (PointF) cVar.b(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.f75208i;
        float f13 = pointF.x;
        float fA = androidx.appcompat.graphics.drawable.a.a(pointF2.x, f13, f12, f13);
        float f14 = pointF.y;
        pointF4.set(fA, androidx.appcompat.graphics.drawable.a.a(pointF2.y, f14, f12, f14));
        return pointF4;
    }
}
