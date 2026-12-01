package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n0 extends xw1.b.AbstractC0162b<kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.l> {
    public final /* synthetic */ m a;
    public final /* synthetic */ Set<Object> b;
    public final /* synthetic */ kv1.l<nw1.j, Collection<Object>> c;

    public n0(m mVar, Set set, kv1.l lVar) {
        this.a = mVar;
        this.b = set;
        this.c = lVar;
    }

    @Override // xw1.b.d
    public final /* bridge */ /* synthetic */ Object a() {
        return kotlin.l.a;
    }

    @Override // xw1.b.d
    public final boolean c(Object obj) {
        kotlin.reflect.jvm.internal.impl.descriptors.d current = (kotlin.reflect.jvm.internal.impl.descriptors.d) obj;
        kotlin.jvm.internal.i.f(current, "current");
        if (current == this.a) {
            return true;
        }
        nw1.j jVarD0 = current.d0();
        kotlin.jvm.internal.i.e(jVarD0, "getStaticScope(...)");
        if (!(jVarD0 instanceof p0)) {
            return true;
        }
        this.b.addAll(this.c.invoke(jVarD0));
        return false;
    }
}
