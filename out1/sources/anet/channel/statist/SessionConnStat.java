package anet.channel.statist;

import anet.channel.g;
import anet.channel.k;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import org.json.JSONException;
import org.json.JSONObject;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "conn_stat")
public class SessionConnStat extends StatObject {

    @Dimension
    public String bssid;

    @Dimension
    public String errorCode;

    @Dimension
    public String errorMsg;

    @Dimension
    public StringBuilder errorTrace;

    @Dimension
    public JSONObject extra;

    @Dimension
    public int firstIpType;

    @Dimension
    public String host;

    @Dimension
    public String ip;

    @Dimension
    public int ipStackType;

    @Dimension
    public String isBg;

    @Dimension
    public String isBgAndHasEnterBg;

    @Dimension
    public boolean isComplex;

    @Dimension
    public boolean isComplexEnable;

    @Dimension
    public boolean isCreated;

    @Dimension
    public boolean isTicketStore;

    @Dimension
    public boolean isTunnel;

    @Dimension
    public String mnc;

    @Dimension
    public String netType;

    @Dimension
    public int port;

    @Dimension
    public String protocolType;

    @Dimension
    public int ret;

    @Dimension
    public int retryTimes;

    @Dimension
    public int roaming;

    @Dimension
    public int sessionCount;

    @Dimension
    public String spdyReuseConn;

    @Dimension
    public String unit;

    @Dimension
    public int ipRefer = 0;

    @Dimension
    public int ipType = 1;

    @Dimension
    public double lng = 90000.0d;

    @Dimension
    public double lat = 90000.0d;

    @Dimension
    public float accuracy = -1.0f;

    @Dimension
    public int isProxy = 0;

    @Measure(max = 60000.0d)
    public long totalTime = 0;

    @Measure(max = 60000.0d)
    public long authTime = 0;
    public volatile boolean isCommited = false;
    public volatile long start = 0;
    public volatile long startConnect = 0;

    public SessionConnStat() {
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3975d;
        this.bssid = b.f3978g;
        this.roaming = b.f3983l ? 1 : 0;
        this.mnc = b.f3980i;
        this.retryTimes = -1;
        this.isBg = g.m() ? "bg" : "fg";
        this.isBgAndHasEnterBg = g.n() ? "bg" : "fg";
        this.ipStackType = j.f();
        this.isComplexEnable = anet.channel.b.T();
        this.isTicketStore = anet.channel.b.m1();
    }

    public void appendErrorTrace(int i10) {
        if (this.errorTrace == null) {
            this.errorTrace = new StringBuilder();
        }
        if (this.errorTrace.length() > 0) {
            this.errorTrace.append(",");
        }
        StringBuilder sb2 = this.errorTrace;
        sb2.append(i10);
        sb2.append("=");
        sb2.append(System.currentTimeMillis() - this.startConnect);
    }

    @Override // anet.channel.statist.StatObject
    public boolean beforeCommit() {
        if (this.isCommited) {
            return false;
        }
        this.isCommited = true;
        return true;
    }

    public void putExtra(String str, Object obj) {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException unused) {
        }
    }

    public void syncValueFromSession(k kVar) {
        SessionStatistic sessionStatistic = kVar.mSessionStat;
        this.ip = sessionStatistic.ip;
        this.port = sessionStatistic.port;
        this.ipRefer = sessionStatistic.ipRefer;
        this.ipType = sessionStatistic.ipType;
        this.protocolType = sessionStatistic.conntype;
        this.host = sessionStatistic.host;
        this.isProxy = sessionStatistic.isProxy;
        this.authTime = sessionStatistic.authTime;
        String unit = kVar.getUnit();
        this.unit = unit;
        this.isTunnel = sessionStatistic.isTunnel;
        if (unit == null && this.ipRefer == 1) {
            this.unit = "LocalDNS";
        }
    }
}
