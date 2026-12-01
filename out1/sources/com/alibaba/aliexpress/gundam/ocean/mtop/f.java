package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7817a = dn.a.a;

    public final MtopRequest a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703925580")) {
            return (MtopRequest) iSurgeon.surgeon$dispatch("-703925580", new Object[]{this, gdmOceanNetScene});
        }
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(gdmOceanNetScene.getMtopApiName());
        mtopRequest.setVersion(gdmOceanNetScene.getMtopApiVersion());
        mtopRequest.setNeedSession(gdmOceanNetScene.needToken());
        mtopRequest.setNeedEcode(false);
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = gdmOceanNetScene.rr;
        if (bVar != null && bVar.f7836a != null) {
            boolean z10 = f7817a;
            long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
            Map<String, String> mapB = gdmOceanNetScene.rr.f7836a.b();
            if (z10) {
                l.e("Network.MtopRequestParser", a50.a.d(new StringBuilder("netScene.rr.req.getCloneParam() cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
            }
            if (z10) {
                try {
                    jUptimeMillis = SystemClock.uptimeMillis();
                } catch (Exception e10) {
                    l.d("Network.MtopRequestParser", e10, new Object[0]);
                }
            }
            String strConvertMapToDataStr = ReflectUtil.convertMapToDataStr(mapB);
            if (z10) {
                l.e("Network.MtopRequestParser", "ReflectUtil.convertMapToDataStr cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
            }
            mtopRequest.setData(strConvertMapToDataStr);
            mtopRequest.dataParams = mapB;
            l.e("Network.MtopRequestParser", gdmOceanNetScene.getLogReqId() + "request data " + strConvertMapToDataStr, new Object[0]);
            if (gdmOceanNetScene.isResponseTrackToTLog() || GdmNetConfig.e().l()) {
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                sc.f.a(gdmOceanNetScene, mapB);
                if (z10) {
                    l.e("Network.MtopRequestParser", a50.a.d(new StringBuilder("NetDebugHelper.prettyLogParams cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                }
            }
        }
        return mtopRequest;
    }
}
