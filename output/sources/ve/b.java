package ve;

import anetwork.channel.entity.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f71439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f71440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f71442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f71444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f71445g;

    public static j a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001321351")) {
            return (j) iSurgeon.surgeon$dispatch("-2001321351", new Object[]{str});
        }
        b bVar = new b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1296522473")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("1296522473", new Object[]{bVar, str});
        } else {
            bVar.f71439a = str;
        }
        bVar.getClass();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1799047910")) {
            bVar = (b) iSurgeon3.surgeon$dispatch("-1799047910", new Object[]{bVar, "GET"});
        } else {
            bVar.f71440b = "GET";
        }
        bVar.getClass();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1908058997")) {
            bVar = (b) iSurgeon4.surgeon$dispatch("1908058997", new Object[]{bVar, 2});
        } else {
            bVar.f71441c = 2;
        }
        bVar.getClass();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "475775445")) {
            bVar = (b) iSurgeon5.surgeon$dispatch("475775445", new Object[]{bVar, OConstant.UTF_8});
        } else {
            bVar.f71442d = OConstant.UTF_8;
        }
        bVar.getClass();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1493932285")) {
            bVar = (b) iSurgeon6.surgeon$dispatch("-1493932285", new Object[]{bVar, 10000});
        } else {
            bVar.f71443e = 10000;
        }
        bVar.getClass();
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "919738207")) {
            bVar = (b) iSurgeon7.surgeon$dispatch("919738207", new Object[]{bVar, 20000});
        } else {
            bVar.f71444f = 20000;
        }
        bVar.getClass();
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1023648279")) {
            bVar = (b) iSurgeon8.surgeon$dispatch("1023648279", new Object[]{bVar, "painter"});
        } else {
            bVar.f71445g = "painter";
        }
        bVar.getClass();
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "1471275199")) {
            return (j) iSurgeon9.surgeon$dispatch("1471275199", new Object[]{bVar});
        }
        j jVar = new j(bVar.f71439a);
        jVar.f4889b = true;
        jVar.f4891d = bVar.f71440b;
        jVar.f4893f = bVar.f71441c;
        jVar.f4894g = bVar.f71442d;
        jVar.f4895h = null;
        jVar.f4896i = bVar.f71443e;
        jVar.f4897j = bVar.f71444f;
        jVar.f4898k = bVar.f71445g;
        jVar.f4899l = null;
        return jVar;
    }
}
