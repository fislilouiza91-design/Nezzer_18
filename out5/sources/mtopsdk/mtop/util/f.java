package mtopsdk.mtop.util;

import android.text.TextUtils;
import anet.channel.session.h;
import anetwork.channel.statist.StatisticData;
import com.braintreepayments.api.c3;
import com.google.android.gms.measurement.internal.i7;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.opentracing.api.Span;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import com.taobao.tlog.adapter.AdapterForTLog;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Cloneable {
    public static volatile AtomicBoolean h2 = new AtomicBoolean(false);
    public static volatile AtomicBoolean i2 = new AtomicBoolean(false);
    public static volatile AtomicBoolean j2 = new AtomicBoolean(false);
    public boolean A;
    public boolean B;
    public int C;
    public long C0;
    public int C1;
    public int D;
    public long D1;
    public long E;
    public long F;
    public long G;
    public long G1;
    public long H;
    public long H1;
    public long I;
    public long I1;
    public long J;
    public long J1;
    public long K;
    public long L;
    public boolean L1;
    public long M;
    public long M1;
    public long N;
    public long N1;
    public long O;
    public long O1;
    public long P;
    public long Q;
    public String Q1;
    public long R;
    public long R0;
    public String R1;
    public long S;
    public long S0;
    public int S1;
    public long T;
    public long T0;
    public int T1;
    public long U0;
    public long U1;
    public long V;
    public long V0;
    public long V1;
    public long W;
    public long W0;
    public long X;
    public int Y;
    public int Z;
    public NetworkStats Z0;
    public b a1;
    public boolean b;
    public long c;
    public long c0;
    public String c2;
    public long d;
    public String d2;
    public long e;
    public final String e1;
    public long f;
    public final int f1;
    public long g;
    public int g1;
    public long h;
    public String h1;
    public long i;
    public String i1;
    public long j;
    public String j1;
    public long k;
    public String k1;
    public long l;
    public String l1;
    public long m;
    public boolean m1;
    public long n;
    public long o;
    public final zx1.e o1;
    public FalcoNetworkAbilitySpan p1;
    public long q;
    public String q1;
    public int r;
    public Map<String, String> r1;
    public long s;
    public String s1;
    public int t;

    @Deprecated
    public int t1;
    public int u;
    public String u1;
    public String v;
    public int v1;
    public boolean w;
    public String y;
    public boolean y1;
    public String z;
    public boolean z1;
    public boolean a = true;
    public int p = 0;
    public int x = 0;
    public String X0 = "";
    public long Y0 = 0;
    public String b1 = "";
    public String c1 = "";
    public String d1 = "";
    public boolean n1 = true;
    public String w1 = "";
    public String x1 = "";
    public String A1 = "";
    public boolean B1 = false;
    public int E1 = 0;
    public long F1 = -1;
    public boolean K1 = false;
    public boolean P1 = false;
    public boolean W1 = false;
    public boolean X1 = false;
    public boolean Y1 = false;
    public boolean Z1 = false;
    public long a2 = 0;
    public int b2 = 0;
    public long e2 = -1;
    public long f2 = -1;
    public int g2 = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.this.f();
        }
    }

    public class b implements Cloneable {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public int k;

        public final Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        public final String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(64, "rbReqTime=");
            sbA.append(this.d);
            sbA.append(",mtopReqTime=");
            sbA.append(this.a);
            sbA.append(",mtopJsonParseTime=");
            sbA.append(this.e);
            sbA.append(",toMainThTime=");
            sbA.append(this.g);
            sbA.append(",mtopDispatchTime=");
            sbA.append(this.i);
            sbA.append(",bizCallbackTime=");
            sbA.append(this.j);
            sbA.append(",isCache=");
            sbA.append(this.k);
            sbA.append(",beforeReqTime=");
            sbA.append(this.b);
            sbA.append(",afterReqTime=");
            sbA.append(this.c);
            sbA.append(",parseTime=");
            sbA.append(this.f);
            sbA.append(",streamFirstResToMainThTime=");
            sbA.append(this.h);
            return sbA.toString();
        }
    }

    public f(zx1.e eVar) {
        this.o1 = eVar;
        int iIncrementAndGet = mtopsdk.common.util.c.a.incrementAndGet() & Integer.MAX_VALUE;
        this.f1 = iIncrementAndGet;
        this.e1 = androidx.appcompat.view.menu.c.a(iIncrementAndGet, "MTOP");
    }

    public static long e() {
        return System.nanoTime() / 1000000;
    }

    public final void a(HashMap map, HashMap map2) {
        HashMap map3 = new HashMap();
        map3.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            if (!TextUtils.isEmpty(str)) {
                map3.put(str, String.valueOf(entry.getValue()));
            }
        }
        String[] strArrF = c3.f(this.b1, "\\$");
        if (strArrF != null && strArrF.length == 2) {
            map3.put("apiname", strArrF[0]);
            map3.put("apiversion", strArrF[1]);
        }
        TBSdkLog.b("mtopsdk.MtopStatistics", this.e1, "[commitCustomStats] customStats=" + map3);
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Page_mtopsdk", 19999, "mtopStat", "", "", map3).build());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c9 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:9:0x0035, B:11:0x0045, B:14:0x004a, B:18:0x0051, B:20:0x0057, B:22:0x005f, B:24:0x0068, B:27:0x00ac, B:28:0x00ae, B:30:0x00b4, B:31:0x00bc, B:33:0x00c0, B:37:0x00cb, B:40:0x00da, B:42:0x00ef, B:44:0x0105, B:45:0x010a, B:47:0x0139, B:48:0x0156, B:50:0x01bf, B:51:0x01c4, B:53:0x01ca, B:54:0x01d9, B:56:0x01dd, B:59:0x01e2, B:64:0x01ee, B:36:0x00c9, B:23:0x0062, B:19:0x0054), top: B:68:0x0035 }] */
    public final void b() {
        long j;
        String str;
        if (Mtop.k) {
            String str2 = this.e1;
            if (str2 != null) {
                StringBuilder sb = new StringBuilder("[falcoId:");
                sb.append(this.q1);
                sb.append("] |MtopStatistics,");
                sb.append(this.X0);
                TBSdkLog.d("mtopsdk", str2, sb.toString());
                c.a(this.p1, "bizFinish", sb.toString());
            }
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.s1;
                if (this.t == -8 || this.w) {
                    requestInfo.ret = 2;
                } else {
                    requestInfo.ret = this.x == 0 ? 1 : 0;
                }
                requestInfo.bizId = !TextUtils.isEmpty(this.u1) ? this.u1 : String.valueOf(this.t1);
                requestInfo.pageIndex = this.v1;
                requestInfo.topic = this.w1;
                requestInfo.pTraceId = this.x1;
                requestInfo.bizReqStart = this.R0;
                requestInfo.bizReqProcessStart = this.S0;
                requestInfo.bizRspProcessStart = this.T0;
                requestInfo.bizRspCbDispatch = this.U0;
                requestInfo.bizRspCbStart = this.V0;
                requestInfo.bizRspCbEnd = this.W0;
                requestInfo.serverTraceId = this.j1;
                requestInfo.isCbMain = this.n1;
                requestInfo.isReqMain = this.z1;
                requestInfo.isReqSync = this.y1;
                requestInfo.bizErrorCode = this.v;
                requestInfo.isStreamMode = this.A;
                if (this.p == 1) {
                    requestInfo.protocolType = "cache";
                }
                if (i() != null) {
                    requestInfo.deserializeTime = i().e;
                }
                NetworkStats networkStats = this.Z0;
                if (networkStats != null) {
                    j = networkStats.serverRT;
                    if (j <= 0) {
                        j = this.e2;
                    }
                } else {
                    j = this.e2;
                }
                requestInfo.serverRT = j;
                requestInfo.serverBizRT = this.f2;
                requestInfo.serverCrossUnit = this.g2;
                requestInfo.isFromH5 = this.g1 == 1;
                requestInfo.signTime = this.m;
                FullTraceAnalysis.getInstance().commitRequest(this.q1, "mtop", requestInfo);
                Span span = this.p1;
                if (span != null) {
                    span.requestStart(Long.valueOf(this.R0));
                    span.requestProcessStart(Long.valueOf(this.S0));
                    NetworkStats networkStats2 = this.Z0;
                    if (networkStats2 != null) {
                        span.serverRT(networkStats2.serverRT);
                    }
                    span.responseProcessStart(Long.valueOf(this.T0));
                    span.callbackDispatch(Long.valueOf(this.U0));
                    span.callbackStart(Long.valueOf(this.V0));
                    span.callbackEnd(Long.valueOf(this.W0));
                    span.setTag("falcoId", this.q1);
                    NetworkStats networkStats3 = this.Z0;
                    if (networkStats3 != null) {
                        FalcoNetworkAbilitySpan.HOST.set(span, networkStats3.host);
                        FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(span, this.Z0.connectionType);
                        FalcoNetworkAbilitySpan.RETRY_TIMES.set(span, Integer.valueOf(this.Z0.retryTimes));
                    }
                    FalcoNetworkAbilitySpan.API_NAME.set(span, this.b1);
                    FalcoNetworkAbilitySpan.RET.set(span, Integer.valueOf(requestInfo.ret));
                    FalcoNetworkAbilitySpan.BIZ_ID.set(span, requestInfo.bizId);
                    FalcoNetworkAbilitySpan.SERVER_TRACE_ID.set(span, this.j1);
                    FalcoNetworkAbilitySpan.IS_CB_MAIN.set(span, Integer.valueOf(this.n1 ? 1 : 0));
                    FalcoNetworkAbilitySpan.IS_REQ_MAIN.set(span, Integer.valueOf(this.z1 ? 1 : 0));
                    FalcoNetworkAbilitySpan.IS_REQ_SYNC.set(span, Integer.valueOf(this.y1 ? 1 : 0));
                    FalcoSpan.ERROR_CODE.set(span, this.v);
                    FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.set(span, Long.valueOf(this.m));
                    FalcoNetworkAbilitySpan.PAGE_INDEX.set(span, Integer.valueOf(this.v1));
                    FalcoNetworkAbilitySpan.TOPIC.set(span, this.w1);
                    if (this.p == 1) {
                        FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(span, "cache");
                    }
                    if (i() != null) {
                        FalcoNetworkAbilitySpan.DESERIALIZE_TIME.set(span, Long.valueOf(i().e));
                    }
                    if (this.t == -8 || this.w) {
                        str = "cancel";
                    } else {
                        str = this.x == 0 ? "succeed" : "failed";
                    }
                    span.finish(str);
                }
            } catch (Throwable unused) {
                TBSdkLog.d("mtopsdk", this.e1, "FullTrack sdk version not compatible");
            }
        }
    }

    public final void c(HashMap map, HashSet hashSet) {
        if (j2.compareAndSet(false, true)) {
            String str = this.e1;
            try {
                zx1.e eVar = this.o1;
                if (eVar == null) {
                    TBSdkLog.d("mtopsdk.MtopStatistics", str, "[registerMtopSite]register MtopSite error, uploadStats=null");
                } else {
                    eVar.b("mtopsdk", "mtopSiteType", hashSet, null);
                }
            } catch (Throwable th) {
                h.e(th, new StringBuilder("[registerMtopSite] register MtopSite error ---"), "mtopsdk.MtopStatistics", str);
            }
        }
        zx1.e eVar2 = this.o1;
        if (eVar2 != null) {
            eVar2.a("mtopsdk", "mtopSiteType", map, null);
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final void d() {
        this.a = true;
        if (this.b) {
            return;
        }
        if (mtopsdk.common.util.c.f()) {
            e.h(new i7(this, 1));
        } else {
            f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        String str;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        if (this.o1 == null) {
            return;
        }
        if (h2.compareAndSet(false, true)) {
            k();
        }
        try {
            HashMap map = new HashMap();
            map.put("api", this.b1);
            map.put(ANetBridge.RESULT_KEY, this.v);
            map.put("retType", String.valueOf(this.x));
            map.put("httpResponseStatus", String.valueOf(this.t));
            map.put("networkErrorStateCode", String.valueOf(this.u));
            map.put("domain", this.z);
            map.put("reqSource", String.valueOf(this.g1));
            map.put("cacheSwitch", String.valueOf(this.r));
            map.put("cacheHitType", String.valueOf(this.p));
            map.put("clientTraceId", this.h1);
            map.put("serverTraceId", this.i1);
            map.put("pageName", this.l1);
            map.put(MtopJSBridge.MtopJSParam.PAGE_URL, this.k1);
            map.put("backGround", String.valueOf(this.m1 ? 1 : 0));
            map.put("isMain", String.valueOf(this.n1 ? 1 : 0));
            map.put("securityFeature", String.valueOf(mtopsdk.common.util.d.b().y));
            map.put("isPrefetch", String.valueOf(this.K1 ? 1 : 0));
            map.put("handler", String.valueOf(this.L1 ? 1 : 0));
            map.put("instanceId", this.c1);
            map.put("switchToPost", String.valueOf(this.P1 ? 1 : 0));
            map.put("isSignDegraded", String.valueOf(this.W1 ? 1 : 0));
            map.put("isSignDegradedRetry", String.valueOf(this.X1 ? 1 : 0));
            map.put("bizTopic", this.w1);
            map.put("pageIndex", String.valueOf(this.v1));
            map.put("isJsTimeoutEnable", String.valueOf(this.Y1 ? 1 : 0));
            map.put("bizId", !TextUtils.isEmpty(this.u1) ? this.u1 : String.valueOf(this.t1));
            map.put("streamRequest", this.A ? "1" : "0");
            map.put("streamResponse", this.B ? "1" : "0");
            map.put(MtopJSBridge.MtopJSParam.TTID, this.d1);
            map.put("eagleEyeTraceId", this.j1);
            map.put("h5LoginTimeout", String.valueOf(this.Z1));
            map.put("oldFCType", String.valueOf(this.b2));
            map.put("bxAction", this.c2);
            map.put("location", this.d2);
            NetworkStats networkStats = this.Z0;
            if (networkStats != null) {
                map.put("connType", networkStats.connectionType);
                map.put("protocolType", networkStats.connectionType);
                map.put("isSSL", networkStats.isSSL ? "1" : "0");
                map.put("retryTimes", String.valueOf(networkStats.retryTimes));
                map.put("ip_port", networkStats.ip_port);
                map.put("isSessionReused", String.valueOf(networkStats.isSessionReused));
                map.put("isSpdySessionReused", String.valueOf(networkStats.isSpdySessionReused));
                map.put("cdnType", networkStats.cdnType);
            }
            if (Mtop.k) {
                map.put("launchType", String.valueOf(SceneIdentifier.getStartType()));
                map.put("appLaunchExternal", SceneIdentifier.isUrlLaunch() ? "1" : "0");
                map.put("sinceAppLaunchInterval", String.valueOf(this.R0 - SceneIdentifier.getAppLaunchTime()));
                map.put(DeviceHelper.KEY_DEVICE_LEVEL, String.valueOf(SceneIdentifier.getDeviceLevel()));
                if (SceneIdentifier.getStartType() != 1) {
                    map.put("sinceLastLaunchInternal", String.valueOf((int) (SceneIdentifier.getAppLaunchTime() - SceneIdentifier.getLastLaunchTime())));
                }
                String tBSpeedBucket = ABTestCenter.getTBSpeedBucket();
                if (TextUtils.isEmpty(tBSpeedBucket)) {
                    tBSpeedBucket = "0";
                }
                map.put("speedBucket", tBSpeedBucket);
                String uTABTestBucketId = ABTestCenter.getUTABTestBucketId("mtopsdk");
                if (TextUtils.isEmpty(uTABTestBucketId)) {
                    uTABTestBucketId = "0";
                }
                map.put("speedBucketId", uTABTestBucketId);
            }
            HashMap map2 = new HashMap();
            map2.put(ImageStatistics.KEY_TOTAL_TIME, Double.valueOf(this.c));
            Object obj9 = "domain";
            map2.put("networkExeTime", Double.valueOf(this.d));
            map2.put("cacheCostTime", Double.valueOf(this.q));
            map2.put("cacheResponseParseTime", Double.valueOf(this.s));
            map2.put("waitExecuteTime", Double.valueOf(this.e));
            map2.put("waitCallbackTime", Double.valueOf(this.i));
            map2.put("waitExecute2BuildParamTime", Double.valueOf(this.f));
            map2.put("buildParamsTime", Double.valueOf(this.j));
            map2.put("buildParams2NetworkTime", Double.valueOf(this.g));
            map2.put("startCallBack2EndTime", Double.valueOf(this.h));
            map2.put("signTime", Double.valueOf(this.m));
            map2.put("wuaTime", Double.valueOf(this.n));
            map2.put("miniWuaTime", Double.valueOf(this.o));
            map2.put("callbackPocTime", Double.valueOf(this.N1));
            map2.put("allTime", Double.valueOf(this.O1));
            map2.put("requestPocTime", Double.valueOf(this.M1));
            map2.put("responseCount", Double.valueOf(this.C));
            map2.put("responseValidCount", Double.valueOf(this.D));
            map2.put("streamFirstResponseSize", Double.valueOf(this.Y0));
            map2.put("startCallbackDuration", Double.valueOf(this.P));
            map2.put("streamFirstDataCallbackDuration", Double.valueOf(this.R));
            map2.put("startResponseCodeDuration", Double.valueOf(this.O));
            map2.put("streamFirstResCallbackDuration", Double.valueOf(this.S));
            map2.put("streamFirstResCbStartNetDuration", Double.valueOf(this.T));
            map2.put("parseStreamFirstDataDuration", Double.valueOf(this.V));
            map2.put("parseSSEDataDuration", Double.valueOf(this.W));
            map2.put("copyDataDuration", Double.valueOf(this.X));
            map2.put("expansionCount", Double.valueOf(this.Y));
            map2.put("receivedCount", Double.valueOf(this.Z));
            map2.put("findEndDuration", Double.valueOf(this.c0));
            map2.put("receivedNetDuration", Double.valueOf(this.C0));
            map2.put("h5LoginTime", Double.valueOf(this.a2));
            if (networkStats != null) {
                map2.put("processTime", Double.valueOf(networkStats.processTime));
                map2.put("firstDataTime", Double.valueOf(networkStats.firstDataTime));
                obj2 = obj9;
                map2.put("recDataTime", Double.valueOf(networkStats.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                map2.put("revSize", Double.valueOf(networkStats.recvSize));
                Double dValueOf = Double.valueOf(networkStats.dataSpeed);
                map2.put("dataSpeed", dValueOf);
                obj = dValueOf;
            } else {
                obj2 = obj9;
                obj = networkStats;
            }
            b bVar = this.a1;
            Object obj10 = obj;
            if (bVar != null) {
                map2.put("rbReqTime", Double.valueOf(bVar.d));
                map2.put("toMainThTime", Double.valueOf(this.a1.g));
                map2.put("mtopDispatchTime", Double.valueOf(this.a1.i));
                map2.put("bizCallbackTime", Double.valueOf(this.a1.j));
                map2.put("mtopJsonParseTime", Double.valueOf(this.a1.e));
                map2.put("mtopReqTime", Double.valueOf(this.a1.a));
                Double dValueOf2 = Double.valueOf(this.a1.h);
                map2.put("streamFirstResToMainThTime", dValueOf2);
                obj10 = dValueOf2;
            }
            zx1.e eVar = this.o1;
            Object obj11 = obj10;
            if (eVar != null) {
                eVar.a("mtopsdk", "mtopStats", map, map2);
                obj11 = "mtopStats";
            }
            try {
                try {
                    tx1.c cVar = tx1.c.q;
                    if (tx1.c.c()) {
                        a(map, map2);
                    }
                    obj11 = "mtopsdk.MtopStatistics";
                } catch (Throwable th) {
                    th = th;
                    str = obj11;
                    try {
                        TBSdkLog.d(str, this.e1, "[commitStatData] commit mtopStats error ---" + th.toString());
                        z = false;
                    } catch (Throwable th2) {
                        this.a = false;
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                String str2 = "mtopsdk.MtopStatistics";
                TBSdkLog.e(str2, this.e1, "[commitCustomStats] error", th3);
                obj11 = str2;
            }
            if (mtopsdk.mtop.util.a.d(this.v)) {
                obj3 = "instanceId";
                obj4 = r4;
                obj5 = r5;
            } else {
                HashMap map3 = new HashMap();
                map3.put("api", this.b1);
                map3.put(ANetBridge.RESULT_KEY, this.v);
                map3.put("retType", String.valueOf(this.x));
                map3.put("reqSource", String.valueOf(this.g1));
                map3.put("mappingCode", this.y);
                map3.put("httpResponseStatus", String.valueOf(this.t));
                map3.put("networkErrorStateCode", String.valueOf(this.u));
                map3.put(obj2, this.z);
                map3.put("refer", this.k1);
                map3.put("clientTraceId", this.h1);
                map3.put("serverTraceId", this.i1);
                map3.put("eagleEyeTraceId", this.j1);
                obj6 = "pageName";
                map3.put(obj6, this.l1);
                String str3 = this.k1;
                obj7 = MtopJSBridge.MtopJSParam.PAGE_URL;
                map3.put(obj7, str3);
                map3.put("backGround", String.valueOf(this.m1 ? 1 : 0));
                map3.put("isMain", String.valueOf(this.n1 ? 1 : 0));
                map3.put("securityFeature", String.valueOf(mtopsdk.common.util.d.b().y));
                map3.put("isPrefetch", String.valueOf(this.K1 ? 1 : 0));
                obj8 = "instanceId";
                map3.put(obj8, this.c1);
                map3.put("switchToPost", String.valueOf(this.P1 ? 1 : 0));
                map3.put("isSignDegraded", String.valueOf(this.W1 ? 1 : 0));
                map3.put("isSignDegradedRetry", String.valueOf(this.X1 ? 1 : 0));
                map3.put("isJsTimeoutEnable", String.valueOf(this.Y1 ? 1 : 0));
                zx1.e eVar2 = this.o1;
                if (eVar2 != null) {
                    obj5 = obj6;
                    obj4 = obj7;
                    obj3 = obj8;
                    eVar2.a("mtopsdk", "mtopExceptions", map3, null);
                    obj5 = obj6;
                    obj4 = obj7;
                    obj3 = obj8;
                }
            }
            obj5 = obj6;
            obj4 = obj7;
            obj3 = obj8;
            int i = this.t;
            if (i == 419 || i == 420) {
                HashMap map4 = new HashMap();
                map4.put("bizId", !TextUtils.isEmpty(this.u1) ? this.u1 : String.valueOf(this.t1));
                map4.put("pTraceId", this.x1);
                map4.put("api", this.b1);
                map4.put("version", this.b1);
                map4.put(obj2, this.z);
                map4.put("httpResponseStatus", String.valueOf(this.t));
                map4.put("networkErrorStateCode", String.valueOf(this.u));
                map4.put(ANetBridge.RESULT_KEY, this.v);
                map4.put("bxSessionId", this.A1);
                map4.put("bxUI", String.valueOf(this.B1));
                map4.put("bxMainAction", String.valueOf(this.C1));
                map4.put("bxSubAction", String.valueOf(this.D1));
                map4.put("bxRetry", String.valueOf(this.E1));
                map4.put(obj3, this.c1);
                map4.put(obj5, this.l1);
                map4.put(obj4, this.k1);
                HashMap map5 = new HashMap();
                map5.put("bxSleep", Double.valueOf(this.F1));
                map5.put("checkTime", Double.valueOf(this.H1 - this.G1));
                map5.put("processTime", Double.valueOf(this.J1 - this.I1));
                zx1.e eVar3 = this.o1;
                if (eVar3 != null) {
                    eVar3.a("mtopsdk", "baxiaAction", map4, map5);
                }
            }
            z = false;
        } catch (Throwable th4) {
            th = th4;
            str = "mtopsdk.MtopStatistics";
        }
        this.a = z;
    }

    @Deprecated
    public final StatisticData g() {
        if (this.Z0 == null) {
            return null;
        }
        StatisticData statisticData = new StatisticData();
        NetworkStats networkStats = this.Z0;
        statisticData.isRequestSuccess = networkStats.isRequestSuccess;
        statisticData.connectionType = networkStats.connectionType;
        statisticData.oneWayTime_ANet = networkStats.oneWayTime_ANet;
        statisticData.serverRT = networkStats.serverRT;
        statisticData.totalSize = networkStats.recvSize;
        return statisticData;
    }

    public final synchronized b i() {
        try {
            if (this.a1 == null) {
                b bVar = new b();
                bVar.k = 0;
                this.a1 = bVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a1;
    }

    public final void j() {
        long jE = e();
        this.G = jE;
        long j = this.E;
        this.c = jE - j;
        long j3 = this.F;
        this.e = j3 > j ? j3 - j : 0L;
        long j4 = this.H;
        this.q = j4 > 0 ? j4 - j : 0L;
        this.s = this.J - this.I;
        if (this.L == 0) {
            this.L = e();
        }
        long j5 = this.L;
        long j6 = this.K;
        this.d = j5 - j6;
        long j7 = this.M;
        this.i = j7 > j5 ? j7 - j5 : 0L;
        this.f = this.k - this.F;
        this.g = j6 - this.l;
        this.h = this.G - j7;
        long j8 = this.E;
        this.M1 = j6 - j8;
        if (j7 > 0) {
            this.P = j7 - j8;
        }
        long j9 = this.N;
        if (j9 > 0) {
            this.O = j9 - j8;
        }
        long j10 = this.Q;
        if (j10 > 0) {
            this.R = j10 - j8;
            this.T = j10 - j6;
        }
        StringBuilder sbA = androidx.fragment.app.a.a(128, "apiKey=");
        sbA.append(this.b1);
        sbA.append(",httpResponseStatus=");
        sbA.append(this.t);
        sbA.append(",networkErrorStateCode=");
        sbA.append(this.u);
        sbA.append(",retCode=");
        sbA.append(this.v);
        sbA.append(",retType=");
        sbA.append(this.x);
        sbA.append(",reqSource=");
        sbA.append(this.g1);
        sbA.append(",mappingCode=");
        sbA.append(this.y);
        sbA.append(",eagleEyeTraceId=");
        sbA.append(this.j1);
        sbA.append(",isCbMain=");
        sbA.append(this.n1);
        sbA.append(",isReqMain=");
        sbA.append(this.z1);
        sbA.append(",isReqSync=");
        sbA.append(this.y1);
        sbA.append(",mtopTotalTime=");
        sbA.append(this.c);
        sbA.append(",waitExecuteTime=");
        sbA.append(this.e);
        sbA.append(",waitExecute2BuildParamTime=");
        sbA.append(this.f);
        sbA.append(",buildParamsTime=");
        sbA.append(this.j);
        sbA.append(",buildParams2NetworkTime=");
        sbA.append(this.g);
        sbA.append(",networkTotalTime=");
        sbA.append(this.d);
        sbA.append(",waitCallbackTime=");
        sbA.append(this.i);
        sbA.append(",startCallBack2EndTime=");
        sbA.append(this.h);
        sbA.append(",computeSignTime=");
        sbA.append(this.m);
        sbA.append(",computeMiniWuaTime=");
        sbA.append(this.o);
        sbA.append(",computeWuaTime=");
        sbA.append(this.n);
        sbA.append(",cacheSwitch=");
        sbA.append(this.r);
        sbA.append(",cacheHitType=");
        sbA.append(this.p);
        sbA.append(",cacheCostTime=");
        sbA.append(this.q);
        sbA.append(",cacheResponseParseTime=");
        sbA.append(this.s);
        sbA.append(",useSecurityAdapter=");
        sbA.append(tx1.c.r.y);
        sbA.append(",isPrefetch=");
        sbA.append(this.K1);
        sbA.append(",pTraceId=");
        sbA.append(this.x1);
        sbA.append(",isSignDegraded=");
        sbA.append(this.W1);
        sbA.append(",isSignDegradedRetry=");
        sbA.append(this.X1);
        sbA.append(",isJsTimeoutEnable=");
        sbA.append(this.Y1);
        sbA.append(",streamRequest=");
        sbA.append(this.A);
        sbA.append(",streamResponse=");
        sbA.append(this.B);
        sbA.append(",streamFirstResponseSize=");
        sbA.append(this.Y0);
        sbA.append(",responseCount=");
        sbA.append(this.C);
        sbA.append(",responseValidCount=");
        sbA.append(this.D);
        sbA.append(",ttid=");
        sbA.append(this.d1);
        sbA.append(",startResponseCodeDuration=");
        sbA.append(this.O);
        sbA.append(",startCallbackDuration=");
        sbA.append(this.P);
        sbA.append(",streamFirstDataCallbackDuration=");
        sbA.append(this.R);
        sbA.append(",streamFirstResCallbackDuration=");
        sbA.append(this.S);
        sbA.append(",streamFirstResCbStartNetDuration=");
        sbA.append(this.T);
        sbA.append(",parseStreamFirstDataDuration=");
        sbA.append(this.V);
        sbA.append(",parseSSEDataDuration=");
        sbA.append(this.W);
        sbA.append(",copyDataDuration=");
        sbA.append(this.X);
        sbA.append(",expansionCount=");
        sbA.append(this.Y);
        sbA.append(",receivedCount=");
        sbA.append(this.Z);
        sbA.append(",findEndDuration=");
        sbA.append(this.c0);
        sbA.append(",receivedNetDuration=");
        sbA.append(this.C0);
        sbA.append(",h5LoginTimeout=");
        sbA.append(this.Z1);
        sbA.append(",h5LoginTime=");
        sbA.append(this.a2);
        if (this.Z0 != null) {
            sbA.append(",");
            if (c3.c(this.Z0.netStatSum)) {
                sbA.append(this.Z0.sumNetStat());
            } else {
                sbA.append(this.Z0.netStatSum);
            }
        }
        this.X0 = sbA.toString();
        if (this.a && !this.b) {
            if (mtopsdk.common.util.c.f()) {
                e.h(new a());
            } else {
                f();
            }
        }
        String str = this.h1;
        String str2 = this.i1;
        boolean z = TBSdkLog.a;
        try {
            if (TBSdkLog.e != null) {
                TBSdkLog.e.getClass();
                AdapterForTLog.traceLog(str, str2);
            }
        } catch (Throwable unused) {
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopStatistics", this.e1, toString());
        }
    }

    public final void k() {
        String str;
        String str2;
        zx1.e eVar = this.o1;
        String str3 = this.e1;
        if (eVar == null) {
            try {
                TBSdkLog.d("mtopsdk.MtopStatistics", str3, "[registerMtopStats]register MtopStats error, uploadStats=null");
                return;
            } catch (Throwable th) {
                th = th;
                str = "mtopsdk.MtopStatistics";
                str2 = str3;
            }
        } else {
            try {
                HashSet hashSet = new HashSet();
                hashSet.add("api");
                hashSet.add("domain");
                hashSet.add("httpResponseStatus");
                hashSet.add("networkErrorStateCode");
                hashSet.add(ANetBridge.RESULT_KEY);
                hashSet.add("retType");
                hashSet.add("reqSource");
                try {
                    hashSet.add("cacheSwitch");
                    hashSet.add("cacheHitType");
                    hashSet.add("clientTraceId");
                    hashSet.add("serverTraceId");
                    hashSet.add("connType");
                    hashSet.add("protocolType");
                    hashSet.add("cdnType");
                    hashSet.add("isSSL");
                    hashSet.add("retryTimes");
                    hashSet.add("ip_port");
                    hashSet.add("pageName");
                    hashSet.add(MtopJSBridge.MtopJSParam.PAGE_URL);
                    hashSet.add("backGround");
                    hashSet.add("isMain");
                    hashSet.add("isPrefetch");
                    hashSet.add("handler");
                    hashSet.add("instanceId");
                    hashSet.add("switchToPost");
                    hashSet.add("isSignDegraded");
                    hashSet.add("isSignDegradedRetry");
                    hashSet.add("bizTopic");
                    hashSet.add("pageIndex");
                    hashSet.add("isJsTimeoutEnable");
                    hashSet.add("bizId");
                    hashSet.add("streamRequest");
                    hashSet.add("streamResponse");
                    hashSet.add(MtopJSBridge.MtopJSParam.TTID);
                    hashSet.add("eagleEyeTraceId");
                    hashSet.add("h5LoginTimeout");
                    hashSet.add("oldFCType");
                    hashSet.add("bxAction");
                    hashSet.add("location");
                    hashSet.add("isSessionReused");
                    hashSet.add("isSpdySessionReused");
                    hashSet.add("launchType");
                    hashSet.add("appLaunchExternal");
                    hashSet.add("sinceAppLaunchInterval");
                    hashSet.add(DeviceHelper.KEY_DEVICE_LEVEL);
                    hashSet.add("sinceLastLaunchInternal");
                    hashSet.add("securityFeature");
                    hashSet.add("speedBucket");
                    hashSet.add("speedBucketId");
                    HashSet hashSet2 = new HashSet();
                    hashSet2.add(ImageStatistics.KEY_TOTAL_TIME);
                    hashSet2.add("waitExecuteTime");
                    hashSet2.add("waitExecute2BuildParamTime");
                    hashSet2.add("buildParamsTime");
                    hashSet2.add("buildParams2NetworkTime");
                    hashSet2.add("networkExeTime");
                    hashSet2.add("waitCallbackTime");
                    hashSet2.add("startCallBack2EndTime");
                    hashSet2.add("cacheCostTime");
                    hashSet2.add("cacheResponseParseTime");
                    hashSet2.add("signTime");
                    hashSet2.add("wuaTime");
                    hashSet2.add("miniWuaTime");
                    hashSet2.add("requestPocTime");
                    hashSet2.add("callbackPocTime");
                    hashSet2.add("allTime");
                    hashSet2.add("responseCount");
                    hashSet2.add("responseValidCount");
                    hashSet2.add("streamFirstResponseSize");
                    hashSet2.add("startCallbackDuration");
                    hashSet2.add("streamFirstDataCallbackDuration");
                    hashSet2.add("startResponseCodeDuration");
                    hashSet2.add("streamFirstResCallbackDuration");
                    hashSet2.add("streamFirstResCbStartNetDuration");
                    hashSet2.add("parseStreamFirstDataDuration");
                    hashSet2.add("parseSSEDataDuration");
                    hashSet2.add("copyDataDuration");
                    hashSet2.add("expansionCount");
                    hashSet2.add("receivedCount");
                    hashSet2.add("findEndDuration");
                    hashSet2.add("receivedNetDuration");
                    hashSet2.add("h5LoginTime");
                    hashSet2.add("rbReqTime");
                    hashSet2.add("toMainThTime");
                    hashSet2.add("mtopDispatchTime");
                    hashSet2.add("bizCallbackTime");
                    hashSet2.add("mtopJsonParseTime");
                    hashSet2.add("mtopReqTime");
                    hashSet2.add("streamFirstResToMainThTime");
                    hashSet2.add("processTime");
                    hashSet2.add("firstDataTime");
                    hashSet2.add("recDataTime");
                    hashSet2.add("revSize");
                    hashSet2.add("dataSpeed");
                    hashSet2.add("oneWayTime_ANet");
                    hashSet2.add("serverRT");
                    eVar.b("mtopsdk", "mtopStats", hashSet, hashSet2);
                    HashSet hashSet3 = new HashSet();
                    hashSet3.add("api");
                    hashSet3.add("domain");
                    hashSet3.add(ANetBridge.RESULT_KEY);
                    hashSet3.add("retType");
                    hashSet3.add("reqSource");
                    hashSet3.add("mappingCode");
                    hashSet3.add("httpResponseStatus");
                    hashSet3.add("networkErrorStateCode");
                    hashSet3.add("refer");
                    hashSet3.add("clientTraceId");
                    hashSet3.add("serverTraceId");
                    hashSet3.add("eagleEyeTraceId");
                    hashSet3.add("pageName");
                    hashSet3.add(MtopJSBridge.MtopJSParam.PAGE_URL);
                    hashSet3.add("backGround");
                    hashSet3.add("securityFeature");
                    hashSet3.add("instanceId");
                    hashSet3.add("switchToPost");
                    eVar.b("mtopsdk", "mtopExceptions", hashSet3, null);
                    HashSet hashSet4 = new HashSet();
                    hashSet4.add("bizId");
                    hashSet4.add("pTraceId");
                    hashSet4.add("api");
                    hashSet4.add("version");
                    hashSet4.add("domain");
                    hashSet4.add("httpResponseStatus");
                    hashSet4.add("networkErrorStateCode");
                    hashSet4.add(ANetBridge.RESULT_KEY);
                    hashSet4.add("bxSessionId");
                    hashSet4.add("bxUI");
                    hashSet4.add("bxMainAction");
                    hashSet4.add("bxSubAction");
                    hashSet4.add("bxRetry");
                    hashSet4.add("instanceId");
                    hashSet4.add("pageName");
                    hashSet4.add(MtopJSBridge.MtopJSParam.PAGE_URL);
                    HashSet hashSet5 = new HashSet();
                    hashSet5.add("bxSleep");
                    hashSet5.add("checkTime");
                    hashSet5.add("processTime");
                    eVar.b("mtopsdk", "baxiaAction", hashSet4, hashSet5);
                    str = "mtopsdk.MtopStatistics";
                    str2 = str3;
                    try {
                        TBSdkLog.g(str, str2, "[registerMtopStats]register MtopStats executed.uploadStats=" + eVar);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "mtopsdk.MtopStatistics";
                    str2 = str3;
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = str3;
                str = "mtopsdk.MtopStatistics";
            }
        }
        h.e(th, new StringBuilder("[registerMtopStats] register MtopStats error ---"), str, str2);
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "MtopStatistics ");
        sbA.append(hashCode());
        sbA.append("[SumStat(ms)]:");
        sbA.append(this.X0);
        if (this.a1 != null) {
            sbA.append(" [rbStatData]:");
            sbA.append(this.a1);
        }
        return sbA.toString();
    }
}
