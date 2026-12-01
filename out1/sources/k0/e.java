package k0;

import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.INetwork;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements INetwork {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14287b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.taobao.windvane.extra.uc.a f14288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final g f14289d;

    public class a extends g0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f14290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EventHandler f14291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f14292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f14293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ b f14294f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, EventHandler eventHandler, d dVar, long j10, b bVar) {
            super(gVar);
            this.f14291c = eventHandler;
            this.f14292d = dVar;
            this.f14293e = j10;
            this.f14294f = bVar;
            this.f14290b = 0L;
        }

        public final void onError(SsrRequest ssrRequest, SsrResponse ssrResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-905352983")) {
                iSurgeon.surgeon$dispatch("-905352983", new Object[]{this, ssrRequest, ssrResponse});
                return;
            }
            if (ssrRequest == null || ssrResponse == null) {
                return;
            }
            int i10 = ssrResponse.code;
            if (i10 == 417) {
                RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSR", "downgrade network to normal request");
                android.taobao.windvane.extra.uc.a aVar = e.this.f14288c;
                aVar.sendRequest(this.f14294f.a(aVar), this.f13418a);
                return;
            }
            this.f14291c.error(i10, ssrResponse.message);
            RVLLog.build(RVLLevel.Error, "WindVane/NetworkSSR").event("ssr request").append("url", ssrRequest.url).error(ssrResponse.code, ssrResponse.message, new Object[0]).done();
            d dVar = this.f14292d;
            if (dVar != null) {
                dVar.b(this.f14293e, this.f14290b, ssrRequest.url, false);
            }
        }

        public final void onFinish(SsrRequest ssrRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1103475374")) {
                iSurgeon.surgeon$dispatch("-1103475374", new Object[]{this, ssrRequest});
                return;
            }
            this.f14291c.endData();
            d dVar = this.f14292d;
            if (dVar == null || ssrRequest == null) {
                return;
            }
            dVar.b(this.f14293e, this.f14290b, ssrRequest.url, true);
        }

        public final void onReceiveData(SsrRequest ssrRequest, byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1322012581")) {
                iSurgeon.surgeon$dispatch("-1322012581", new Object[]{this, ssrRequest, bArr});
            } else {
                this.f14291c.data(bArr, bArr.length);
                this.f14290b += (long) bArr.length;
            }
        }

        public final void onResponse(SsrRequest ssrRequest, int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-870945402")) {
                iSurgeon.surgeon$dispatch("-870945402", new Object[]{this, ssrRequest, Integer.valueOf(i10), map});
                return;
            }
            boolean zContainsKey = map.containsKey("x-protocol");
            EventHandler eventHandler = this.f14291c;
            if (zContainsKey && map.get("x-protocol").size() != 0) {
                String str = map.get("x-protocol").get(0);
                if (str.equals("http") || str.equals("https")) {
                    eventHandler.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
                } else {
                    eventHandler.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
                }
            } else if (map.containsKey(":status")) {
                eventHandler.status(2, 0, i10, CodeInputView.EMPTY_TEXT);
            } else {
                eventHandler.status(0, 0, i10, CodeInputView.EMPTY_TEXT);
            }
            eventHandler.headers(map);
            d dVar = this.f14292d;
            if (dVar != null) {
                dVar.c(ssrRequest != null ? ssrRequest.url : null, map, i10, this.f14293e);
            }
        }
    }

    public e(@NonNull android.taobao.windvane.extra.uc.a aVar, @Nullable g gVar) {
        this.f14288c = aVar;
        this.f14289d = gVar;
        d dVar = new d(this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652673733")) {
            iSurgeon.surgeon$dispatch("-1652673733", new Object[]{this, dVar});
        } else {
            this.f14286a = dVar;
        }
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1842176674") ? (IRequest) iSurgeon.surgeon$dispatch("-1842176674", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)}) : new b(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final int getNetworkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106417045")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2106417045", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2044000526") ? (String) iSurgeon.surgeon$dispatch("2044000526", new Object[]{this}) : "1.0";
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z10, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j10, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1284052380") ? ((Boolean) iSurgeon.surgeon$dispatch("-1284052380", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z10), map, map2, map3, map4, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue() : sendRequest(formatRequest(eventHandler, str, str2, z10, map, map2, map3, map4, j10, i10, i11), this.f14289d);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean sendRequest(IRequest iRequest, g gVar) {
        SsrRequest ssrRequestB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309953328")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-309953328", new Object[]{this, iRequest, gVar})).booleanValue();
        }
        if ((iRequest instanceof b) && (ssrRequestB = ((b) iRequest).b()) != null) {
            IssrService issrServiceC = c.d().c();
            b bVar = (b) iRequest;
            EventHandler eventHandler = bVar.getEventHandler();
            if (issrServiceC != null && eventHandler != null) {
                long j10 = this.f14287b + 1;
                this.f14287b = j10;
                d dVar = this.f14286a;
                if (dVar != null) {
                    dVar.a(ssrRequestB.url, j10, ssrRequestB.headers);
                }
                return issrServiceC.asyncSend(ssrRequestB, new a(gVar, eventHandler, dVar, j10, bVar), y.a.a().f16961k ? j0.a.a() : null);
            }
        }
        return false;
    }
}
