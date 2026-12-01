package tv1;

import java.util.Collection;
import java.util.HashSet;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t implements kv1.a<Collection<kotlin.reflect.jvm.internal.impl.descriptors.i>> {
    public final /* synthetic */ v.a a;

    public t(v.a aVar) {
        this.a = aVar;
    }

    @Override // kv1.a
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.i> invoke() {
        v.a aVar = this.a;
        aVar.getClass();
        HashSet hashSet = new HashSet();
        for (kotlin.reflect.jvm.internal.impl.name.f fVar : aVar.e.i.invoke()) {
            NoLookupLocation noLookupLocation = NoLookupLocation.FOR_NON_TRACKED_SCOPE;
            hashSet.addAll(aVar.g(fVar, noLookupLocation));
            hashSet.addAll(aVar.b(fVar, noLookupLocation));
        }
        return hashSet;
    }
}
