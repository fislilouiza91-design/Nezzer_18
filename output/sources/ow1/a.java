package ow1;

import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f65202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f65203b;

    public a(@NotNull e0 e0Var, @Nullable g gVar) {
        if (e0Var == null) {
            c(0);
            throw null;
        }
        this.f65202a = e0Var;
        this.f65203b = gVar == null ? this : gVar;
    }

    public static /* synthetic */ void c(int i12) {
        String str = (i12 == 1 || i12 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i12 == 1 || i12 == 2) ? 2 : 3];
        if (i12 == 1 || i12 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i12 == 1) {
            objArr[1] = "getType";
        } else if (i12 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i12 != 1 && i12 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ow1.g
    @NotNull
    public final e0 getType() {
        e0 e0Var = this.f65202a;
        if (e0Var != null) {
            return e0Var;
        }
        c(1);
        throw null;
    }
}
