package rg0;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.ABTestConfig;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f67412e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DnsList f67414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f67415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ABTestConfig f67416d;

    public a() {
        StringBuilder sbB = com.alibaba.sky.auth.user.pojo.a.b("AppConfigCacheManager", "AppConfigCacheManager begin", "AppConfigCacheManager currentThread: ", new Object[0]);
        sbB.append(Thread.currentThread().getName());
        l.e("AppConfigCacheManager", sbB.toString(), new Object[0]);
        String strF = jb0.a.t().f("DnsDispatcher_server_dns");
        this.f67413a = strF;
        if (!TextUtils.isEmpty(strF)) {
            try {
                this.f67414b = DnsList.parse(strF);
            } catch (Exception unused) {
            }
        }
        String strF2 = jb0.a.t().f("abtest_config");
        this.f67415c = strF2;
        if (!TextUtils.isEmpty(strF2)) {
            try {
                this.f67416d = ABTestConfig.parse(this.f67415c);
            } catch (Exception unused2) {
            }
        }
        l.e("AppConfigCacheManager", "AppConfigCacheManager end", new Object[0]);
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614319820")) {
            return (a) iSurgeon.surgeon$dispatch("1614319820", new Object[0]);
        }
        if (f67412e == null) {
            synchronized (a.class) {
                try {
                    if (f67412e == null) {
                        f67412e = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f67412e;
    }

    public final ABTestConfig a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964404987")) {
            return (ABTestConfig) iSurgeon.surgeon$dispatch("964404987", new Object[]{this});
        }
        ABTestConfig aBTestConfig = this.f67416d;
        return aBTestConfig == null ? new ABTestConfig() : aBTestConfig;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1052205119") ? (String) iSurgeon.surgeon$dispatch("-1052205119", new Object[]{this}) : this.f67413a;
    }

    public final DnsList d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2138630568") ? (DnsList) iSurgeon.surgeon$dispatch("-2138630568", new Object[]{this}) : this.f67414b;
    }

    public final void e(ABTestConfig aBTestConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823175085")) {
            iSurgeon.surgeon$dispatch("1823175085", new Object[]{this, aBTestConfig});
            return;
        }
        this.f67416d = aBTestConfig;
        try {
            int i12 = ie.a.f55925a;
            this.f67415c = JSON.toJSONString(aBTestConfig);
            jb0.a.t().p("abtest_config", this.f67415c);
        } catch (Exception e12) {
            l.d("AppConfigCacheManager", e12, new Object[0]);
        }
    }
}
