package d3;

import anet.channel.entity.ConnType;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.ConnProtocol;
import anet.channel.util.ALog;
import aq0.a0;
import java.io.IOException;
import java.net.Socket;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.netutil.PingTask;
import u3.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TreeMap<String, anet.channel.strategy.q.f> f12729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicInteger f12730b;

    public static void a(String str, HorseRaceStat horseRaceStat) {
        if (s3.b.d(str)) {
            try {
                org.android.netutil.b bVar = (org.android.netutil.b) new PingTask(str, 1000, 3, 0, 0).launch().get();
                if (bVar == null) {
                    return;
                }
                horseRaceStat.pingSuccessCount = bVar.d;
                horseRaceStat.pingTimeoutCount = 3 - horseRaceStat.pingSuccessCount;
                horseRaceStat.localIP = bVar.a;
            } catch (Throwable th2) {
                ALog.d("anet.HorseRaceDetector", "ping6 task fail.", null, th2, new Object[0]);
            }
        }
    }

    public final void b(anet.channel.strategy.q.f fVar) {
        char c10 = 3;
        int i10 = 4;
        anet.channel.strategy.q.j[] jVarArr = fVar.f4134b;
        if (jVarArr == null || jVarArr.length == 0) {
            return;
        }
        String str = fVar.f4133a;
        int i11 = 0;
        while (true) {
            anet.channel.strategy.q.j[] jVarArr2 = fVar.f4134b;
            if (i11 >= jVarArr2.length) {
                return;
            }
            anet.channel.strategy.q.j jVar = jVarArr2[i11];
            String str2 = jVar.f4152b.f4082b;
            if (str2.equalsIgnoreCase("http") || str2.equalsIgnoreCase("https")) {
                u3.i iVarB = u3.i.b(jVar.f4152b.f4082b + "://" + str + jVar.f4153c);
                if (iVarB != null) {
                    ALog.f("anet.HorseRaceDetector", "startShortLinkTask", null, "url", iVarB);
                    l3.c.a aVar = new l3.c.a();
                    aVar.f14531a = iVarB;
                    aVar.f14532b = null;
                    aVar.f14534d.put("Connection", "close");
                    anet.channel.strategy.q.a aVar2 = jVar.f4152b;
                    int i12 = aVar2.f4083c;
                    if (i12 > 0) {
                        aVar.f14543m = i12;
                    }
                    int i13 = aVar2.f4084d;
                    if (i13 > 0) {
                        aVar.f14544n = i13;
                    }
                    aVar.f14538h = false;
                    aVar.f14540j = new r(str);
                    aVar.f14542l = a8.a.c(this.f12730b, new StringBuilder("HR"));
                    l3.c cVarB = aVar.b();
                    cVarB.g(jVar.f4152b.f4081a, jVar.f4151a);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    anet.channel.session.g.a aVarA = anet.channel.session.g.a(cVarB);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    HorseRaceStat horseRaceStat = new HorseRaceStat(str, jVar);
                    horseRaceStat.connTime = jCurrentTimeMillis2;
                    int i14 = aVarA.f3922a;
                    if (i14 <= 0) {
                        horseRaceStat.connErrorCode = i14;
                    } else {
                        horseRaceStat.connRet = 1;
                        horseRaceStat.reqRet = aVarA.f3922a == 200 ? 1 : 0;
                        horseRaceStat.reqErrorCode = aVarA.f3922a;
                        horseRaceStat.reqTime = horseRaceStat.connTime;
                    }
                    a(jVar.f4151a, horseRaceStat);
                    y2.a.f17057a.commitStat(horseRaceStat);
                }
            } else if (str2.equalsIgnoreCase("http2") || str2.equalsIgnoreCase("spdy") || str2.equalsIgnoreCase("quic")) {
                ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(jVar.f4152b);
                ConnType connTypeE = ConnType.e(connProtocolValueOf);
                if (connTypeE != null) {
                    ALog.f("anet.HorseRaceDetector", "startLongLinkTask", null, "host", str, "ip", jVar.f4151a, "port", Integer.valueOf(jVar.f4152b.f4081a), "protocol", connProtocolValueOf);
                    String strC = a8.a.c(this.f12730b, new StringBuilder("HR"));
                    TnetSpdySession tnetSpdySession = new TnetSpdySession(anet.channel.g.d(), new e3.a(a0.b(new StringBuilder(), connTypeE.d() ? "https://" : "http://", str), strC, new h(jVar, connProtocolValueOf)));
                    HorseRaceStat horseRaceStat2 = new HorseRaceStat(str, jVar);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    tnetSpdySession.registerEventcb(257, new g(horseRaceStat2, jCurrentTimeMillis3, strC, jVar, tnetSpdySession));
                    tnetSpdySession.connect();
                    synchronized (horseRaceStat2) {
                        try {
                            try {
                                int i15 = jVar.f4152b.f4083c;
                                if (i15 == 0) {
                                    i15 = 10000;
                                }
                                horseRaceStat2.wait(i15);
                                if (horseRaceStat2.connTime == 0) {
                                    horseRaceStat2.connTime = System.currentTimeMillis() - jCurrentTimeMillis3;
                                }
                                a(jVar.f4151a, horseRaceStat2);
                                y2.a.f17057a.commitStat(horseRaceStat2);
                            } catch (InterruptedException unused) {
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    tnetSpdySession.close(false, "HorseRace close");
                }
            } else if (str2.equalsIgnoreCase("tcp")) {
                String strC2 = a8.a.c(this.f12730b, new StringBuilder("HR"));
                String str3 = jVar.f4151a;
                Integer numValueOf = Integer.valueOf(jVar.f4152b.f4081a);
                Object[] objArr = new Object[i10];
                objArr[0] = "ip";
                objArr[1] = str3;
                objArr[2] = "port";
                objArr[c10] = numValueOf;
                ALog.f("anet.HorseRaceDetector", "startTcpTask", strC2, objArr);
                HorseRaceStat horseRaceStat3 = new HorseRaceStat(str, jVar);
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                try {
                    try {
                        try {
                            Socket socket = new Socket(jVar.f4151a, jVar.f4152b.f4081a);
                            int i16 = jVar.f4152b.f4083c;
                            if (i16 == 0) {
                                i16 = 10000;
                            }
                            socket.setSoTimeout(i16);
                            ALog.f("anet.HorseRaceDetector", "socket connect success", strC2, new Object[0]);
                            horseRaceStat3.connRet = 1;
                            horseRaceStat3.connTime = System.currentTimeMillis() - jCurrentTimeMillis4;
                            socket.close();
                        } catch (IOException unused2) {
                            horseRaceStat3.connTime = System.currentTimeMillis() - jCurrentTimeMillis4;
                            horseRaceStat3.connErrorCode = -404;
                        }
                    } catch (IOException unused3) {
                        horseRaceStat3.connTime = System.currentTimeMillis() - jCurrentTimeMillis4;
                        horseRaceStat3.connErrorCode = -404;
                        y2.a.f17057a.commitStat(horseRaceStat3);
                        i11++;
                        c10 = 3;
                        i10 = 4;
                    }
                } catch (IOException unused4) {
                }
                y2.a.f17057a.commitStat(horseRaceStat3);
            }
            i11++;
            c10 = 3;
            i10 = 4;
        }
    }
}
