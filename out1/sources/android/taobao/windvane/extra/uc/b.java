package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.INetwork;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements INetwork {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0.e f348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0.a f350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0.g f351d;

    public b(Context context, String str, WVUCWebView wVUCWebView) {
        if (wVUCWebView != null) {
            this.f351d = wVUCWebView.getWvPerformance();
        }
        a aVar = new a(context, str, this.f351d);
        this.f349b = aVar;
        this.f348a = new k0.e(aVar, this.f351d);
        this.f350c = new f0.a(context, str, this.f351d);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773854658")) {
            return (IRequest) iSurgeon.surgeon$dispatch("773854658", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        if (i10 == 6 && k0.f.d(str, this.f351d)) {
            return this.f350c.formatRequest(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11);
        }
        return (y.f.f16985a.G && i10 == 0 && k0.f.b(str)) ? this.f348a.formatRequest(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11) : this.f349b.formatRequest(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final int getNetworkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-967554823") ? ((Integer) iSurgeon.surgeon$dispatch("-967554823", new Object[]{this})).intValue() : this.f349b.getNetworkType();
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972255786") ? (String) iSurgeon.surgeon$dispatch("972255786", new Object[]{this}) : this.f349b.getVersion();
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604184888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-604184888", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        if (i10 == 6 && k0.f.d(str, this.f351d)) {
            return this.f350c.requestURL(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11);
        }
        return (y.f.f16985a.G && k0.f.b(str)) ? this.f348a.requestURL(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11) : this.f349b.requestURL(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean sendRequest(IRequest iRequest, @Nullable k0.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785236756")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-785236756", new Object[]{this, iRequest, gVar})).booleanValue();
        }
        if (iRequest != null && j0.b.b().e(iRequest.getUrl(), iRequest.getEventHandler(), gVar)) {
            return true;
        }
        if ((iRequest instanceof f0.c) && ((f0.c) iRequest).getEventHandler() != null) {
            return this.f350c.sendRequest(iRequest, gVar);
        }
        if (iRequest instanceof k0.b) {
            k0.b bVar = (k0.b) iRequest;
            if (bVar.getEventHandler() != null && bVar.getEventHandler().getResourceType() == 0) {
                return this.f348a.sendRequest(iRequest, gVar);
            }
        }
        return this.f349b.sendRequest(iRequest, gVar);
    }

    public b(Context context, WVUCWebView wVUCWebView) {
        if (wVUCWebView != null) {
            this.f351d = wVUCWebView.getWvPerformance();
        }
        a aVar = new a(context, "windvane", null);
        this.f349b = aVar;
        this.f348a = new k0.e(aVar, this.f351d);
        this.f350c = new f0.a(context, null, this.f351d);
    }
}
