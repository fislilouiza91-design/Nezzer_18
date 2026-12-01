package d3;

import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.ProxyStrategy;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements anet.channel.strategy.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ anet.channel.strategy.q.j f50767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnProtocol f50768b;

    public h(anet.channel.strategy.q.j jVar, ConnProtocol connProtocol) {
        this.f50767a = jVar;
        this.f50768b = connProtocol;
    }

    @Override // anet.channel.strategy.d
    public final Map<String, String> getAddonHeaders() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final String getCdnType() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getConnectionTimeout() {
        return this.f50767a.f4693b.f4624c;
    }

    @Override // anet.channel.strategy.d
    public final int getHeartbeat() {
        return 0;
    }

    @Override // anet.channel.strategy.d
    public final String getIp() {
        return this.f50767a.f4692a;
    }

    @Override // anet.channel.strategy.d
    public final String getIpSortType() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getIpSource() {
        return 2;
    }

    @Override // anet.channel.strategy.d
    public final int getIpType() {
        return 1;
    }

    @Override // anet.channel.strategy.d
    public final int getPort() {
        return this.f50767a.f4693b.f4622a;
    }

    @Override // anet.channel.strategy.d
    public final ConnProtocol getProtocol() {
        return this.f50768b;
    }

    @Override // anet.channel.strategy.d
    public final List<ProxyStrategy> getProxyStrategies() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getReadTimeout() {
        return this.f50767a.f4693b.f4625d;
    }

    @Override // anet.channel.strategy.d
    public final int getRetryTimes() {
        return 0;
    }

    @Override // anet.channel.strategy.d
    public final int getStatus() {
        return -1;
    }

    @Override // anet.channel.strategy.d
    public final String getUnit() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final boolean isSupportMultiPath() {
        return false;
    }
}
