package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends b {
    public final tv1.d0 c;
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> d;
    public final Collection<e0> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull tv1.d0 d0Var, @NotNull List list, @NotNull Collection collection, @NotNull LockBasedStorageManager lockBasedStorageManager) {
        super((kotlin.reflect.jvm.internal.impl.storage.n) lockBasedStorageManager);
        if (list == null) {
            m(1);
            throw null;
        }
        if (collection == null) {
            m(2);
            throw null;
        }
        if (lockBasedStorageManager == null) {
            m(3);
            throw null;
        }
        this.c = d0Var;
        this.d = Collections.unmodifiableList(new ArrayList(list));
        this.e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void m(int i) {
        String str = (i == 4 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6 || i == 7) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i == 4) {
            objArr[1] = "getParameters";
        } else if (i == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final boolean c() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.h
    @NotNull
    public final Collection<e0> e() {
        Collection<e0> collection = this.e;
        if (collection != null) {
            return collection;
        }
        m(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> getParameters() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = this.d;
        if (list != null) {
            return list;
        }
        m(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.h
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.x0 h() {
        return kotlin.reflect.jvm.internal.impl.descriptors.x0.a.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.b
    @NotNull
    /* JADX INFO: renamed from: n */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d b() {
        tv1.d0 d0Var = this.c;
        if (d0Var != null) {
            return d0Var;
        }
        m(5);
        throw null;
    }

    public final String toString() {
        return iw1.h.g(this.c).a;
    }
}
