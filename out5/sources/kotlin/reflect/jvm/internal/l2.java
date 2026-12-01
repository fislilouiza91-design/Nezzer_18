package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l2 implements kv1.a {
    public final o2 a;
    public final kv1.a b;

    public l2(o2 o2Var, kv1.a aVar) {
        this.a = o2Var;
        this.b = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.r rVar;
        o2 o2Var = this.a;
        List<kotlin.reflect.jvm.internal.impl.types.i1> listD0 = o2Var.a.D0();
        if (listD0.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        kotlin.e eVarA = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new m2(o2Var));
        List<kotlin.reflect.jvm.internal.impl.types.i1> list = listD0;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            kotlin.reflect.jvm.internal.impl.types.i1 i1Var = (kotlin.reflect.jvm.internal.impl.types.i1) obj;
            if (i1Var.a()) {
                rVar = kotlin.reflect.r.c;
            } else {
                kotlin.reflect.jvm.internal.impl.types.e0 type = i1Var.getType();
                kotlin.jvm.internal.i.e(type, "getType(...)");
                o2 o2Var2 = new o2(type, this.b != null ? new n2(o2Var, i, eVarA) : null);
                int i3 = o2.a.a[i1Var.b().ordinal()];
                if (i3 == 1) {
                    rVar = new kotlin.reflect.r(KVariance.INVARIANT, o2Var2);
                } else if (i3 == 2) {
                    rVar = new kotlin.reflect.r(KVariance.IN, o2Var2);
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    rVar = new kotlin.reflect.r(KVariance.OUT, o2Var2);
                }
            }
            arrayList.add(rVar);
            i = i2;
        }
        return arrayList;
    }
}
