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
    public static final AHERenderOptions f4818l = new a().a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AHERenderOptions f4819m = new a().h(2).i(8).a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AHERenderOptions f4820n = new a().h(5).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f4823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public Object f4824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<String, String> f4830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x4.c f4831k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHERenderType {
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r0 f4834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f4835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4836e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4837f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4838g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Map<String, String> f4841j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4832a = o6.d.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4833b = o6.d.e();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4839h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4840i = 8;

        public final AHERenderOptions a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1431959714")) {
                return (AHERenderOptions) iSurgeon.surgeon$dispatch("1431959714", new Object[]{this});
            }
            AHERenderOptions aHERenderOptions = new AHERenderOptions();
            aHERenderOptions.f4821a = this.f4832a;
            aHERenderOptions.f4822b = this.f4833b;
            aHERenderOptions.f4823c = this.f4834c;
            aHERenderOptions.f4824d = this.f4835d;
            aHERenderOptions.f4825e = this.f4836e;
            aHERenderOptions.f4826f = this.f4837f;
            aHERenderOptions.f4828h = this.f4839h;
            aHERenderOptions.f4829i = this.f4840i;
            aHERenderOptions.f4827g = this.f4838g;
            aHERenderOptions.f4830j = this.f4841j;
            return aHERenderOptions;
        }

        public final a b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1897064236")) {
                return (a) iSurgeon.surgeon$dispatch("-1897064236", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f4839h = i10;
            return this;
        }

        public final a c(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1596710842")) {
                return (a) iSurgeon.surgeon$dispatch("1596710842", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f4833b = i10;
            return this;
        }

        public final a d(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1182377964")) {
                return (a) iSurgeon.surgeon$dispatch("1182377964", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f4837f = z10;
            return this;
        }

        public final a e(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1424798352")) {
                return (a) iSurgeon.surgeon$dispatch("1424798352", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f4836e = z10;
            return this;
        }

        public final a f(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "266807958")) {
                return (a) iSurgeon.surgeon$dispatch("266807958", new Object[]{this, obj});
            }
            this.f4835d = obj;
            return this;
        }

        public final a g(Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1388732786")) {
                return (a) iSurgeon.surgeon$dispatch("-1388732786", new Object[]{this, map});
            }
            this.f4841j = map;
            return this;
        }

        public final a h(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1078753181")) {
                return (a) iSurgeon.surgeon$dispatch("1078753181", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f4838g = i10;
            return this;
        }

        public final a i(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1296776989")) {
                return (a) iSurgeon.surgeon$dispatch("-1296776989", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f4840i = i10;
            return this;
        }

        public final a j(r0 r0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1385964842")) {
                return (a) iSurgeon.surgeon$dispatch("1385964842", new Object[]{this, r0Var});
            }
            this.f4834c = r0Var;
            return this;
        }

        public final a k(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "649209793")) {
                return (a) iSurgeon.surgeon$dispatch("649209793", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f4832a = i10;
            return this;
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-104553061") ? ((Integer) iSurgeon.surgeon$dispatch("-104553061", new Object[]{this})).intValue() : this.f4828h;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717741217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-717741217", new Object[]{this})).intValue();
        }
        int i10 = this.f4822b;
        return i10 == 0 ? o6.d.e() : i10;
    }

    public final Object c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522260933") ? iSurgeon.surgeon$dispatch("-1522260933", new Object[]{this}) : this.f4824d;
    }

    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "982319503") ? (Map) iSurgeon.surgeon$dispatch("982319503", new Object[]{this}) : this.f4830j;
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
        return InstrumentAPI.support(iSurgeon, "-364925903") ? ((Integer) iSurgeon.surgeon$dispatch("-364925903", new Object[]{this})).intValue() : this.f4827g;
    }

    public final x4.c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399542606") ? (x4.c) iSurgeon.surgeon$dispatch("-1399542606", new Object[]{this}) : this.f4831k;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1336285484") ? ((Integer) iSurgeon.surgeon$dispatch("1336285484", new Object[]{this})).intValue() : this.f4829i;
    }

    public final r0 i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589066833") ? (r0) iSurgeon.surgeon$dispatch("589066833", new Object[]{this}) : this.f4823c;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669060274")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1669060274", new Object[]{this})).intValue();
        }
        int i10 = this.f4821a;
        return i10 == 0 ? o6.d.f() : i10;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1666271911") ? ((Boolean) iSurgeon.surgeon$dispatch("1666271911", new Object[]{this})).booleanValue() : this.f4826f;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1213816317") ? ((Boolean) iSurgeon.surgeon$dispatch("-1213816317", new Object[]{this})).booleanValue() : this.f4825e;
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
            this.f4826f = true;
        }
    }

    public final void o(x4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130066518")) {
            iSurgeon.surgeon$dispatch("2130066518", new Object[]{this, cVar});
        } else {
            this.f4831k = cVar;
        }
    }
}
