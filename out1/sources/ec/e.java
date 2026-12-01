package ec;

import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import okhttp3.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f13114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ec.a f13115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f13116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<NameValuePair> f13117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public oc.c f13119g;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ec.a f13121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<NameValuePair> f13122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g.a f13123d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public oc.c f13125f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13120a = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Method f13124e = Method.GET;

        public final a a(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1641013632")) {
                return (a) iSurgeon.surgeon$dispatch("1641013632", new Object[]{this, str, str2});
            }
            if (this.f13123d == null) {
                this.f13123d = new g.a();
            }
            this.f13123d.a(str, str2);
            return this;
        }

        public final a b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1355885095")) {
                return (a) iSurgeon.surgeon$dispatch("1355885095", new Object[]{this, str, str2});
            }
            if (this.f13122c == null) {
                this.f13122c = new ArrayList<>();
            }
            this.f13122c.add(new NameValuePair(str, str2));
            return this;
        }

        public final e c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-198146557")) {
                return (e) iSurgeon.surgeon$dispatch("-198146557", new Object[]{this});
            }
            e eVar = new e();
            eVar.f13115c = this.f13121b;
            g.a aVar = this.f13123d;
            if (aVar != null) {
                eVar.f13116d = aVar.c();
            }
            eVar.f13117e = this.f13122c;
            eVar.f13114b = this.f13124e;
            eVar.f13113a = this.f13120a;
            eVar.f13119g = this.f13125f;
            return eVar;
        }

        public final ec.a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-244627716") ? (ec.a) iSurgeon.surgeon$dispatch("-244627716", new Object[]{this}) : this.f13121b;
        }

        public final ArrayList<NameValuePair> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1489763879") ? (ArrayList) iSurgeon.surgeon$dispatch("-1489763879", new Object[]{this}) : this.f13122c;
        }

        public final a f(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-951888532")) {
                return (a) iSurgeon.surgeon$dispatch("-951888532", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13120a = i10;
            return this;
        }

        public final a g(g.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "330888112")) {
                return (a) iSurgeon.surgeon$dispatch("330888112", new Object[]{this, aVar});
            }
            this.f13123d = aVar;
            return this;
        }

        public final a h(Method method) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "305095154")) {
                return (a) iSurgeon.surgeon$dispatch("305095154", new Object[]{this, method});
            }
            this.f13124e = method;
            return this;
        }

        public final void i(oc.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "219842473")) {
            } else {
                this.f13125f = cVar;
            }
        }

        public final a j(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2130035753")) {
                return (a) iSurgeon.surgeon$dispatch("2130035753", new Object[]{this, str});
            }
            this.f13121b = ec.a.a(str);
            return this;
        }
    }

    public interface b {
        void a(k kVar, e eVar, g.a aVar);
    }

    public final ec.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833996685") ? (ec.a) iSurgeon.surgeon$dispatch("-833996685", new Object[]{this}) : this.f13115c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-91464339") ? ((Integer) iSurgeon.surgeon$dispatch("-91464339", new Object[]{this})).intValue() : this.f13113a;
    }

    public final g c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2116685763") ? (g) iSurgeon.surgeon$dispatch("2116685763", new Object[]{this}) : this.f13116d;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168258018")) {
            return (String) iSurgeon.surgeon$dispatch("-168258018", new Object[]{this});
        }
        return null;
    }

    public final Method e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2019734925") ? (Method) iSurgeon.surgeon$dispatch("-2019734925", new Object[]{this}) : this.f13114b;
    }

    public final x f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322999878")) {
            return (x) iSurgeon.surgeon$dispatch("322999878", new Object[]{this});
        }
        return null;
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345731583") ? (String) iSurgeon.surgeon$dispatch("1345731583", new Object[]{this}) : this.f13118f;
    }

    public final b h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "692615246") ? (b) iSurgeon.surgeon$dispatch("692615246", new Object[]{this}) : this.f13119g;
    }

    public final ArrayList<NameValuePair> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "247266256") ? (ArrayList) iSurgeon.surgeon$dispatch("247266256", new Object[]{this}) : this.f13117e;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966789307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("966789307", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097768535")) {
            iSurgeon.surgeon$dispatch("1097768535", new Object[]{this, str});
        } else {
            this.f13118f = str;
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512761337")) {
            iSurgeon.surgeon$dispatch("512761337", new Object[]{this, str});
        }
    }
}
