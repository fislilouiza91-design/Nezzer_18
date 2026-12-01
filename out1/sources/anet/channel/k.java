package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.entity.DataChannel$Definition;
import anet.channel.entity.DataQoS$Definition;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IPConnStrategy;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class k implements Comparable<k> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "awcn.Session";
    static List<String> isFirstByHost = new CopyOnWriteArrayList();
    protected List<e3.a> connInfos;
    protected e3.a mConnInfo;
    protected anet.channel.strategy.d mConnStrategy;
    protected int mConnTimeout;
    protected ConnType mConnType;
    protected String mConnectIp;
    protected Context mContext;
    protected String mHost;
    protected String mIp;
    protected boolean mIpToHost;
    protected int mPort;
    protected String mProxyIp;
    protected int mProxyPort;
    protected int mReadTimeout;
    protected String mRealHost;
    protected Runnable mRecvTimeOutRunnable;
    public final String mSeq;
    public final SessionStatistic mSessionStat;
    private Future<?> timeoutTaskFuture;
    Map<e3.c, Integer> mEventCallBacks = new LinkedHashMap();
    private boolean mIsConnTimeOut = false;
    protected String unit = null;
    protected volatile int mStatus = 6;
    protected volatile boolean autoReCreate = false;
    protected boolean tryNextWhenFail = true;
    private List<Long> errorTimeList = null;
    private long lastAmdcRequestSend = 0;
    public boolean isComplex = false;
    public boolean isStandby = false;
    public boolean isCreated = false;
    public boolean isDeprecated = false;
    public long connectingTime = 0;
    public long connectedTime = 0;
    public long disconnectedTime = 0;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e3.c f3848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f3849b;

        public a(e3.c cVar, int i10) {
            this.f3848a = cVar;
            this.f3849b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1393090177")) {
                iSurgeon.surgeon$dispatch("1393090177", new Object[]{this});
                return;
            }
            Map<e3.c, Integer> map = k.this.mEventCallBacks;
            if (map != null) {
                map.put(this.f3848a, Integer.valueOf(this.f3849b));
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e3.c f3851a;

        public b(e3.c cVar) {
            this.f3851a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-414364286")) {
                iSurgeon.surgeon$dispatch("-414364286", new Object[]{this});
                return;
            }
            Map<e3.c, Integer> map = k.this.mEventCallBacks;
            if (map != null) {
                map.remove(this.f3851a);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f3853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e3.b f3854b;

        public c(int i10, e3.b bVar) {
            this.f3853a = i10;
            this.f3854b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k kVar = k.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2073148547")) {
                iSurgeon.surgeon$dispatch("2073148547", new Object[]{this});
                return;
            }
            try {
                Map<e3.c, Integer> map = kVar.mEventCallBacks;
                if (map != null) {
                    for (e3.c cVar : map.keySet()) {
                        if (cVar != null) {
                            int iIntValue = kVar.mEventCallBacks.get(cVar).intValue();
                            int i10 = this.f3853a;
                            if ((iIntValue & i10) != 0) {
                                try {
                                    cVar.onEvent(kVar, i10, this.f3854b);
                                } catch (Exception e10) {
                                    ALog.e(k.TAG, e10.toString(), kVar.mSeq, new Object[0]);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                ALog.d(k.TAG, "handleCallbacks", kVar.mSeq, e11, new Object[0]);
            }
        }
    }

    public static class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String[] f3856a = {"CONNECTED", "CONNECTING", "CONNETFAIL", "AUTHING", "AUTH_SUCC", "AUTH_FAIL", "DISCONNECTED", "DISCONNECTING"};

        public static String a(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-389260257") ? (String) iSurgeon.surgeon$dispatch("-389260257", new Object[]{Integer.valueOf(i10)}) : f3856a[i10];
        }
    }

    public k(Context context, e3.a aVar) {
        this.mIpToHost = false;
        this.mContext = context;
        this.mConnInfo = aVar;
        String strB = aVar.b();
        this.mIp = strB;
        this.mConnectIp = strB;
        this.mPort = aVar.c();
        this.mConnType = aVar.a();
        String str = aVar.f13017b;
        this.mHost = str;
        this.mRealHost = str.substring(str.indexOf("://") + 3);
        anet.channel.strategy.d dVar = aVar.f13016a;
        int connectionTimeout = 20000;
        this.mReadTimeout = (dVar == null || dVar.getReadTimeout() == 0) ? 20000 : dVar.getReadTimeout();
        int i10 = aVar.f13021f;
        if (i10 > 0) {
            connectionTimeout = i10;
        } else {
            anet.channel.strategy.d dVar2 = aVar.f13016a;
            if (dVar2 != null && dVar2.getConnectionTimeout() != 0) {
                connectionTimeout = dVar2.getConnectionTimeout();
            }
        }
        this.mConnTimeout = connectionTimeout;
        anet.channel.strategy.d dVar3 = aVar.f13016a;
        this.mConnStrategy = dVar3;
        this.mIpToHost = dVar3 != null && dVar3.getIpType() == -1;
        this.mSeq = aVar.f13018c;
        SessionStatistic sessionStatistic = new SessionStatistic(aVar);
        this.mSessionStat = sessionStatistic;
        String str2 = this.mRealHost;
        sessionStatistic.host = str2;
        if (!isFirstByHost.contains(str2)) {
            isFirstByHost.add(this.mRealHost);
            sessionStatistic.isFirst = true;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        sessionStatistic.multiNetworkStatus = (anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.WIFI ? anet.channel.status.b.f3992u : null) != null ? 1 : 0;
    }

    public static void configTnetALog(Context context, String str, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559058667")) {
            iSurgeon.surgeon$dispatch("-559058667", new Object[]{context, str, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        SpdyAgent spdyAgent = SpdyAgent.getInstance(context, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (spdyAgent == null || !SpdyAgent.checkLoadSucc()) {
            ALog.e("agent null or configTnetALog load so fail!!!", null, "loadso", Boolean.valueOf(SpdyAgent.checkLoadSucc()));
        } else {
            spdyAgent.configLogFile(str, i10, i11);
        }
    }

    public void cancelTimeout() {
        Future<?> future;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689312200")) {
            iSurgeon.surgeon$dispatch("-1689312200", new Object[]{this});
        } else {
            if (this.mRecvTimeOutRunnable == null || (future = this.timeoutTaskFuture) == null) {
                return;
            }
            future.cancel(true);
        }
    }

    public void checkAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041666358")) {
            iSurgeon.surgeon$dispatch("-1041666358", new Object[]{this});
        } else {
            ping(true);
        }
    }

    public abstract void close();

    public abstract void close(String str);

    public void close(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2289549")) {
            iSurgeon.surgeon$dispatch("2289549", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.autoReCreate = z10;
            close();
        }
    }

    public void connect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408445813")) {
            iSurgeon.surgeon$dispatch("1408445813", new Object[]{this});
        }
    }

    public e3.a getConnInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1000594639") ? (e3.a) iSurgeon.surgeon$dispatch("1000594639", new Object[]{this}) : this.mConnInfo;
    }

    public List<e3.a> getConnInfos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-601770849") ? (List) iSurgeon.surgeon$dispatch("-601770849", new Object[]{this}) : this.connInfos;
    }

    public String getConnSeq() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987861294")) {
            return (String) iSurgeon.surgeon$dispatch("-1987861294", new Object[]{this});
        }
        e3.a aVar = this.mConnInfo;
        if (aVar != null) {
            return aVar.f13018c;
        }
        return null;
    }

    public anet.channel.strategy.d getConnStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24020848") ? (anet.channel.strategy.d) iSurgeon.surgeon$dispatch("24020848", new Object[]{this}) : this.mConnStrategy;
    }

    public ConnType getConnType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521928271") ? (ConnType) iSurgeon.surgeon$dispatch("521928271", new Object[]{this}) : this.mConnType;
    }

    public String getHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1191969535") ? (String) iSurgeon.surgeon$dispatch("1191969535", new Object[]{this}) : this.mHost;
    }

    public String getIp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126494722") ? (String) iSurgeon.surgeon$dispatch("-126494722", new Object[]{this}) : this.mIp;
    }

    public int getPort() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1466134981") ? ((Integer) iSurgeon.surgeon$dispatch("-1466134981", new Object[]{this})).intValue() : this.mPort;
    }

    public String getRealHost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1483644739") ? (String) iSurgeon.surgeon$dispatch("-1483644739", new Object[]{this}) : this.mRealHost;
    }

    public abstract Runnable getRecvTimeOutRunnable();

    public String getUnit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2018156325") ? (String) iSurgeon.surgeon$dispatch("-2018156325", new Object[]{this}) : this.unit;
    }

    public void handleCallbacks(int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775877866")) {
            iSurgeon.surgeon$dispatch("775877866", new Object[]{this, Integer.valueOf(i10), bVar});
        } else {
            t3.b.f16079k.submit(new c(i10, bVar));
        }
    }

    public void handleResponseCode(l3.c cVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123656207")) {
            iSurgeon.surgeon$dispatch("1123656207", new Object[]{this, cVar, Integer.valueOf(i10)});
            return;
        }
        if (Collections.unmodifiableMap(cVar.f14517f).containsKey("x-pv") && i10 >= 500 && i10 < 600) {
            synchronized (this) {
                try {
                    if (this.errorTimeList == null) {
                        this.errorTimeList = new LinkedList();
                    }
                    if (this.errorTimeList.size() < 5) {
                        this.errorTimeList.add(Long.valueOf(System.currentTimeMillis()));
                    } else {
                        long jLongValue = this.errorTimeList.remove(0).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue <= FelinCountDownView.MIN_MILL) {
                            anet.channel.strategy.n.a().f(cVar.f14513b.f16356b);
                            this.errorTimeList.clear();
                        } else {
                            this.errorTimeList.add(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void handleResponseHeaders(l3.c cVar, Map<String, List<String>> map) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699414436")) {
            iSurgeon.surgeon$dispatch("1699414436", new Object[]{this, cVar, map});
            return;
        }
        try {
            if (map.containsKey("x-switch-unit")) {
                String strC = u3.h.c("x-switch-unit", map);
                if (TextUtils.isEmpty(strC)) {
                    strC = null;
                }
                String str = this.unit;
                if ((str != null || strC != null) && (str == null || !str.equals(strC))) {
                    z10 = false;
                }
                if (z10) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastAmdcRequestSend > FelinCountDownView.MIN_MILL) {
                    anet.channel.strategy.n.a().f(cVar.f14513b.f16356b);
                    this.lastAmdcRequestSend = jCurrentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public abstract boolean isAvailable();

    public abstract boolean isReuse(k kVar);

    public abstract boolean isSupportSmoothReconnect();

    public synchronized void notifyStatus(int i10, e3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553133345")) {
            iSurgeon.surgeon$dispatch("553133345", new Object[]{this, Integer.valueOf(i10), bVar});
            return;
        }
        ALog.e(TAG, "notifyStatus", this.mSeq, AHEScrollableLayout.MSG_PROPERTY_status, d.a(i10), "host", this.mRealHost);
        if (i10 == this.mStatus) {
            ALog.f(TAG, "ignore notifyStatus", this.mSeq, new Object[0]);
            return;
        }
        this.mStatus = i10;
        int i11 = this.mStatus;
        if (i11 == 0) {
            this.connectedTime = System.currentTimeMillis();
            handleCallbacks(1, bVar);
        } else if (i11 == 1) {
            this.connectingTime = System.currentTimeMillis();
        } else if (i11 == 2) {
            handleCallbacks(256, bVar);
        } else if (i11 == 4) {
            anet.channel.strategy.d dVar = this.mConnStrategy;
            if (dVar != null) {
                this.unit = dVar.getUnit();
            } else {
                this.unit = anet.channel.strategy.n.a().a(this.mRealHost);
            }
            this.mSessionStat.sinceNetInitTime = System.currentTimeMillis() - g.h();
            g3.c cVarA = g3.a.f13433a.a();
            if (cVarA != null) {
                this.mSessionStat.sinceInitTime = System.currentTimeMillis() - cVarA.f13441c;
                this.mSessionStat.startType = cVarA.f13439a;
            }
            this.mSessionStat.process = g.f();
            handleCallbacks(512, bVar);
        } else if (i11 == 5) {
            handleCallbacks(1024, bVar);
        } else if (i11 == 6) {
            this.disconnectedTime = System.currentTimeMillis();
            onDisconnect();
            if (!this.mIsConnTimeOut) {
                handleCallbacks(2, bVar);
            }
        }
    }

    public void onDisconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769077040")) {
            iSurgeon.surgeon$dispatch("-769077040", new Object[]{this});
        }
    }

    public void ping(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080009243")) {
            iSurgeon.surgeon$dispatch("2080009243", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public void registerEventcb(int i10, e3.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449180485")) {
            iSurgeon.surgeon$dispatch("-449180485", new Object[]{this, Integer.valueOf(i10), cVar});
        } else {
            t3.b.f16079k.submit(new a(cVar, i10));
        }
    }

    public abstract l3.a request(l3.c cVar, j jVar);

    public void sendCustomFrame(int i10, byte[] bArr, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386676228")) {
            iSurgeon.surgeon$dispatch("1386676228", new Object[]{this, Integer.valueOf(i10), bArr, Integer.valueOf(i11)});
        }
    }

    public void setConnInfos(List<e3.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109233317")) {
            iSurgeon.surgeon$dispatch("2109233317", new Object[]{this, list});
        } else {
            this.connInfos = list;
        }
    }

    public void setPingTimeout(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023256741")) {
            iSurgeon.surgeon$dispatch("2023256741", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.mRecvTimeOutRunnable == null) {
            this.mRecvTimeOutRunnable = getRecvTimeOutRunnable();
        }
        cancelTimeout();
        Runnable runnable = this.mRecvTimeOutRunnable;
        if (runnable != null) {
            this.timeoutTaskFuture = t3.b.f16069a.schedule(runnable, i10, TimeUnit.MILLISECONDS);
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205591839")) {
            return (String) iSurgeon.surgeon$dispatch("-205591839", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Session@[");
        sb2.append(this.mSeq);
        sb2.append('|');
        sb2.append(this.mConnType);
        sb2.append('|');
        sb2.append(this.mIp);
        sb2.append('|');
        sb2.append(this.unit);
        if (this.mConnStrategy instanceof IPConnStrategy) {
            sb2.append('|');
            sb2.append(((IPConnStrategy) this.mConnStrategy).getIpSourceStr());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public void unReceiveEventCb(e3.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1645554279")) {
            iSurgeon.surgeon$dispatch("-1645554279", new Object[]{this, cVar});
        } else {
            t3.b.f16079k.submit(new b(cVar));
        }
    }

    public void updateCloseReason(String str) {
        SessionStatistic sessionStatistic;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065385418")) {
            iSurgeon.surgeon$dispatch("-1065385418", new Object[]{this, str});
        } else {
            if (str == null || str.isEmpty() || (sessionStatistic = this.mSessionStat) == null) {
                return;
            }
            sessionStatistic.closeReason = str;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(k kVar) {
        int i10;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173509718")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1173509718", new Object[]{this, kVar})).intValue();
        }
        ConnType connType = this.mConnType;
        ConnType connType2 = kVar.mConnType;
        ConnType connType3 = ConnType.f3826d;
        int i12 = connType.f3830a;
        if ((i12 & 8) != 0) {
            i10 = 0;
        } else {
            i10 = (i12 & 2) != 0 ? 1 : 2;
        }
        int i13 = connType2.f3830a;
        if ((i13 & 8) != 0) {
            i11 = 0;
        } else if ((i13 & 2) == 0) {
            i11 = 2;
        }
        return i10 - i11;
    }

    public void ping(boolean z10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55806536")) {
            iSurgeon.surgeon$dispatch("55806536", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10)});
        }
    }

    public void sendCustomFrame(int i10, byte[] bArr, int i11, @DataChannel$Definition int i12, @DataQoS$Definition int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156935524")) {
            iSurgeon.surgeon$dispatch("1156935524", new Object[]{this, Integer.valueOf(i10), bArr, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        }
    }

    public void close(boolean z10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696111081")) {
            iSurgeon.surgeon$dispatch("-696111081", new Object[]{this, Boolean.valueOf(z10), str});
        } else {
            this.autoReCreate = z10;
            close(str);
        }
    }
}
