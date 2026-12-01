package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.KParameter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ t(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        boolean z;
        switch (this.a) {
            case 0:
                List<KParameter> parameters = ((y) this.b).getParameters();
                if ((parameters instanceof Collection) && parameters.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        if (z2.h(((KParameter) it.next()).getType())) {
                            z = true;
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w wVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w) this.b;
                EmptyList<String> emptyListA = wVar.h.a.l.a(wVar.e.a.a);
                ArrayList arrayList = new ArrayList();
                for (String str : emptyListA) {
                    kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(lw1.d.c(str).a.replace('/', '.'));
                    kotlin.reflect.jvm.internal.impl.load.kotlin.v vVarA = kotlin.reflect.jvm.internal.impl.load.kotlin.u.a(wVar.h.a.c, new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f()), wVar.i);
                    Pair pair = vVarA != null ? new Pair(str, vVarA) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return kotlin.collections.i0.p(arrayList);
        }
    }
}
