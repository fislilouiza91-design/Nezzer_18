package v6;

import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.ProxyStrategy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements anet.channel.strategy.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f16643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ConnProtocol f16645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f16646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f16647h;

    public n(String str, int i10, String str2, HashMap map, int i11, ConnProtocol connProtocol, int i12, int i13) {
        this.f16640a = str;
        this.f16641b = i10;
        this.f16642c = str2;
        this.f16643d = map;
        this.f16644e = i11;
        this.f16645f = connProtocol;
        this.f16646g = i12;
        this.f16647h = i13;
    }

    @Override // anet.channel.strategy.d
    public final Map<String, String> getAddonHeaders() {
        return this.f16643d;
    }

    @Override // anet.channel.strategy.d
    public final String getCdnType() {
        return this.f16642c;
    }

    @Override // anet.channel.strategy.d
    public final int getConnectionTimeout() {
        return this.f16646g;
    }

    @Override // anet.channel.strategy.d
    public final int getHeartbeat() {
        return 0;
    }

    @Override // anet.channel.strategy.d
    public final String getIp() {
        return this.f16640a;
    }

    @Override // anet.channel.strategy.d
    public final String getIpSortType() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getIpSource() {
        return this.f16641b;
    }

    @Override // anet.channel.strategy.d
    public final int getIpType() {
        return 1;
    }

    @Override // anet.channel.strategy.d
    public final int getPort() {
        return this.f16644e;
    }

    @Override // anet.channel.strategy.d
    public final ConnProtocol getProtocol() {
        return this.f16645f;
    }

    @Override // anet.channel.strategy.d
    public final List<ProxyStrategy> getProxyStrategies() {
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getReadTimeout() {
        return this.f16647h;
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
