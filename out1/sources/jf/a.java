package jf;

import android.content.Context;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URL;
import java.util.HashMap;
import ph0.c;
import sh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile a f14229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f14230b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final LruCache<Integer, UrlInfo> f14231c = new LruCache<>(160);

    public a(Context context) {
        if (context != null) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1526828958")) {
                iSurgeon.surgeon$dispatch("1526828958", new Object[]{this, context});
            } else {
                float f10 = context.getResources().getDisplayMetrics().density;
                boolean z10 = c.b;
            }
        }
        HashMap map = f14230b;
        map.put("i00.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("i01.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("i02.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("i03.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("i04.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("i05.i.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g01.a.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g02.a.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g03.a.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g04.a.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g01.s.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g02.s.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g03.s.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("g04.s.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("ae01.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("ae02.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("ae03.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("ae04.alicdn.com", "ae-pic-a1.aliexpress-media.com");
        map.put("kfdown.s.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("kfdown.a.aliimg.com", "ae-pic-a1.aliexpress-media.com");
        map.put("img.alibaba.com", "ae-pic-a1.aliexpress-media.com");
        map.put("img.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("gtms01.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("gtms02.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("gtms03.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("gtms04.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("atms01.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("atms02.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
        map.put("gw.alicdn.com", "ae-pic-a1.aliexpress-media.com/aetfs");
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423899963")) {
            iSurgeon.surgeon$dispatch("-1423899963", new Object[]{context});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1408343901")) {
            return;
        }
        if (f14229a == null) {
            synchronized (a.class) {
                try {
                    if (f14229a == null) {
                        f14229a = new a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static boolean c(URL url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723848727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723848727", new Object[]{url})).booleanValue();
        }
        return url != null && ("ae-pic-a1.aliexpress-media.com".equals(url.getHost()) || "ae01.alicdn.com".equals(url.getHost()) || f14230b.containsKey(url.getHost()));
    }

    @Nullable
    public static UrlInfo d(RequestParams requestParams) {
        UrlInfo urlInfoRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875291808")) {
            return (UrlInfo) iSurgeon.surgeon$dispatch("1875291808", new Object[]{requestParams});
        }
        if (!requestParams.P0()) {
            return null;
        }
        if (!h.e || (urlInfoRemove = f14231c.remove(Integer.valueOf(requestParams.hashCode()))) == null) {
            return ff.a.a(requestParams);
        }
        urlInfoRemove.m(requestParams);
        requestParams.C0(urlInfoRemove);
        return urlInfoRemove;
    }

    public static a e() {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879260348")) {
            return (a) iSurgeon.surgeon$dispatch("-1879260348", new Object[0]);
        }
        if (f14229a != null) {
            return f14229a;
        }
        synchronized (a.class) {
            try {
                aVar = f14229a != null ? f14229a : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public final void a(UrlInfo urlInfo) {
        URL urlF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896096002")) {
            iSurgeon.surgeon$dispatch("-1896096002", new Object[]{this, urlInfo});
            return;
        }
        StringBuilder sbI = urlInfo.i();
        if (sbI.length() == 0 || sbI.indexOf("ae-pic-a1.aliexpress-media.com") != -1 || (urlF = urlInfo.f()) == null || urlF.getProtocol() == null) {
            return;
        }
        if ("http".equals(urlF.getProtocol()) || "https".equals(urlF.getProtocol())) {
            String host = urlF.getHost();
            HashMap map = f14230b;
            if (map.containsKey(host)) {
                String str = (String) map.get(host);
                int iIndexOf = sbI.indexOf(host);
                if (iIndexOf != -1) {
                    sbI.replace(iIndexOf, host.length() + iIndexOf, str);
                }
            }
        }
    }
}
