package sh1;

import android.content.Context;
import androidx.annotation.RestrictTo;
import com.aliexpress.module.launcher.biz.task.o;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import nh1.l;
import nh1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public final Context a;
    public final oh1.d b;
    public final th1.d c;
    public final k d;
    public final Executor e;
    public final uh1.a f;
    public final vh1.a g;
    public final vh1.a h;
    public final th1.c i;

    @Inject
    public f(Context context, oh1.d dVar, th1.d dVar2, k kVar, Executor executor, uh1.a aVar, @WallTime vh1.a aVar2, @Monotonic vh1.a aVar3, th1.c cVar) {
        this.a = context;
        this.b = dVar;
        this.c = dVar2;
        this.d = kVar;
        this.e = executor;
        this.f = aVar;
        this.g = aVar2;
        this.h = aVar3;
        this.i = cVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a(final nh1.j jVar, int i) {
        com.google.android.datatransport.runtime.backends.a aVarA;
        oh1.k kVar = this.b.get(jVar.a);
        new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, 0L);
        final long j = 0;
        while (true) {
            o oVar = new o(this, jVar, 2);
            uh1.a aVar = this.f;
            if (!((Boolean) aVar.f(oVar)).booleanValue()) {
                final nh1.j jVar2 = jVar;
                aVar.f(new uh1.a.InterfaceC0132a() { // from class: sh1.e
                    @Override // uh1.a.InterfaceC0132a
                    public final Object execute() {
                        f fVar = this.a;
                        fVar.c.w(fVar.g.c() + j, jVar2);
                        return null;
                    }
                });
                return;
            }
            final Iterable iterable = (Iterable) aVar.f(new uh1.a.InterfaceC0132a() { // from class: sh1.c
                @Override // uh1.a.InterfaceC0132a
                public final Object execute() {
                    return this.a.c.R(jVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (kVar == null) {
                qh1.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", jVar);
                aVarA = new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((th1.g) it.next()).a());
                }
                if (jVar.c() != null) {
                    th1.c cVar = this.i;
                    Objects.requireNonNull(cVar);
                    ph1.a aVar2 = (ph1.a) aVar.f(new com.aliexpress.module.cart.anc.engine.i(cVar));
                    nh1.h.a aVar3 = new nh1.h.a();
                    aVar3.f = new HashMap();
                    aVar3.d = Long.valueOf(this.g.c());
                    aVar3.e = Long.valueOf(this.h.c());
                    aVar3.a = "GDT_CLIENT_METRICS";
                    kh1.b bVar = new kh1.b("proto");
                    aVar2.getClass();
                    com.google.firebase.encoders.proto.f fVar = p.a;
                    fVar.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        fVar.a(aVar2, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    aVar3.c = new l(bVar, byteArrayOutputStream.toByteArray());
                    arrayList.add(kVar.b(aVar3.b()));
                }
                aVarA = kVar.a(new oh1.a(arrayList, jVar.b));
            }
            BackendResponse.Status status = BackendResponse.Status.TRANSIENT_ERROR;
            BackendResponse.Status status2 = aVarA.a;
            if (status2 == status) {
                final nh1.j jVar3 = jVar;
                aVar.f(new uh1.a.InterfaceC0132a() { // from class: sh1.d
                    @Override // uh1.a.InterfaceC0132a
                    public final Object execute() {
                        f fVar2 = this.a;
                        th1.d dVar = fVar2.c;
                        dVar.H(iterable);
                        dVar.w(fVar2.g.c() + j, jVar3);
                        return null;
                    }
                });
                this.d.b(jVar3, i + 1, true);
                return;
            }
            nh1.j jVar4 = jVar;
            aVar.f(new com.aliexpress.module.cart.anc.engine.o(this, iterable));
            if (status2 == BackendResponse.Status.OK) {
                long jMax = Math.max(j, aVarA.b);
                if (jVar4.c() != null) {
                    aVar.f(new com.aliexpress.module.placeorder.service.internal.viewCache.e(this));
                }
                j = jMax;
            } else if (status2 == BackendResponse.Status.INVALID_PAYLOAD) {
                HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strG = ((th1.g) it2.next()).a().g();
                    if (map.containsKey(strG)) {
                        map.put(strG, Integer.valueOf(((Integer) map.get(strG)).intValue() + 1));
                    } else {
                        map.put(strG, 1);
                    }
                }
                aVar.f(new com.google.firebase.messaging.e(this, map));
            }
            jVar = jVar4;
        }
    }
}
