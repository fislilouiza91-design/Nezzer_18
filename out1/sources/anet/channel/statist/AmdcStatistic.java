package anet.channel.statist;

import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import u3.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdc")
public class AmdcStatistic extends StatObject {

    @Dimension
    public String abTestBucket;

    @Dimension
    public String abTestExperimentId;

    @Dimension
    public String errorCode;

    @Dimension
    public String errorMsg;

    @Dimension
    public String host;

    @Dimension
    public volatile String isBg;

    @Dimension
    public String netType;

    @Dimension
    public String process;

    @Dimension
    public String protocolType;

    @Dimension
    public String proxyType;

    @Dimension
    public int retryTimes;

    @Measure
    public long sinceBgTime;

    @Measure
    public long sinceInitTime;

    @Measure
    public long sinceNetInitTime;

    @Dimension
    public String source;

    @Dimension
    public String trace;

    @Dimension
    public String ttid;

    @Dimension
    public String url;

    @Dimension
    public int useOkHttp;

    @Measure
    public long totalTime = 0;

    @Measure
    public long requestTime = 0;

    @Measure
    public long serverRT = 0;

    @Dimension
    public int startType = 0;

    @Dimension
    public boolean isFirst = false;
    public long startTime = 0;
    public long oneStartTime = 0;

    public AmdcStatistic() {
        this.isBg = CodeInputView.EMPTY_TEXT;
        this.sinceBgTime = 0L;
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3974c.toString();
        this.proxyType = NetworkStatusHelper.b();
        this.ttid = g.j();
        this.isBg = g.m() ? "bg" : "fg";
        this.process = g.f();
        if (!"bg".equals(this.isBg) || d.f16347b <= 0) {
            return;
        }
        this.sinceBgTime = System.currentTimeMillis() - d.f16347b;
    }
}
