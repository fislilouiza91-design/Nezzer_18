package anet.channel;

import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements e3.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v.a f3871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f3873c;

    public s(v vVar, v.a aVar, long j10) {
        this.f3873c = vVar;
        this.f3871a = aVar;
        this.f3872b = j10;
    }

    @Override // e3.c
    public final void onEvent(k kVar, int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974876776")) {
            iSurgeon.surgeon$dispatch("-974876776", new Object[]{this, kVar, Integer.valueOf(i10), bVar});
            return;
        }
        int i11 = bVar == null ? 0 : bVar.f13022a;
        String str = bVar == null ? CodeInputView.EMPTY_TEXT : bVar.f13023b;
        v.a aVar = this.f3871a;
        long j10 = this.f3872b;
        v vVar = this.f3873c;
        if (i10 != 2) {
            if (i10 == 256) {
                ALog.c("awcn.SessionRequest", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
                aVar.b(kVar, this.f3872b, i10, i11);
                return;
            } else {
                if (i10 != 512) {
                    return;
                }
                ALog.c("awcn.SessionRequest", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
                v.a(vVar, kVar, 0, null);
                aVar.c(kVar, j10);
                return;
            }
        }
        int i12 = i11;
        ALog.c("awcn.SessionRequest", null, kVar.mSeq, "Session", kVar, "EventType", Integer.valueOf(i10), "Event", bVar);
        if (vVar.f4175e.b(vVar, kVar)) {
            aVar.a(kVar, j10, i10);
        } else {
            aVar.b(kVar, this.f3872b, i10, i12);
        }
        o oVar = vVar.f4176f;
        if (oVar != null && oVar.f3863c && vVar.f4175e.e(vVar.f4174d.getSessionRequest(u3.q.b("https", "://", oVar.f3861a))) == null) {
            v.a(vVar, kVar, i12, str);
            return;
        }
        o oVar2 = vVar.f4176f;
        if (oVar2 == null || !oVar2.f3863c) {
            return;
        }
        ALog.e("awcn.SessionRequest", "sessionPool has accs session, will not send msg to accs!", kVar.mSeq, new Object[0]);
    }
}
