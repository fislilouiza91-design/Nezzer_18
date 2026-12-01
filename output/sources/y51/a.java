package y51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f73894c;

    /* JADX INFO: renamed from: y51.a$a, reason: collision with other inner class name */
    public static class C1081a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f73895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f73896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f73897c;

        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-403266368")) {
                return (a) iSurgeon.surgeon$dispatch("-403266368", new Object[]{this});
            }
            a aVar = new a();
            aVar.f73892a = this.f73895a;
            aVar.f73893b = this.f73896b;
            aVar.f73894c = this.f73897c;
            return aVar;
        }

        public final C1081a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "68918010")) {
                return (C1081a) iSurgeon.surgeon$dispatch("68918010", new Object[]{this, "13022"});
            }
            this.f73895a = "13022";
            return this;
        }

        public final C1081a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1005259633")) {
                return (C1081a) iSurgeon.surgeon$dispatch("1005259633", new Object[]{this, "https://gw.api.alibaba.com"});
            }
            this.f73897c = "https://gw.api.alibaba.com";
            return this;
        }

        public final C1081a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-231292286") ? (C1081a) iSurgeon.surgeon$dispatch("-231292286", new Object[]{this, "/openapi/param2/102/aliexpress.mobile/member.register/"}) : this;
        }

        public final C1081a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2081074463") ? (C1081a) iSurgeon.surgeon$dispatch("-2081074463", new Object[]{this, "/openapi/param2/102/aliexpress.mobile/member.login/"}) : this;
        }

        public final C1081a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1401564447")) {
                return (C1081a) iSurgeon.surgeon$dispatch("-1401564447", new Object[]{this, "https://api.aliexpress.com"});
            }
            this.f73896b = "https://api.aliexpress.com";
            return this;
        }

        public final C1081a g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1846966977") ? (C1081a) iSurgeon.surgeon$dispatch("-1846966977", new Object[]{this, "/openapi/param2/1/com.aliexpress.pg/alibaba.ae.pg.token.create/"}) : this;
        }

        public final C1081a h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1813911101") ? (C1081a) iSurgeon.surgeon$dispatch("-1813911101", new Object[]{this, "/openapi/param2/1/com.aliexpress.pg/alibaba.ae.pg.token.createWithExtToken/"}) : this;
        }

        public final C1081a i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "480342223") ? (C1081a) iSurgeon.surgeon$dispatch("480342223", new Object[]{this, "https://pg.aliexpress.com"}) : this;
        }

        public final C1081a j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "742801017") ? (C1081a) iSurgeon.surgeon$dispatch("742801017", new Object[]{this, "https://pg.aliexpress.com"}) : this;
        }
    }

    public static C1081a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "417846771") ? (C1081a) iSurgeon.surgeon$dispatch("417846771", new Object[0]) : new C1081a();
    }

    @Override // y51.d
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1705025504") ? (String) iSurgeon.surgeon$dispatch("-1705025504", new Object[]{this}) : this.f73893b;
    }

    @Override // y51.d
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834777680") ? (String) iSurgeon.surgeon$dispatch("1834777680", new Object[]{this}) : this.f73894c;
    }

    @Override // y51.d
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1258918051") ? (String) iSurgeon.surgeon$dispatch("-1258918051", new Object[]{this}) : this.f73892a;
    }
}
