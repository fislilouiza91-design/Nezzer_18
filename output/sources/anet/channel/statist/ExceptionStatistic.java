package anet.channel.statist;

import u3.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "NetworkError")
public class ExceptionStatistic extends StatObject {

    @Dimension
    public String bizId;

    @Dimension
    public String errorMsg;

    @Dimension
    public String exceptionStack;

    @Dimension
    public String exceptionType;

    @Dimension
    public String host;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    @Dimension
    public String f4496ip;

    @Dimension
    public boolean isDNS;

    @Dimension
    public boolean isProxy;

    @Dimension
    public boolean isSSL;

    @Dimension
    public int netErrorCode;

    @Dimension
    public String netType;

    @Dimension
    public int port;

    @Dimension
    public String protocolType;

    @Dimension
    public String proxyType;

    @Dimension
    public int resultCode;

    @Dimension
    public String url;

    public ExceptionStatistic() {
    }

    public ExceptionStatistic(int i12, String str, String str2) {
        this.resultCode = i12;
        this.netErrorCode = i12;
        this.errorMsg = str == null ? g.a(i12) : str;
        this.exceptionType = str2;
    }

    public ExceptionStatistic(int i12, String str, RequestStatistic requestStatistic, Throwable th2) {
        this.exceptionType = "nw";
        this.resultCode = i12;
        this.netErrorCode = i12;
        this.errorMsg = str == null ? g.a(i12) : str;
        this.exceptionStack = th2 != null ? th2.toString() : "";
        if (requestStatistic != null) {
            this.host = requestStatistic.host;
            this.f4496ip = requestStatistic.f4504ip;
            this.port = requestStatistic.port;
            this.url = requestStatistic.url;
            this.isSSL = requestStatistic.isSSL;
            this.isProxy = requestStatistic.isProxy;
            this.proxyType = String.valueOf(requestStatistic.proxyType);
            this.netType = requestStatistic.netType;
            this.isDNS = requestStatistic.isDNS;
            this.protocolType = String.valueOf(requestStatistic.protocolType);
            this.bizId = requestStatistic.bizId;
        }
    }
}
