package d3;

import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.statist.HttpDetectStat;
import anet.channel.util.ALog;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements e3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ anet.channel.strategy.d f12739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f12741d;

    public k(String str, anet.channel.strategy.d dVar, boolean z10, List list) {
        this.f12738a = str;
        this.f12739b = dVar;
        this.f12740c = z10;
        this.f12741d = list;
    }

    @Override // e3.c
    public final void onEvent(anet.channel.k kVar, int i10, e3.b bVar) {
        anet.channel.strategy.b bVar2 = new anet.channel.strategy.b();
        HttpDetectStat httpDetectStat = new HttpDetectStat(this.f12738a, this.f12739b);
        int i11 = i10 == 512 ? 1 : 0;
        httpDetectStat.ret = i11;
        if (i11 == 0 && bVar != null) {
            httpDetectStat.code = bVar.f13022a;
        }
        ALog.e("awcn.HttpStrategyDetector", "detect is " + httpDetectStat.ret, kVar.mSeq, "host", this.f12738a);
        y2.a.f17057a.commitStat(httpDetectStat);
        if (i10 != 512) {
            if (i10 == 1024) {
                bVar2.f4029a = false;
                anet.channel.strategy.n.a().n(this.f12738a, this.f12739b, bVar2);
                j.a(this.f12738a, this.f12741d, this.f12740c);
                return;
            }
            return;
        }
        bVar2.f4029a = true;
        anet.channel.strategy.n.a().n(this.f12738a, this.f12739b, bVar2);
        try {
            SessionCenter sessionCenter = SessionCenter.getInstance();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f12740c ? "https://" : "http://");
            sb2.append(this.f12738a);
            sessionCenter.get(sb2.toString(), ConnType.TypeLevel.HTTP, 0L);
        } catch (Exception unused) {
        }
    }
}
