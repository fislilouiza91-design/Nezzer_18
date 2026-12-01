package z6;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f17407i;

    public j(List<e7.a<PointF>> list) {
        super(list);
        this.f17407i = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        T t7;
        T t10 = aVar.f13047b;
        if (t10 == 0 || (t7 = aVar.f13048c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t10;
        PointF pointF2 = (PointF) t7;
        e7.c<A> cVar = this.f17387e;
        if (cVar != 0) {
            aVar.f13051f.getClass();
            e();
            PointF pointF3 = (PointF) cVar.b(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.f17407i;
        float f11 = pointF.x;
        float fA = androidx.appcompat.graphics.drawable.a.a(pointF2.x, f11, f10, f11);
        float f12 = pointF.y;
        pointF4.set(fA, androidx.appcompat.graphics.drawable.a.a(pointF2.y, f12, f10, f12));
        return pointF4;
    }
}
