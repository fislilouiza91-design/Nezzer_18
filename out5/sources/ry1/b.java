package ry1;

import com.taobao.metrickit.model.IDomainStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    public static final ry1.a[] a = {new a(2, 500, true, "+"), new C0154b(2, 500, true, "-"), new e(2, 1000, true, "*"), new f(2, 1000, true, "/"), new g(2, 10000, false, IDomainStorage.SEPARATOR), new h(2, 1000, true, "%"), new c(1, 5000, false, "-"), new d(1, 5000, false, "+")};

    public static class a extends ry1.a {
        @Override // ry1.a
        public final double a(double... dArr) {
            return dArr[0] + dArr[1];
        }
    }

    /* JADX INFO: renamed from: ry1.b$b, reason: collision with other inner class name */
    public static class C0154b extends ry1.a {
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
            double d = dArr[1];
            if (d != 0.0d) {
                return dArr[0] / d;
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
            double d = dArr[1];
            if (d != 0.0d) {
                return dArr[0] % d;
            }
            throw new ArithmeticException("Division by zero!");
        }
    }

    public static ry1.a a(char c2, int i) {
        ry1.a[] aVarArr = a;
        if (c2 == '%') {
            return aVarArr[5];
        }
        if (c2 == '-') {
            return i != 1 ? aVarArr[1] : aVarArr[6];
        }
        if (c2 == '/') {
            return aVarArr[3];
        }
        if (c2 == '^') {
            return aVarArr[4];
        }
        if (c2 == '*') {
            return aVarArr[2];
        }
        if (c2 != '+') {
            return null;
        }
        return i != 1 ? aVarArr[0] : aVarArr[7];
    }
}
