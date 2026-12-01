package qy1;

import com.facebook.AuthenticationTokenClaims;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qy1.a[] f66939a = {new k("sin", 1), new p("cos", 1), new q("tan", 1), new r("cot", 1), new s("log", 1), new v("log1p", 1), new w("abs", 1), new a("acos", 1), new C0883b("asin", 1), new c("atan", 1), new d("cbrt", 1), new j("ceil", 1), new e("floor", 1), new f("sinh", 1), new g("sqrt", 1), new h("tanh", 1), new i("cosh", 1), new l("pow", 2), new m(AuthenticationTokenClaims.JSON_KEY_EXP, 1), new n("expm1", 1), new u("log10", 1), new t("log2", 1), new o("signum", 1)};

    public static class a extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.acos(dArr[0]);
        }
    }

    /* JADX INFO: renamed from: qy1.b$b, reason: collision with other inner class name */
    public static class C0883b extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.asin(dArr[0]);
        }
    }

    public static class c extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.atan(dArr[0]);
        }
    }

    public static class d extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.cbrt(dArr[0]);
        }
    }

    public static class e extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.floor(dArr[0]);
        }
    }

    public static class f extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.sinh(dArr[0]);
        }
    }

    public static class g extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.sqrt(dArr[0]);
        }
    }

    public static class h extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.tanh(dArr[0]);
        }
    }

    public static class i extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.cosh(dArr[0]);
        }
    }

    public static class j extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.ceil(dArr[0]);
        }
    }

    public static class k extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.sin(dArr[0]);
        }
    }

    public static class l extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.pow(dArr[0], dArr[1]);
        }
    }

    public static class m extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.exp(dArr[0]);
        }
    }

    public static class n extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.expm1(dArr[0]);
        }
    }

    public static class o extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            double d12 = dArr[0];
            if (d12 > 0.0d) {
                return 1.0d;
            }
            return d12 < 0.0d ? -1.0d : 0.0d;
        }
    }

    public static class p extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.cos(dArr[0]);
        }
    }

    public static class q extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.tan(dArr[0]);
        }
    }

    public static class r extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            if (Math.tan(dArr[0]) != 0.0d) {
                return 1.0d / Math.tan(dArr[0]);
            }
            throw new ArithmeticException("Division by zero in cotangent!");
        }
    }

    public static class s extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.log(dArr[0]);
        }
    }

    public static class t extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.log(dArr[0]) / Math.log(2.0d);
        }
    }

    public static class u extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.log10(dArr[0]);
        }
    }

    public static class v extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.log1p(dArr[0]);
        }
    }

    public static class w extends qy1.a {
        @Override // qy1.a
        public final double a(double... dArr) {
            return Math.abs(dArr[0]);
        }
    }

    public static qy1.a a(String str) {
        boolean zEquals = str.equals("sin");
        qy1.a[] aVarArr = f66939a;
        if (zEquals) {
            return aVarArr[0];
        }
        if (str.equals("cos")) {
            return aVarArr[1];
        }
        if (str.equals("tan")) {
            return aVarArr[2];
        }
        if (str.equals("cot")) {
            return aVarArr[3];
        }
        if (str.equals("asin")) {
            return aVarArr[8];
        }
        if (str.equals("acos")) {
            return aVarArr[7];
        }
        if (str.equals("atan")) {
            return aVarArr[9];
        }
        if (str.equals("sinh")) {
            return aVarArr[13];
        }
        if (str.equals("cosh")) {
            return aVarArr[16];
        }
        if (str.equals("tanh")) {
            return aVarArr[15];
        }
        if (str.equals("abs")) {
            return aVarArr[6];
        }
        if (str.equals("log")) {
            return aVarArr[4];
        }
        if (str.equals("log10")) {
            return aVarArr[20];
        }
        if (str.equals("log2")) {
            return aVarArr[21];
        }
        if (str.equals("log1p")) {
            return aVarArr[5];
        }
        if (str.equals("ceil")) {
            return aVarArr[11];
        }
        if (str.equals("floor")) {
            return aVarArr[12];
        }
        if (str.equals("sqrt")) {
            return aVarArr[14];
        }
        if (str.equals("cbrt")) {
            return aVarArr[10];
        }
        if (str.equals("pow")) {
            return aVarArr[17];
        }
        if (str.equals(AuthenticationTokenClaims.JSON_KEY_EXP)) {
            return aVarArr[18];
        }
        if (str.equals("expm1")) {
            return aVarArr[19];
        }
        if (str.equals("signum")) {
            return aVarArr[22];
        }
        return null;
    }
}
