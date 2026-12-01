package com.alibaba.aliexpress.painter.cache.dns;

import android.content.SharedPreferences;
import android.os.NetworkOnMainThreadException;
import android.preference.PreferenceManager;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.alibaba.aliexpress.painter.util.n;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import on0.c;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7893g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f7894h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f7895a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f7896b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f7897c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AddressCache f7898d = new AddressCache();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ScheduledThreadPoolExecutor f7899e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f7900f;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.painter.cache.dns.a$a, reason: collision with other inner class name */
    public class RunnableC0069a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0069a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1911978543")) {
                iSurgeon.surgeon$dispatch("1911978543", new Object[]{this});
            } else {
                a.this.b();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            te.a aVarK;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "104524080")) {
                iSurgeon.surgeon$dispatch("104524080", new Object[]{this});
                return;
            }
            if (a.g().f7896b && a.g().f7895a) {
                InetAddress[] inetAddressArrE = a.g().e("ae-pic-a1.aliexpress-media.com");
                if (inetAddressArrE == null || inetAddressArrE.length <= 0 || g.n().k() == null) {
                    return;
                }
                synchronized (a.g()) {
                    a.g().f7897c = true;
                }
                a.g().i();
                return;
            }
            InetAddress[] inetAddressArrF = a.g().f("ae-pic-a1.aliexpress-media.com");
            if (inetAddressArrF == null || inetAddressArrF.length <= 0 || (aVarK = g.n().k()) == null) {
                return;
            }
            synchronized (a.g()) {
                a.g().f7897c = false;
            }
            aVarK.a();
        }
    }

    public static a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557582630") ? (a) iSurgeon.surgeon$dispatch("1557582630", new Object[0]) : f7893g;
    }

    public static void j(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525916892")) {
            iSurgeon.surgeon$dispatch("525916892", new Object[]{str, Boolean.valueOf(z10)});
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(g.n().f16116a).edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    public static void l(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360427637")) {
            iSurgeon.surgeon$dispatch("-1360427637", new Object[]{Boolean.valueOf(z10)});
            return;
        }
        if (g().f7895a != z10) {
            j("httpdnsIsAvailable", z10);
            synchronized (g()) {
                g().f7895a = z10;
            }
            m(g().f7896b, true);
        }
    }

    public static void m(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145745134")) {
            iSurgeon.surgeon$dispatch("-2145745134", new Object[]{Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        if (g().f7896b != z10 || z11) {
            j("preferHttpdns", z10);
            synchronized (g()) {
                g().f7896b = z10;
            }
            g().d().schedule(new b(), ph0.c.b ? 3500L : 0L, TimeUnit.MILLISECONDS);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836420260")) {
            iSurgeon.surgeon$dispatch("-1836420260", new Object[]{this});
        } else {
            this.f7898d.a();
            l.a("DnsCacheManager", "clear", new Object[0]);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519073831")) {
            iSurgeon.surgeon$dispatch("-519073831", new Object[]{this});
        }
    }

    public final InetAddress[] c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248079133")) {
            return (InetAddress[]) iSurgeon.surgeon$dispatch("-248079133", new Object[]{this, str});
        }
        if (n.a()) {
            throw new NetworkOnMainThreadException();
        }
        if (!"ae-pic-a1.aliexpress-media.com".equals(str)) {
            return f(str);
        }
        if (this.f7897c && this.f7895a) {
            InetAddress[] inetAddressArrB = this.f7898d.b(str, AddressCache.From.httpdns);
            if (inetAddressArrB != null && inetAddressArrB.length != 0) {
                l.a("DnsCacheManager", "dns use httpdns result", new Object[0]);
                return inetAddressArrB;
            }
            synchronized (this) {
                this.f7897c = false;
            }
            m(true, true);
        }
        InetAddress[] inetAddressArrF = f(str);
        if ((inetAddressArrF == null || inetAddressArrF.length == 0) && this.f7895a) {
            l.a("DnsCacheManager", "dns use httpdns, lookup is  wrong!!", new Object[0]);
            inetAddressArrF = e(str);
            synchronized (this) {
                this.f7896b = true;
                this.f7897c = true;
            }
        }
        l.a("DnsCacheManager", "dns use lookup result", new Object[0]);
        return inetAddressArrF;
    }

    public final ScheduledThreadPoolExecutor d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98138025")) {
            return (ScheduledThreadPoolExecutor) iSurgeon.surgeon$dispatch("-98138025", new Object[]{this});
        }
        if (this.f7899e == null) {
            synchronized (a.class) {
                try {
                    if (this.f7899e == null) {
                        this.f7899e = new ScheduledThreadPoolExecutor(2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f7899e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    public final InetAddress[] e(String str) {
        InetAddress[] inetAddressArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989963769")) {
            return (InetAddress[]) iSurgeon.surgeon$dispatch("1989963769", new Object[]{this, str});
        }
        if ("ae-pic-a1.aliexpress-media.com".equals(str)) {
            AddressCache addressCache = this.f7898d;
            AddressCache.From from = AddressCache.From.httpdns;
            InetAddress[] inetAddressArrB = addressCache.b(str, from);
            if (inetAddressArrB != null && inetAddressArrB.length > 0) {
                return inetAddressArrB;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-966775149")) {
                inetAddressArr = (InetAddress[]) iSurgeon2.surgeon$dispatch("-966775149", new Object[]{this, str});
            } else if ("ae-pic-a1.aliexpress-media.com".equals(str) && this.f7895a) {
                l.a("DnsCacheManager", android.taobao.windvane.embed.a.c("getInetAddressFromHttpDnsRemote host:", str), new Object[0]);
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List listA = this.f7900f.a(str);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (listA != null && listA.size() > 0) {
                        p(jCurrentTimeMillis2, str);
                    }
                    if (listA == null || listA.size() <= 0 || listA.size() <= 0 || listA.size() <= 0) {
                        inetAddressArr = null;
                    } else {
                        InetAddress[] inetAddressArr2 = (InetAddress[]) listA.toArray(new InetAddress[listA.size()]);
                        this.f7898d.c(from, str, inetAddressArr2);
                        o(from, str, inetAddressArr2);
                        inetAddressArr = inetAddressArr2;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } else {
                inetAddressArr = null;
            }
            if (inetAddressArr != null && inetAddressArr.length > 0) {
                return inetAddressArr;
            }
        }
        return null;
    }

    public final InetAddress[] f(String str) {
        InetAddress[] allByName;
        InetAddress[] inetAddressArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284594128")) {
            return (InetAddress[]) iSurgeon.surgeon$dispatch("1284594128", new Object[]{this, str});
        }
        AddressCache.From from = AddressCache.From.lookup;
        AddressCache addressCache = this.f7898d;
        InetAddress[] inetAddressArrB = addressCache.b(str, from);
        if (inetAddressArrB != null && inetAddressArrB.length > 0) {
            return inetAddressArrB;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1318984490")) {
            inetAddressArr = (InetAddress[]) iSurgeon2.surgeon$dispatch("1318984490", new Object[]{this, str});
        } else {
            l.a("DnsCacheManager", android.taobao.windvane.embed.a.c("getInetAddressFromLookupRemote host:", str), new Object[0]);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                allByName = InetAddress.getAllByName(str);
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (allByName != null) {
                        q(jCurrentTimeMillis2, str);
                    }
                    if (allByName != null && allByName.length > 0) {
                        addressCache.c(from, str, allByName);
                        o(from, str, allByName);
                    }
                } catch (UnknownHostException e10) {
                    e = e10;
                    e.printStackTrace();
                }
            } catch (UnknownHostException e11) {
                e = e11;
                allByName = null;
            }
            inetAddressArr = allByName;
        }
        if (inetAddressArr == null || inetAddressArr.length <= 0) {
            return null;
        }
        return inetAddressArr;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "208898166") ? ((Boolean) iSurgeon.surgeon$dispatch("208898166", new Object[]{this})).booleanValue() : this.f7897c;
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165177116")) {
            iSurgeon.surgeon$dispatch("165177116", new Object[]{this});
        } else if (n.a()) {
            g().d().schedule(new RunnableC0069a(), 0L, TimeUnit.MILLISECONDS);
        } else {
            b();
        }
    }

    public final void k(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370728547")) {
            iSurgeon.surgeon$dispatch("370728547", new Object[]{this, cVar});
        } else {
            this.f7900f = cVar;
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022142612")) {
            iSurgeon.surgeon$dispatch("-2022142612", new Object[]{this});
            return;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f7899e;
        if (scheduledThreadPoolExecutor == null || scheduledThreadPoolExecutor.isShutdown()) {
            return;
        }
        this.f7899e.shutdown();
        this.f7899e = null;
        synchronized (f7894h) {
        }
    }

    public final void o(AddressCache.From from, String str, InetAddress[] inetAddressArr) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544344850")) {
            iSurgeon.surgeon$dispatch("544344850", new Object[]{this, str, inetAddressArr, from});
            return;
        }
        if (TextUtils.isEmpty(str) || !"ae-pic-a1.aliexpress-media.com".equals(str) || inetAddressArr == null || inetAddressArr.length <= 0 || !ImageRateUtil.b(ImageRateUtil.Rate.RATE_100)) {
            return;
        }
        HashMap mapB = k.b("host", str);
        mapB.put("from", from == AddressCache.From.httpdns ? "httpdns" : "lookup");
        String strB = CodeInputView.EMPTY_TEXT;
        while (i10 < inetAddressArr.length) {
            InetAddress inetAddress = inetAddressArr[i10];
            if (inetAddress != null) {
                String hostAddress = inetAddress.getHostAddress();
                if (!TextUtils.isEmpty(hostAddress)) {
                    strB = i10 == 0 ? d.b(strB, hostAddress) : com.aliexpress.framework.base.a.a(strB, ",", hostAddress);
                }
            }
            i10++;
        }
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        mapB.put("ip", strB);
        g.n().r("IMAGE_DNS_LOOK_UP", mapB);
    }

    public final void p(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366779983")) {
            iSurgeon.surgeon$dispatch("1366779983", new Object[]{this, str, Long.valueOf(j10)});
            return;
        }
        if (ImageRateUtil.b(ImageRateUtil.Rate.IMAGE_RECODE)) {
            HashMap mapB = k.b("host", str);
            mapB.put(Log.FIELD_NAME_TIME, j10 + CodeInputView.EMPTY_TEXT);
            mapB.put("from", "okhttp");
            mapB.put("network", NetWorkUtil.d());
            g.n().r("IMAGE_HTTP_DNS_SPEED", mapB);
        }
        HashMap map = new HashMap();
        map.put(Log.FIELD_NAME_TIME, j10 + CodeInputView.EMPTY_TEXT);
        HashMap map2 = new HashMap();
        map2.put("host", str);
        map2.put("from", "httpdns");
        g.n().s(map2, map);
    }

    public final void q(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707266230")) {
            iSurgeon.surgeon$dispatch("707266230", new Object[]{this, str, Long.valueOf(j10)});
            return;
        }
        if (ImageRateUtil.b(ImageRateUtil.Rate.IMAGE_RECODE)) {
            HashMap mapB = k.b("host", str);
            mapB.put(Log.FIELD_NAME_TIME, j10 + CodeInputView.EMPTY_TEXT);
            mapB.put("from", "okhttp");
            mapB.put("network", NetWorkUtil.d());
            g.n().r("IMAGE_DNS_SPEED", mapB);
        }
        HashMap map = new HashMap();
        map.put(Log.FIELD_NAME_TIME, j10 + CodeInputView.EMPTY_TEXT);
        HashMap map2 = new HashMap();
        map2.put("host", str);
        map2.put("from", "lookup");
        g.n().s(map2, map);
    }
}
