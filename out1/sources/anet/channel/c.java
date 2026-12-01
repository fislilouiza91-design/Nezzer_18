package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.ahe.jscore.sdk.env.EnvManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.braintreepayments.api.g0;
import com.google.android.gms.measurement.internal.e3;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f3815e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f3816f = new a().f("[default]").c("[default]").e(ENV.ONLINE).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ENV f3819c = ENV.ONLINE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m3.a f3820d;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ENV f3823c = ENV.ONLINE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f3825e;

        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "349890590")) {
                return (c) iSurgeon.surgeon$dispatch("349890590", new Object[]{this});
            }
            if (TextUtils.isEmpty(this.f3822b)) {
                throw new RuntimeException("appkey can not be null or empty!");
            }
            HashMap map = c.f3815e;
            synchronized (map) {
                try {
                    for (c cVar : map.values()) {
                        if (cVar.f3819c == this.f3823c && cVar.f3818b.equals(this.f3822b)) {
                            ALog.h("awcn.Config", "duplicated config exist!", null, "appkey", this.f3822b, EnvManager.ENV, this.f3823c);
                            if (!TextUtils.isEmpty(this.f3821a)) {
                                c.f3815e.put(this.f3821a, cVar);
                            }
                            return cVar;
                        }
                    }
                    c cVar2 = new c();
                    cVar2.f3818b = this.f3822b;
                    cVar2.f3819c = this.f3823c;
                    if (TextUtils.isEmpty(this.f3821a)) {
                        cVar2.f3817a = u3.q.b(this.f3822b, "$", this.f3823c.toString());
                    } else {
                        cVar2.f3817a = this.f3821a;
                    }
                    if (TextUtils.isEmpty(this.f3825e)) {
                        if (g0.a == null) {
                            g0.a = new e3();
                        }
                        e3 e3Var = g0.a;
                        String str = this.f3824d;
                        e3Var.getClass();
                        m3.c cVar3 = new m3.c();
                        cVar3.f14637a = str;
                        if (g.d() != null) {
                            m3.c.f14636e = g.d().getSharedPreferences("network_ssl_ticket", 0);
                        }
                        cVar2.f3820d = cVar3;
                    } else {
                        if (g0.a == null) {
                            g0.a = new e3();
                        }
                        e3 e3Var2 = g0.a;
                        String str2 = this.f3825e;
                        e3Var2.getClass();
                        m3.b bVar = new m3.b();
                        bVar.f14632a = str2;
                        cVar2.f3820d = bVar;
                    }
                    HashMap map2 = c.f3815e;
                    synchronized (map2) {
                        map2.put(cVar2.f3817a, cVar2);
                    }
                    return cVar2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final a b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1980434142")) {
                return (a) iSurgeon.surgeon$dispatch("-1980434142", new Object[]{this, str});
            }
            this.f3825e = str;
            return this;
        }

        public final a c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-414053889")) {
                return (a) iSurgeon.surgeon$dispatch("-414053889", new Object[]{this, str});
            }
            this.f3822b = str;
            return this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "182841992")) {
                return (a) iSurgeon.surgeon$dispatch("182841992", new Object[]{this, str});
            }
            this.f3824d = str;
            return this;
        }

        public final a e(ENV env) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2055231177")) {
                return (a) iSurgeon.surgeon$dispatch("-2055231177", new Object[]{this, env});
            }
            this.f3823c = env;
            return this;
        }

        public final a f(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-76774119")) {
                return (a) iSurgeon.surgeon$dispatch("-76774119", new Object[]{this, str});
            }
            this.f3821a = str;
            return this;
        }
    }

    public static c b(String str, ENV env) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847526842")) {
            return (c) iSurgeon.surgeon$dispatch("847526842", new Object[]{str, env});
        }
        HashMap map = f3815e;
        synchronized (map) {
            try {
                for (c cVar : map.values()) {
                    if (cVar.f3819c == env && cVar.f3818b.equals(str)) {
                        return cVar;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static c c(String str) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114069036")) {
            return (c) iSurgeon.surgeon$dispatch("-2114069036", new Object[]{str});
        }
        HashMap map = f3815e;
        synchronized (map) {
            cVar = (c) map.get(str);
        }
        return cVar;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733873617") ? (String) iSurgeon.surgeon$dispatch("-733873617", new Object[]{this}) : this.f3818b;
    }

    public final ENV d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-456305441") ? (ENV) iSurgeon.surgeon$dispatch("-456305441", new Object[]{this}) : this.f3819c;
    }

    public final m3.a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1481756167") ? (m3.a) iSurgeon.surgeon$dispatch("1481756167", new Object[]{this}) : this.f3820d;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "691792231") ? (String) iSurgeon.surgeon$dispatch("691792231", new Object[]{this}) : this.f3817a;
    }
}
