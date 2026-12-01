package z6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends f<Float> {
    public c() {
        throw null;
    }

    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        return Float.valueOf(l(aVar, f10));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(e7.a<Float> aVar, float f10) {
        if (aVar.f13047b == null || aVar.f13048c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.c<A> cVar = this.f17387e;
        Float f11 = aVar.f13047b;
        if (cVar != 0) {
            aVar.f13051f.getClass();
            Float f12 = aVar.f13048c;
            e();
            Float f13 = (Float) cVar.b(f11, f12);
            if (f13 != null) {
                return f13.floatValue();
            }
        }
        if (aVar.f13052g == -3987645.8f) {
            aVar.f13052g = f11.floatValue();
        }
        float f14 = aVar.f13052g;
        if (aVar.f13053h == -3987645.8f) {
            aVar.f13053h = aVar.f13048c.floatValue();
        }
        return d7.h.d(f14, aVar.f13053h, f10);
    }
}
