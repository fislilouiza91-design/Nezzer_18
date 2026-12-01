package az1;

import java.io.IOException;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends xy1.a {
    public final /* synthetic */ d.c e;
    public final /* synthetic */ s f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, d.c cVar, s sVar) {
        super(str, true);
        this.e = cVar;
        this.f = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, az1.s] */
    @Override // xy1.a
    public final long a() {
        int i;
        T t;
        d.c cVar = this.e;
        s sVar = this.f;
        cVar.getClass();
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        synchronized (d.this.w) {
            synchronized (d.this) {
                try {
                    s sVar2 = d.this.q;
                    ?? sVar3 = new s();
                    sVar3.b(sVar2);
                    sVar3.b(sVar);
                    kotlin.l lVar = kotlin.l.a;
                    ref$ObjectRef2.element = sVar3;
                    long jA = ((long) sVar3.a()) - ((long) sVar2.a());
                    ref$LongRef.element = jA;
                    if (jA == 0 || d.this.b.isEmpty()) {
                        t = 0;
                    } else {
                        Object[] array = d.this.b.values().toArray(new o[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        t = (o[]) array;
                    }
                    ref$ObjectRef.element = t;
                    d dVar = d.this;
                    s sVar4 = (s) ref$ObjectRef2.element;
                    dVar.getClass();
                    kotlin.jvm.internal.i.f(sVar4, "<set-?>");
                    dVar.q = sVar4;
                    d.this.j.c(new e(d.this.c + " onSettings", cVar, ref$ObjectRef2), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                d.this.w.f((s) ref$ObjectRef2.element);
            } catch (IOException e) {
                d.this.h(e);
            }
            kotlin.l lVar2 = kotlin.l.a;
        }
        o[] oVarArr = (o[]) ref$ObjectRef.element;
        if (oVarArr == null) {
            return -1L;
        }
        for (o oVar : oVarArr) {
            synchronized (oVar) {
                long j = ref$LongRef.element;
                oVar.d += j;
                if (j > 0) {
                    oVar.notifyAll();
                }
                kotlin.l lVar3 = kotlin.l.a;
            }
        }
        return -1L;
    }
}
