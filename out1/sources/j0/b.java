package j0;

import android.taobao.windvane.extra.uc.interfaces.EventHandler;
import android.taobao.windvane.extra.uc.prefetch.PrefetchRequestImpl;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k0.g;
import y.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f14082b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<PrefetchRequestImpl> f14083a = new CopyOnWriteArrayList<>();

    public static b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "61555182") ? (b) iSurgeon.surgeon$dispatch("61555182", new Object[0]) : f14082b;
    }

    public final WebResourceResponse a(WebView webView, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202062684")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("1202062684", new Object[]{this, webView, cVar});
        }
        RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "ResourcePrefetch.fetch start");
        HashMap map = cVar.f14085b;
        if (map == null) {
            map = new HashMap();
        }
        boolean zIsEmpty = map.isEmpty();
        String str = cVar.f14084a;
        if (zIsEmpty) {
            map.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            map.put("Accept-Encoding", "gzip, deflate");
            map.put("User-Agent", webView.getSettings().getUserAgentString());
            map.put("Cookie", 1 == f.f16985a.C ? CookieManager.getInstance().getCookie(str) : com.uc.webview.export.CookieManager.getInstance().getCookie(str));
        }
        PrefetchRequestImpl prefetchRequestImpl = new PrefetchRequestImpl();
        prefetchRequestImpl.k(cVar);
        return prefetchRequestImpl.m(webView, str);
    }

    @Nullable
    public final WebResourceResponse c(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661781373")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-1661781373", new Object[]{this, webView, str});
        }
        if (f.f16985a.E) {
            CopyOnWriteArrayList<PrefetchRequestImpl> copyOnWriteArrayList = this.f14083a;
            if (!copyOnWriteArrayList.isEmpty()) {
                for (int i10 = 0; i10 < copyOnWriteArrayList.size(); i10++) {
                    PrefetchRequestImpl prefetchRequestImpl = copyOnWriteArrayList.get(i10);
                    if (prefetchRequestImpl != null && prefetchRequestImpl.f(str)) {
                        WebResourceResponse webResourceResponseM = prefetchRequestImpl.m(webView, str);
                        if (webResourceResponseM != null) {
                            return webResourceResponseM;
                        }
                        copyOnWriteArrayList.remove(i10);
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public final void d(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698399005")) {
            iSurgeon.surgeon$dispatch("1698399005", new Object[]{this, cVar});
            return;
        }
        if (f.f16985a.E) {
            CopyOnWriteArrayList<PrefetchRequestImpl> copyOnWriteArrayList = this.f14083a;
            for (PrefetchRequestImpl prefetchRequestImpl : copyOnWriteArrayList) {
                if (prefetchRequestImpl != null && prefetchRequestImpl.f(cVar.f14084a)) {
                    RVLLog.log(RVLLevel.Error, "WindVane/Prefetch", "request for url has been prefetched");
                    return;
                }
            }
            RVLLog.log(RVLLevel.Info, "WindVane/Prefetch", "existing prefetch request count: " + copyOnWriteArrayList.size());
            HashMap map = cVar.f14085b;
            if (map == null) {
                map = new HashMap();
            }
            if (map.isEmpty()) {
                map.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                map.put("Accept-Encoding", "gzip, deflate");
                ISurgeon iSurgeon2 = $surgeonFlag;
                map.put("User-Agent", InstrumentAPI.support(iSurgeon2, "8096697") ? (String) iSurgeon2.surgeon$dispatch("8096697", new Object[]{this}) : d.f14094a);
                int i10 = f.f16985a.C;
                String str = cVar.f14084a;
                map.put("Cookie", 1 == i10 ? CookieManager.getInstance().getCookie(str) : com.uc.webview.export.CookieManager.getInstance().getCookie(str));
            }
            PrefetchRequestImpl prefetchRequestImpl2 = new PrefetchRequestImpl();
            if (prefetchRequestImpl2.k(cVar)) {
                copyOnWriteArrayList.add(prefetchRequestImpl2);
            }
        }
    }

    public final boolean e(String str, EventHandler eventHandler, @Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118580014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2118580014", new Object[]{this, str, eventHandler, gVar})).booleanValue();
        }
        if (f.f16985a.E && !TextUtils.isEmpty(str) && eventHandler != null) {
            CopyOnWriteArrayList<PrefetchRequestImpl> copyOnWriteArrayList = this.f14083a;
            if (!copyOnWriteArrayList.isEmpty()) {
                int i10 = 0;
                while (true) {
                    if (i10 >= copyOnWriteArrayList.size()) {
                        i10 = -1;
                        break;
                    }
                    PrefetchRequestImpl prefetchRequestImpl = copyOnWriteArrayList.get(i10);
                    if (prefetchRequestImpl != null && prefetchRequestImpl.f(str) && prefetchRequestImpl.c(eventHandler, gVar)) {
                        break;
                    }
                    i10++;
                }
                if (i10 != -1) {
                    copyOnWriteArrayList.remove(i10);
                    return true;
                }
            }
        }
        return false;
    }
}
