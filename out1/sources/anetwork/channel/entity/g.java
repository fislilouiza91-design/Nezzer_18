package anetwork.channel.entity;

import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.statist.LongRequestMonitorStat;
import anet.channel.statist.NetErrorDetect;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestMonitorFullSampling;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.ParcelableHeader;
import anetwork.channel.aidl.ParcelableNetworkListener;
import anetwork.channel.aidl.adapter.ParcelableInputStreamImpl;
import anetwork.channel.stat.NetworkStatCache;
import com.google.android.gms.measurement.internal.e8;
import d3.o;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements a4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelableNetworkListener f4310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ParcelableInputStreamImpl f4312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f4314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashSet<String> f4315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashSet<Integer> f4316g;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ParcelableNetworkListener f4317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f4318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f4319c;

        public a(ParcelableNetworkListener parcelableNetworkListener, int i10, Map map) {
            this.f4317a = parcelableNetworkListener;
            this.f4318b = i10;
            this.f4319c = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ParcelableNetworkListener parcelableNetworkListener = this.f4317a;
                int i10 = this.f4318b;
                parcelableNetworkListener.onResponseCode(i10, new ParcelableHeader(i10, this.f4319c));
            } catch (RemoteException unused) {
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a3.a f4321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ParcelableNetworkListener f4323d;

        public b(int i10, a3.a aVar, int i11, ParcelableNetworkListener parcelableNetworkListener) {
            this.f4320a = i10;
            this.f4321b = aVar;
            this.f4322c = i11;
            this.f4323d = parcelableNetworkListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.this;
            boolean z10 = gVar.f4313d;
            ParcelableNetworkListener parcelableNetworkListener = this.f4323d;
            int i10 = this.f4322c;
            a3.a aVar = this.f4321b;
            try {
                if (!z10) {
                    parcelableNetworkListener.onDataReceived(new DefaultProgressEvent(this.f4320a, aVar.f16c, i10, aVar.f14a));
                    return;
                }
                try {
                    ParcelableInputStreamImpl parcelableInputStreamImpl = gVar.f4312c;
                    if (parcelableInputStreamImpl != null) {
                        parcelableInputStreamImpl.write(aVar);
                        return;
                    }
                    ParcelableInputStreamImpl parcelableInputStreamImpl2 = new ParcelableInputStreamImpl();
                    gVar.f4312c = parcelableInputStreamImpl2;
                    parcelableInputStreamImpl2.init(gVar.f4314e, i10);
                    gVar.f4312c.write(aVar);
                    parcelableNetworkListener.onInputStreamGet(gVar.f4312c);
                } catch (Exception unused) {
                    ParcelableInputStreamImpl parcelableInputStreamImpl3 = gVar.f4312c;
                    if (parcelableInputStreamImpl3 != null) {
                        parcelableInputStreamImpl3.close();
                    }
                }
            } catch (RemoteException unused2) {
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DefaultFinishEvent f4325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ParcelableNetworkListener f4326b;

        public c(DefaultFinishEvent defaultFinishEvent, ParcelableNetworkListener parcelableNetworkListener) {
            this.f4325a = defaultFinishEvent;
            this.f4326b = parcelableNetworkListener;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x024d A[Catch: Exception -> 0x0257, all -> 0x02a6, TRY_LEAVE, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x0272  */
        /* JADX WARN: Code duplicated, block: B:104:0x0273 A[Catch: all -> 0x02a6, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:106:0x027e A[Catch: all -> 0x02a6, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0289 A[Catch: all -> 0x02a6, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x029b  */
        /* JADX WARN: Code duplicated, block: B:111:0x029c A[Catch: all -> 0x02a6, TRY_LEAVE, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:12:0x005f  */
        /* JADX WARN: Code duplicated, block: B:94:0x0239  */
        /* JADX WARN: Code duplicated, block: B:95:0x023b A[Catch: Exception -> 0x0257, all -> 0x02a6, TryCatch #0 {all -> 0x02a6, blocks: (B:5:0x0013, B:7:0x001d, B:9:0x0049, B:11:0x004f, B:13:0x0062, B:15:0x006b, B:17:0x0082, B:19:0x008d, B:20:0x0093, B:29:0x00b1, B:31:0x00b5, B:34:0x00c1, B:39:0x00ca, B:23:0x009f, B:28:0x00a8, B:40:0x00d3, B:42:0x00d9, B:44:0x00de, B:46:0x0116, B:47:0x011b, B:49:0x011f, B:50:0x0131, B:52:0x0137, B:54:0x0140, B:56:0x0146, B:58:0x014e, B:59:0x0155, B:61:0x0166, B:63:0x0181, B:64:0x0186, B:65:0x0192, B:67:0x01c9, B:68:0x01cc, B:80:0x0203, B:92:0x0233, B:96:0x0241, B:98:0x0247, B:100:0x024d, B:95:0x023b, B:101:0x0257, B:108:0x0292, B:111:0x029c, B:104:0x0273, B:106:0x027e, B:107:0x0289, B:83:0x020e, B:86:0x0213, B:87:0x0217, B:89:0x021d, B:91:0x0229, B:71:0x01e1, B:74:0x01ea, B:75:0x01ee, B:77:0x01f4, B:25:0x00a3, B:36:0x00c5), top: B:115:0x0013, inners: #1, #3 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v0 */
        /* JADX WARN: Type inference failed for: r15v7 */
        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            d3.d dVar;
            g gVar;
            String str;
            JSONObject jSONObject;
            String strOptString;
            CopyOnWriteArrayList<String> copyOnWriteArrayList;
            x2.a aVar;
            x2.b bVar;
            DefaultFinishEvent defaultFinishEvent = this.f4325a;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.setContext(null);
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                RequestStatistic requestStatistic = this.f4325a.rs;
                if (requestStatistic != null) {
                    requestStatistic.rspCbStart = jCurrentTimeMillis;
                    g3.a.f13434b.a(requestStatistic.span, "netRspCbStart", null);
                    requestStatistic.lastProcessTime = jCurrentTimeMillis - requestStatistic.rspEnd;
                    requestStatistic.oneWayTime = (jCurrentTimeMillis - requestStatistic.start) + requestStatistic.retryCostTime;
                    this.f4325a.getStatisticData().filledBy(requestStatistic);
                    if (requestStatistic.firstDataTime <= 0 || requestStatistic.serverRT <= 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        o.f12761e.a(requestStatistic.firstDataTime - requestStatistic.serverRT, requestStatistic.host);
                    }
                } else {
                    i10 = 0;
                }
                this.f4326b.onFinished(this.f4325a);
                if (requestStatistic != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    requestStatistic.rspCbEnd = jCurrentTimeMillis2;
                    g3.a.f13434b.a(requestStatistic.span, "netRspCbEnd", null);
                    requestStatistic.callbackTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    if (requestStatistic.ret == 1 && "no network".equals(requestStatistic.netType)) {
                        boolean z10 = NetworkStatusHelper.f3968a;
                        requestStatistic.netType = anet.channel.status.b.f3975d;
                    }
                    g3.a.C0121a c0121a = g3.a.f13433a;
                    String str2 = requestStatistic.falcoId;
                    c0121a.getClass();
                    if (g3.a.f13435c && (aVar = c0121a.f13437a) != null) {
                        try {
                            aVar.a(requestStatistic, str2);
                        } catch (Throwable th2) {
                            g3.a.f13435c = i10;
                            ALog.d("anet.AnalysisFactory", "fulltrace commit fail.", null, th2, new Object[i10]);
                        }
                    }
                    if (requestStatistic.span != null) {
                        g3.a.b bVar2 = g3.a.f13434b;
                        g3.b bVar3 = requestStatistic.span;
                        bVar2.getClass();
                        if (g3.a.f13436d && (bVar = bVar2.f13438a) != null) {
                            try {
                                bVar.a(bVar3, requestStatistic);
                            } catch (Throwable unused) {
                                g3.a.f13436d = false;
                                ALog.e("anet.AnalysisFactory", "finishRequest fail.", null, new Object[0]);
                            }
                        }
                    }
                }
                ParcelableInputStreamImpl parcelableInputStreamImpl = g.this.f4312c;
                if (parcelableInputStreamImpl != null) {
                    parcelableInputStreamImpl.writeEnd();
                }
                if (requestStatistic != null) {
                    ALog.e("anet.Repeater", "[falcoId:" + requestStatistic.falcoId + "]end, " + requestStatistic.toString(), g.this.f4311b, new Object[0]);
                    g3.a.f13434b.a(requestStatistic.span, "netFinish", requestStatistic.toString());
                    CopyOnWriteArrayList<String> copyOnWriteArrayListC = anet.channel.g.c();
                    if (copyOnWriteArrayListC != null) {
                        int size = copyOnWriteArrayListC.size();
                        for (int i11 = 0; i11 < size - 1; i11 += 2) {
                            requestStatistic.putExtra(copyOnWriteArrayListC.get(i11), copyOnWriteArrayListC.get(i11 + 1));
                        }
                    }
                    if (anet.channel.g.m()) {
                        boolean z11 = NetworkStatusHelper.f3968a;
                        requestStatistic.putExtra("restrictBg", Integer.valueOf((anet.channel.status.b.f3987p == null || Build.VERSION.SDK_INT < 24) ? -1 : anet.channel.status.b.f3987p.getRestrictBackgroundStatus()));
                    }
                    requestStatistic.sinceNetInitTime = requestStatistic.start - anet.channel.g.h();
                    g3.c cVarA = g3.a.f13433a.a();
                    if (cVarA != null) {
                        ALog.f("anet.Repeater", cVarA.toString(), g.this.f4311b, new Object[0]);
                        long j10 = requestStatistic.start;
                        long j11 = cVarA.f13441c;
                        requestStatistic.sinceInitTime = j10 - j11;
                        int i12 = cVarA.f13439a;
                        requestStatistic.startType = i12;
                        if (i12 != 1) {
                            requestStatistic.sinceLastLaunchTime = j11 - cVarA.f13442d;
                        }
                        requestStatistic.deviceLevel = cVarA.f13443e;
                        requestStatistic.isFromExternal = cVarA.f13440b ? 1 : 0;
                        requestStatistic.speedBucket = cVarA.f13444f;
                    }
                    requestStatistic.abTestBucket = String.valueOf(u3.a.d());
                    requestStatistic.abTestExperimentId = String.valueOf(u3.a.e());
                    requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                    requestStatistic.userInfo = g.this.f4314e.f4330a.getExtProperty("RequestUserInfo");
                    y2.a.f17057a.commitStat(requestStatistic);
                    f3.a.f13282a.a(requestStatistic);
                    if (requestStatistic.isMPQuic) {
                        anetwork.channel.unified.e.c();
                    }
                    q3.b.b(g.this.f4311b, "ping".equalsIgnoreCase(requestStatistic.lowLatencyType));
                    CopyOnWriteArrayList<String> copyOnWriteArrayList2 = w3.b.f16719m;
                    try {
                        if (copyOnWriteArrayList2 != null && !TextUtils.isEmpty(requestStatistic.host)) {
                            Iterator<String> it = copyOnWriteArrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (requestStatistic.host.equalsIgnoreCase(it.next())) {
                                    }
                                }
                                y2.a.f17057a.commitStat(new RequestMonitorFullSampling(requestStatistic));
                                str = requestStatistic.ip;
                                jSONObject = requestStatistic.extra;
                                if (jSONObject == null) {
                                    strOptString = null;
                                } else {
                                    strOptString = jSONObject.optString("firstIp");
                                }
                                if (s3.b.d(str) || s3.b.d(strOptString)) {
                                    y2.a.f17057a.commitStat(new RequestMonitor(requestStatistic));
                                }
                                NetworkStatCache.a.f4364a.a(g.this.f4314e.c(), this.f4325a.getStatisticData());
                                if (!o.f12760d.get()) {
                                    dVar = o.f12758b;
                                    dVar.getClass();
                                    if (anet.channel.b.P0()) {
                                        t3.b.c(new d3.c(dVar, requestStatistic, 0));
                                    } else {
                                        ALog.f("anet.ExceptionDetector", "exception detect closed.", null, new Object[0]);
                                    }
                                }
                                gVar = g.this;
                                gVar.getClass();
                                if (w3.b.f16727u) {
                                    t3.b.f16078j.submit(new h(gVar, requestStatistic));
                                }
                                return;
                            }
                        }
                        str = requestStatistic.ip;
                        jSONObject = requestStatistic.extra;
                        if (jSONObject == null) {
                            strOptString = null;
                        } else {
                            strOptString = jSONObject.optString("firstIp");
                        }
                        if (s3.b.d(str)) {
                            y2.a.f17057a.commitStat(new RequestMonitor(requestStatistic));
                        } else {
                            y2.a.f17057a.commitStat(new RequestMonitor(requestStatistic));
                        }
                    } catch (Exception unused2) {
                    }
                    String str3 = requestStatistic.bizId;
                    boolean z12 = w3.b.f16707a;
                    if (!TextUtils.isEmpty(str3) && (copyOnWriteArrayList = w3.b.f16720n) != null) {
                        Iterator<String> it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            if (str3.equalsIgnoreCase(it2.next())) {
                                y2.a.f17057a.commitStat(new RequestMonitorFullSampling(requestStatistic));
                                break;
                            }
                        }
                    }
                    NetworkStatCache.a.f4364a.a(g.this.f4314e.c(), this.f4325a.getStatisticData());
                    if (!o.f12760d.get()) {
                        dVar = o.f12758b;
                        dVar.getClass();
                        if (anet.channel.b.P0()) {
                            ALog.f("anet.ExceptionDetector", "exception detect closed.", null, new Object[0]);
                        } else {
                            t3.b.c(new d3.c(dVar, requestStatistic, 0));
                        }
                    }
                    gVar = g.this;
                    gVar.getClass();
                    if (w3.b.f16727u) {
                        return;
                    }
                    t3.b.f16078j.submit(new h(gVar, requestStatistic));
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public static void a(g gVar, RequestStatistic requestStatistic) {
        if (requestStatistic == null) {
            gVar.getClass();
            return;
        }
        String strC = gVar.f4314e.c();
        String string = gVar.f4314e.b().toString();
        int length = strC.length();
        int length2 = string.length();
        int i10 = length + length2;
        if (i10 < 6144) {
            return;
        }
        LongRequestMonitorStat longRequestMonitorStat = new LongRequestMonitorStat(gVar.f4314e.f4331b.f14513b.f16360f);
        longRequestMonitorStat.originUrl = strC;
        longRequestMonitorStat.header = string;
        longRequestMonitorStat.headerSize = length2;
        longRequestMonitorStat.urlSize = length;
        longRequestMonitorStat.httpCode = requestStatistic.statusCode;
        longRequestMonitorStat.method = gVar.f4314e.f4331b.f14516e;
        longRequestMonitorStat.refer = requestStatistic.f_refer;
        String key = null;
        int i11 = 0;
        for (Map.Entry<String, String> entry : gVar.f4314e.b().entrySet()) {
            int length3 = entry.getValue().length();
            if (length3 > i11) {
                key = entry.getKey();
                i11 = length3;
            }
        }
        longRequestMonitorStat.maxHeader = key;
        longRequestMonitorStat.maxHeaderSize = i11;
        if (i10 >= 8192) {
            longRequestMonitorStat.reportType = 1;
        } else if (i10 >= 7168) {
            longRequestMonitorStat.reportType = 2;
        } else {
            longRequestMonitorStat.reportType = 3;
        }
        y2.a.f17057a.commitStat(longRequestMonitorStat);
    }

    public final void b(Runnable runnable) {
        if (this.f4314e.f4344o) {
            runnable.run();
            return;
        }
        String str = this.f4311b;
        int iHashCode = str != null ? str.hashCode() : hashCode();
        ExecutorService[] executorServiceArr = f.f4308a;
        f.f4308a[Math.abs(iHashCode % 2)].submit(runnable);
    }

    @Override // a4.a
    public final void onDataReceiveSize(int i10, int i11, a3.a aVar) {
        ParcelableNetworkListener parcelableNetworkListener = this.f4310a;
        if (parcelableNetworkListener != null) {
            b(new b(i10, aVar, i11, parcelableNetworkListener));
        }
    }

    @Override // a4.a
    public final void onFinish(DefaultFinishEvent defaultFinishEvent) {
        u3.i iVar;
        String str;
        ALog.f("anet.Repeater", "[onFinish] ", this.f4311b, new Object[0]);
        ParcelableNetworkListener parcelableNetworkListener = this.f4310a;
        if (parcelableNetworkListener != null) {
            c cVar = new c(defaultFinishEvent, parcelableNetworkListener);
            RequestStatistic requestStatistic = defaultFinishEvent.rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
                g3.a.f13434b.a(requestStatistic.span, "netRspCbDispatch", null);
            }
            if (anet.channel.b.V0() && (iVar = this.f4314e.f4331b.f14513b) != null) {
                if (this.f4315f.contains(SessionCenter.getUnionHostAndPath(iVar)) && this.f4316g.contains(Integer.valueOf(requestStatistic.netErrorCode))) {
                    ALog.e("anet.Repeater", "开启网络连通性探测", null, new Object[0]);
                    NetErrorDetect netErrorDetect = e.f4299a;
                    if (!requestStatistic.falcoId.isEmpty()) {
                        NetErrorDetect netErrorDetect2 = e.f4299a;
                        if (!netErrorDetect2.falcoIdsSet.contains(requestStatistic.falcoId)) {
                            netErrorDetect2.falcoIdsSet.add(requestStatistic.falcoId);
                        }
                    }
                    if (requestStatistic.ip == null || requestStatistic.ip.trim().isEmpty()) {
                        str = (requestStatistic.host == null || requestStatistic.host.trim().isEmpty()) ? null : requestStatistic.host;
                    } else {
                        str = requestStatistic.ip;
                    }
                    ConcurrentHashMap concurrentHashMap = e.f4300b;
                    if (!concurrentHashMap.containsKey(str) && str != null) {
                        e.f4299a.ip = requestStatistic.ip;
                        e.a aVar = new e.a(str);
                        concurrentHashMap.put(str, aVar);
                        String str2 = requestStatistic.falcoId;
                        ALog.e("anet.ProbeTaskInfo", "[startProbeTask] 开始TCP Ping探测: ".concat(str), null, new Object[0]);
                        t3.b.c(new anetwork.channel.entity.b(str, aVar, str2));
                        ALog.e("anet.ProbeTaskInfo", "[startTimerTask] 探测开始计时器任务: ".concat(str), null, new Object[0]);
                        d dVar = new d(aVar);
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        t3.b.a();
                        ThreadPoolExecutor threadPoolExecutor = t3.b.f16075g;
                        if (threadPoolExecutor instanceof ScheduledThreadPoolExecutor) {
                            ((ScheduledThreadPoolExecutor) threadPoolExecutor).schedule(dVar, 3000L, timeUnit);
                        } else {
                            t3.b.f16069a.schedule((Runnable) new e8(dVar, 1), 3000L, timeUnit);
                        }
                    }
                }
            }
            b(cVar);
        }
        this.f4310a = null;
    }

    @Override // a4.a
    public final void onResponseCode(int i10, Map<String, List<String>> map) {
        ALog.f("anet.Repeater", "[onResponseCode]", this.f4311b, new Object[0]);
        ParcelableNetworkListener parcelableNetworkListener = this.f4310a;
        if (parcelableNetworkListener != null) {
            b(new a(parcelableNetworkListener, i10, map));
        }
    }
}
