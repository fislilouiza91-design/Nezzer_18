package kotlin.reflect;

import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.o2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public final class r {

    @JvmField
    @NotNull
    public static final r c = new r(null, null);

    @Nullable
    public final KVariance a;

    @Nullable
    public final o2 b;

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

    public r(@Nullable KVariance kVariance, @Nullable o2 o2Var) {
        String str;
        this.a = kVariance;
        this.b = o2Var;
        if ((kVariance == null) == (o2Var == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.a == rVar.a && kotlin.jvm.internal.i.a(this.b, rVar.b);
    }

    public final int hashCode() {
        KVariance kVariance = this.a;
        int iHashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        o2 o2Var = this.b;
        return iHashCode + (o2Var != null ? o2Var.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        KVariance kVariance = this.a;
        int i = kVariance == null ? -1 : a.a[kVariance.ordinal()];
        if (i == -1) {
            return "*";
        }
        o2 o2Var = this.b;
        if (i == 1) {
            return String.valueOf(o2Var);
        }
        if (i == 2) {
            return "in " + o2Var;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + o2Var;
    }
}
