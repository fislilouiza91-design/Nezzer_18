package gy1;

import android.text.TextUtils;
import com.braintreepayments.api.c3;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.opentracing.api.Span;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.tbdeviceevaluator.DeviceHelper;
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
public final class b implements Cloneable {
    public static volatile AtomicBoolean S0 = new AtomicBoolean(false);
    public long A;
    public long B;
    public long C;
    public String C0;
    public long D;
    public long E;
    public long F;
    public long G;
    public NetworkStats I;
    public C0072b J;
    public final String K;
    public final int L;
    public String M;
    public String N;
    public final zx1.e O;
    public FalcoNetworkAbilitySpan P;
    public String Q;
    public String R;
    public String R0;
    public String S;
    public long T;
    public long V;
    public long W;
    public String X;
    public String Y;
    public String Z;
    public long b;
    public long c;
    public String c0;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public int q;
    public int r;
    public String s;
    public boolean t;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;
    public boolean a = true;
    public int u = 0;
    public String H = "";

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.d();
        }
    }

    /* JADX INFO: renamed from: gy1.b$b, reason: collision with other inner class name */
    public class C0072b implements Cloneable {
        public long a;
        public long b;
        public long c;

        public final Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        public final String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(64, ",mtopReqTime=");
            sbA.append(this.a);
            sbA.append(",mtopDispatchTime=");
            sbA.append(this.b);
            sbA.append(",bizCallbackTime=");
            sbA.append(this.c);
            return sbA.toString();
        }
    }

    public b(zx1.e eVar) {
        this.O = eVar;
        int iIncrementAndGet = mtopsdk.common.util.c.b.incrementAndGet() & Integer.MAX_VALUE;
        this.L = iIncrementAndGet;
        this.K = androidx.appcompat.view.menu.c.a(iIncrementAndGet, "SSR");
    }

    public static long c() {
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
        TBSdkLog.b("ssr.MtopSsrStatistics", this.K, "[commitCustomStats] customStats=" + map3);
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Page_mtopsdk", 19999, "mtopStat", "", "", map3).build());
    }

    public final void b() {
        String str;
        if (Mtop.k) {
            String str2 = this.K;
            if (str2 != null) {
                StringBuilder sb = new StringBuilder("[falcoId:");
                sb.append(this.Q);
                sb.append("] |MtopSsrStatistics,");
                sb.append(this.H);
                TBSdkLog.d("mtopsdk_ssr", str2, sb.toString());
                h.a(this.P, "bizFinish", sb.toString());
            }
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.R;
                requestInfo.host = this.S;
                if (this.q == -8 || this.t) {
                    requestInfo.ret = 2;
                } else {
                    requestInfo.ret = this.u == 0 ? 1 : 0;
                }
                requestInfo.bizReqStart = this.B;
                requestInfo.bizReqProcessStart = this.C;
                requestInfo.bizRspProcessStart = this.D;
                requestInfo.bizRspCbDispatch = this.E;
                requestInfo.bizRspCbStart = this.F;
                requestInfo.bizRspCbEnd = this.G;
                requestInfo.serverTraceId = this.N;
                requestInfo.bizErrorCode = this.s;
                requestInfo.signTime = this.l;
                FullTraceAnalysis.getInstance().commitRequest(this.Q, "mtop_ssr", requestInfo);
                Span span = this.P;
                if (span != null) {
                    span.requestStart(Long.valueOf(this.B));
                    span.requestProcessStart(Long.valueOf(this.C));
                    NetworkStats networkStats = this.I;
                    if (networkStats != null) {
                        span.serverRT(networkStats.serverRT);
                    }
                    span.responseProcessStart(Long.valueOf(this.D));
                    span.callbackDispatch(Long.valueOf(this.E));
                    span.callbackStart(Long.valueOf(this.F));
                    span.callbackEnd(Long.valueOf(this.G));
                    span.setTag("falcoId", this.Q);
                    NetworkStats networkStats2 = this.I;
                    if (networkStats2 != null) {
                        FalcoNetworkAbilitySpan.HOST.set(span, networkStats2.host);
                        FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(span, this.I.connectionType);
                        FalcoNetworkAbilitySpan.RETRY_TIMES.set(span, Integer.valueOf(this.I.retryTimes));
                    }
                    FalcoNetworkAbilitySpan.RET.set(span, Integer.valueOf(requestInfo.ret));
                    FalcoNetworkAbilitySpan.BIZ_ID.set(span, requestInfo.bizId);
                    FalcoNetworkAbilitySpan.SERVER_TRACE_ID.set(span, this.N);
                    FalcoSpan.ERROR_CODE.set(span, this.s);
                    FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.set(span, Long.valueOf(this.l));
                    if (this.q == -8 || this.t) {
                        str = "cancel";
                    } else {
                        str = this.u == 0 ? "succeed" : "failed";
                    }
                    span.finish(str);
                }
            } catch (Throwable unused) {
                TBSdkLog.d("mtopsdk_ssr", this.K, "FullTrack sdk version not compatible");
            }
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* JADX WARN: Code duplicated, block: B:156:0x036d A[Catch: all -> 0x0384, TryCatch #21 {all -> 0x0384, blocks: (B:154:0x0306, B:156:0x036d, B:163:0x038a, B:164:0x03bc, B:166:0x045f, B:167:0x04bf, B:169:0x04c3, B:170:0x04eb, B:172:0x04ef, B:180:0x0504, B:173:0x04f6, B:175:0x04fc), top: B:232:0x0306, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x037f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0387  */
    /* JADX WARN: Code duplicated, block: B:166:0x045f A[Catch: all -> 0x0384, TryCatch #21 {all -> 0x0384, blocks: (B:154:0x0306, B:156:0x036d, B:163:0x038a, B:164:0x03bc, B:166:0x045f, B:167:0x04bf, B:169:0x04c3, B:170:0x04eb, B:172:0x04ef, B:180:0x0504, B:173:0x04f6, B:175:0x04fc), top: B:232:0x0306, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x04c3 A[Catch: all -> 0x0384, TryCatch #21 {all -> 0x0384, blocks: (B:154:0x0306, B:156:0x036d, B:163:0x038a, B:164:0x03bc, B:166:0x045f, B:167:0x04bf, B:169:0x04c3, B:170:0x04eb, B:172:0x04ef, B:180:0x0504, B:173:0x04f6, B:175:0x04fc), top: B:232:0x0306, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x04ef A[Catch: all -> 0x0384, TRY_LEAVE, TryCatch #21 {all -> 0x0384, blocks: (B:154:0x0306, B:156:0x036d, B:163:0x038a, B:164:0x03bc, B:166:0x045f, B:167:0x04bf, B:169:0x04c3, B:170:0x04eb, B:172:0x04ef, B:180:0x0504, B:173:0x04f6, B:175:0x04fc), top: B:232:0x0306, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x04fc A[Catch: all -> 0x0500, TRY_LEAVE, TryCatch #18 {all -> 0x0500, blocks: (B:173:0x04f6, B:175:0x04fc), top: B:226:0x04f6, outer: #21 }] */
    public final void d() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        b bVar;
        boolean z;
        HashMap map;
        NetworkStats networkStats;
        HashMap map2;
        C0072b c0072b;
        zx1.e eVar;
        String str;
        if (this.O == null) {
            return;
        }
        boolean zCompareAndSet = S0.compareAndSet(false, true);
        Object obj6 = "recDataTime";
        Object obj7 = "firstDataTime";
        Object obj8 = "processTime";
        Object obj9 = "mtopReqTime";
        Object obj10 = "bizCallbackTime";
        Object obj11 = "mtopDispatchTime";
        Object obj12 = "firstResponseTime";
        Object obj13 = "allTime";
        Object obj14 = "callbackPocTime";
        Object obj15 = "requestPocTime";
        Object obj16 = "signTime";
        Object obj17 = "startCallBack2EndTime";
        Object obj18 = "waitCallbackTime";
        Object obj19 = "networkExeTime";
        Object obj20 = "buildParams2NetworkTime";
        Object obj21 = "buildParamsTime";
        Object obj22 = "waitExecute2BuildParamTime";
        Object obj23 = "waitExecuteTime";
        Object obj24 = ImageStatistics.KEY_TOTAL_TIME;
        Object obj25 = "cdnType";
        Object obj26 = "isSpdySessionReused";
        Object obj27 = "isSessionReused";
        Object obj28 = DeviceHelper.KEY_DEVICE_LEVEL;
        Object obj29 = "serviceERCorrection";
        Object obj30 = "serviceUnit";
        Object obj31 = "serviceIps";
        Object obj32 = "ip_port";
        Object obj33 = "retryTimes";
        if (zCompareAndSet) {
            String str2 = this.K;
            zx1.e eVar2 = this.O;
            try {
                if (eVar2 == null) {
                    TBSdkLog.d("ssr.MtopSsrStatistics", str2, "[registerMtopStats]register MtopStats error, uploadStats=null");
                    obj = "isSSL";
                    obj2 = "serviceDomain";
                    obj3 = "tokenValid";
                    obj4 = "protocolType";
                    obj5 = "connType";
                } else {
                    HashSet hashSet = new HashSet();
                    hashSet.add(ANetBridge.KEY_URL);
                    hashSet.add("domain");
                    hashSet.add("httpResponseStatus");
                    hashSet.add("networkErrorStateCode");
                    hashSet.add(ANetBridge.RESULT_KEY);
                    hashSet.add("retType");
                    hashSet.add("traceId");
                    hashSet.add("serverTraceId");
                    hashSet.add("eagleEyeTraceId");
                    hashSet.add("connType");
                    hashSet.add("protocolType");
                    hashSet.add("isSSL");
                    obj = "isSSL";
                    try {
                        hashSet.add(obj33);
                        obj33 = obj33;
                        try {
                            hashSet.add(obj32);
                            obj32 = obj32;
                            try {
                                hashSet.add("tokenValid");
                                obj4 = "protocolType";
                                try {
                                    hashSet.add("serviceDomain");
                                    obj5 = "connType";
                                    try {
                                        hashSet.add(obj31);
                                        obj31 = obj31;
                                        try {
                                            hashSet.add(obj30);
                                            obj30 = obj30;
                                            try {
                                                hashSet.add(obj29);
                                                obj29 = obj29;
                                                try {
                                                    hashSet.add(obj28);
                                                    obj28 = obj28;
                                                    try {
                                                        hashSet.add(obj27);
                                                        obj27 = obj27;
                                                        try {
                                                            hashSet.add(obj26);
                                                            obj26 = obj26;
                                                            try {
                                                                hashSet.add(obj25);
                                                                obj25 = obj25;
                                                                try {
                                                                    HashSet hashSet2 = new HashSet();
                                                                    obj2 = "serviceDomain";
                                                                    try {
                                                                        hashSet2.add(obj24);
                                                                        obj24 = obj24;
                                                                        try {
                                                                            hashSet2.add(obj23);
                                                                            obj23 = obj23;
                                                                            try {
                                                                                hashSet2.add(obj22);
                                                                                obj22 = obj22;
                                                                                try {
                                                                                    hashSet2.add(obj21);
                                                                                    obj21 = obj21;
                                                                                    try {
                                                                                        hashSet2.add(obj20);
                                                                                        obj20 = obj20;
                                                                                        try {
                                                                                            hashSet2.add(obj19);
                                                                                            obj19 = obj19;
                                                                                            try {
                                                                                                hashSet2.add(obj18);
                                                                                                obj18 = obj18;
                                                                                                try {
                                                                                                    hashSet2.add(obj17);
                                                                                                    obj17 = obj17;
                                                                                                    try {
                                                                                                        hashSet2.add(obj16);
                                                                                                        obj16 = obj16;
                                                                                                        try {
                                                                                                            hashSet2.add(obj15);
                                                                                                            obj15 = obj15;
                                                                                                            try {
                                                                                                                hashSet2.add(obj14);
                                                                                                                obj14 = obj14;
                                                                                                                try {
                                                                                                                    hashSet2.add(obj13);
                                                                                                                    obj13 = obj13;
                                                                                                                    try {
                                                                                                                        hashSet2.add(obj12);
                                                                                                                        obj12 = obj12;
                                                                                                                        try {
                                                                                                                            hashSet2.add("toMainThTime");
                                                                                                                            try {
                                                                                                                                hashSet2.add(obj11);
                                                                                                                                obj11 = obj11;
                                                                                                                                try {
                                                                                                                                    hashSet2.add(obj10);
                                                                                                                                    obj10 = obj10;
                                                                                                                                    try {
                                                                                                                                        hashSet2.add(obj9);
                                                                                                                                        obj9 = obj9;
                                                                                                                                        try {
                                                                                                                                            hashSet2.add(obj8);
                                                                                                                                            obj8 = obj8;
                                                                                                                                            try {
                                                                                                                                                hashSet2.add(obj7);
                                                                                                                                                obj7 = obj7;
                                                                                                                                                try {
                                                                                                                                                    hashSet2.add(obj6);
                                                                                                                                                    obj6 = obj6;
                                                                                                                                                    hashSet2.add("revSize");
                                                                                                                                                    hashSet2.add("sendSize");
                                                                                                                                                    hashSet2.add("dataSpeed");
                                                                                                                                                    hashSet2.add("oneWayTime_ANet");
                                                                                                                                                    hashSet2.add("serverRT");
                                                                                                                                                    obj3 = "tokenValid";
                                                                                                                                                    try {
                                                                                                                                                        eVar2.b("mtopsdk_ssr", "ssrStats", hashSet, hashSet2);
                                                                                                                                                        TBSdkLog.g("ssr.MtopSsrStatistics", str2, "[registerMtopStats]register MtopStats executed.uploadStats=" + eVar2);
                                                                                                                                                    } catch (Throwable th) {
                                                                                                                                                        th = th;
                                                                                                                                                        anet.channel.session.h.e(th, new StringBuilder("[registerMtopStats] register MtopStats error ---"), "ssr.MtopSsrStatistics", str2);
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th2) {
                                                                                                                                                    th = th2;
                                                                                                                                                    obj3 = "tokenValid";
                                                                                                                                                    obj6 = obj6;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th3) {
                                                                                                                                                th = th3;
                                                                                                                                                obj3 = "tokenValid";
                                                                                                                                                obj7 = obj7;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th4) {
                                                                                                                                            th = th4;
                                                                                                                                            obj3 = "tokenValid";
                                                                                                                                            obj8 = obj8;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th5) {
                                                                                                                                        th = th5;
                                                                                                                                        obj3 = "tokenValid";
                                                                                                                                        obj9 = obj9;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th6) {
                                                                                                                                    th = th6;
                                                                                                                                    obj3 = "tokenValid";
                                                                                                                                    obj10 = obj10;
                                                                                                                                }
                                                                                                                            } catch (Throwable th7) {
                                                                                                                                th = th7;
                                                                                                                                obj3 = "tokenValid";
                                                                                                                                obj11 = obj11;
                                                                                                                            }
                                                                                                                        } catch (Throwable th8) {
                                                                                                                            th = th8;
                                                                                                                            obj3 = "tokenValid";
                                                                                                                        }
                                                                                                                    } catch (Throwable th9) {
                                                                                                                        th = th9;
                                                                                                                        obj3 = "tokenValid";
                                                                                                                        obj12 = obj12;
                                                                                                                    }
                                                                                                                } catch (Throwable th10) {
                                                                                                                    th = th10;
                                                                                                                    obj3 = "tokenValid";
                                                                                                                    obj13 = obj13;
                                                                                                                }
                                                                                                            } catch (Throwable th11) {
                                                                                                                th = th11;
                                                                                                                obj3 = "tokenValid";
                                                                                                                obj14 = obj14;
                                                                                                            }
                                                                                                        } catch (Throwable th12) {
                                                                                                            th = th12;
                                                                                                            obj3 = "tokenValid";
                                                                                                            obj15 = obj15;
                                                                                                        }
                                                                                                    } catch (Throwable th13) {
                                                                                                        th = th13;
                                                                                                        obj3 = "tokenValid";
                                                                                                        obj16 = obj16;
                                                                                                    }
                                                                                                } catch (Throwable th14) {
                                                                                                    th = th14;
                                                                                                    obj3 = "tokenValid";
                                                                                                    obj17 = obj17;
                                                                                                }
                                                                                            } catch (Throwable th15) {
                                                                                                th = th15;
                                                                                                obj3 = "tokenValid";
                                                                                                obj18 = obj18;
                                                                                            }
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            obj3 = "tokenValid";
                                                                                            obj19 = obj19;
                                                                                        }
                                                                                    } catch (Throwable th17) {
                                                                                        th = th17;
                                                                                        obj3 = "tokenValid";
                                                                                        obj20 = obj20;
                                                                                    }
                                                                                } catch (Throwable th18) {
                                                                                    th = th18;
                                                                                    obj3 = "tokenValid";
                                                                                    obj21 = obj21;
                                                                                }
                                                                            } catch (Throwable th19) {
                                                                                th = th19;
                                                                                obj3 = "tokenValid";
                                                                                obj22 = obj22;
                                                                            }
                                                                        } catch (Throwable th20) {
                                                                            th = th20;
                                                                            obj3 = "tokenValid";
                                                                            obj23 = obj23;
                                                                        }
                                                                    } catch (Throwable th21) {
                                                                        th = th21;
                                                                        obj3 = "tokenValid";
                                                                        obj24 = obj24;
                                                                    }
                                                                } catch (Throwable th22) {
                                                                    th = th22;
                                                                    obj3 = "tokenValid";
                                                                    obj2 = "serviceDomain";
                                                                }
                                                            } catch (Throwable th23) {
                                                                th = th23;
                                                                obj3 = "tokenValid";
                                                                obj2 = "serviceDomain";
                                                                obj25 = obj25;
                                                            }
                                                        } catch (Throwable th24) {
                                                            th = th24;
                                                            obj3 = "tokenValid";
                                                            obj2 = "serviceDomain";
                                                            obj26 = obj26;
                                                        }
                                                    } catch (Throwable th25) {
                                                        th = th25;
                                                        obj3 = "tokenValid";
                                                        obj2 = "serviceDomain";
                                                        obj27 = obj27;
                                                    }
                                                } catch (Throwable th26) {
                                                    th = th26;
                                                    obj3 = "tokenValid";
                                                    obj2 = "serviceDomain";
                                                    obj28 = obj28;
                                                }
                                            } catch (Throwable th27) {
                                                th = th27;
                                                obj3 = "tokenValid";
                                                obj2 = "serviceDomain";
                                                obj29 = obj29;
                                            }
                                        } catch (Throwable th28) {
                                            th = th28;
                                            obj3 = "tokenValid";
                                            obj2 = "serviceDomain";
                                            obj30 = obj30;
                                        }
                                    } catch (Throwable th29) {
                                        th = th29;
                                        obj3 = "tokenValid";
                                        obj2 = "serviceDomain";
                                        obj31 = obj31;
                                    }
                                } catch (Throwable th30) {
                                    th = th30;
                                    obj3 = "tokenValid";
                                    obj2 = "serviceDomain";
                                    obj5 = "connType";
                                    anet.channel.session.h.e(th, new StringBuilder("[registerMtopStats] register MtopStats error ---"), "ssr.MtopSsrStatistics", str2);
                                    map = new HashMap();
                                    bVar = this;
                                    try {
                                        map.put(ANetBridge.RESULT_KEY, bVar.s);
                                        map.put("retType", String.valueOf(bVar.u));
                                        map.put("httpResponseStatus", String.valueOf(bVar.q));
                                        map.put("networkErrorStateCode", String.valueOf(bVar.r));
                                        map.put("traceId", bVar.Q);
                                        map.put("serverTraceId", bVar.M);
                                        map.put("eagleEyeTraceId", bVar.N);
                                        map.put(ANetBridge.KEY_URL, bVar.R);
                                        map.put("domain", bVar.S);
                                        map.put(obj3, bVar.X);
                                        map.put(obj2, bVar.Y);
                                        map.put(obj31, bVar.Z);
                                        map.put(obj30, bVar.c0);
                                        map.put(obj29, bVar.C0);
                                        map.put(obj28, bVar.R0);
                                        networkStats = bVar.I;
                                        if (networkStats != null) {
                                            map.put(obj5, networkStats.connectionType);
                                            map.put(obj4, networkStats.connectionType);
                                            if (networkStats.isSSL) {
                                                str = "1";
                                            } else {
                                                str = "0";
                                            }
                                            map.put(obj, str);
                                            map.put(obj33, String.valueOf(networkStats.retryTimes));
                                            map.put(obj32, networkStats.ip_port);
                                            map.put(obj27, String.valueOf(networkStats.isSessionReused));
                                            map.put(obj26, String.valueOf(networkStats.isSpdySessionReused));
                                            map.put(obj25, networkStats.cdnType);
                                        }
                                        map2 = new HashMap();
                                        map2.put(obj24, Double.valueOf(bVar.b));
                                        map2.put(obj19, Double.valueOf(bVar.c));
                                        map2.put(obj23, Double.valueOf(bVar.d));
                                        map2.put(obj18, Double.valueOf(bVar.h));
                                        map2.put(obj22, Double.valueOf(bVar.e));
                                        map2.put(obj21, Double.valueOf(bVar.i));
                                        map2.put(obj20, Double.valueOf(bVar.f));
                                        map2.put(obj17, Double.valueOf(bVar.g));
                                        map2.put(obj16, Double.valueOf(bVar.l));
                                        map2.put(obj14, Double.valueOf(bVar.V));
                                        map2.put(obj13, Double.valueOf(bVar.W));
                                        map2.put(obj15, Double.valueOf(bVar.T));
                                        map2.put(obj12, Double.valueOf(bVar.o));
                                        if (networkStats != null) {
                                            map2.put(obj8, Double.valueOf(networkStats.processTime));
                                            map2.put(obj7, Double.valueOf(networkStats.firstDataTime));
                                            map2.put(obj6, Double.valueOf(networkStats.recDataTime));
                                            map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                                            map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                                            map2.put("sendSize", Double.valueOf(networkStats.sendSize));
                                            map2.put("revSize", Double.valueOf(networkStats.recvSize));
                                            map2.put("dataSpeed", Double.valueOf(networkStats.dataSpeed));
                                        }
                                        c0072b = bVar.J;
                                        if (c0072b != null) {
                                            map2.put(obj11, Double.valueOf(c0072b.b));
                                            map2.put(obj10, Double.valueOf(bVar.J.c));
                                            map2.put(obj9, Double.valueOf(bVar.J.a));
                                        }
                                        eVar = bVar.O;
                                        if (eVar != null) {
                                            eVar.a("mtopsdk_ssr", "ssrStats", map, map2);
                                        }
                                        try {
                                            if (tx1.c.r.Y) {
                                                bVar.a(map, map2);
                                            }
                                        } catch (Throwable th31) {
                                            TBSdkLog.e("ssr.MtopSsrStatistics", bVar.K, "[commitCustomStats] error", th31);
                                        }
                                        z = false;
                                    } catch (Throwable th32) {
                                        th = th32;
                                        try {
                                            TBSdkLog.d("ssr.MtopSsrStatistics", bVar.K, "[commitStatData] commit mtopStats error ---" + th.toString());
                                            z = false;
                                        } catch (Throwable th33) {
                                            bVar.a = false;
                                            throw th33;
                                        }
                                    }
                                    bVar.a = z;
                                }
                            } catch (Throwable th34) {
                                th = th34;
                                obj3 = "tokenValid";
                                obj4 = "protocolType";
                                obj2 = "serviceDomain";
                            }
                        } catch (Throwable th35) {
                            th = th35;
                            obj32 = obj32;
                            obj2 = "serviceDomain";
                            obj3 = "tokenValid";
                            obj4 = "protocolType";
                            obj5 = "connType";
                            anet.channel.session.h.e(th, new StringBuilder("[registerMtopStats] register MtopStats error ---"), "ssr.MtopSsrStatistics", str2);
                            map = new HashMap();
                            bVar = this;
                            map.put(ANetBridge.RESULT_KEY, bVar.s);
                            map.put("retType", String.valueOf(bVar.u));
                            map.put("httpResponseStatus", String.valueOf(bVar.q));
                            map.put("networkErrorStateCode", String.valueOf(bVar.r));
                            map.put("traceId", bVar.Q);
                            map.put("serverTraceId", bVar.M);
                            map.put("eagleEyeTraceId", bVar.N);
                            map.put(ANetBridge.KEY_URL, bVar.R);
                            map.put("domain", bVar.S);
                            map.put(obj3, bVar.X);
                            map.put(obj2, bVar.Y);
                            map.put(obj31, bVar.Z);
                            map.put(obj30, bVar.c0);
                            map.put(obj29, bVar.C0);
                            map.put(obj28, bVar.R0);
                            networkStats = bVar.I;
                            if (networkStats != null) {
                                map.put(obj5, networkStats.connectionType);
                                map.put(obj4, networkStats.connectionType);
                                if (networkStats.isSSL) {
                                    str = "1";
                                } else {
                                    str = "0";
                                }
                                map.put(obj, str);
                                map.put(obj33, String.valueOf(networkStats.retryTimes));
                                map.put(obj32, networkStats.ip_port);
                                map.put(obj27, String.valueOf(networkStats.isSessionReused));
                                map.put(obj26, String.valueOf(networkStats.isSpdySessionReused));
                                map.put(obj25, networkStats.cdnType);
                            }
                            map2 = new HashMap();
                            map2.put(obj24, Double.valueOf(bVar.b));
                            map2.put(obj19, Double.valueOf(bVar.c));
                            map2.put(obj23, Double.valueOf(bVar.d));
                            map2.put(obj18, Double.valueOf(bVar.h));
                            map2.put(obj22, Double.valueOf(bVar.e));
                            map2.put(obj21, Double.valueOf(bVar.i));
                            map2.put(obj20, Double.valueOf(bVar.f));
                            map2.put(obj17, Double.valueOf(bVar.g));
                            map2.put(obj16, Double.valueOf(bVar.l));
                            map2.put(obj14, Double.valueOf(bVar.V));
                            map2.put(obj13, Double.valueOf(bVar.W));
                            map2.put(obj15, Double.valueOf(bVar.T));
                            map2.put(obj12, Double.valueOf(bVar.o));
                            if (networkStats != null) {
                                map2.put(obj8, Double.valueOf(networkStats.processTime));
                                map2.put(obj7, Double.valueOf(networkStats.firstDataTime));
                                map2.put(obj6, Double.valueOf(networkStats.recDataTime));
                                map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                                map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                                map2.put("sendSize", Double.valueOf(networkStats.sendSize));
                                map2.put("revSize", Double.valueOf(networkStats.recvSize));
                                map2.put("dataSpeed", Double.valueOf(networkStats.dataSpeed));
                            }
                            c0072b = bVar.J;
                            if (c0072b != null) {
                                map2.put(obj11, Double.valueOf(c0072b.b));
                                map2.put(obj10, Double.valueOf(bVar.J.c));
                                map2.put(obj9, Double.valueOf(bVar.J.a));
                            }
                            eVar = bVar.O;
                            if (eVar != null) {
                                eVar.a("mtopsdk_ssr", "ssrStats", map, map2);
                            }
                            if (tx1.c.r.Y) {
                                bVar.a(map, map2);
                            }
                            z = false;
                            bVar.a = z;
                        }
                    } catch (Throwable th36) {
                        th = th36;
                        obj33 = obj33;
                    }
                }
            } catch (Throwable th37) {
                th = th37;
                obj = "isSSL";
            }
        } else {
            obj = "isSSL";
            obj2 = "serviceDomain";
            obj3 = "tokenValid";
            obj4 = "protocolType";
            obj5 = "connType";
        }
        try {
            map = new HashMap();
            bVar = this;
            map.put(ANetBridge.RESULT_KEY, bVar.s);
            map.put("retType", String.valueOf(bVar.u));
            map.put("httpResponseStatus", String.valueOf(bVar.q));
            map.put("networkErrorStateCode", String.valueOf(bVar.r));
            map.put("traceId", bVar.Q);
            map.put("serverTraceId", bVar.M);
            map.put("eagleEyeTraceId", bVar.N);
            map.put(ANetBridge.KEY_URL, bVar.R);
            map.put("domain", bVar.S);
            map.put(obj3, bVar.X);
            map.put(obj2, bVar.Y);
            map.put(obj31, bVar.Z);
            map.put(obj30, bVar.c0);
            map.put(obj29, bVar.C0);
            map.put(obj28, bVar.R0);
            networkStats = bVar.I;
            if (networkStats != null) {
                map.put(obj5, networkStats.connectionType);
                map.put(obj4, networkStats.connectionType);
                if (networkStats.isSSL) {
                    str = "1";
                } else {
                    str = "0";
                }
                map.put(obj, str);
                map.put(obj33, String.valueOf(networkStats.retryTimes));
                map.put(obj32, networkStats.ip_port);
                map.put(obj27, String.valueOf(networkStats.isSessionReused));
                map.put(obj26, String.valueOf(networkStats.isSpdySessionReused));
                map.put(obj25, networkStats.cdnType);
            }
            map2 = new HashMap();
            map2.put(obj24, Double.valueOf(bVar.b));
            map2.put(obj19, Double.valueOf(bVar.c));
            map2.put(obj23, Double.valueOf(bVar.d));
            map2.put(obj18, Double.valueOf(bVar.h));
            map2.put(obj22, Double.valueOf(bVar.e));
            map2.put(obj21, Double.valueOf(bVar.i));
            map2.put(obj20, Double.valueOf(bVar.f));
            map2.put(obj17, Double.valueOf(bVar.g));
            map2.put(obj16, Double.valueOf(bVar.l));
            map2.put(obj14, Double.valueOf(bVar.V));
            map2.put(obj13, Double.valueOf(bVar.W));
            map2.put(obj15, Double.valueOf(bVar.T));
            map2.put(obj12, Double.valueOf(bVar.o));
            if (networkStats != null) {
                map2.put(obj8, Double.valueOf(networkStats.processTime));
                map2.put(obj7, Double.valueOf(networkStats.firstDataTime));
                map2.put(obj6, Double.valueOf(networkStats.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                map2.put("sendSize", Double.valueOf(networkStats.sendSize));
                map2.put("revSize", Double.valueOf(networkStats.recvSize));
                map2.put("dataSpeed", Double.valueOf(networkStats.dataSpeed));
            }
            c0072b = bVar.J;
            if (c0072b != null) {
                map2.put(obj11, Double.valueOf(c0072b.b));
                map2.put(obj10, Double.valueOf(bVar.J.c));
                map2.put(obj9, Double.valueOf(bVar.J.a));
            }
            eVar = bVar.O;
            if (eVar != null) {
                eVar.a("mtopsdk_ssr", "ssrStats", map, map2);
            }
            if (tx1.c.r.Y) {
                bVar.a(map, map2);
            }
            z = false;
        } catch (Throwable th38) {
            th = th38;
            bVar = this;
        }
        bVar.a = z;
    }

    public final synchronized C0072b e() {
        try {
            if (this.J == null) {
                this.J = new C0072b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.J;
    }

    public final void f() {
        long jC = c();
        this.x = jC;
        long j = this.v;
        this.b = jC - j;
        long j2 = this.w;
        this.d = j2 > j ? j2 - j : 0L;
        if (this.z == 0) {
            this.z = c();
        }
        if (this.p == 0) {
            this.p = c();
        }
        long j3 = this.p;
        long j4 = this.v;
        this.o = j3 - j4;
        long j5 = this.z;
        long j6 = this.y;
        this.c = j5 - j6;
        long j7 = this.A;
        this.h = j7 > j5 ? j7 - j5 : 0L;
        this.e = this.j - this.w;
        this.f = j6 - this.k;
        this.g = this.x - j7;
        this.T = j6 - j4;
        StringBuilder sbA = androidx.fragment.app.a.a(128, "url=");
        sbA.append(this.R);
        sbA.append(",httpResponseStatus=");
        sbA.append(this.q);
        sbA.append(",networkErrorStateCode=");
        sbA.append(this.r);
        sbA.append(",retCode=");
        sbA.append(this.s);
        sbA.append(",retType=");
        sbA.append(this.u);
        sbA.append(",eagleEyeTraceId=");
        sbA.append(this.N);
        sbA.append(",ssrTotalTime=");
        sbA.append(this.b);
        sbA.append(",waitExecuteTime=");
        sbA.append(this.d);
        sbA.append(",waitExecute2BuildParamTime=");
        sbA.append(this.e);
        sbA.append(",buildParamsTime=");
        sbA.append(this.i);
        sbA.append(",buildParams2NetworkTime=");
        sbA.append(this.f);
        sbA.append(",networkTotalTime=");
        sbA.append(this.c);
        sbA.append(",waitCallbackTime=");
        sbA.append(this.h);
        sbA.append(",startCallBack2EndTime=");
        sbA.append(this.g);
        sbA.append(",computeSignTime=");
        sbA.append(this.l);
        sbA.append(",firstResponseTime=");
        sbA.append(this.o);
        sbA.append(",tokenValid=");
        sbA.append(this.X);
        sbA.append(",serviceDomain=");
        sbA.append(this.Y);
        sbA.append(",serviceIps=");
        sbA.append(this.Z);
        sbA.append(",serviceUnit=");
        sbA.append(this.c0);
        sbA.append(",serviceERCorrection=");
        sbA.append(this.C0);
        sbA.append(",deviceLevel=");
        sbA.append(this.R0);
        if (this.I != null) {
            sbA.append(",");
            if (c3.c(this.I.netStatSum)) {
                sbA.append(this.I.sumNetStat());
            } else {
                sbA.append(this.I.netStatSum);
            }
        }
        this.H = sbA.toString();
        if (this.a) {
            if (mtopsdk.common.util.c.f()) {
                mtopsdk.mtop.util.e.h(new a());
            } else {
                d();
            }
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("ssr.MtopSsrStatistics", this.K, toString());
        }
    }

    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "MtopSsrStatistics ");
        sbA.append(hashCode());
        sbA.append("[SumStat(ms)]:");
        sbA.append(this.H);
        if (this.J != null) {
            sbA.append(" [rbStatData]:");
            sbA.append(this.J);
        }
        return sbA.toString();
    }
}
