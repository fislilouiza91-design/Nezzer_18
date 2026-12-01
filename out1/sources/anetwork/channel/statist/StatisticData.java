package anetwork.channel.statist;

import androidx.fragment.app.a;
import anet.channel.statist.RequestStatistic;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.Serializable;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StatisticData implements Serializable, Cloneable {
    private static final long serialVersionUID = -3538602124202475612L;
    public String cdnType;
    public String cid;
    public String falcoId;
    public String locationUrl;
    public String netStatSum;

    @Deprecated
    public String quicConnectionID;

    @Deprecated
    public int redirectTime;
    public int retryTime;
    public int useOkHttp;
    public String connectionType = CodeInputView.EMPTY_TEXT;
    public boolean isRequestSuccess = false;
    public int resultCode = 0;
    public String host = CodeInputView.EMPTY_TEXT;

    @Deprecated
    public String api_v = CodeInputView.EMPTY_TEXT;
    public String ip_port = CodeInputView.EMPTY_TEXT;

    @Deprecated
    public boolean isSpdy = false;
    public boolean isSSL = false;

    @Deprecated
    public int dnsTime = 0;

    @Deprecated
    public int isDNSTimeout = 0;

    @Deprecated
    public long tcpLinkDate = 0;

    @Deprecated
    public long tcpConnTime = 0;
    public long reqTaskStart = 0;
    public long oneWayTime_ANet = 0;
    public long cacheTime = 0;

    @Deprecated
    public long oneWayTime_AEngine = 0;

    @Deprecated
    public long oneWayTime_Jni = 0;
    public long postBodyTime = 0;

    @Deprecated
    public long spdyWaitTime = 0;
    public long processTime = 0;
    public long sendBeforeTime = 0;
    public long firstDataTime = 0;
    public long recDataTime = 0;
    public long sendDataTime = 0;
    public long connWaitTime = 0;

    @Deprecated
    public long receiveDataTime = 0;
    public long serverRT = 0;
    public long rtt = 0;

    @Deprecated
    public long netTime = 0;
    public long sendSize = 0;
    public long totalSize = 0;

    @Deprecated
    public long responseBodySize = 0;
    public long dataSpeed = 0;

    @Deprecated
    public String timeoutType = CodeInputView.EMPTY_TEXT;
    public int isSessionReused = 0;
    public int isSpdySessionReused = 0;
    public int ipRefer = 0;

    public void filledBy(RequestStatistic requestStatistic) {
        if (requestStatistic != null) {
            this.resultCode = requestStatistic.statusCode;
            this.connectionType = requestStatistic.protocolType;
            this.isRequestSuccess = requestStatistic.ret == 1;
            this.host = requestStatistic.host;
            if (requestStatistic.ip != null && requestStatistic.port != 0) {
                this.ip_port = String.format("%s:%d", requestStatistic.ip, Integer.valueOf(requestStatistic.port));
            }
            this.retryTime = requestStatistic.retryTimes;
            this.isSSL = requestStatistic.isSSL;
            this.reqTaskStart = requestStatistic.reqTaskStart;
            this.oneWayTime_ANet = requestStatistic.oneWayTime;
            this.cacheTime = requestStatistic.cacheTime;
            this.processTime = requestStatistic.processTime;
            this.sendBeforeTime = requestStatistic.sendBeforeTime;
            this.firstDataTime = requestStatistic.firstDataTime;
            this.recDataTime = requestStatistic.recDataTime;
            this.sendSize = requestStatistic.sendDataSize;
            this.totalSize = requestStatistic.recDataSize;
            this.serverRT = requestStatistic.serverRT;
            long j10 = this.recDataTime;
            long j11 = this.totalSize;
            if (j10 != 0) {
                j11 /= j10;
            }
            this.dataSpeed = j11;
            this.locationUrl = requestStatistic.locationUrl;
            this.cid = requestStatistic.cid;
            this.isSessionReused = requestStatistic.isSessionReused;
            this.isSpdySessionReused = requestStatistic.isSpdySessionReused;
            this.cdnType = requestStatistic.cdnType;
            this.sendDataTime = requestStatistic.sendDataTime;
            this.connWaitTime = requestStatistic.connWaitTime;
            this.falcoId = requestStatistic.falcoId;
            this.ipRefer = requestStatistic.ipRefer;
            this.useOkHttp = requestStatistic.useOkHttp;
        }
    }

    public String sumNetStat() {
        StringBuilder sbA = a.a(128, "isSuccess=");
        sbA.append(this.isRequestSuccess);
        sbA.append(",host=");
        sbA.append(this.host);
        sbA.append(",resultCode=");
        sbA.append(this.resultCode);
        sbA.append(",connType=");
        sbA.append(this.connectionType);
        sbA.append(",oneWayTime_ANet=");
        sbA.append(this.oneWayTime_ANet);
        sbA.append(",ip_port=");
        sbA.append(this.ip_port);
        sbA.append(",isSSL=");
        sbA.append(this.isSSL);
        sbA.append(",cacheTime=");
        sbA.append(this.cacheTime);
        sbA.append(",processTime=");
        sbA.append(this.processTime);
        sbA.append(",sendBeforeTime=");
        sbA.append(this.sendBeforeTime);
        sbA.append(",postBodyTime=");
        sbA.append(this.postBodyTime);
        sbA.append(",firstDataTime=");
        sbA.append(this.firstDataTime);
        sbA.append(",recDataTime=");
        sbA.append(this.recDataTime);
        sbA.append(",serverRT=");
        sbA.append(this.serverRT);
        sbA.append(",rtt=");
        sbA.append(this.rtt);
        sbA.append(",sendSize=");
        sbA.append(this.sendSize);
        sbA.append(",totalSize=");
        sbA.append(this.totalSize);
        sbA.append(",dataSpeed=");
        sbA.append(this.dataSpeed);
        sbA.append(",retryTime=");
        sbA.append(this.retryTime);
        sbA.append(",cid=");
        sbA.append(this.cid);
        sbA.append(",isSessionReused=");
        sbA.append(this.isSessionReused);
        sbA.append(",isSpdySessionReused=");
        sbA.append(this.isSpdySessionReused);
        sbA.append(",cdnType=");
        sbA.append(this.cdnType);
        return sbA.toString();
    }

    public String toString() {
        if (q.c(this.netStatSum)) {
            this.netStatSum = sumNetStat();
        }
        return a0.b(new StringBuilder("StatisticData ["), this.netStatSum, "]");
    }
}
