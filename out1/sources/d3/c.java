package d3;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopFinishEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12703c;

    public /* synthetic */ c(Object obj, Object obj2, int i10) {
        this.f12701a = i10;
        this.f12703c = obj;
        this.f12702b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12701a) {
            case 0:
                try {
                    RequestStatistic requestStatistic = (RequestStatistic) this.f12702b;
                    if (requestStatistic != null) {
                        if (!TextUtils.isEmpty(requestStatistic.ip) && ((RequestStatistic) this.f12702b).ret == 0) {
                            if ("guide-acs.m.taobao.com".equalsIgnoreCase(((RequestStatistic) this.f12702b).host)) {
                                ((d) this.f12703c).f12705b = ((RequestStatistic) this.f12702b).ip;
                            } else if ("msgacs.m.taobao.com".equalsIgnoreCase(((RequestStatistic) this.f12702b).host)) {
                                ((d) this.f12703c).f12706c = ((RequestStatistic) this.f12702b).ip;
                            } else if ("gw.alicdn.com".equalsIgnoreCase(((RequestStatistic) this.f12702b).host)) {
                                ((d) this.f12703c).f12707d = ((RequestStatistic) this.f12702b).ip;
                            }
                        }
                        if (!TextUtils.isEmpty(((RequestStatistic) this.f12702b).url)) {
                            ((d) this.f12703c).f12709f.add(Pair.create(((RequestStatistic) this.f12702b).url, Integer.valueOf(((RequestStatistic) this.f12702b).statusCode)));
                        }
                        if (d.a((d) this.f12703c)) {
                            d.b((d) this.f12703c);
                            z2.b.a().getClass();
                        }
                    }
                } catch (Throwable th2) {
                    ALog.d("anet.ExceptionDetector", "network detect fail.", null, th2, new Object[0]);
                    return;
                }
                break;
            default:
                cy1.c cVar = (cy1.c) this.f12702b;
                vx1.e eVar = (vx1.e) this.f12703c;
                MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(vx1.e.b(eVar, cVar));
                hx1.a aVar = eVar.a;
                String str = aVar.h;
                mtopFinishEvent.seqNo = str;
                TBSdkLog.d("mtopsdk.StreamNetworkCallbackAdapter", str, "[onReceiveData----] callback");
                mtopsdk.mtop.util.f fVar = aVar.g;
                long j10 = fVar.Y0;
                byte[] bArr = cVar.h;
                if (j10 <= 0 && bArr != null) {
                    fVar.Y0 = bArr.length;
                }
                if (fVar.Q <= 0 && bArr != null) {
                    fVar.Q = mtopsdk.mtop.util.f.e();
                }
                by1.f fVar2 = cVar.i;
                if (fVar2 != null) {
                    mtopsdk.mtop.util.f fVar3 = aVar.g;
                    if (fVar3.V <= 0) {
                        long j11 = fVar2.d;
                        if (j11 > 0) {
                            fVar3.V = j11;
                        }
                    }
                    if (fVar3.W <= 0) {
                        fVar3.W = fVar2.e;
                    }
                    if (fVar3.Y <= 0) {
                        fVar3.Y = fVar2.f;
                    }
                    if (fVar3.X <= 0) {
                        fVar3.X = fVar2.g;
                    }
                    if (fVar3.Z <= 0) {
                        fVar3.Z = fVar2.h;
                    }
                    if (fVar3.c0 <= 0) {
                        fVar3.c0 = fVar2.i;
                    }
                }
                eVar.c.onReceiveData(mtopFinishEvent, aVar.d.reqContext);
                break;
        }
    }
}
