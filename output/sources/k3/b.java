package k3;

import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f57465a;

    public b(d dVar) {
        this.f57465a = dVar;
    }

    @Override // anet.channel.strategy.d
    public final Map<String, String> getAddonHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-416621840") ? (Map) iSurgeon.surgeon$dispatch("-416621840", new Object[]{this}) : this.f57465a.getAddonHeaders();
    }

    @Override // anet.channel.strategy.d
    public final String getCdnType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "985555646") ? (String) iSurgeon.surgeon$dispatch("985555646", new Object[]{this}) : this.f57465a.getCdnType();
    }

    @Override // anet.channel.strategy.d
    public final int getConnectionTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1325223943") ? ((Integer) iSurgeon.surgeon$dispatch("-1325223943", new Object[]{this})).intValue() : this.f57465a.getConnectionTimeout();
    }

    @Override // anet.channel.strategy.d
    public final int getHeartbeat() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "961255680") ? ((Integer) iSurgeon.surgeon$dispatch("961255680", new Object[]{this})).intValue() : this.f57465a.getHeartbeat();
    }

    @Override // anet.channel.strategy.d
    public final String getIp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-442377082") ? (String) iSurgeon.surgeon$dispatch("-442377082", new Object[]{this}) : this.f57465a.getIp();
    }

    @Override // anet.channel.strategy.d
    public final String getIpSortType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2090423198") ? (String) iSurgeon.surgeon$dispatch("2090423198", new Object[]{this}) : this.f57465a.getIpSortType();
    }

    @Override // anet.channel.strategy.d
    public final int getIpSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103402126") ? ((Integer) iSurgeon.surgeon$dispatch("-103402126", new Object[]{this})).intValue() : this.f57465a.getIpSource();
    }

    @Override // anet.channel.strategy.d
    public final int getIpType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "122815283") ? ((Integer) iSurgeon.surgeon$dispatch("122815283", new Object[]{this})).intValue() : this.f57465a.getIpType();
    }

    @Override // anet.channel.strategy.d
    public final int getPort() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "566823603") ? ((Integer) iSurgeon.surgeon$dispatch("566823603", new Object[]{this})).intValue() : this.f57465a.getPort();
    }

    @Override // anet.channel.strategy.d
    public final ConnProtocol getProtocol() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241346267") ? (ConnProtocol) iSurgeon.surgeon$dispatch("241346267", new Object[]{this}) : ConnProtocol.valueOf("http3_1rtt", null, null);
    }

    @Override // anet.channel.strategy.d
    public final List<ProxyStrategy> getProxyStrategies() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228093635")) {
            return (List) iSurgeon.surgeon$dispatch("-228093635", new Object[]{this});
        }
        return null;
    }

    @Override // anet.channel.strategy.d
    public final int getReadTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1444619185") ? ((Integer) iSurgeon.surgeon$dispatch("1444619185", new Object[]{this})).intValue() : this.f57465a.getReadTimeout();
    }

    @Override // anet.channel.strategy.d
    public final int getRetryTimes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1822853014") ? ((Integer) iSurgeon.surgeon$dispatch("1822853014", new Object[]{this})).intValue() : this.f57465a.getRetryTimes();
    }

    @Override // anet.channel.strategy.d
    public final int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "418948770") ? ((Integer) iSurgeon.surgeon$dispatch("418948770", new Object[]{this})).intValue() : this.f57465a.getStatus();
    }

    @Override // anet.channel.strategy.d
    public final String getUnit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-638426269") ? (String) iSurgeon.surgeon$dispatch("-638426269", new Object[]{this}) : this.f57465a.getUnit();
    }

    @Override // anet.channel.strategy.d
    public final boolean isSupportMultiPath() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104880830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1104880830", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
