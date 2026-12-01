package f0;

import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements IRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventHandler f13242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, String> f13245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f13246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f13247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, byte[]> f13248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13249h;

    public c(EventHandler eventHandler, String str, String str2, Map map, Map map2, Map map3, Map map4, long j10) {
        this.f13242a = eventHandler;
        this.f13243b = str;
        this.f13244c = str2;
        this.f13245d = map;
        this.f13246e = map2;
        this.f13247f = map3;
        this.f13248g = map4;
        this.f13249h = j10;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-789526428")) {
            iSurgeon.surgeon$dispatch("-789526428", new Object[]{this});
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final EventHandler getEventHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1762658664") ? (EventHandler) iSurgeon.surgeon$dispatch("-1762658664", new Object[]{this}) : this.f13242a;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-67024637") ? (Map) iSurgeon.surgeon$dispatch("-67024637", new Object[]{this}) : this.f13245d;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1433004875") ? (String) iSurgeon.surgeon$dispatch("1433004875", new Object[]{this}) : this.f13244c;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, byte[]> getUploadDataMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-78380904") ? (Map) iSurgeon.surgeon$dispatch("-78380904", new Object[]{this}) : this.f13248g;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getUploadFileMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1125771626") ? (Map) iSurgeon.surgeon$dispatch("1125771626", new Object[]{this}) : this.f13247f;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final long getUploadFileTotalLen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1335690172") ? ((Long) iSurgeon.surgeon$dispatch("1335690172", new Object[]{this})).longValue() : this.f13249h;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-30248197") ? (String) iSurgeon.surgeon$dispatch("-30248197", new Object[]{this}) : this.f13243b;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void setEventHandler(EventHandler eventHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888679358")) {
            iSurgeon.surgeon$dispatch("-1888679358", new Object[]{this, eventHandler});
        } else {
            this.f13242a = eventHandler;
        }
    }
}
