package v6;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.LruCache;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import com.aidc.netdetect.NetDetectInner;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f16633b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f16634c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f16635a;

    static {
        m mVar = new m();
        mVar.f16635a = new ConcurrentHashMap();
        new LruCache(32);
        f16634c = mVar;
    }

    public static void a(m mVar, k kVar, RequestStatistic requestStatistic, int i10) {
        mVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(WVPluginManager.KEY_METHOD, (Object) "tnet");
        jSONObject.put("detect_avg", (Object) Long.valueOf(requestStatistic.oneWayTime));
        jSONObject.put("host_ip", (Object) kVar.f16615k);
        jSONObject.put("port", (Object) Integer.valueOf(kVar.f16616l));
        jSONObject.put("remoteAddr", (Object) kVar.f16615k);
        jSONObject.put("host", (Object) kVar.f16612h);
        jSONObject.put("domain", (Object) kVar.f16613i);
        jSONObject.put("httpCode", (Object) Integer.valueOf(requestStatistic.statusCode));
        jSONObject.put("httpProtocol", (Object) requestStatistic.protocolType);
        jSONObject.put("ret", (Object) Integer.valueOf(requestStatistic.ret));
        jSONObject.put("isBg", (Object) requestStatistic.isBg);
        jSONObject.put("currDetectCount", (Object) Integer.valueOf(i10));
        jSONObject.put("url", (Object) kVar.f16614j);
        jSONObject.put("oneWayTime", (Object) Long.valueOf(requestStatistic.oneWayTime));
        jSONObject.put("requestTime", (Object) Long.valueOf(requestStatistic.oneWayTime));
        jSONObject.put("retryCostTime", (Object) Long.valueOf(requestStatistic.retryCostTime));
        jSONObject.put("firstByteTime", (Object) Long.valueOf(requestStatistic.firstDataTime));
        jSONObject.put("allByteTime", (Object) Long.valueOf(requestStatistic.recDataTime));
        jSONObject.put("sendDataTime", (Object) Long.valueOf(requestStatistic.sendDataTime));
        jSONObject.put("sendBytes", (Object) Long.valueOf(requestStatistic.sendDataSize));
        jSONObject.put("receiveBytes", (Object) Long.valueOf(requestStatistic.recDataSize));
        jSONObject.put("connTime", (Object) Long.valueOf(requestStatistic.connWaitTime));
        jSONObject.put("netType", (Object) requestStatistic.netType);
        try {
            if (requestStatistic.recDataSize > 0 && requestStatistic.recDataTime > 0) {
                jSONObject.put("bandwidth", (Object) Long.valueOf((requestStatistic.recDataSize * 1000) / requestStatistic.recDataTime));
            }
        } catch (Throwable unused) {
        }
        jSONObject.put("ipSource", (Object) Integer.valueOf(requestStatistic.ipRefer));
        jSONObject.put("cdnType", (Object) requestStatistic.cdnType);
        jSONObject.put("eagleEyeId", (Object) requestStatistic.eagleEyeId);
        jSONObject.put("serverRT", (Object) Long.valueOf(requestStatistic.serverRT));
        jSONObject.put("reuse", (Object) Integer.valueOf(requestStatistic.isSessionReused));
        if (requestStatistic.ret < 0) {
            jSONObject.put("errCode", (Object) Integer.valueOf(requestStatistic.statusCode));
            jSONObject.put("errMsg", (Object) requestStatistic.msg);
        }
        NetDetectInner.notify(kVar.f6329a, kVar.f16622r, jSONObject.toJSONString());
    }

    public final void b(anet.channel.k kVar, String str, k kVar2, RequestStatistic requestStatistic, int i10) {
        l3.c.a aVar = new l3.c.a();
        aVar.g(str);
        aVar.d("GET");
        int i11 = kVar2.f16625u;
        if (i11 > 0) {
            aVar.f14544n = i11;
        }
        if (i11 > 0) {
            aVar.f14543m = i11;
        }
        aVar.f14538h = false;
        aVar.f14541k = "tnet_detect";
        aVar.f14546p = requestStatistic;
        String str2 = kVar.mSeq;
        if (str2 == null) {
            str2 = "tnetDetect";
        }
        aVar.f14542l = c4.a.a(str2, "NETD");
        l3.c cVarB = aVar.b();
        requestStatistic.connWaitTime = System.currentTimeMillis() - requestStatistic.start;
        requestStatistic.reqStart = System.currentTimeMillis();
        kVar.request(cVarB, new a(cVarB, kVar2, i10));
    }

    public class a implements anet.channel.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l3.c f16636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k f16637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f16638c;

        public a(l3.c cVar, k kVar, int i10) {
            this.f16636a = cVar;
            this.f16637b = kVar;
            this.f16638c = i10;
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            RequestStatistic requestStatistic2 = this.f16636a.f14529r;
            requestStatistic2.isDone.set(true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic2.rspCbStart = jCurrentTimeMillis;
            requestStatistic2.lastProcessTime = jCurrentTimeMillis - requestStatistic2.rspEnd;
            requestStatistic2.oneWayTime = (jCurrentTimeMillis - requestStatistic2.start) + requestStatistic2.retryCostTime;
            requestStatistic2.rspCbEnd = jCurrentTimeMillis;
            g3.a.f13434b.a(requestStatistic2.span, "netRspCbEnd", null);
            requestStatistic2.callbackTime = 0L;
            if (requestStatistic2.ret == 1 && "no network".equals(requestStatistic2.netType)) {
                boolean z10 = NetworkStatusHelper.f3968a;
                requestStatistic2.netType = anet.channel.status.b.f3975d;
            }
            g3.c cVarA = g3.a.f13433a.a();
            if (cVarA != null) {
                long j10 = requestStatistic2.start;
                long j11 = cVarA.f13441c;
                requestStatistic2.sinceInitTime = j10 - j11;
                int i11 = cVarA.f13439a;
                requestStatistic2.startType = i11;
                if (i11 != 1) {
                    requestStatistic2.sinceLastLaunchTime = j11 - cVarA.f13442d;
                }
                requestStatistic2.deviceLevel = cVarA.f13443e;
                requestStatistic2.isFromExternal = cVarA.f13440b ? 1 : 0;
                requestStatistic2.speedBucket = cVarA.f13444f;
            }
            requestStatistic2.abTestBucket = String.valueOf(u3.a.d());
            requestStatistic2.abTestExperimentId = String.valueOf(u3.a.e());
            requestStatistic2.serializeTransferTime = requestStatistic2.reqServiceTransmissionEnd - requestStatistic2.netReqStart;
            m.a(m.this, this.f16637b, requestStatistic2, this.f16638c);
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
        }
    }
}
