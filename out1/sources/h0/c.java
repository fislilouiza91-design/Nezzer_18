package h0;

import android.taobao.windvane.extra.uc.prefetch.PrefetchRequestImpl;
import anetwork.channel.h;
import anetwork.channel.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.biz.task.s;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.List;
import java.util.Map;
import k0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends g0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f13631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PrefetchRequestImpl.b f13632c;

    public c(k kVar, PrefetchRequestImpl.b bVar, g gVar) {
        super(gVar);
        this.f13631b = kVar;
        this.f13632c = bVar;
    }

    @Override // anetwork.channel.e
    public final void onDataReceived(h hVar, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866432413")) {
            iSurgeon.surgeon$dispatch("1866432413", new Object[]{this, hVar, obj});
        } else {
            if (hVar == null) {
                return;
            }
            this.f13632c.c(hVar.getSize(), hVar.getBytedata());
        }
    }

    @Override // anetwork.channel.c
    public final void onFinished(anetwork.channel.g gVar, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041097398")) {
            iSurgeon.surgeon$dispatch("-2041097398", new Object[]{this, gVar, obj});
            return;
        }
        if (gVar == null) {
            return;
        }
        int httpCode = gVar.getHttpCode();
        PrefetchRequestImpl.b bVar = this.f13632c;
        if (httpCode >= 0) {
            bVar.b();
            return;
        }
        String desc = gVar.getDesc();
        RVLLevel rVLLevel = RVLLevel.Error;
        StringBuilder sbB = s.b(httpCode, "error code = ", ", desc=", desc, ", url = ");
        sbB.append(this.f13631b.j());
        RVLLog.log(rVLLevel, "TNetworkCacheCallback", sbB.toString());
        bVar.a(httpCode, desc);
    }

    @Override // anetwork.channel.f
    public final boolean onResponseCode(int i10, Map<String, List<String>> map, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115335292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2115335292", new Object[]{this, Integer.valueOf(i10), map, obj})).booleanValue();
        }
        this.f13632c.d(i10, map);
        return false;
    }
}
