package anet.channel.statist;

import anet.channel.b;
import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.d;
import e3.a;
import j3.c;
import org.json.JSONObject;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "session")
public class SessionStatistic extends StatObject {

    @Measure
    public long ackTime;

    @Measure(max = 15000.0d)
    public long authTime;

    @Dimension
    public String cdnType;

    @Measure
    public long cfRCount;

    @Dimension
    public String closeReason;

    @Dimension
    public int congControlKind;

    @Measure(max = 15000.0d, name = "connTime")
    public long connectionTime;

    @Dimension(name = "protocolType")
    public String conntype;
    public long createTime;

    @Dimension
    public String dcid;

    @Dimension
    public long errorCode;

    @Measure
    public double firstStreamDataLatency;

    @Dimension
    public String host;

    @Measure
    public long inceptCount;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    @Dimension
    public String f4506ip;

    @Dimension
    public int ipRefer;

    @Dimension
    public String ipSortType;

    @Dimension
    public int ipStackType;

    @Dimension
    public int ipType;

    @Dimension
    public boolean isBackground;

    @Dimension
    public String isBg;

    @Dimension
    public String isBgAndHasEnterBg;

    @Dimension
    public boolean isComplex;

    @Dimension
    public boolean isComplexEnable;

    @Dimension
    public int isHitTicket;

    @Dimension
    public long isKL;

    @Dimension
    public boolean isMPQuic;

    @Dimension
    public boolean isStandby;

    @Dimension
    public boolean isTicketStore;

    @Dimension
    public boolean isTunnel;

    @Measure
    public int lastPingInterval;

    @Measure
    public double lossRate;
    public int maxRetryTime;

    @Measure
    public double mpquicRecvWeight;

    @Measure
    public double mpquicSendWeight;

    @Dimension
    public int mpquicStatus;

    @Dimension
    public int mss;

    @Dimension
    public int netSpeed;

    @Dimension
    public String netType;

    @Measure
    public long pRate;

    @Dimension
    public int policyRaceTag;

    @Dimension
    public int port;

    @Measure
    public long ppkgCount;

    @Dimension
    public String process;

    @Measure
    public long recvSizeCount;

    @Measure
    public long reliableChannelCount;

    @Dimension
    public int ret;

    @Measure
    public double retransmissionRate;

    @Dimension
    public long retryTimes;

    @Measure
    public int rtoCount;

    @Dimension
    public String scid;

    @Dimension
    public int sdkv;

    @Measure
    public long sendSizeCount;

    @Dimension
    public int sessionStrategyTransType;

    @Measure
    public long sinceInitTime;

    @Measure
    public long srtt;

    @Measure(max = 15000.0d)
    public long sslCalTime;

    @Measure(max = 15000.0d)
    public long sslTime;

    @Dimension
    public long ticketTime;

    @Measure
    public int tlpCount;

    @Dimension
    public String tunnelInfo;

    @Measure
    public long unreliableChannelCount;

    @Dimension
    public int xqc0RttStatus;

    @Dimension
    public String xqcConnEnv;

    @Dimension
    public int isProxy = 0;

    @Dimension
    public int isVpn = 0;

    @Dimension
    public JSONObject extra = null;

    @Dimension
    public int mpquicOpened = 0;

    @Dimension
    public int multiNetworkStatus = 0;

    @Measure(max = 86400.0d)
    public long liveTime = 0;

    @Measure(constantValue = 1.0d)
    public long requestCount = 1;

    @Measure(constantValue = 0.0d)
    public long stdRCount = 1;

    @Measure
    public long sinceNetInitTime = -1;

    @Dimension
    public int startType = 0;

    @Dimension
    public boolean isFirst = false;
    public boolean isCommitted = false;
    public boolean isReported = true;

    public SessionStatistic(a aVar) {
        this.ipRefer = 0;
        this.ipType = 1;
        if (aVar == null) {
            return;
        }
        this.f4506ip = aVar.b();
        this.port = aVar.c();
        d dVar = aVar.f51879a;
        if (dVar != null) {
            this.ipRefer = dVar.getIpSource();
            this.ipType = dVar.getIpType();
            this.ipSortType = dVar.getIpSortType();
            this.cdnType = dVar.getCdnType();
        }
        d dVar2 = aVar.f51879a;
        this.pRate = dVar2 != null ? dVar2.getHeartbeat() : 45000;
        this.conntype = aVar.a().f4360c;
        this.retryTimes = aVar.f51882d;
        this.maxRetryTime = aVar.f51883e;
        int iC = k3.a.c();
        this.xqcConnEnv = "http3OrangeEnable=" + b.q0() + "-http3Detect=" + iC + "-http3ABEnable=" + b.X();
        this.isBg = g.m() ? "bg" : "fg";
        this.isBgAndHasEnterBg = g.n() ? "bg" : "fg";
        this.ipStackType = j.f();
        c cVar = c.b.f56911a;
        cVar.getClass();
        boolean z12 = NetworkStatusHelper.f4507a;
        this.netSpeed = anet.channel.status.b.f4513c != NetworkStatusHelper.NetworkStatus.G2 ? cVar.f56904a : 1;
        this.isComplexEnable = b.T();
        this.isTicketStore = b.m1();
        this.createTime = System.currentTimeMillis();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r5 != (-2601)) goto L12;
     */
    @Override // anet.channel.statist.StatObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean beforeCommit() {
        /*
            r9 = this;
            r0 = 1
            int r1 = r9.ret
            r2 = 0
            if (r1 != 0) goto L4c
            long r3 = r9.retryTimes
            int r1 = r9.maxRetryTime
            long r5 = (long) r1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L1d
            long r5 = r9.errorCode
            r7 = -2613(0xfffffffffffff5cb, double:NaN)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L1d
            r7 = -2601(0xfffffffffffff5d7, double:NaN)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L4c
        L1d:
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            int r3 = r9.maxRetryTime
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            long r4 = r9.errorCode
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r5 = 5
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r2] = r1
            java.lang.String r1 = "maxRetryTime"
            r5[r0] = r1
            r0 = 2
            r5[r0] = r3
            java.lang.String r0 = "errorCode"
            r1 = 3
            r5[r1] = r0
            r0 = 4
            r5[r0] = r4
            java.lang.String r0 = "SessionStat no need commit"
            r1 = 0
            java.lang.String r3 = "retry:"
            anet.channel.util.ALog.c(r0, r1, r3, r5)
            return r2
        L4c:
            boolean r1 = r9.isCommitted
            if (r1 == 0) goto L51
            return r2
        L51:
            r9.isCommitted = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: anet.channel.statist.SessionStatistic.beforeCommit():boolean");
    }

    public p3.a getAlarmObject() {
        p3.a aVar = new p3.a();
        aVar.f65441e = "networkPrefer";
        aVar.f65442f = "connect_succ_rate";
        boolean z12 = this.ret != 0;
        aVar.f65437a = z12;
        if (z12) {
            aVar.f65438b = this.closeReason;
            return aVar;
        }
        aVar.f65439c = String.valueOf(this.errorCode);
        return aVar;
    }
}
