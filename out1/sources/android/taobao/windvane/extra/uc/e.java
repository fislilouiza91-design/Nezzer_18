package android.taobao.windvane.extra.uc;

import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.util.ImageStrategyDecider;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements IRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final anetwork.channel.k f372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EventHandler f373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, byte[]> f377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<String, String> f378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, String> f379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f382k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Future<anetwork.channel.l> f383l;

    public e(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11, boolean z11, String str3) {
        String strJustConvergeAndWebP;
        anetwork.channel.k kVar;
        this.f373b = eventHandler;
        this.f374c = str;
        this.f375d = str2;
        this.f378g = map;
        this.f379h = map2;
        this.f376e = map3;
        this.f377f = map4;
        this.f380i = j10;
        this.f381j = str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436982489")) {
            kVar = (anetwork.channel.k) iSurgeon.surgeon$dispatch("-1436982489", new Object[]{this});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "997892817")) {
                kVar = (anetwork.channel.k) iSurgeon2.surgeon$dispatch("997892817", new Object[]{this, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z11)});
            } else {
                if (!z11 || str == null) {
                    strJustConvergeAndWebP = str;
                    break;
                }
                try {
                    if (-1 != str.lastIndexOf(".")) {
                        String strSubstring = str.substring(str.lastIndexOf(".") + 1, str.length());
                        String[] strArr = {"png", "jpeg", "jpg", "webp"};
                        int i12 = 0;
                        while (true) {
                            if (i12 < 4) {
                                if (strArr[i12].equals(strSubstring)) {
                                    strJustConvergeAndWebP = ImageStrategyDecider.justConvergeAndWebP(str);
                                    if (!TextUtils.isEmpty(strJustConvergeAndWebP) && !strJustConvergeAndWebP.equals(str)) {
                                        c1.n.f();
                                        break;
                                    }
                                    break;
                                }
                                i12++;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                strJustConvergeAndWebP = str;
                break;
                try {
                    anetwork.channel.entity.j jVar = new anetwork.channel.entity.j(strJustConvergeAndWebP);
                    jVar.f4347b = false;
                    jVar.f4356k = this.f381j;
                    jVar.f4351f = 1;
                    jVar.f4354i = 10000;
                    jVar.f4355j = 10000;
                    jVar.c("EnableCookie", WVUCWebView.isNeedCookie(strJustConvergeAndWebP) ? "true" : "false");
                    jVar.f4349d = str2;
                    if (map != null) {
                        jVar.addHeader("f-refer", "wv_h5");
                        h.d().f(strJustConvergeAndWebP, map);
                        if (TextUtils.equals(map.get("X-Video-Upload"), "true") && map.get("Content-Type") == null) {
                            map.put("Content-Type", CodeInputView.EMPTY_TEXT);
                        }
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (c1.n.e()) {
                                c1.n.a();
                            }
                            jVar.addHeader(key, value);
                        }
                    }
                    kVar = jVar;
                    if (q0.o.getPerformanceMonitor() != null) {
                        q0.o.getPerformanceMonitor().didResourceStartLoadAtTime(this.f374c, System.currentTimeMillis());
                        kVar = jVar;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.g();
                    kVar = null;
                }
            }
        }
        this.f372a = kVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034877484")) {
            iSurgeon.surgeon$dispatch("1034877484", new Object[]{this});
            return;
        }
        WVUCWebView.isStop = false;
        if (this.f373b.isSynchronous()) {
            synchronized (this.f382k) {
                try {
                    if (c1.n.e()) {
                        c1.n.a();
                    }
                    this.f382k.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final anetwork.channel.k b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2073617818") ? (anetwork.channel.k) iSurgeon.surgeon$dispatch("-2073617818", new Object[]{this}) : this.f372a;
    }

    public final void c(Future<anetwork.channel.l> future) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482697927")) {
            iSurgeon.surgeon$dispatch("482697927", new Object[]{this, future});
        } else {
            this.f383l = future;
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void cancel() {
        Future<anetwork.channel.l> future;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884998987")) {
            iSurgeon.surgeon$dispatch("1884998987", new Object[]{this});
            return;
        }
        boolean z10 = WVUCWebView.isStop;
        this.f373b.hashCode();
        c1.n.g();
        try {
            if (c1.n.e() && (future = this.f383l) != null && future.get() != null) {
                this.f383l.get().getDesc();
                c1.n.a();
            }
            a();
        } catch (InterruptedException e10) {
            e10.printStackTrace();
            e10.getMessage();
            c1.n.a();
        } catch (ExecutionException e11) {
            e11.printStackTrace();
            e11.getMessage();
            c1.n.a();
        }
        Future<anetwork.channel.l> future2 = this.f383l;
        if (future2 != null) {
            future2.cancel(true);
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final EventHandler getEventHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90154431") ? (EventHandler) iSurgeon.surgeon$dispatch("90154431", new Object[]{this}) : this.f373b;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1825537494") ? (Map) iSurgeon.surgeon$dispatch("-1825537494", new Object[]{this}) : this.f378g;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-575703374") ? (String) iSurgeon.surgeon$dispatch("-575703374", new Object[]{this}) : this.f375d;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, byte[]> getUploadDataMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2054717313") ? (Map) iSurgeon.surgeon$dispatch("-2054717313", new Object[]{this}) : this.f377f;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final Map<String, String> getUploadFileMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850564783") ? (Map) iSurgeon.surgeon$dispatch("-850564783", new Object[]{this}) : this.f376e;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final long getUploadFileTotalLen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2130070539") ? ((Long) iSurgeon.surgeon$dispatch("-2130070539", new Object[]{this})).longValue() : this.f380i;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026637068") ? (String) iSurgeon.surgeon$dispatch("-2026637068", new Object[]{this}) : this.f374c;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.IRequest
    public final void setEventHandler(EventHandler eventHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286048261")) {
            iSurgeon.surgeon$dispatch("-286048261", new Object[]{this, eventHandler});
        } else {
            this.f373b = eventHandler;
        }
    }
}
