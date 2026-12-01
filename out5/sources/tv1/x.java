package tv1;

import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements kv1.a<Collection<kotlin.reflect.jvm.internal.impl.descriptors.t>> {
    public final /* synthetic */ TypeSubstitutor a;
    public final /* synthetic */ z b;

    public x(z zVar, TypeSubstitutor typeSubstitutor) {
        this.b = zVar;
        this.a = typeSubstitutor;
    }

    @Override // kv1.a
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.t> invoke() {
        xw1.f fVar = new xw1.f();
        Iterator<? extends kotlin.reflect.jvm.internal.impl.descriptors.t> it = this.b.k().iterator();
        while (it.hasNext()) {
            fVar.add(it.next().b(this.a));
        }
        return fVar;
    }
}
