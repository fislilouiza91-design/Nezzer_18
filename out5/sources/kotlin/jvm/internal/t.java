package kotlin.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.y;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.4")
public final class t implements kotlin.reflect.p {

    @NotNull
    public final kotlin.reflect.f a;

    @NotNull
    public final List<kotlin.reflect.r> b;

    @Nullable
    public final kotlin.reflect.p c;
    public final int d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public t() {
        throw null;
    }

    @SinceKotlin(version = "1.6")
    public t(@NotNull kotlin.reflect.f classifier, @NotNull List<kotlin.reflect.r> arguments, @Nullable kotlin.reflect.p pVar, int i) {
        i.f(classifier, "classifier");
        i.f(arguments, "arguments");
        this.a = classifier;
        this.b = arguments;
        this.c = pVar;
        this.d = i;
    }

    @Override // kotlin.reflect.p
    @NotNull
    public final kotlin.reflect.f a() {
        return this.a;
    }

    @Override // kotlin.reflect.p
    @NotNull
    public final List<kotlin.reflect.r> b() {
        return this.b;
    }

    @Override // kotlin.reflect.p
    public final boolean c() {
        return (this.d & 1) != 0;
    }

    public final String e(boolean z) {
        String name;
        kotlin.reflect.f fVar = this.a;
        kotlin.reflect.d dVar = fVar instanceof kotlin.reflect.d ? (kotlin.reflect.d) fVar : null;
        Class clsB = dVar != null ? jv1.a.b(dVar) : null;
        if (clsB == null) {
            name = fVar.toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsB.isArray()) {
            if (clsB.equals(boolean[].class)) {
                name = "kotlin.BooleanArray";
            } else if (clsB.equals(char[].class)) {
                name = "kotlin.CharArray";
            } else if (clsB.equals(byte[].class)) {
                name = "kotlin.ByteArray";
            } else if (clsB.equals(short[].class)) {
                name = "kotlin.ShortArray";
            } else if (clsB.equals(int[].class)) {
                name = "kotlin.IntArray";
            } else if (clsB.equals(float[].class)) {
                name = "kotlin.FloatArray";
            } else if (clsB.equals(long[].class)) {
                name = "kotlin.LongArray";
            } else {
                name = clsB.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
            }
        } else if (z && clsB.isPrimitive()) {
            i.d(fVar, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = jv1.a.c((kotlin.reflect.d) fVar).getName();
        } else {
            name = clsB.getName();
        }
        List<kotlin.reflect.r> list = this.b;
        String strA = com.aliexpress.framework.base.a.a(name, list.isEmpty() ? "" : y.N(list, ", ", "<", ">", new kv1.l() { // from class: kotlin.jvm.internal.s
            @Override // kv1.l
            public final Object invoke(Object obj) {
                kotlin.reflect.r it = (kotlin.reflect.r) obj;
                i.f(it, "it");
                this.a.getClass();
                KVariance kVariance = it.a;
                if (kVariance == null) {
                    return "*";
                }
                String strValueOf = String.valueOf(it.b);
                int i = t.a.a[kVariance.ordinal()];
                if (i == 1) {
                    return strValueOf;
                }
                if (i == 2) {
                    return "in ".concat(strValueOf);
                }
                if (i == 3) {
                    return "out ".concat(strValueOf);
                }
                throw new NoWhenBranchMatchedException();
            }
        }, 24), c() ? "?" : "");
        kotlin.reflect.p pVar = this.c;
        if (!(pVar instanceof t)) {
            return strA;
        }
        String strE = ((t) pVar).e(true);
        if (i.a(strE, strA)) {
            return strA;
        }
        if (i.a(strE, strA + '?')) {
            return strA + '!';
        }
        return "(" + strA + ".." + strE + ')';
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (i.a(this.a, tVar.a)) {
            return i.a(this.b, tVar.b) && i.a(this.c, tVar.c) && this.d == tVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b) + this.d;
    }

    @NotNull
    public final String toString() {
        return e(false) + " (Kotlin reflection is not available)";
    }
}
