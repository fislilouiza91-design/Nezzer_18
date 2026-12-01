package kotlin.reflect.jvm.internal;

import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c2 implements kv1.a {
    public final e2 a;

    public c2(e2 e2Var) {
        this.a = e2Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    @Override // kv1.a
    public final Object invoke() {
        tv1.w wVarP0;
        boolean zS;
        Class<?> enclosingClass;
        kotlin.reflect.jvm.internal.impl.name.b bVar = x2.a;
        e2 e2Var = this.a;
        n nVarB = x2.b(e2Var.i());
        if (nVarB instanceof n.c) {
            n.c cVar = (n.c) nVarB;
            kotlin.reflect.jvm.internal.impl.protobuf.e eVar = hw1.g.a;
            ProtoBuf$Property protoBuf$Property = cVar.b;
            boolean z = true;
            hw1.d.a aVarB = hw1.g.b(protoBuf$Property, cVar.d, cVar.e, true);
            if (aVarB != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var = cVar.a;
                if (n0Var == null) {
                    kotlin.reflect.jvm.internal.impl.load.java.k.a(0);
                    throw null;
                }
                if (n0Var.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = n0Var.d();
                    if (iVarD == null) {
                        kotlin.reflect.jvm.internal.impl.load.java.k.a(1);
                        throw null;
                    }
                    if (iw1.h.l(iVarD)) {
                        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = iVarD.d();
                        if (iw1.h.n(iVarD2, ClassKind.CLASS) || iw1.h.n(iVarD2, ClassKind.ENUM_CLASS)) {
                            LinkedHashSet linkedHashSet = qv1.d.a;
                            if (qv1.e.a((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD)) {
                                if (iw1.h.l(n0Var.d())) {
                                    wVarP0 = n0Var.p0();
                                    if (wVarP0 == null && wVarP0.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a)) {
                                        zS = true;
                                    } else {
                                        zS = n0Var.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a);
                                    }
                                    if (!zS) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        } else if (iw1.h.l(n0Var.d())) {
                            z = false;
                        } else {
                            wVarP0 = n0Var.p0();
                            if (wVarP0 == null) {
                                zS = n0Var.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a);
                            } else {
                                zS = n0Var.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a);
                            }
                            if (!zS) {
                                z = false;
                            }
                        }
                    } else if (iw1.h.l(n0Var.d())) {
                        z = false;
                    } else {
                        wVarP0 = n0Var.p0();
                        if (wVarP0 == null) {
                            zS = n0Var.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a);
                        } else {
                            zS = n0Var.getAnnotations().S(kotlin.reflect.jvm.internal.impl.load.java.z.a);
                        }
                        if (!zS) {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                KDeclarationContainerImpl kDeclarationContainerImpl = e2Var.g;
                if (z || hw1.g.d(protoBuf$Property)) {
                    enclosingClass = kDeclarationContainerImpl.getJClass().getEnclosingClass();
                } else {
                    kotlin.reflect.jvm.internal.impl.descriptors.i iVarD3 = n0Var.d();
                    enclosingClass = iVarD3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? z2.k((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD3) : kDeclarationContainerImpl.getJClass();
                }
                if (enclosingClass != null) {
                    try {
                        return enclosingClass.getDeclaredField(aVarB.a);
                    } catch (NoSuchFieldException unused) {
                    }
                }
            }
        } else {
            if (nVarB instanceof n.a) {
                return ((n.a) nVarB).a;
            }
            if (!(nVarB instanceof n.b) && !(nVarB instanceof n.d)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }
}
