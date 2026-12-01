package jh;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.config.f;
import com.alibaba.analytics.core.config.p;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ta.utdid2.device.UTDevice;
import java.util.HashMap;
import oh.h;
import oh.i;
import ph.l;
import ph.m;
import u3.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements oh.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static e f14245f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f14247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f14248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14249d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14250e = false;

    public e() {
        a aVar = new a();
        aVar.f14240a = false;
        aVar.b(f.g().f("close_detect_ipv6"));
        this.f14246a = aVar;
        c cVar = new c();
        cVar.f14242a = 0;
        cVar.b(f.g().f("sample_ipv6"));
        this.f14247b = cVar;
        d dVar = new d();
        dVar.f14244b = false;
        h hVar = new h();
        dVar.f14243a = hVar;
        hVar.f15114a = "v6-adashx.ut.taobao.com";
        hVar.f15116c = 1;
        try {
            Context context = fh.c.E.f13359b;
            String strC = ph.a.c(context, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(strC)) {
                dVar.f14244b = true;
            }
            dVar.a(strC);
            String strA = l.a(context, "utanalytics_tnet_host_port_ipv6");
            if (!TextUtils.isEmpty(strA)) {
                dVar.f14244b = true;
            }
            dVar.a(strA);
        } catch (Throwable unused) {
        }
        this.f14248c = dVar;
    }

    public static synchronized e a() {
        try {
            if (f14245f == null) {
                f14245f = new e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14245f;
    }

    @Override // oh.e
    public final h b() {
        int i10;
        if (this.f14249d || this.f14246a.f14240a) {
            return null;
        }
        d dVar = this.f14248c;
        if (((!dVar.f14244b && i.d().f15120b) ? null : dVar.f14243a) == null) {
            return null;
        }
        synchronized (b.class) {
            i10 = b.f14241a;
            if (i10 < 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                b.f14241a = 0;
                try {
                    b.f14241a = b.a();
                } catch (Exception unused) {
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                n.f16380c = b.f14241a;
                n.e(jCurrentTimeMillis2);
                ph.e.j("Inet64Util", "detectIpStack status", Integer.valueOf(b.f14241a));
                i10 = b.f14241a;
            }
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            c cVar = this.f14247b;
            cVar.getClass();
            String utdid = UTDevice.getUtdid(fh.c.E.f13359b);
            if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
                return null;
            }
            int iAbs = Math.abs(m.c(utdid));
            ph.e.f("SampleIpv6Listener", "hashcode", Integer.valueOf(iAbs), "sample", Integer.valueOf(cVar.f14242a));
            if (iAbs % 10000 >= cVar.f14242a) {
                return null;
            }
        }
        d dVar2 = this.f14248c;
        if (!dVar2.f14244b && i.d().f15120b) {
            return null;
        }
        return dVar2.f14243a;
    }

    @Override // oh.e
    public final void c(oh.b bVar) {
        boolean zA = bVar.a();
        int i10 = bVar.f15103a;
        long j10 = bVar.f15105c;
        if (!n.f16379b) {
            n.f16379b = true;
            if (p.c().e(19999, "IPV6_INIT")) {
                HashMap map = new HashMap();
                if (zA) {
                    map.put("success", "1");
                } else {
                    map.put("success", SplashScreen.track.spmD);
                    map.put("errorCode", CodeInputView.EMPTY_TEXT + i10);
                }
                map.put(Log.FIELD_NAME_TIME, CodeInputView.EMPTY_TEXT + j10);
                map.put("type", CodeInputView.EMPTY_TEXT + n.f16380c);
                nh.b.f14890f.b(new Log("UT_ANALYTICS", "19999", "IPV6_INIT", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, map));
            }
        }
        if (zA || !this.f14250e) {
            return;
        }
        this.f14249d = true;
        this.f14250e = false;
        if (p.c().e(19999, "IPV6_ERROR")) {
            HashMap map2 = new HashMap();
            map2.put("errorCode", CodeInputView.EMPTY_TEXT + i10);
            map2.put(Log.FIELD_NAME_TIME, CodeInputView.EMPTY_TEXT + j10);
            map2.put("type", CodeInputView.EMPTY_TEXT + n.f16380c);
            nh.b.f14890f.b(new Log("UT_ANALYTICS", "19999", "IPV6_ERROR", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, map2));
        }
    }
}
