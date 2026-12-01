package dw1;

import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ t0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        int i = 1;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                String str = (String) obj2;
                function.a(str, hVar);
                function.b(str, hVar);
                break;
            default:
                kotlin.reflect.jvm.internal.impl.types.h.a supertypes = (kotlin.reflect.jvm.internal.impl.types.h.a) obj;
                kotlin.jvm.internal.i.f(supertypes, "supertypes");
                kotlin.reflect.jvm.internal.impl.types.h hVar2 = (kotlin.reflect.jvm.internal.impl.types.h) obj2;
                kotlin.reflect.jvm.internal.impl.descriptors.x0 x0VarH = hVar2.h();
                u0 u0Var = new u0(hVar2, 2);
                v0 v0Var = new v0(hVar2, i);
                List list = supertypes.a;
                x0VarH.a(hVar2, list, u0Var, v0Var);
                if (list.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarF = hVar2.f();
                    List listB = e0VarF != null ? kotlin.collections.q.b(e0VarF) : null;
                    if (listB == null) {
                        listB = EmptyList.INSTANCE;
                    }
                    list = listB;
                }
                List<kotlin.reflect.jvm.internal.impl.types.e0> listI0 = list instanceof List ? (List) list : null;
                if (listI0 == null) {
                    listI0 = kotlin.collections.y.i0(list);
                }
                List<kotlin.reflect.jvm.internal.impl.types.e0> listK = hVar2.k(listI0);
                kotlin.jvm.internal.i.f(listK, "<set-?>");
                supertypes.b = listK;
                break;
        }
        return kotlin.l.a;
    }
}
