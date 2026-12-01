package d3;

import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.ProxyStrategy;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements anet.channel.strategy.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ anet.channel.strategy.q.j f12727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnProtocol f12728b;

    public h(anet.channel.strategy.q.j jVar, ConnProtocol connProtocol) {
        this.f12727a = jVar;
        this.f12728b = connProtocol;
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
        return this.f12727a.f4152b.f4083c;
    }

    @Override // anet.channel.strategy.d
    public final int getHeartbeat() {
        return 0;
    }

    @Override // anet.channel.strategy.d
    public final String getIp() {
        return this.f12727a.f4151a;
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
        return this.f12727a.f4152b.f4081a;
    }

    @Override // anet.channel.strategy.d
    public final ConnProtocol getProtocol() {
        return this.f12728b;
    }

    @Override // anet.channel.strategy.d
    public final List<ProxyStrategy> getProxyStrategies() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getReadTimeout() {
        return this.f12727a.f4152b.f4084d;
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
