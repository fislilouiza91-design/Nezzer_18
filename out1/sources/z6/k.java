package z6;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends f<e7.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e7.d f17408i;

    public k(List<e7.a<e7.d>> list) {
        super(list);
        this.f17408i = new e7.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        T t7;
        T t10 = aVar.f13047b;
        if (t10 == 0 || (t7 = aVar.f13048c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        e7.d dVar = (e7.d) t10;
        e7.d dVar2 = (e7.d) t7;
        e7.c<A> cVar = this.f17387e;
        if (cVar != 0) {
            aVar.f13051f.getClass();
            e();
            e7.d dVar3 = (e7.d) cVar.b(dVar, dVar2);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        float fD = d7.h.d(dVar.f13064a, dVar2.f13064a, f10);
        float fD2 = d7.h.d(dVar.f13065b, dVar2.f13065b, f10);
        e7.d dVar4 = this.f17408i;
        dVar4.f13064a = fD;
        dVar4.f13065b = fD2;
        return dVar4;
    }
}
