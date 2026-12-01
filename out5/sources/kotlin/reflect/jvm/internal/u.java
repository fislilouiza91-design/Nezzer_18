package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ u(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return (kotlin.reflect.jvm.internal.impl.descriptors.q0) this.b;
            case 1:
                EmptyList emptyListO = ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w) this.b).g.o();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(emptyListO));
                Iterator<E> it = emptyListO.iterator();
                while (it.hasNext()) {
                    arrayList.add(((cw1.t) it.next()).c());
                }
                return arrayList;
            case 2:
                kv1.a<? extends List<? extends kotlin.reflect.jvm.internal.impl.types.s1>> aVar = ((kotlin.reflect.jvm.internal.impl.types.checker.k) this.b).b;
                if (aVar != null) {
                    return aVar.invoke();
                }
                return null;
            default:
                return PrimitiveType.typeFqName_delegate$lambda$0((PrimitiveType) this.b);
        }
    }
}
