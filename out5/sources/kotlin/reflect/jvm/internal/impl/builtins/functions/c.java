package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends nw1.f {
    @Override // nw1.f
    @NotNull
    public final List<t> h() {
        tv1.a aVar = this.b;
        i.d(aVar, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        b bVar = (b) aVar;
        e.a aVar2 = e.a.c;
        e eVar = bVar.g;
        if (i.a(eVar, aVar2)) {
            return q.b(d.a.a(bVar, false));
        }
        return i.a(eVar, e.d.c) ? q.b(d.a.a(bVar, true)) : EmptyList.INSTANCE;
    }
}
