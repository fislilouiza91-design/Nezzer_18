package z6;

import android.graphics.PointF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends f<Integer> {
    public e() {
        throw null;
    }

    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(e7.a<Integer> aVar, float f10) {
        if (aVar.f13047b == null || aVar.f13048c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.c<A> cVar = this.f17387e;
        Integer num = aVar.f13047b;
        if (cVar != 0) {
            aVar.f13051f.getClass();
            Integer num2 = aVar.f13048c;
            e();
            Integer num3 = (Integer) cVar.b(num, num2);
            if (num3 != null) {
                return num3.intValue();
            }
        }
        if (aVar.f13054i == 784923401) {
            aVar.f13054i = num.intValue();
        }
        int i10 = aVar.f13054i;
        if (aVar.f13055j == 784923401) {
            aVar.f13055j = aVar.f13048c.intValue();
        }
        int i11 = aVar.f13055j;
        PointF pointF = d7.h.f12837a;
        return (int) ((f10 * (i11 - i10)) + i10);
    }
}
