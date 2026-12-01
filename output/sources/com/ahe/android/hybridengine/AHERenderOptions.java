package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHERenderOptions {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AHERenderOptions f6921l = new a().a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AHERenderOptions f6922m = new a().h(2).i(8).a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AHERenderOptions f6923n = new a().h(5).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f6926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public Object f6927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<String, String> f6933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x4.c f6934k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHERenderType {
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r0 f6937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f6938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f6940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6941g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Map<String, String> f6944j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6935a = o6.d.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6936b = o6.d.e();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6942h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6943i = 8;

        public final AHERenderOptions a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1431959714")) {
                return (AHERenderOptions) iSurgeon.surgeon$dispatch("1431959714", new Object[]{this});
            }
            AHERenderOptions aHERenderOptions = new AHERenderOptions();
            aHERenderOptions.f6924a = this.f6935a;
            aHERenderOptions.f6925b = this.f6936b;
            aHERenderOptions.f6926c = this.f6937c;
            aHERenderOptions.f6927d = this.f6938d;
            aHERenderOptions.f6928e = this.f6939e;
            aHERenderOptions.f6929f = this.f6940f;
            aHERenderOptions.f6931h = this.f6942h;
            aHERenderOptions.f6932i = this.f6943i;
            aHERenderOptions.f6930g = this.f6941g;
            aHERenderOptions.f6933j = this.f6944j;
            return aHERenderOptions;
        }

        public final a b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1897064236")) {
                return (a) iSurgeon.surgeon$dispatch("-1897064236", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f6942h = i12;
            return this;
        }

        public final a c(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1596710842")) {
                return (a) iSurgeon.surgeon$dispatch("1596710842", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f6936b = i12;
            return this;
        }

        public final a d(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1182377964")) {
                return (a) iSurgeon.surgeon$dispatch("1182377964", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f6940f = z12;
            return this;
        }

        public final a e(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1424798352")) {
                return (a) iSurgeon.surgeon$dispatch("1424798352", new Object[]{this, Boolean.valueOf(z12)});
            }
            this.f6939e = z12;
            return this;
        }

        public final a f(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "266807958")) {
                return (a) iSurgeon.surgeon$dispatch("266807958", new Object[]{this, obj});
            }
            this.f6938d = obj;
            return this;
        }

        public final a g(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1388732786")) {
                return (a) iSurgeon.surgeon$dispatch("-1388732786", new Object[]{this, map});
            }
            this.f6944j = map;
            return this;
        }

        public final a h(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1078753181")) {
                return (a) iSurgeon.surgeon$dispatch("1078753181", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f6941g = i12;
            return this;
        }

        public final a i(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1296776989")) {
                return (a) iSurgeon.surgeon$dispatch("-1296776989", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f6943i = i12;
            return this;
        }

        public final a j(r0 r0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1385964842")) {
                return (a) iSurgeon.surgeon$dispatch("1385964842", new Object[]{this, r0Var});
            }
            this.f6937c = r0Var;
            return this;
        }

        public final a k(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "649209793")) {
                return (a) iSurgeon.surgeon$dispatch("649209793", new Object[]{this, Integer.valueOf(i12)});
            }
            this.f6935a = i12;
            return this;
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-104553061") ? ((Integer) iSurgeon.surgeon$dispatch("-104553061", new Object[]{this})).intValue() : this.f6931h;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717741217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-717741217", new Object[]{this})).intValue();
        }
        int i12 = this.f6925b;
        return i12 == 0 ? o6.d.e() : i12;
    }

    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522260933") ? iSurgeon.surgeon$dispatch("-1522260933", new Object[]{this}) : this.f6927d;
    }

    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "982319503") ? (Map) iSurgeon.surgeon$dispatch("982319503", new Object[]{this}) : this.f6933j;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674318485")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1674318485", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-364925903") ? ((Integer) iSurgeon.surgeon$dispatch("-364925903", new Object[]{this})).intValue() : this.f6930g;
    }

    public final x4.c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399542606") ? (x4.c) iSurgeon.surgeon$dispatch("-1399542606", new Object[]{this}) : this.f6934k;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1336285484") ? ((Integer) iSurgeon.surgeon$dispatch("1336285484", new Object[]{this})).intValue() : this.f6932i;
    }

    public final r0 i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589066833") ? (r0) iSurgeon.surgeon$dispatch("589066833", new Object[]{this}) : this.f6926c;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669060274")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1669060274", new Object[]{this})).intValue();
        }
        int i12 = this.f6924a;
        return i12 == 0 ? o6.d.f() : i12;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1666271911") ? ((Boolean) iSurgeon.surgeon$dispatch("1666271911", new Object[]{this})).booleanValue() : this.f6929f;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1213816317") ? ((Boolean) iSurgeon.surgeon$dispatch("-1213816317", new Object[]{this})).booleanValue() : this.f6928e;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030516898")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1030516898", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604271947")) {
            iSurgeon.surgeon$dispatch("604271947", new Object[]{this, Boolean.TRUE});
        } else {
            this.f6929f = true;
        }
    }

    public final void o(x4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130066518")) {
            iSurgeon.surgeon$dispatch("2130066518", new Object[]{this, cVar});
        } else {
            this.f6934k = cVar;
        }
    }
}
