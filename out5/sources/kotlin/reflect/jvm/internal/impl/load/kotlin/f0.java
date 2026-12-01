package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 {

    @JvmField
    @NotNull
    public static final f0 k = new f0(false, false, false, false, false, new f0(false, false, false, false, false, null, false, null, null, 1023), false, null, null, 988);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    @Nullable
    public final f0 f;
    public final boolean g;

    @Nullable
    public final f0 h;

    @Nullable
    public final f0 i;
    public final boolean j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public f0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, f0 f0Var, boolean z6, f0 f0Var2, f0 f0Var3, int i) {
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        z3 = (i & 4) != 0 ? false : z3;
        z4 = (i & 8) != 0 ? false : z4;
        z5 = (i & 16) != 0 ? false : z5;
        f0Var = (i & 32) != 0 ? null : f0Var;
        z6 = (i & 64) != 0 ? true : z6;
        f0Var2 = (i & 128) != 0 ? f0Var : f0Var2;
        f0Var3 = (i & 256) != 0 ? f0Var : f0Var3;
        boolean z7 = (i & 512) == 0;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = f0Var;
        this.g = z6;
        this.h = f0Var2;
        this.i = f0Var3;
        this.j = z7;
    }
}
