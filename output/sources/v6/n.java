package v6;

import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.ProxyStrategy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements anet.channel.strategy.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f71299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f71300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f71301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f71302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ConnProtocol f71304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f71305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f71306h;

    public n(String str, int i12, String str2, HashMap map, int i13, ConnProtocol connProtocol, int i14, int i15) {
        this.f71299a = str;
        this.f71300b = i12;
        this.f71301c = str2;
        this.f71302d = map;
        this.f71303e = i13;
        this.f71304f = connProtocol;
        this.f71305g = i14;
        this.f71306h = i15;
    }

    @Override // anet.channel.strategy.d
    public final Map<String, String> getAddonHeaders() {
        return this.f71302d;
    }

    @Override // anet.channel.strategy.d
    public final String getCdnType() {
        return this.f71301c;
    }

    @Override // anet.channel.strategy.d
    public final int getConnectionTimeout() {
        return this.f71305g;
    }

    @Override // anet.channel.strategy.d
    public final int getHeartbeat() {
        return 0;
    }

    @Override // anet.channel.strategy.d
    public final String getIp() {
        return this.f71299a;
    }

    @Override // anet.channel.strategy.d
    public final String getIpSortType() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getIpSource() {
        return this.f71300b;
    }

    @Override // anet.channel.strategy.d
    public final int getIpType() {
        return 1;
    }

    @Override // anet.channel.strategy.d
    public final int getPort() {
        return this.f71303e;
    }

    @Override // anet.channel.strategy.d
    public final ConnProtocol getProtocol() {
        return this.f71304f;
    }

    @Override // anet.channel.strategy.d
    public final List<ProxyStrategy> getProxyStrategies() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getReadTimeout() {
        return this.f71306h;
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
