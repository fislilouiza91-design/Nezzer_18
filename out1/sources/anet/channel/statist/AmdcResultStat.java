package anet.channel.statist;

import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.status.b;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import u3.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdcResult")
public class AmdcResultStat extends StatObject {

    @Dimension
    public String bssid;

    @Dimension
    public int code;

    @Dimension
    public String host;

    @Dimension
    public int ipStackType;

    @Dimension
    public volatile String isBg;

    @Dimension
    public volatile String isBgAndHasEnterBg;

    @Dimension
    public boolean isContainHttp3;

    @Dimension
    public boolean isContainIpv6;

    @Dimension
    public String netType;

    @Dimension
    public String proxyType;

    @Dimension
    public String trace;

    @Dimension
    public String ttid;

    public AmdcResultStat() {
        this.isBg = CodeInputView.EMPTY_TEXT;
        this.isBgAndHasEnterBg = CodeInputView.EMPTY_TEXT;
        boolean z10 = NetworkStatusHelper.f3968a;
        this.netType = b.f3974c.toString();
        this.proxyType = NetworkStatusHelper.b();
        this.ttid = g.j();
        this.ipStackType = j.f();
        if (b.f3974c.isWifi()) {
            this.bssid = b.f3978g;
        }
        this.isBg = g.m() ? "bg" : "fg";
        this.isBgAndHasEnterBg = g.n() ? "bg" : "fg";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AmdcResultStat [host:");
        sb2.append(this.host);
        sb2.append(",ipStackType=");
        sb2.append(this.ipStackType);
        sb2.append(",isContainHttp3=");
        sb2.append(this.isContainHttp3);
        sb2.append(",isContainIpv6=");
        sb2.append(this.isContainIpv6);
        sb2.append(",netType=");
        sb2.append(this.netType);
        sb2.append(",bssid=");
        sb2.append(this.bssid);
        sb2.append(",code=");
        sb2.append(this.code);
        sb2.append(",isBg=");
        sb2.append(this.isBg);
        sb2.append(",isBgAndHasEnterBg=");
        return a0.b(sb2, this.isBgAndHasEnterBg, "]");
    }
}
