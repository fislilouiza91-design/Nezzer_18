package f0;

import android.content.Context;
import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.interfaces.INetwork;
import android.taobao.windvane.extra.uc.interfaces.IRequest;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConstant;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import k0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements INetwork {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f52523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f52524c;

    /* JADX INFO: renamed from: f0.a$a, reason: collision with other inner class name */
    public class C0525a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EventHandler f52525a;

        public C0525a(EventHandler eventHandler) {
            this.f52525a = eventHandler;
        }

        public final void a(byte[] bArr, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798177384")) {
                iSurgeon.surgeon$dispatch("-798177384", new Object[]{this, bArr, Integer.valueOf(i12)});
            } else {
                this.f52525a.data(bArr, i12);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1846000998")) {
                iSurgeon.surgeon$dispatch("-1846000998", new Object[]{this, -4, "network exception"});
            } else {
                this.f52525a.error(-4, "network exception");
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1263978461")) {
                iSurgeon.surgeon$dispatch("1263978461", new Object[]{this});
            } else {
                this.f52525a.endData();
            }
        }

        public final void d(int i12, @NonNull Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71808323")) {
                iSurgeon.surgeon$dispatch("71808323", new Object[]{this, Integer.valueOf(i12), map});
                return;
            }
            boolean zContainsKey = map.containsKey("x-protocol");
            EventHandler eventHandler = this.f52525a;
            if (zContainsKey && !map.get("x-protocol").isEmpty()) {
                String str = map.get("x-protocol").get(0);
                if (str.equals(OConstant.HTTP) || str.equals(OConstant.HTTPS)) {
                    eventHandler.status(0, 0, i12, "OK");
                } else {
                    eventHandler.status(2, 0, i12, "OK");
                }
            } else if (map.containsKey(":status")) {
                eventHandler.status(2, 0, i12, "OK");
            } else {
                eventHandler.status(0, 0, i12, "OK");
            }
            eventHandler.headers(map);
        }
    }

    public a(Context context, String str, g gVar) {
        this.f52523b = new WeakReference<>(context);
        this.f52522a = str;
        this.f52524c = gVar;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z12, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j12, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1461076155") ? (IRequest) iSurgeon.surgeon$dispatch("-1461076155", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z12), map, map2, map3, map4, Long.valueOf(j12), Integer.valueOf(i12), Integer.valueOf(i13)}) : new c(eventHandler, str, str2, map, map2, map3, map4, j12);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final int getNetworkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1532091076")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1532091076", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-359998777") ? (String) iSurgeon.surgeon$dispatch("-359998777", new Object[]{this}) : "1.0";
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z12, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j12, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545779019") ? ((Boolean) iSurgeon.surgeon$dispatch("545779019", new Object[]{this, eventHandler, str, str2, Boolean.valueOf(z12), map, map2, map3, map4, Long.valueOf(j12), Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue() : sendRequest(formatRequest(eventHandler, str, str2, z12, map, map2, map3, map4, j12, i12, i13), null);
    }

    @Override // android.taobao.windvane.extra.uc.interfaces.INetwork
    public final boolean sendRequest(IRequest iRequest, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531376439")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1531376439", new Object[]{this, iRequest, gVar})).booleanValue();
        }
        if (iRequest instanceof c) {
            c cVar = (c) iRequest;
            EventHandler eventHandler = cVar.getEventHandler();
            b bVarA = k0.c.d().a(this.f52524c);
            if (bVarA != null && eventHandler != null) {
                WeakReference<Context> weakReference = this.f52523b;
                bVarA.a(weakReference != null ? weakReference.get() : null, cVar.getUrl(), this.f52522a, cVar.getHeaders(), new C0525a(eventHandler));
                return true;
            }
        }
        return false;
    }
}
