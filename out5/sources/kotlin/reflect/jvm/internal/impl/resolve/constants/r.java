package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends g<a> {

    public static abstract class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.r$a$a, reason: collision with other inner class name */
        public static final class C0107a extends a {

            @NotNull
            public final e0 a;

            public C0107a(@NotNull e0 e0Var) {
                this.a = e0Var;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0107a) && kotlin.jvm.internal.i.a(this.a, ((C0107a) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "LocalClass(type=" + this.a + ')';
            }
        }

        public static final class b extends a {

            @NotNull
            public final f a;

            public b(@NotNull f fVar) {
                this.a = fVar;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a);
            }

            public final int hashCode() {
                return this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "NormalClass(value=" + this.a + ')';
            }
        }
    }

    public r(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, int i) {
        super(new a.b(new f(bVar, i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final e0 a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z module) {
        e0 e0VarC;
        kotlin.jvm.internal.i.f(module, "module");
        c1.b.getClass();
        c1 c1Var = c1.c;
        qv1.l lVarJ = module.j();
        lVarJ.getClass();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarJ = lVarJ.j(qv1.n.a.Q.g());
        T t = this.a;
        a aVar = (a) t;
        if (aVar instanceof a.C0107a) {
            e0VarC = ((a.C0107a) t).a;
        } else {
            if (!(aVar instanceof a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            f fVar = ((a.b) t).a;
            kotlin.reflect.jvm.internal.impl.name.b bVar = fVar.a;
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = FindClassInModuleKt.a(module, bVar);
            int i = fVar.b;
            if (dVarA == null) {
                e0VarC = qw1.i.c(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, bVar.toString(), String.valueOf(i));
            } else {
                n0 n0VarN = dVarA.n();
                kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
                s1 s1VarL = sw1.c.l(n0VarN);
                for (int i2 = 0; i2 < i; i2++) {
                    s1VarL = module.j().i(Variance.INVARIANT, s1VarL);
                }
                e0VarC = s1VarL;
            }
        }
        return h0.b(c1Var, dVarJ, kotlin.collections.q.b(new k1(e0VarC)));
    }
}
