package ve;

import anetwork.channel.entity.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16670g;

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
            bVar.f16664a = str;
        }
        bVar.getClass();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1799047910")) {
            bVar = (b) iSurgeon3.surgeon$dispatch("-1799047910", new Object[]{bVar, "GET"});
        } else {
            bVar.f16665b = "GET";
        }
        bVar.getClass();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1908058997")) {
            bVar = (b) iSurgeon4.surgeon$dispatch("1908058997", new Object[]{bVar, 2});
        } else {
            bVar.f16666c = 2;
        }
        bVar.getClass();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "475775445")) {
            bVar = (b) iSurgeon5.surgeon$dispatch("475775445", new Object[]{bVar, "utf-8"});
        } else {
            bVar.f16667d = "utf-8";
        }
        bVar.getClass();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1493932285")) {
            bVar = (b) iSurgeon6.surgeon$dispatch("-1493932285", new Object[]{bVar, 10000});
        } else {
            bVar.f16668e = 10000;
        }
        bVar.getClass();
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "919738207")) {
            bVar = (b) iSurgeon7.surgeon$dispatch("919738207", new Object[]{bVar, 20000});
        } else {
            bVar.f16669f = 20000;
        }
        bVar.getClass();
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "1023648279")) {
            bVar = (b) iSurgeon8.surgeon$dispatch("1023648279", new Object[]{bVar, "painter"});
        } else {
            bVar.f16670g = "painter";
        }
        bVar.getClass();
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "1471275199")) {
            return (j) iSurgeon9.surgeon$dispatch("1471275199", new Object[]{bVar});
        }
        j jVar = new j(bVar.f16664a);
        jVar.f4347b = true;
        jVar.f4349d = bVar.f16665b;
        jVar.f4351f = bVar.f16666c;
        jVar.f4352g = bVar.f16667d;
        jVar.f4353h = null;
        jVar.f4354i = bVar.f16668e;
        jVar.f4355j = bVar.f16669f;
        jVar.f4356k = bVar.f16670g;
        jVar.f4357l = null;
        return jVar;
    }
}
