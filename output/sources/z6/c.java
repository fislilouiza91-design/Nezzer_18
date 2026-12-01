package z6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends f<Float> {
    public c() {
        throw null;
    }

    @Override // z6.a
    public final Object g(e7.a aVar, float f12) {
        return Float.valueOf(l(aVar, f12));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(e7.a<Float> aVar, float f12) {
        if (aVar.f51943b == null || aVar.f51944c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.c<A> cVar = this.f75188e;
        Float f13 = aVar.f51943b;
        if (cVar != 0) {
            aVar.f51947f.getClass();
            Float f14 = aVar.f51944c;
            e();
            Float f15 = (Float) cVar.b(f13, f14);
            if (f15 != null) {
                return f15.floatValue();
            }
        }
        if (aVar.f51948g == -3987645.8f) {
            aVar.f51948g = f13.floatValue();
        }
        float f16 = aVar.f51948g;
        if (aVar.f51949h == -3987645.8f) {
            aVar.f51949h = aVar.f51944c.floatValue();
        }
        return d7.h.d(f16, aVar.f51949h, f12);
    }
}
