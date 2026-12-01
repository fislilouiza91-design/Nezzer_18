package k0;

import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.mtop.SsrRequest;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements IRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventHandler f14269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f14273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f14274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, String> f14275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, byte[]> f14276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SsrRequest f14280l;

    public b(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        this.f14269a = eventHandler;
        this.f14270b = str;
        this.f14271c = str2;
        this.f14272d = z10;
        this.f14273e = map;
        this.f14274f = map2;
        this.f14275g = map3;
        this.f14276h = map4;
        this.f14277i = j10;
        this.f14278j = i10;
        this.f14279k = i11;
        this.f14280l = new SsrRequest.Builder().url(str).headers(map).method(str2).build();
    }

    public final IRequest a(@NonNull android.taobao.windvane.extra.uc.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130218249")) {
            return (IRequest) iSurgeon.surgeon$dispatch("130218249", new Object[]{this, aVar});
        }
        return aVar.formatRequest(this.f14269a, this.f14270b, this.f14271c, this.f14272d, this.f14273e, this.f14274f, this.f14275g, this.f14276h, this.f14277i, this.f14278j, this.f14279k);
    }

    public final SsrRequest b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132240031") ? (SsrRequest) iSurgeon.surgeon$dispatch("-2132240031", new Object[]{this}) : this.f14280l;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99547978")) {
            iSurgeon.surgeon$dispatch("99547978", new Object[]{this});
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final EventHandler getEventHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831596546") ? (EventHandler) iSurgeon.surgeon$dispatch("-831596546", new Object[]{this}) : this.f14269a;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001049705") ? (Map) iSurgeon.surgeon$dispatch("1001049705", new Object[]{this}) : this.f14273e;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1355263793") ? (String) iSurgeon.surgeon$dispatch("1355263793", new Object[]{this}) : this.f14271c;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, byte[]> getUploadDataMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-926850690") ? (Map) iSurgeon.surgeon$dispatch("-926850690", new Object[]{this}) : this.f14276h;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getUploadFileMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "277301840") ? (Map) iSurgeon.surgeon$dispatch("277301840", new Object[]{this}) : this.f14275g;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final long getUploadFileTotalLen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-448665578") ? ((Long) iSurgeon.surgeon$dispatch("-448665578", new Object[]{this})).longValue() : this.f14277i;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104172843") ? (String) iSurgeon.surgeon$dispatch("-1104172843", new Object[]{this}) : this.f14270b;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void setEventHandler(EventHandler eventHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204442524")) {
            iSurgeon.surgeon$dispatch("1204442524", new Object[]{this, eventHandler});
        } else {
            this.f14269a = eventHandler;
        }
    }
}
