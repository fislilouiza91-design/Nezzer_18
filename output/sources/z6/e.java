package z6;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends f<Integer> {
    public e() {
        throw null;
    }

    @Override // z6.a
    public final Object g(e7.a aVar, float f12) {
        return Integer.valueOf(k(aVar, f12));
    }

    public final int k(e7.a<Integer> aVar, float f12) {
        if (aVar.f51943b == null || aVar.f51944c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.c<A> cVar = this.f75188e;
        Integer num = aVar.f51943b;
        if (cVar != 0) {
            aVar.f51947f.getClass();
            Integer num2 = aVar.f51944c;
            e();
            Integer num3 = (Integer) cVar.b(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (aVar.f51950i == 784923401) {
            aVar.f51950i = num.intValue();
        }
        int i12 = aVar.f51950i;
        if (aVar.f51951j == 784923401) {
            aVar.f51951j = aVar.f51944c.intValue();
        }
        int i13 = aVar.f51951j;
        PointF pointF = d7.h.f50967a;
        return (int) ((f12 * (i13 - i12)) + i12);
    }
}
