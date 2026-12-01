package dw1;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u0 implements kv1.l {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        boolean z;
        boolean z2;
        boolean zIsEmpty;
        kotlin.reflect.jvm.internal.impl.name.c cVarC;
        Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k1.a.C0067a function = (k1.a.C0067a) obj;
                kotlin.jvm.internal.i.f(function, "$this$function");
                h hVar = c1.b;
                String str = (String) obj2;
                function.a(str, hVar);
                function.a(str, hVar);
                function.b(str, hVar);
                return kotlin.l.a;
            case 1:
                cw1.q m = (cw1.q) obj;
                kotlin.jvm.internal.i.f(m, "m");
                if (((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.a) obj2).b.invoke(m).booleanValue()) {
                    if (m.f().a.isInterface()) {
                        String strB = m.getName().b();
                        int iHashCode = strB.hashCode();
                        if (iHashCode != -1776922004) {
                            if (iHashCode != -1295482945) {
                                if (iHashCode == 147696667 && strB.equals("hashCode")) {
                                    zIsEmpty = ((ArrayList) m.e()).isEmpty();
                                }
                            } else if (strB.equals("equals")) {
                                cw1.z zVar = (cw1.z) kotlin.collections.y.b0(m.e());
                                cw1.w type = zVar != null ? zVar.getType() : null;
                                cw1.j jVar = type instanceof cw1.j ? (cw1.j) type : null;
                                if (jVar != null) {
                                    cw1.i iVarA = jVar.a();
                                    if ((iVarA instanceof cw1.g) && (cVarC = ((cw1.g) iVarA).c()) != null && kotlin.jvm.internal.i.a(cVarC.a.a, "java.lang.Object")) {
                                        zIsEmpty = true;
                                    }
                                }
                            }
                            zIsEmpty = false;
                        } else if (strB.equals("toString")) {
                            zIsEmpty = ((ArrayList) m.e()).isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if (zIsEmpty) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    z = z2 ? false : true;
                }
                return Boolean.valueOf(z);
            default:
                kotlin.reflect.jvm.internal.impl.types.e1 it = (kotlin.reflect.jvm.internal.impl.types.e1) obj;
                kotlin.jvm.internal.i.f(it, "it");
                ((kotlin.reflect.jvm.internal.impl.types.h) obj2).getClass();
                kotlin.reflect.jvm.internal.impl.types.h hVar2 = it instanceof kotlin.reflect.jvm.internal.impl.types.h ? (kotlin.reflect.jvm.internal.impl.types.h) it : null;
                if (hVar2 != null) {
                    supertypes = kotlin.collections.y.V(hVar2.b.invoke().a, hVar2.g(false));
                } else {
                    supertypes = it.getSupertypes();
                    kotlin.jvm.internal.i.e(supertypes, "getSupertypes(...)");
                }
                return supertypes;
        }
    }
}
