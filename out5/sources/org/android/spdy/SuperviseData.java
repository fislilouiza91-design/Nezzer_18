package org.android.spdy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SuperviseData {
    public int bodyDeflatedType;
    public int bodySize;
    public int compressSize;
    public double defaultPathRecvWeight;
    public double defaultPathSendWeight;
    public int fecProtected;
    public int fecRecoverCnt;
    private int fecStreamDownSize;
    private int fecStreamUpSize;
    public int maxPto;
    public int originContentLength;
    public long rateLimit;
    public int recvBodySize;
    public int recvBodyUncompressSize;
    public int recvCompressSize;
    public int recvUncompressSize;
    public int reqMultipathStatus;
    public long requestStart;
    private long responseBodyCbStart;
    public long responseBodyStart;
    public long responseEnd;
    private long responseHeadCbStart;
    public long responseHeaderEnd;
    public long responseStart;
    public long rspDecompressionTime;
    public long sendEnd;
    public long sendStart;
    SpdySession spdySession;
    public long streamFinRecvTime;
    public int streamId;
    private String streamInfo;
    public long streamPktRecvStart;
    public int streamPktRetrans;
    public int streamPktSend;
    public long streamPktSendStart;
    public long streamRecvBodyStart;
    public long streamRecvStart;
    public long streamRecvTime;
    public int uncompressSize;
    public int unreliableChannelMss;
    public int waitConnectStat;
    public long srtt = -1;
    public long minRtt = -1;
    public long connInFlight = -1;
    private long connSendSize = -1;
    private long connRecvSize = -1;
    private int recvPacketCount = -1;
    private int sendPacketCount = -1;
    public int threadCount = -1;
    private long connLastRdEventIdleTime = -1;
    public int quicRttOpt = -1;
    public int quicCCType = -1;
    public int connLossCount = -1;
    public int tunnel0RTTStatus = -1;
    public int tunnelErrorCode = -1;
    public int tunnelDegraded = -1;
    public int tunnelRetryTimes = -1;
    public int tunnelType = 0;
    public long gabBucketNumber = 0;

    public String getConnInfo() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "sendSize=");
        sbA.append(this.connSendSize);
        sbA.append(",recvSize=");
        sbA.append(this.connRecvSize);
        sbA.append(",sendPkt=");
        sbA.append(this.sendPacketCount);
        sbA.append(",recvPkt=");
        sbA.append(this.recvPacketCount);
        sbA.append(",ioCount=");
        sbA.append(this.threadCount);
        sbA.append(",lastRdIdleTime=");
        sbA.append(this.connLastRdEventIdleTime);
        sbA.append(",srtt=");
        sbA.append(this.srtt);
        sbA.append(",minRtt=");
        sbA.append(this.minRtt);
        sbA.append(",inFlight=");
        sbA.append(this.connInFlight);
        sbA.append(",rttOpt=");
        sbA.append(this.quicRttOpt);
        sbA.append(",ccType=");
        sbA.append(this.quicCCType);
        sbA.append(",LossCount=");
        sbA.append(this.connLossCount);
        SpdySession spdySession = this.spdySession;
        if (spdySession != null && spdySession.isTunnel()) {
            sbA.append(",tlType=");
            sbA.append(this.tunnelType);
            sbA.append(",tl0RTTStatus=");
            sbA.append(this.tunnel0RTTStatus);
            sbA.append(",tlErrorCode=");
            sbA.append(this.tunnelErrorCode);
            sbA.append(",tlDegraded=");
            sbA.append(this.tunnelDegraded);
            sbA.append(",tlRetryTimes=");
            sbA.append(this.tunnelRetryTimes);
        }
        return sbA.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    public String getExternStat() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "qcStat=");
        sbA.append(SoInstallMgrSdk.loadQuicStat);
        sbA.append(",qcTime=");
        sbA.append(SoInstallMgrSdk.getFetchQuicTime());
        sbA.append(",zstdRso=");
        sbA.append(SoInstallMgrSdk.loadZstdStat);
        sbA.append(",zstdTime=");
        sbA.append(SoInstallMgrSdk.getFetchZstdTime());
        sbA.append(",network=");
        boolean z = NetWorkStatusUtil.c;
        ?? r1 = z;
        if (NetWorkStatusUtil.b != null) {
            r1 = (z ? 1 : 0) | 2;
        }
        int i = r1;
        if (NetWorkStatusUtil.a != null) {
            i = (r1 == true ? 1 : 0) | 4;
        }
        sbA.append(i);
        sbA.append(",thread=");
        sbA.append(iz1.e.F ? 2 : 1);
        sbA.append(",rspHeadCb=");
        sbA.append(this.responseHeadCbStart - this.responseStart);
        sbA.append(",rspBodyCb=");
        sbA.append(this.responseBodyCbStart - this.responseStart);
        sbA.append(",");
        sbA.append(NetWorkStatusUtil.a());
        sbA.append(",streamInfo=");
        sbA.append(this.streamInfo);
        return sbA.toString();
    }

    public String superviseDataToString() {
        StringBuilder sbA = androidx.fragment.app.a.a(400, "tnetProcessTime=");
        sbA.append(this.sendStart - this.requestStart);
        sbA.append(",sendCostTime=");
        sbA.append(this.sendEnd - this.sendStart);
        sbA.append(",firstDateTime=");
        sbA.append(this.responseStart - this.sendEnd);
        sbA.append(",recvHeaderTime=");
        sbA.append(this.responseHeaderEnd - this.responseStart);
        sbA.append(",recvBodyTime=");
        sbA.append(this.responseEnd - this.responseBodyStart);
        sbA.append(",reqEnd2BeginTime=");
        sbA.append(this.streamFinRecvTime - this.requestStart);
        sbA.append(",streamH2b=");
        sbA.append(this.streamRecvBodyStart - this.streamRecvStart);
        sbA.append(",rspH2b=");
        sbA.append(this.responseBodyStart - this.responseStart);
        sbA.append(",rspHeadCb=");
        sbA.append(this.responseHeadCbStart - this.responseStart);
        sbA.append(",rspBodyCb=");
        sbA.append(this.responseBodyCbStart - this.responseStart);
        sbA.append(",rspStartTs=");
        sbA.append(this.responseStart);
        sbA.append(",reqHeadInflate=");
        sbA.append(this.uncompressSize);
        sbA.append(",reqHeadDeflate=");
        sbA.append(this.compressSize);
        sbA.append(",reqBodySize=");
        sbA.append(this.bodySize);
        sbA.append(",rspHeadDeflate=");
        sbA.append(this.recvCompressSize);
        sbA.append(",rspHeadInflate=");
        sbA.append(this.recvUncompressSize);
        sbA.append(",rspBodyDeflate=");
        sbA.append(this.recvBodySize);
        sbA.append(",rspBodyInflate=");
        sbA.append(this.recvBodyUncompressSize);
        sbA.append(",contentLength=");
        sbA.append(this.originContentLength);
        sbA.append(",bodyDeflatedType=");
        sbA.append(this.bodyDeflatedType);
        sbA.append(",streamId=");
        sbA.append(this.streamId);
        sbA.append(",reqMpStatus=");
        sbA.append(this.reqMultipathStatus);
        sbA.append(",rateLimit=");
        sbA.append(this.rateLimit);
        sbA.append(",fecDownSz=");
        sbA.append(this.fecStreamDownSize);
        sbA.append(",fecUpSz=");
        sbA.append(this.fecStreamUpSize);
        if (this.spdySession != null) {
            sbA.append(",scid=");
            sbA.append(this.spdySession.mSuperviseConnectInfo.scid);
            sbA.append(",forceCellular=");
            sbA.append(this.spdySession.isForceUseCellular());
            if ((this.spdySession.getMode() & 256) != 0 && (this.spdySession.getMode() & 16) != 0) {
                sbA.append(",mss=");
                sbA.append(this.spdySession.unreliableChannelMss);
            }
        }
        sbA.append(",sendWt=");
        sbA.append(this.defaultPathSendWeight);
        sbA.append(",recvWt=");
        sbA.append(this.defaultPathRecvWeight);
        sbA.append(",exStat=");
        sbA.append(getExternStat());
        sbA.append(",connInfo=[");
        sbA.append(getConnInfo());
        sbA.append("]");
        return sbA.toString();
    }
}
