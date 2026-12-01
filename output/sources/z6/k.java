package z6;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends f<e7.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e7.d f75209i;

    public k(List<e7.a<e7.d>> list) {
        super(list);
        this.f75209i = new e7.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z6.a
    public final Object g(e7.a aVar, float f12) {
        T t7;
        T t12 = aVar.f51943b;
        if (t12 == 0 || (t7 = aVar.f51944c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.d dVar = (e7.d) t12;
        e7.d dVar2 = (e7.d) t7;
        e7.c<A> cVar = this.f75188e;
        if (cVar != 0) {
            aVar.f51947f.getClass();
            e();
            e7.d dVar3 = (e7.d) cVar.b(dVar, dVar2);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        float fD = d7.h.d(dVar.f51960a, dVar2.f51960a, f12);
        float fD2 = d7.h.d(dVar.f51961b, dVar2.f51961b, f12);
        e7.d dVar4 = this.f75209i;
        dVar4.f51960a = fD;
        dVar4.f51961b = fD2;
        return dVar4;
    }
}
