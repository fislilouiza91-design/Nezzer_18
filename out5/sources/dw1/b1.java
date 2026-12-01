package dw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ b1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z = false;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                function.b((String) obj2, c1.b);
                return kotlin.l.a;
            case 1:
                kotlin.reflect.jvm.internal.impl.types.checker.f it = (kotlin.reflect.jvm.internal.impl.types.checker.f) obj;
                kotlin.jvm.internal.i.f(it, "it");
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m) obj2;
                return new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v(mVar.j, mVar, mVar.h, mVar.i != null, mVar.q);
            default:
                kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner = (kotlin.reflect.jvm.internal.impl.types.checker.f) obj;
                kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                kotlin.reflect.jvm.internal.impl.types.d0 d0Var = (kotlin.reflect.jvm.internal.impl.types.d0) obj2;
                d0Var.getClass();
                kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
                LinkedHashSet<kotlin.reflect.jvm.internal.impl.types.e0> linkedHashSet = d0Var.b;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(linkedHashSet));
                Iterator<T> it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((kotlin.reflect.jvm.internal.impl.types.e0) it2.next()).H0(kotlinTypeRefiner));
                    z = true;
                }
                kotlin.reflect.jvm.internal.impl.types.d0 d0Var2 = null;
                if (z) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0Var = d0Var.a;
                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarH0 = e0Var != null ? e0Var.H0(kotlinTypeRefiner) : null;
                    kotlin.reflect.jvm.internal.impl.types.d0 d0Var3 = new kotlin.reflect.jvm.internal.impl.types.d0(new kotlin.reflect.jvm.internal.impl.types.d0(arrayList).b);
                    d0Var3.a = e0VarH0;
                    d0Var2 = d0Var3;
                }
                if (d0Var2 != null) {
                    d0Var = d0Var2;
                }
                return d0Var.d();
        }
    }
}
