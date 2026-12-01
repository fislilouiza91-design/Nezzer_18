package anetwork.channel.entity;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestStatistic f4328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f4329b;

    public h(g gVar, RequestStatistic requestStatistic) {
        this.f4329b = gVar;
        this.f4328a = requestStatistic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            g.a(this.f4329b, this.f4328a);
        } catch (Exception e10) {
            ALog.d("anet.Repeater", "[checkLongRequet]error", null, e10, new Object[0]);
        }
    }
}
