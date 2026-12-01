package anetwork.channel.unified;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import anet.channel.NoAvailStrategyException;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.o;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.http.NetworkSdkSetting;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.FlowCenter;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements anetwork.channel.unified.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CopyOnWriteArrayList f4391o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Cache f4393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cache.Entry f4394c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4397f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile AtomicBoolean f4400i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteArrayOutputStream f4395d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile l3.a f4398g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f4399h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4401j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4402k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4403l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4404m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f4405n = null;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-214103821")) {
                iSurgeon.surgeon$dispatch("-214103821", new Object[]{this});
            } else {
                t3.b.f(0, f.this);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SessionCenter f4407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u3.i f4408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RequestStatistic f4409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u3.i f4410d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f4411e;

        public b(SessionCenter sessionCenter, u3.i iVar, RequestStatistic requestStatistic, u3.i iVar2, boolean z10) {
            this.f4407a = sessionCenter;
            this.f4408b = iVar;
            this.f4409c = requestStatistic;
            this.f4410d = iVar2;
            this.f4411e = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2021558284")) {
                iSurgeon.surgeon$dispatch("-2021558284", new Object[]{this});
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            SessionCenter sessionCenter = this.f4407a;
            u3.i iVar = this.f4408b;
            boolean z10 = w3.b.f16707a;
            anet.channel.k kVar = sessionCenter.get(iVar, 1, 3000);
            this.f4409c.connWaitTime = System.currentTimeMillis() - jCurrentTimeMillis;
            this.f4409c.spdyRequestSend = kVar != null;
            g gVar = f.this.f4392a;
            ALog.f("anet.NetworkTask", "tryGetSession wait use LONG_LINK", gVar.f4421c, "currRetryTimes", Integer.valueOf(gVar.f4419a.f4335f), "hasGetSession", Boolean.valueOf(kVar != null), "waitTime", Long.valueOf(this.f4409c.connWaitTime));
            anet.channel.k kVarB = f.this.b(kVar, this.f4407a, this.f4410d, this.f4411e);
            if (kVarB instanceof anet.channel.session.i) {
                this.f4409c.amdcMissType = 2;
            }
            f fVar = f.this;
            fVar.a(kVarB, fVar.f4392a.f4419a.f4331b);
        }
    }

    public class c implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l3.c f4413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RequestStatistic f4414b;

        public c(l3.c cVar, RequestStatistic requestStatistic) {
            this.f4413a = cVar;
            this.f4414b = requestStatistic;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-713098580")) {
                iSurgeon.surgeon$dispatch("-713098580", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            if (f.this.f4400i.get()) {
                return;
            }
            if (f.this.f4392a.f4424f == null || !f.this.f4392a.f4424f.b()) {
                if (f.this.f4392a.f4425g == null || !f.this.f4392a.f4425g.b()) {
                    f.this.getClass();
                    f fVar = f.this;
                    if (fVar.f4402k == 0) {
                        ALog.f("anet.NetworkTask", "[onDataReceive] receive first data chunk!", fVar.f4392a.f4421c, new Object[0]);
                    }
                    if (z10) {
                        ALog.f("anet.NetworkTask", "[onDataReceive] receive last data chunk!", f.this.f4392a.f4421c, new Object[0]);
                    }
                    f fVar2 = f.this;
                    int i10 = fVar2.f4402k + 1;
                    fVar2.f4402k = i10;
                    try {
                        d dVar = fVar2.f4405n;
                        if (dVar != null) {
                            dVar.f4418c.add(aVar);
                            if (this.f4414b.recDataSize > PlaybackStateCompat.ACTION_PREPARE_FROM_URI || z10) {
                                f fVar3 = f.this;
                                fVar3.f4402k = fVar3.f4405n.a(fVar3.f4392a.f4420b, fVar3.f4401j);
                                f fVar4 = f.this;
                                fVar4.f4403l = true;
                                fVar4.f4404m = fVar4.f4402k > 1;
                                fVar4.f4405n = null;
                            }
                        } else {
                            fVar2.f4392a.f4420b.onDataReceiveSize(i10, fVar2.f4401j, aVar);
                            f.this.f4404m = true;
                        }
                        ByteArrayOutputStream byteArrayOutputStream = f.this.f4395d;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.write(aVar.f14a, 0, aVar.f16c);
                            if (z10) {
                                String strC = f.this.f4392a.f4419a.c();
                                f fVar5 = f.this;
                                fVar5.f4394c.data = fVar5.f4395d.toByteArray();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                f fVar6 = f.this;
                                ((b3.a) fVar6.f4393b).b(strC, fVar6.f4394c);
                                ALog.f("anet.NetworkTask", "write cache", f.this.f4392a.f4421c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(f.this.f4394c.data.length), "key", strC);
                            }
                        }
                    } catch (Exception e10) {
                        ALog.g("anet.NetworkTask", "[onDataReceive] error.", f.this.f4392a.f4421c, e10, new Object[0]);
                    }
                }
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            String strValueOf;
            DefaultFinishEvent defaultFinishEvent;
            int i11 = 3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1048177138")) {
                iSurgeon.surgeon$dispatch("1048177138", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            if (f.this.f4400i.getAndSet(true)) {
                return;
            }
            if (f.this.f4392a.f4424f == null || !f.this.f4392a.f4424f.b()) {
                if (f.this.f4392a.f4425g == null || !f.this.f4392a.f4425g.b()) {
                    f.this.getClass();
                    ALog.f("anet.NetworkTask", "[onFinish]", f.this.f4392a.f4421c, "code", Integer.valueOf(i10), "msg", str);
                    if (i10 < 0) {
                        try {
                            if (f.this.f4392a.f4419a.d()) {
                                f fVar = f.this;
                                if (!fVar.f4403l && !fVar.f4404m) {
                                    ALog.e("anet.NetworkTask", "clear response buffer and retry", fVar.f4392a.f4421c, new Object[0]);
                                    d dVar = f.this.f4405n;
                                    if (dVar != null) {
                                        if (!dVar.f4418c.isEmpty()) {
                                            i11 = 4;
                                        }
                                        requestStatistic.roaming = i11;
                                        f.this.f4405n.b();
                                        f.this.f4405n = null;
                                    }
                                    if (f.this.f4392a.f4419a.f4335f == 0) {
                                        requestStatistic.firstProtocol = requestStatistic.protocolType;
                                        requestStatistic.firstErrorCode = requestStatistic.tnetErrorCode != 0 ? requestStatistic.tnetErrorCode : i10;
                                    }
                                    anetwork.channel.entity.i iVar = f.this.f4392a.f4419a;
                                    iVar.getClass();
                                    if (!u3.a.i() || iVar.f4336g >= iVar.f4334e) {
                                        anetwork.channel.entity.i iVar2 = f.this.f4392a.f4419a;
                                        int i12 = iVar2.f4335f + 1;
                                        iVar2.f4335f = i12;
                                        iVar2.f4338i.retryTimes = i12;
                                    } else {
                                        anetwork.channel.entity.i iVar3 = f.this.f4392a.f4419a;
                                        int i13 = iVar3.f4335f + 1;
                                        iVar3.f4335f = i13;
                                        iVar3.f4336g++;
                                        iVar3.f4338i.retryTimes = i13;
                                        iVar3.f4338i.longLinkRetryTimes = iVar3.f4336g;
                                    }
                                    f.this.f4392a.f4422d = new AtomicBoolean();
                                    g gVar = f.this.f4392a;
                                    f fVar2 = f.this;
                                    gVar.f4423e = new f(fVar2.f4392a, fVar2.f4393b, fVar2.f4394c);
                                    if (requestStatistic.tnetErrorCode != 0) {
                                        strValueOf = i10 + "|" + requestStatistic.protocolType + "|" + requestStatistic.ip + "|" + requestStatistic.tnetErrorCode;
                                        requestStatistic.tnetErrorCode = 0;
                                    } else {
                                        strValueOf = String.valueOf(i10);
                                    }
                                    requestStatistic.appendErrorTrace(strValueOf);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    requestStatistic.retryCostTime = (jCurrentTimeMillis - requestStatistic.start) + requestStatistic.retryCostTime;
                                    requestStatistic.start = jCurrentTimeMillis;
                                    t3.b.f(0, f.this.f4392a.f4423e);
                                    return;
                                }
                                requestStatistic.msg += ":回调后触发重试";
                                f fVar3 = f.this;
                                if (fVar3.f4404m) {
                                    requestStatistic.roaming = 2;
                                } else if (fVar3.f4403l) {
                                    requestStatistic.roaming = 1;
                                }
                                ALog.e("anet.NetworkTask", "Cannot retry request after onHeader/onDataReceived callback!", fVar3.f4392a.f4421c, new Object[0]);
                            }
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    f fVar4 = f.this;
                    d dVar2 = fVar4.f4405n;
                    if (dVar2 != null) {
                        dVar2.a(fVar4.f4392a.f4420b, fVar4.f4401j);
                    }
                    f.this.f4392a.d();
                    requestStatistic.isDone.set(true);
                    if ("true".equals(f.this.f4392a.f4419a.f4330a.getExtProperty("CheckContentLength")) && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
                        requestStatistic.ret = 0;
                        i10 = -206;
                        requestStatistic.statusCode = -206;
                        requestStatistic.netErrorCode = -206;
                        str = u3.g.a(-206);
                        requestStatistic.msg = str;
                        f fVar5 = f.this;
                        ALog.e("anet.NetworkTask", "received data length not match with content-length", fVar5.f4392a.f4421c, "content-length", Integer.valueOf(fVar5.f4401j), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
                        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-206, str, "rt");
                        exceptionStatistic.url = f.this.f4392a.f4419a.c();
                        y2.a.f17057a.commitStat(exceptionStatistic);
                    }
                    if (i10 != 304 || f.this.f4394c == null) {
                        defaultFinishEvent = new DefaultFinishEvent(i10, str, this.f4413a);
                    } else {
                        requestStatistic.protocolType = "cache";
                        defaultFinishEvent = new DefaultFinishEvent(200, str, this.f4413a);
                    }
                    f.this.f4392a.f4420b.onFinish(defaultFinishEvent);
                    if (i10 >= 0) {
                        j3.c.b.f14185a.a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
                    } else {
                        boolean z10 = NetworkStatusHelper.f3968a;
                        requestStatistic.netType = anet.channel.status.b.f3975d;
                    }
                    f3.a.C0115a c0115a = f3.a.f13282a;
                    String str2 = f.this.f4396e;
                    String str3 = requestStatistic.protocolType;
                    String str4 = requestStatistic.url;
                    long j10 = requestStatistic.sendDataSize;
                    long j11 = requestStatistic.recDataSize;
                    x2.c cVar = c0115a.f13283a;
                    if (cVar == null || !cVar.f16860a) {
                        return;
                    }
                    FlowCenter.getInstance().commitFlow(anet.channel.g.d(), str2, str3, str4, j10, j11);
                }
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            String strC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "425106622")) {
                iSurgeon.surgeon$dispatch("425106622", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            if (f.this.f4400i.get()) {
                return;
            }
            if (f.this.f4392a.f4424f == null || !f.this.f4392a.f4424f.b()) {
                f.this.f4392a.a();
                if (f.this.f4392a.f4425g == null || !f.this.f4392a.f4425g.b()) {
                    f.this.f4392a.c();
                    ALog.f("anet.NetworkTask", "onResponseCode", this.f4413a.f14523l, "code", Integer.valueOf(i10));
                    ALog.f("anet.NetworkTask", "onResponseCode", this.f4413a.f14523l, "headers", map);
                    a3.a aVar = null;
                    if (u3.h.a(this.f4413a, i10) && (strC = u3.h.c("Location", map)) != null) {
                        u3.i iVarB = u3.i.b(strC);
                        if (iVarB != null) {
                            if (f.this.f4400i.compareAndSet(false, true)) {
                                iVarB.f16362h = true;
                                anetwork.channel.entity.i iVar = f.this.f4392a.f4419a;
                                ALog.f("anet.RequestConfig", "redirect", iVar.f4342m, "to url", iVarB.f16359e);
                                iVar.f4332c++;
                                iVar.f4338i.url = iVarB.f16360f;
                                iVar.f4331b = iVar.a(iVarB);
                                f.this.f4392a.f4422d = new AtomicBoolean();
                                f.this.f4392a.f4423e = new f(f.this.f4392a, null, null);
                                this.f4414b.recordRedirect(i10, iVarB.f16360f);
                                this.f4414b.locationUrl = strC;
                                t3.b.f(0, f.this.f4392a.f4423e);
                                return;
                            }
                            return;
                        }
                        ALog.e("anet.NetworkTask", "redirect url is invalid!", this.f4413a.f14523l, "redirect url", strC);
                    }
                    try {
                        f.this.f4392a.d();
                        x3.a.d(f.this.f4392a.f4419a.c(), map);
                        f.this.f4401j = u3.h.e(map);
                        String strC2 = f.this.f4392a.f4419a.c();
                        f fVar = f.this;
                        Cache.Entry entry = fVar.f4394c;
                        if (entry != null && i10 == 304) {
                            entry.responseHeaders.putAll(map);
                            Cache.Entry entryA = anetwork.channel.cache.a.a(map);
                            if (entryA != null) {
                                long j10 = entryA.ttl;
                                Cache.Entry entry2 = f.this.f4394c;
                                if (j10 > entry2.ttl) {
                                    entry2.ttl = j10;
                                }
                            }
                            this.f4414b.protocolType = "cache";
                            Map<String, List<String>> map2 = f.this.f4394c.responseHeaders;
                            if (map2 != null) {
                                map2.put("x-protocol", Arrays.asList(this.f4414b.protocolType));
                            }
                            f fVar2 = f.this;
                            fVar2.f4392a.f4420b.onResponseCode(200, fVar2.f4394c.responseHeaders);
                            f fVar3 = f.this;
                            a4.a aVar2 = fVar3.f4392a.f4420b;
                            byte[] bArr = fVar3.f4394c.data;
                            int length = bArr.length;
                            int length2 = bArr.length;
                            if (length2 >= 0 && length2 <= bArr.length) {
                                aVar = new a3.a(bArr, length2);
                            }
                            aVar2.onDataReceiveSize(1, length, aVar);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            f fVar4 = f.this;
                            ((b3.a) fVar4.f4393b).b(strC2, fVar4.f4394c);
                            ALog.f("anet.NetworkTask", "update cache", f.this.f4392a.f4421c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "key", strC2);
                            return;
                        }
                        if (fVar.f4393b != null) {
                            if ("no-store".equals(u3.h.c("Cache-Control", map))) {
                                ((b3.a) f.this.f4393b).c(strC2);
                            } else {
                                f fVar5 = f.this;
                                Cache.Entry entryA2 = anetwork.channel.cache.a.a(map);
                                fVar5.f4394c = entryA2;
                                if (entryA2 != null) {
                                    u3.h.h("Cache-Control", map);
                                    map.put("Cache-Control", Arrays.asList("no-store"));
                                    f fVar6 = f.this;
                                    int i11 = f.this.f4401j;
                                    if (i11 == 0) {
                                        i11 = 5120;
                                    }
                                    fVar6.f4395d = new ByteArrayOutputStream(i11);
                                }
                            }
                        }
                        if (TextUtils.isEmpty(this.f4414b.cdnType)) {
                            map.put("x-protocol", Arrays.asList(this.f4414b.protocolType));
                        } else {
                            map.put("x-protocol", Arrays.asList(this.f4414b.protocolType + "&" + this.f4414b.cdnType));
                        }
                        if (!"open".equalsIgnoreCase(u3.h.c("streaming-parser", map)) && w3.b.f16717k) {
                            f fVar7 = f.this;
                            if (fVar7.f4401j <= 131072) {
                                d dVar = new d();
                                dVar.f4418c = new ArrayList();
                                dVar.f4416a = i10;
                                dVar.f4417b = map;
                                fVar7.f4405n = dVar;
                                boolean z10 = w3.b.f16707a;
                                return;
                            }
                        }
                        f.this.f4392a.f4420b.onResponseCode(i10, map);
                        f.this.f4403l = true;
                    } catch (Exception e10) {
                        ALog.g("anet.NetworkTask", "[onResponseCode] error.", f.this.f4392a.f4421c, e10, new Object[0]);
                    }
                }
            }
        }
    }

    public static class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, List<String>> f4417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f4418c;

        public final int a(a4.a aVar, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1999069769")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1999069769", new Object[]{this, aVar, Integer.valueOf(i10)})).intValue();
            }
            aVar.onResponseCode(this.f4416a, this.f4417b);
            Iterator it = this.f4418c.iterator();
            int i11 = 1;
            while (it.hasNext()) {
                aVar.onDataReceiveSize(i11, i10, (a3.a) it.next());
                i11++;
            }
            return i11;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1367876583")) {
                iSurgeon.surgeon$dispatch("-1367876583", new Object[]{this});
                return;
            }
            Iterator it = this.f4418c.iterator();
            while (it.hasNext()) {
                ((a3.a) it.next()).a();
            }
        }
    }

    public f(g gVar, Cache cache, Cache.Entry entry) {
        this.f4393b = null;
        this.f4394c = null;
        this.f4396e = "other";
        this.f4400i = null;
        this.f4392a = gVar;
        this.f4400i = gVar.f4422d;
        this.f4393b = cache;
        this.f4394c = entry;
        Map<String, String> mapB = gVar.f4419a.b();
        this.f4396e = mapB.get("f-refer");
        this.f4397f = mapB.get("f-biz-req-id");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    public final void a(anet.channel.k kVar, l3.c cVar) {
        l3.c.a aVarF;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442945889")) {
            iSurgeon.surgeon$dispatch("442945889", new Object[]{this, kVar, cVar});
            return;
        }
        if (kVar == null || this.f4399h) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "153063208")) {
            cVar = (l3.c) iSurgeon2.surgeon$dispatch("153063208", new Object[]{this, cVar});
        } else {
            if (this.f4392a.f4419a.e()) {
                String strB = x3.a.b(this.f4392a.f4419a.c());
                if (TextUtils.isEmpty(strB)) {
                    aVarF = null;
                } else {
                    aVarF = cVar.f();
                    String str = (String) Collections.unmodifiableMap(cVar.f14517f).get("Cookie");
                    if (!TextUtils.isEmpty(str)) {
                        strB = q.b(str, "; ", strB);
                    }
                    aVarF.a("Cookie", strB);
                }
            } else {
                aVarF = null;
            }
            if (this.f4394c != null) {
                if (aVarF == null) {
                    aVarF = cVar.f();
                }
                String str2 = this.f4394c.etag;
                if (str2 != null) {
                    aVarF.a("If-None-Match", str2);
                }
                long j10 = this.f4394c.lastModified;
                if (j10 > 0) {
                    ThreadLocal<SimpleDateFormat> threadLocal = anetwork.channel.cache.a.f4288b;
                    SimpleDateFormat simpleDateFormat = threadLocal.get();
                    if (simpleDateFormat == null) {
                        simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(anetwork.channel.cache.a.f4287a);
                        threadLocal.set(simpleDateFormat);
                    }
                    aVarF.a("If-Modified-Since", simpleDateFormat.format(new Date(j10)));
                }
            }
            if (this.f4392a.f4419a.f4335f == 0) {
                if ("weex".equalsIgnoreCase(this.f4396e)) {
                    if (aVarF == null) {
                        aVarF = cVar.f();
                    }
                    aVarF.f14544n = 3000;
                    g gVar = this.f4392a;
                    gVar.f4419a.f4338i.isFastDegrade = true;
                    ALog.e("anet.NetworkTask", "set read time out 3s.", gVar.f4421c, new Object[0]);
                } else {
                    u3.i iVar = this.f4392a.f4419a.f4331b.f14513b;
                    boolean z10 = w3.b.f16707a;
                }
            }
            if (w3.b.K) {
                String str3 = cVar.f14513b.f16356b;
                if (!TextUtils.isEmpty(str3) && (copyOnWriteArrayList = w3.b.J) != null) {
                    for (String str4 : copyOnWriteArrayList) {
                        if (str3.equalsIgnoreCase(str4) || "*".equalsIgnoreCase(str4)) {
                            if (!Collections.unmodifiableMap(cVar.f14517f).containsKey("x-falco-id")) {
                                String str5 = (String) Collections.unmodifiableMap(cVar.f14517f).get("User-Agent");
                                String str6 = this.f4392a.f4419a.f4338i.falcoId;
                                if (!TextUtils.isEmpty(str6)) {
                                    if (aVarF == null) {
                                        aVarF = cVar.f();
                                    }
                                    if (TextUtils.isEmpty(str5)) {
                                        aVarF.a("User-Agent", str6);
                                        break;
                                    } else {
                                        aVarF.a("User-Agent", q.b(str5, " ", str6));
                                        break;
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
            }
            if ("enable".equalsIgnoreCase(this.f4392a.f4419a.f4330a.getExtProperty("zstd")) && anet.channel.session.d.d() && anet.channel.b.W()) {
                if (aVarF == null) {
                    aVarF = cVar.f();
                }
                if (TextUtils.isEmpty((String) Collections.unmodifiableMap(cVar.f14517f).get("Accept-Encoding"))) {
                    aVarF.a("Accept-Encoding", "zstd, gzip");
                }
            }
            if (aVarF != null) {
                cVar = aVarF.b();
            }
        }
        RequestStatistic requestStatistic = this.f4392a.f4419a.f4338i;
        requestStatistic.reqStart = System.currentTimeMillis();
        g3.a.f13434b.a(requestStatistic.span, "netReqProcessStart", null);
        this.f4398g = kVar.request(cVar, new c(cVar, requestStatistic));
    }

    public final anet.channel.k b(anet.channel.k kVar, SessionCenter sessionCenter, u3.i iVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009258135")) {
            return (anet.channel.k) iSurgeon.surgeon$dispatch("-2009258135", new Object[]{this, kVar, sessionCenter, iVar, Boolean.valueOf(z10)});
        }
        g gVar = this.f4392a;
        RequestStatistic requestStatistic = gVar.f4419a.f4338i;
        ALog.f("anet.NetworkTask", "tryGetHttpSession start", gVar.f4421c, "url", iVar);
        if (kVar == null) {
            anetwork.channel.entity.i iVar2 = this.f4392a.f4419a;
            iVar2.getClass();
            boolean z11 = w3.b.f16707a;
            if (!"false".equalsIgnoreCase(iVar2.f4330a.getExtProperty("EnableHttpDns")) && iVar2.f4335f == 0 && !z10 && !NetworkStatusHelper.e()) {
                ALog.f("anet.NetworkTask", "tryGetHttpSession use SHORT_LINK", this.f4392a.f4421c, "url", iVar);
                kVar = sessionCenter.get(iVar, 2, 0L);
            }
        }
        if (kVar == null) {
            if (TextUtils.isEmpty(requestStatistic.sessionNotReuseReason)) {
                requestStatistic.sessionNotReuseReason = "get_session_use_short_link";
            }
            ALog.f("anet.NetworkTask", "create HttpSession with local DNS", this.f4392a.f4421c, new Object[0]);
            kVar = new anet.channel.session.i(anet.channel.g.d(), new e3.a(q.b(iVar.f16355a, "://", iVar.f16356b), this.f4392a.f4421c, null));
        }
        boolean z12 = kVar instanceof anet.channel.session.i;
        if (z12 && ((n3.b.a() && anet.channel.b.S0() && iVar != null && anet.channel.b.z0(iVar.f16356b)) || o3.a.d(iVar))) {
            ((anet.channel.session.i) kVar).b();
        }
        if (w3.b.f16708b && z12) {
            g gVar2 = this.f4392a;
            anetwork.channel.entity.i iVar3 = gVar2.f4419a;
            if (iVar3.f4335f > 0 && iVar3.f4334e > 0 && iVar3.f4337h) {
                ALog.f("anet.NetworkTask", "tryGetHttpSession host is retryOnlyLongLink", gVar2.f4421c, "host", iVar.f16356b);
                requestStatistic.isDone.set(true);
                requestStatistic.statusCode = -305;
                if (requestStatistic.netErrorCode == 0) {
                    requestStatistic.netErrorCode = requestStatistic.getTnetErrorFromErrorTrace();
                }
                requestStatistic.msg = u3.g.a(-305);
                requestStatistic.rspEnd = System.currentTimeMillis();
                g gVar3 = this.f4392a;
                gVar3.f4420b.onFinish(new DefaultFinishEvent(-305, (String) null, gVar3.f4419a.f4331b));
                return null;
            }
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.f("anet.NetworkTask", "tryGetHttpSession", this.f4392a.f4421c, "Session", kVar);
        return kVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    public final anet.channel.k c() {
        SessionCenter sessionCenter;
        boolean z10;
        anet.channel.k kVar;
        char c10;
        u3.i iVarB;
        anet.channel.k throwsException;
        u3.i iVar;
        anet.channel.k kVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327948408")) {
            return (anet.channel.k) iSurgeon.surgeon$dispatch("327948408", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1520796789")) {
            sessionCenter = (SessionCenter) iSurgeon2.surgeon$dispatch("1520796789", new Object[]{this});
        } else {
            g gVar = this.f4392a;
            String extProperty = gVar.f4419a.f4330a.getExtProperty("APPKEY");
            if (TextUtils.isEmpty(extProperty)) {
                sessionCenter = SessionCenter.getInstance();
            } else {
                ENV env = ENV.ONLINE;
                String extProperty2 = gVar.f4419a.f4330a.getExtProperty("ENVIRONMENT");
                if ("pre".equalsIgnoreCase(extProperty2)) {
                    env = ENV.PREPARE;
                } else if ("test".equalsIgnoreCase(extProperty2)) {
                    env = ENV.TEST;
                }
                if (env != NetworkSdkSetting.CURRENT_ENV) {
                    NetworkSdkSetting.CURRENT_ENV = env;
                    SessionCenter.switchEnvironment(env);
                }
                anet.channel.c cVarB = anet.channel.c.b(extProperty, env);
                if (cVarB == null) {
                    cVarB = new anet.channel.c.a().c(extProperty).e(env).d(gVar.f4419a.f4330a.getExtProperty("AuthCode")).a();
                }
                sessionCenter = SessionCenter.getInstance(cVarB);
            }
        }
        g gVar2 = this.f4392a;
        u3.i iVar2 = gVar2.f4419a.f4331b.f14513b;
        iVar2.f16361g = gVar2.f4421c;
        boolean zA = iVar2.a();
        RequestStatistic requestStatistic = this.f4392a.f4419a.f4338i;
        if (u3.a.i()) {
            anetwork.channel.entity.i iVar3 = this.f4392a.f4419a;
            if (iVar3.f4335f <= iVar3.f4334e) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (this.f4392a.f4419a.f4343n == 1 && w3.b.f16708b) {
            g gVar3 = this.f4392a;
            int i10 = gVar3.f4419a.f4335f;
            if ((i10 == 0 || z10) && !zA) {
                if (i10 != 0) {
                    kVar = null;
                    c10 = 3;
                    ALog.f("anet.NetworkTask", "tryGetSession retry", gVar3.f4421c, "currRetryTimes", Integer.valueOf(i10), "currentLongLinkRetryTimes", Integer.valueOf(this.f4392a.f4419a.f4336g), "useLongLinkRetry", Boolean.valueOf(z10));
                } else {
                    kVar = null;
                    c10 = 3;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1953180781")) {
                    iVarB = (u3.i) iSurgeon3.surgeon$dispatch("1953180781", new Object[]{this, iVar2});
                } else {
                    String str = this.f4392a.f4419a.b().get("x-host-cname");
                    if (TextUtils.isEmpty(str) || (iVarB = u3.i.b(iVar2.f16359e.replaceFirst(iVar2.f16356b, str))) == null) {
                        iVarB = iVar2;
                    }
                }
                iVarB.f16361g = this.f4392a.f4421c;
                try {
                    throwsException = sessionCenter.getThrowsException(iVarB, 1, 0L);
                    try {
                        g gVar4 = this.f4392a;
                        String str2 = gVar4.f4421c;
                        Integer numValueOf = Integer.valueOf(gVar4.f4419a.f4335f);
                        Boolean boolValueOf = Boolean.valueOf(throwsException != null);
                        Object[] objArr = new Object[4];
                        objArr[0] = "currRetryTimes";
                        objArr[1] = numValueOf;
                        objArr[2] = "hasSession";
                        objArr[c10] = boolValueOf;
                        ALog.f("anet.NetworkTask", "tryGetSession nowait use LONG_LINK", str2, objArr);
                    } catch (NoAvailStrategyException unused) {
                        iVar = iVar2;
                        kVar2 = throwsException;
                        requestStatistic.amdcMissType = o.f4058b.b(iVarB.f16356b) ? 1 : 0;
                        ALog.f("anet.NetworkTask", "getThrowsException return NoAvailStrategyException", this.f4392a.f4421c, new Object[0]);
                        requestStatistic.isSessionReused = 0;
                        requestStatistic.sessionNotReuseReason = "no_avail_strategy";
                        return b(kVar2, sessionCenter, iVar, zA);
                    } catch (Exception unused2) {
                    }
                } catch (NoAvailStrategyException unused3) {
                    iVar = iVar2;
                    kVar2 = kVar;
                } catch (Exception unused4) {
                    throwsException = kVar;
                }
                if (throwsException == null) {
                    requestStatistic.isSessionReused = 0;
                    requestStatistic.sessionNotReuseReason = sessionCenter.getSessionNotReuseReason(iVarB);
                    if ("allready_has_session".equals(requestStatistic.sessionNotReuseReason)) {
                        requestStatistic.isSessionReused = 1;
                    }
                    t3.b.f(1, new b(sessionCenter, iVarB, requestStatistic, iVar2, zA));
                    return kVar;
                }
                ALog.f("anet.NetworkTask", "tryGetSession", this.f4392a.f4421c, "Session", throwsException);
                if (throwsException.getConnType() != null && 1 == throwsException.getConnType().a()) {
                    requestStatistic.isSessionReused = 1;
                }
                requestStatistic.spdyRequestSend = true;
                return throwsException;
            }
        }
        SessionCenter sessionCenter2 = sessionCenter;
        if (this.f4392a.f4419a.f4335f > 0) {
            requestStatistic.amdcMissType = 3;
        }
        return b(null, sessionCenter2, iVar2, zA);
    }

    @Override // l3.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615753697")) {
            iSurgeon.surgeon$dispatch("-1615753697", new Object[]{this});
            return;
        }
        this.f4399h = true;
        if (this.f4398g != null) {
            this.f4398g.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:66:0x0187  */
    /* JADX WARN: Code duplicated, block: B:69:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:1: B:67:0x018b->B:96:?, LOOP_END, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        Iterator<String> it;
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516702170")) {
            iSurgeon.surgeon$dispatch("-516702170", new Object[]{this});
            return;
        }
        if (this.f4399h) {
            return;
        }
        if (this.f4392a.f4419a.f4331b.f14529r.retryTimes > 0 && this.f4392a.f4419a.f4338i.retryTimes <= this.f4392a.f4419a.f4338i.maxRetryTime + this.f4392a.f4419a.f4338i.maxLongLinkRetryTime) {
            l3.c.a aVarF = this.f4392a.f4419a.f4331b.f();
            aVarF.a("x-nw-retry", "true");
            this.f4392a.f4419a.f4331b = aVarF.b();
        }
        RequestStatistic requestStatistic = this.f4392a.f4419a.f4338i;
        if (requestStatistic.reqTaskStart <= 0) {
            requestStatistic.reqTaskStart = System.currentTimeMillis();
        }
        requestStatistic.f_refer = this.f4396e;
        requestStatistic.bizReqId = this.f4397f;
        anetwork.channel.entity.i iVar = this.f4392a.f4419a;
        requestStatistic.requestType = iVar.f4343n;
        u3.i iVar2 = iVar.f4331b.f14513b;
        if (iVar2 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = f4391o;
            if (!copyOnWriteArrayList2.contains(iVar2.f16356b)) {
                copyOnWriteArrayList2.add(this.f4392a.f4419a.f4331b.f14513b.f16356b);
                requestStatistic.isFirst = true;
            }
        }
        if (!NetworkStatusHelper.d()) {
            if (w3.b.f16722p && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = -200;
                requestStatistic.netErrorCode = -200;
                t3.b.h(new a(), 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            ALog.f("anet.NetworkTask", "network unavailable", this.f4392a.f4421c, "NetworkStatus", anet.channel.status.b.f3974c);
            this.f4400i.set(true);
            this.f4392a.d();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = -200;
            requestStatistic.netErrorCode = -200;
            requestStatistic.msg = u3.g.a(-200);
            requestStatistic.rspEnd = System.currentTimeMillis();
            g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
            g gVar = this.f4392a;
            gVar.f4420b.onFinish(new DefaultFinishEvent(-200, (String) null, gVar.f4419a.f4331b));
            return;
        }
        if (w3.b.f16712f && anet.channel.g.m() && u3.d.f16347b > 0 && !u3.d.f16348c && System.currentTimeMillis() - u3.d.f16347b > w3.b.f16718l) {
            u3.i iVar3 = this.f4392a.f4419a.f4331b.f14513b;
            if (iVar3 == null || (concurrentHashMap = w3.b.f16713g) == null || (list = concurrentHashMap.get(iVar3.f16356b)) == null) {
                str = this.f4392a.f4419a.f4331b.f14522k;
                if (TextUtils.isEmpty(str)) {
                    copyOnWriteArrayList = w3.b.f16714h;
                    if (w3.b.f16714h == null) {
                        it = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (str.equalsIgnoreCase(it.next())) {
                                }
                            } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                                this.f4400i.set(true);
                                this.f4392a.d();
                                g gVar2 = this.f4392a;
                                ALog.f("anet.NetworkTask", "request forbidden in background", gVar2.f4421c, "url", gVar2.f4419a.f4331b.f14513b);
                                requestStatistic.isDone.set(true);
                                requestStatistic.statusCode = -205;
                                requestStatistic.netErrorCode = -205;
                                requestStatistic.msg = u3.g.a(-205);
                                requestStatistic.rspEnd = System.currentTimeMillis();
                                g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                                g gVar3 = this.f4392a;
                                gVar3.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar3.f4419a.f4331b));
                                ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-205, null, "rt");
                                anetwork.channel.entity.i iVar4 = this.f4392a.f4419a;
                                exceptionStatistic.host = iVar4.f4331b.f14513b.f16356b;
                                exceptionStatistic.url = iVar4.c();
                                y2.a.f17057a.commitStat(exceptionStatistic);
                                return;
                            }
                        }
                    } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                        this.f4400i.set(true);
                        this.f4392a.d();
                        g gVar4 = this.f4392a;
                        ALog.f("anet.NetworkTask", "request forbidden in background", gVar4.f4421c, "url", gVar4.f4419a.f4331b.f14513b);
                        requestStatistic.isDone.set(true);
                        requestStatistic.statusCode = -205;
                        requestStatistic.netErrorCode = -205;
                        requestStatistic.msg = u3.g.a(-205);
                        requestStatistic.rspEnd = System.currentTimeMillis();
                        g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                        g gVar5 = this.f4392a;
                        gVar5.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar5.f4419a.f4331b));
                        ExceptionStatistic exceptionStatistic2 = new ExceptionStatistic(-205, null, "rt");
                        anetwork.channel.entity.i iVar5 = this.f4392a.f4419a;
                        exceptionStatistic2.host = iVar5.f4331b.f14513b.f16356b;
                        exceptionStatistic2.url = iVar5.c();
                        y2.a.f17057a.commitStat(exceptionStatistic2);
                        return;
                    }
                } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                    this.f4400i.set(true);
                    this.f4392a.d();
                    g gVar6 = this.f4392a;
                    ALog.f("anet.NetworkTask", "request forbidden in background", gVar6.f4421c, "url", gVar6.f4419a.f4331b.f14513b);
                    requestStatistic.isDone.set(true);
                    requestStatistic.statusCode = -205;
                    requestStatistic.netErrorCode = -205;
                    requestStatistic.msg = u3.g.a(-205);
                    requestStatistic.rspEnd = System.currentTimeMillis();
                    g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                    g gVar7 = this.f4392a;
                    gVar7.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar7.f4419a.f4331b));
                    ExceptionStatistic exceptionStatistic3 = new ExceptionStatistic(-205, null, "rt");
                    anetwork.channel.entity.i iVar6 = this.f4392a.f4419a;
                    exceptionStatistic3.host = iVar6.f4331b.f14513b.f16356b;
                    exceptionStatistic3.url = iVar6.c();
                    y2.a.f17057a.commitStat(exceptionStatistic3);
                    return;
                }
            } else if (list != w3.b.f16715i) {
                Iterator<String> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = this.f4392a.f4419a.f4331b.f14522k;
                        if (TextUtils.isEmpty(str)) {
                            copyOnWriteArrayList = w3.b.f16714h;
                            if (w3.b.f16714h == null) {
                                it = copyOnWriteArrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (str.equalsIgnoreCase(it.next())) {
                                        }
                                    } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                                        this.f4400i.set(true);
                                        this.f4392a.d();
                                        g gVar8 = this.f4392a;
                                        ALog.f("anet.NetworkTask", "request forbidden in background", gVar8.f4421c, "url", gVar8.f4419a.f4331b.f14513b);
                                        requestStatistic.isDone.set(true);
                                        requestStatistic.statusCode = -205;
                                        requestStatistic.netErrorCode = -205;
                                        requestStatistic.msg = u3.g.a(-205);
                                        requestStatistic.rspEnd = System.currentTimeMillis();
                                        g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                                        g gVar9 = this.f4392a;
                                        gVar9.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar9.f4419a.f4331b));
                                        ExceptionStatistic exceptionStatistic4 = new ExceptionStatistic(-205, null, "rt");
                                        anetwork.channel.entity.i iVar7 = this.f4392a.f4419a;
                                        exceptionStatistic4.host = iVar7.f4331b.f14513b.f16356b;
                                        exceptionStatistic4.url = iVar7.c();
                                        y2.a.f17057a.commitStat(exceptionStatistic4);
                                        return;
                                    }
                                }
                            } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                                this.f4400i.set(true);
                                this.f4392a.d();
                                g gVar10 = this.f4392a;
                                ALog.f("anet.NetworkTask", "request forbidden in background", gVar10.f4421c, "url", gVar10.f4419a.f4331b.f14513b);
                                requestStatistic.isDone.set(true);
                                requestStatistic.statusCode = -205;
                                requestStatistic.netErrorCode = -205;
                                requestStatistic.msg = u3.g.a(-205);
                                requestStatistic.rspEnd = System.currentTimeMillis();
                                g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                                g gVar11 = this.f4392a;
                                gVar11.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar11.f4419a.f4331b));
                                ExceptionStatistic exceptionStatistic5 = new ExceptionStatistic(-205, null, "rt");
                                anetwork.channel.entity.i iVar8 = this.f4392a.f4419a;
                                exceptionStatistic5.host = iVar8.f4331b.f14513b.f16356b;
                                exceptionStatistic5.url = iVar8.c();
                                y2.a.f17057a.commitStat(exceptionStatistic5);
                                return;
                            }
                        } else if (!this.f4392a.f4419a.f4331b.f14530s) {
                            this.f4400i.set(true);
                            this.f4392a.d();
                            g gVar12 = this.f4392a;
                            ALog.f("anet.NetworkTask", "request forbidden in background", gVar12.f4421c, "url", gVar12.f4419a.f4331b.f14513b);
                            requestStatistic.isDone.set(true);
                            requestStatistic.statusCode = -205;
                            requestStatistic.netErrorCode = -205;
                            requestStatistic.msg = u3.g.a(-205);
                            requestStatistic.rspEnd = System.currentTimeMillis();
                            g3.a.f13434b.a(requestStatistic.span, "netRspRecvEnd", null);
                            g gVar13 = this.f4392a;
                            gVar13.f4420b.onFinish(new DefaultFinishEvent(-205, (String) null, gVar13.f4419a.f4331b));
                            ExceptionStatistic exceptionStatistic6 = new ExceptionStatistic(-205, null, "rt");
                            anetwork.channel.entity.i iVar9 = this.f4392a.f4419a;
                            exceptionStatistic6.host = iVar9.f4331b.f14513b.f16356b;
                            exceptionStatistic6.url = iVar9.c();
                            y2.a.f17057a.commitStat(exceptionStatistic6);
                            return;
                        }
                    } else if (iVar3.f16357c.startsWith(it2.next())) {
                    }
                }
            }
        }
        g gVar14 = this.f4392a;
        ALog.f("anet.NetworkTask", "exec request", gVar14.f4421c, "retryTimes", Integer.valueOf(gVar14.f4419a.f4335f), "requestType", this.f4392a.f4419a.f4343n == 1 ? "DEGRADABLE" : "HTTP");
        boolean z10 = w3.b.f16707a;
        try {
            anet.channel.k kVarC = c();
            if (kVarC == null) {
                return;
            }
            a(kVarC, this.f4392a.f4419a.f4331b);
        } catch (Exception e10) {
            ALog.d("anet.NetworkTask", "send request failed.", this.f4392a.f4421c, e10, new Object[0]);
        }
    }
}
