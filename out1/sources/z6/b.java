package z6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends f<Integer> {
    public b() {
        throw null;
    }

    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(e7.a<Integer> aVar, float f10) {
        Integer num = aVar.f13047b;
        if (num == null || aVar.f13048c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Integer num2 = num;
        int iIntValue = num2.intValue();
        Integer num3 = aVar.f13048c;
        int iIntValue2 = num3.intValue();
        e7.c<A> cVar = this.f17387e;
        if (cVar != 0) {
            aVar.f13051f.getClass();
            e();
            Integer num4 = (Integer) cVar.b(num2, num3);
            if (num4 != null) {
                return num4.intValue();
            }
        }
        return bu1.b.h(d7.h.b(f10, 0.0f, 1.0f), iIntValue, iIntValue2);
    }
}
