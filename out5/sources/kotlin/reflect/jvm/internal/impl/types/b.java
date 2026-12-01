package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull LockBasedStorageManager lockBasedStorageManager) {
        super(lockBasedStorageManager);
        if (lockBasedStorageManager != null) {
        } else {
            m(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void m(int i) {
        String str = (i == 1 || i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i == 2) {
            objArr[0] = "classifier";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i == 3 || i == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i != 1) {
            if (i == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i != 3 && i != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.m
    public final boolean d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
        boolean z;
        if (fVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            kotlin.reflect.jvm.internal.impl.descriptors.d first = b();
            kotlin.jvm.internal.i.f(first, "first");
            if (!kotlin.jvm.internal.i.a(first.getName(), fVar.getName())) {
                z = false;
                break;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = first.d();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = fVar.d();
            while (true) {
                if (iVarD != null && iVarD2 != null) {
                    if (!(iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.z)) {
                        if (!(iVarD2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.z)) {
                            if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) {
                                if (!(iVarD2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) || !kotlin.jvm.internal.i.a(((kotlin.reflect.jvm.internal.impl.descriptors.d0) iVarD).c(), ((kotlin.reflect.jvm.internal.impl.descriptors.d0) iVarD2).c())) {
                                    break;
                                }
                            } else if (!(iVarD2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d0) && kotlin.jvm.internal.i.a(iVarD.getName(), iVarD2.getName())) {
                                iVarD = iVarD.d();
                                iVarD2 = iVarD2.d();
                            }
                        }
                        z = false;
                        break;
                    }
                    z = iVarD2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.z;
                    break;
                }
                z = true;
                break;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.h
    @Nullable
    public final e0 f() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = b();
        if (dVarB == null) {
            qv1.l.a(107);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
        if (qv1.l.b(dVarB, qv1.n.a.a) || qv1.l.b(dVarB, qv1.n.a.b)) {
            return null;
        }
        return j().e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.h
    @NotNull
    public final Collection<e0> g(boolean z) {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = b().d();
        if (!(iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                return list;
            }
            m(3);
            throw null;
        }
        xw1.f fVar = new xw1.f();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD;
        fVar.add(dVar.n());
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarE0 = dVar.e0();
        if (z && dVarE0 != null) {
            fVar.add(dVarE0.n());
        }
        return fVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final qv1.l j() {
        qv1.l lVarE = DescriptorUtilsKt.e(b());
        if (lVarE != null) {
            return lVarE;
        }
        m(1);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract kotlin.reflect.jvm.internal.impl.descriptors.d b();
}
