package d3;

import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements e3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorseRaceStat f12721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f12722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ anet.channel.strategy.q.j f12724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TnetSpdySession f12725e;

    public g(HorseRaceStat horseRaceStat, long j10, String str, anet.channel.strategy.q.j jVar, TnetSpdySession tnetSpdySession) {
        this.f12721a = horseRaceStat;
        this.f12722b = j10;
        this.f12723c = str;
        this.f12724d = jVar;
        this.f12725e = tnetSpdySession;
    }

    @Override // e3.c
    public final void onEvent(anet.channel.k kVar, int i10, e3.b bVar) {
        if (this.f12721a.connTime != 0) {
            return;
        }
        this.f12721a.connTime = System.currentTimeMillis() - this.f12722b;
        if (i10 != 1) {
            this.f12721a.connErrorCode = bVar.f13022a;
            synchronized (this.f12721a) {
                this.f12721a.notify();
            }
            return;
        }
        ALog.f("anet.HorseRaceDetector", "tnetSpdySession connect success", this.f12723c, new Object[0]);
        this.f12721a.connRet = 1;
        u3.i iVarB = u3.i.b(kVar.getHost() + this.f12724d.f4153c);
        if (iVarB == null) {
            return;
        }
        l3.c.a aVar = new l3.c.a();
        aVar.f14531a = iVarB;
        aVar.f14532b = null;
        int i11 = this.f12724d.f4152b.f4084d;
        if (i11 > 0) {
            aVar.f14544n = i11;
        }
        aVar.f14538h = false;
        aVar.f14542l = this.f12723c;
        this.f12725e.request(aVar.b(), new a());
    }

    public class a implements anet.channel.j {
        public a() {
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ALog.f("anet.HorseRaceDetector", "LongLinkTask request finish", g.this.f12723c, "statusCode", Integer.valueOf(i10), "msg", str);
            if (g.this.f12721a.reqErrorCode == 0) {
                g.this.f12721a.reqErrorCode = i10;
            } else {
                HorseRaceStat horseRaceStat = g.this.f12721a;
                horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
            }
            HorseRaceStat horseRaceStat2 = g.this.f12721a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            g gVar = g.this;
            horseRaceStat2.reqTime = (jCurrentTimeMillis - gVar.f12722b) + gVar.f12721a.connTime;
            synchronized (g.this.f12721a) {
                g.this.f12721a.notify();
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            g.this.f12721a.reqErrorCode = i10;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
        }
    }
}
