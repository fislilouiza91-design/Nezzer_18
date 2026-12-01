package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.KParameter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ s(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, kotlin.e] */
    @Override // kv1.a
    public final Object invoke() {
        int iJ;
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                y yVar = (y) obj;
                List<KParameter> parameters = yVar.getParameters();
                int size = (yVar.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) yVar.f.getValue()).booleanValue()) {
                    iJ = 0;
                    for (KParameter kParameter : parameters) {
                        iJ += kParameter.getKind() == KParameter.Kind.VALUE ? yVar.j(kParameter) : 0;
                    }
                } else {
                    List<KParameter> list = parameters;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        iJ = 0;
                    } else {
                        Iterator<T> it = list.iterator();
                        iJ = 0;
                        while (it.hasNext()) {
                            if (((KParameter) it.next()).getKind() == KParameter.Kind.VALUE && (iJ = iJ + 1) < 0) {
                                kotlin.collections.r.k();
                                throw null;
                            }
                        }
                    }
                }
                int i = (iJ + 31) / 32;
                Object[] objArr = new Object[size + i + 1];
                for (KParameter kParameter2 : parameters) {
                    if (kParameter2.isOptional()) {
                        kotlin.reflect.p type = kParameter2.getType();
                        kotlin.reflect.jvm.internal.impl.name.c cVar = z2.a;
                        kotlin.jvm.internal.i.f(type, "<this>");
                        o2 o2Var = type instanceof o2 ? (o2) type : null;
                        if (o2Var == null || (e0Var = o2Var.a) == null || !iw1.i.c(e0Var)) {
                            int index = kParameter2.getIndex();
                            kotlin.reflect.p type2 = kParameter2.getType();
                            kotlin.jvm.internal.i.f(type2, "<this>");
                            Type typeD = ((o2) type2).d();
                            if (typeD == null && (!(type2 instanceof kotlin.jvm.internal.j) || (typeD = ((kotlin.jvm.internal.j) type2).d()) == null)) {
                                typeD = kotlin.reflect.t.b(type2, false);
                            }
                            objArr[index] = z2.e(typeD);
                        }
                    }
                    if (kParameter2.isVararg()) {
                        objArr[kParameter2.getIndex()] = y.e(kParameter2.getType());
                    }
                }
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[size + i2] = 0;
                }
                return objArr;
            case 1:
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v vVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v) obj;
                return kotlin.collections.o0.c(vVar.a(), vVar.c());
            default:
                qv1.l lVar = (qv1.l) obj;
                return Arrays.asList(lVar.l().c0(qv1.n.l), lVar.l().c0(qv1.n.n), lVar.l().c0(qv1.n.o), lVar.l().c0(qv1.n.m));
        }
    }
}
