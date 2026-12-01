package ry1;

import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.metrickit.model.IDomainStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ry1.a[] f67747a = {new a(2, 500, true, "+"), new C0913b(2, 500, true, "-"), new e(2, 1000, true, "*"), new f(2, 1000, true, MMYYInputEditText.Separator), new g(2, 10000, false, IDomainStorage.SEPARATOR), new h(2, 1000, true, "%"), new c(1, 5000, false, "-"), new d(1, 5000, false, "+")};

    public static class a extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return dArr[0] + dArr[1];
        }
    }

    /* JADX INFO: renamed from: ry1.b$b, reason: collision with other inner class name */
    public static class C0913b extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return dArr[0] - dArr[1];
        }
    }

    public static class c extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return -dArr[0];
        }
    }

    public static class d extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return dArr[0];
        }
    }

    public static class e extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return dArr[0] * dArr[1];
        }
    }

    public static class f extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            double d12 = dArr[1];
            if (d12 != 0.0d) {
                return dArr[0] / d12;
            }
            throw new ArithmeticException("Division by zero!");
        }
    }

    public static class g extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return Math.pow(dArr[0], dArr[1]);
        }
    }

    public static class h extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            double d12 = dArr[1];
            if (d12 != 0.0d) {
                return dArr[0] % d12;
            }
            throw new ArithmeticException("Division by zero!");
        }
    }

    public static ry1.a a(char c12, int i12) {
        ry1.a[] aVarArr = f67747a;
        if (c12 == '%') {
            return aVarArr[5];
        }
        if (c12 == '-') {
            return i12 != 1 ? aVarArr[1] : aVarArr[6];
        }
        if (c12 == '/') {
            return aVarArr[3];
        }
        if (c12 == '^') {
            return aVarArr[4];
        }
        if (c12 == '*') {
            return aVarArr[2];
        }
        if (c12 != '+') {
            return null;
        }
        return i12 != 1 ? aVarArr[0] : aVarArr[7];
    }
}
