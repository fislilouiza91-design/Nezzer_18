package androidx.paging;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends androidx.p002lifecycle.f<h<Object>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public h<Object> f3145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public e<Object, Object> f3146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e.a f3148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h.b f3149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Executor f3150l;

    public class a implements e.b {
        public a() {
        }

        @Override // androidx.paging.e.b
        public final void a() {
            f fVar = f.this;
            fVar.getClass();
            f1.c cVarA = f1.c.a();
            boolean zB = cVarA.b();
            androidx.p002lifecycle.e eVar = fVar.f2905f;
            if (zB) {
                eVar.run();
            } else {
                cVarA.c(eVar);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Executor executor, e.a aVar, h.b bVar, Executor executor2) {
        super(executor);
        this.f3148j = aVar;
        this.f3149k = bVar;
        this.f3150l = executor2;
        this.f3147i = new a();
    }

    @Override // androidx.p002lifecycle.f
    public final h a() {
        int iIntValue;
        h<Object> dVar;
        h<Object> hVar = this.f3145g;
        Object objG = hVar != null ? hVar.g() : null;
        do {
            e<Object, Object> eVar = this.f3146h;
            a aVar = this.f3147i;
            if (eVar != null) {
                eVar.d(aVar);
            }
            e<Object, Object> eVarA = this.f3148j.a();
            this.f3146h = eVarA;
            eVarA.a(aVar);
            e<Object, Object> eVar2 = this.f3146h;
            if (eVar2 == null) {
                throw new IllegalArgumentException("DataSource may not be null");
            }
            h.b bVar = this.f3149k;
            Executor executor = this.f3150l;
            int i10 = h.f3161k;
            if (eVar2.b()) {
                if (eVar2.b()) {
                    iIntValue = -1;
                } else {
                    m.a aVar2 = new m.a((m) eVar2);
                    if (objG != null) {
                        eVar2 = aVar2;
                        iIntValue = ((Integer) objG).intValue();
                    } else {
                        eVar2 = aVar2;
                        iIntValue = -1;
                    }
                }
                dVar = new d<>((c) eVar2, executor, bVar, objG, iIntValue);
            } else {
                dVar = new o<>((m) eVar2, executor, bVar, objG != null ? ((Integer) objG).intValue() : 0);
            }
            this.f3145g = dVar;
        } while (dVar.j());
        return this.f3145g;
    }
}
