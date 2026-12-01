package anetwork.channel.http;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.f;
import anet.channel.g;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.r;
import anet.channel.util.ALog;
import com.google.android.play.core.splitinstall.internal.q;
import iz1.e;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import u3.d;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NetworkSdkSetting implements Serializable {
    private static final String TAG = "anet.NetworkSdkSetting";
    private static Context context;
    public static ENV CURRENT_ENV = ENV.ONLINE;
    private static AtomicBoolean isInit = new AtomicBoolean(false);
    private static HashMap<String, Object> initParams = null;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f4361a;

        public a(Context context) {
            this.f4361a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b4.a.a();
            if (!anet.channel.b.l1()) {
                x3.a.e(this.f4361a);
            }
            f.a();
            q.d();
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            ALog.f(NetworkSdkSetting.TAG, "appInitAMDC check start", null, new Object[0]);
            if ((g.m() && d.f16347b > 0) || !NetworkStatusHelper.d()) {
                ALog.f(NetworkSdkSetting.TAG, "appInitAMDC app in background or no network", null, new Object[0]);
                return;
            }
            long jC = r.c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jC < 300000) {
                ALog.f(NetworkSdkSetting.TAG, "appInitAMDC strategy modifyTime < 5min", null, "lastModifyTime", Long.valueOf(jC), "currTime", Long.valueOf(jCurrentTimeMillis));
                return;
            }
            Set<String> setE = r3.g.f().e();
            ALog.f(NetworkSdkSetting.TAG, "appInitAMDC send", null, new Object[0]);
            r3.g.f().i(setE);
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f4362a;

        public c(Context context) {
            this.f4362a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                e.b = g.l();
            } catch (Throwable unused) {
            }
            SpdyAgent.getInstance(this.f4362a, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        }
    }

    public static Context getContext() {
        return context;
    }

    public static void init(Context context2) {
        if (context2 == null) {
            return;
        }
        try {
            if (isInit.compareAndSet(false, true)) {
                context = context2;
                g.x(System.currentTimeMillis());
                g.s(context2);
                NetworkStatusHelper.h(context2);
                if (w3.b.M) {
                    t3.b.g(new w3.a());
                } else {
                    w3.b.a();
                }
                anet.channel.b.t(context2);
                u3.a.g(context2);
                initTaobaoAdapter();
                if (w3.b.M) {
                    t3.b.g(new a(context2));
                } else {
                    b4.a.a();
                    if (!anet.channel.b.l1()) {
                        x3.a.e(context2);
                    }
                    f.a();
                    q.d();
                }
                if (g.a() != null) {
                    SessionCenter.init(context2, g.a());
                } else {
                    SessionCenter.init(context2);
                }
                anet.channel.strategy.a.f4017g.e();
                if (anet.channel.b.J() && g.p()) {
                    t3.b.g(new b());
                }
                ALog.f(TAG, "NetworkSdkSetting init", null, "cost", Long.valueOf(System.currentTimeMillis() - g.h()));
            }
        } catch (Throwable th2) {
            ALog.d(TAG, "Network SDK initial failed!", null, th2, new Object[0]);
        }
    }

    private static void initTaobaoAdapter() {
        try {
            s.f("anet.channel.TaobaoNetworkAdapter", "init", new Class[]{Context.class, HashMap.class}, context, initParams);
            ALog.f(TAG, "init taobao adapter success", null, new Object[0]);
        } catch (Exception e10) {
            ALog.f(TAG, "initTaobaoAdapter failed. maybe not taobao app", null, e10);
        }
    }

    public static void loadTNet(Context context2) {
        Boolean boolH = u3.a.h("network_launch_optimize_v2");
        if (boolH != null && boolH.booleanValue()) {
            t3.b.f(1, new c(context2));
        } else {
            try {
                e.b = g.l();
            } catch (Throwable unused) {
            }
            SpdyAgent.getInstance(context2, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        }
    }

    public static void setTtid(String str) {
        g.y(str);
    }

    public static void init(Application application, HashMap<String, Object> map) {
        try {
            g.y((String) map.get("ttid"));
            g.B((String) map.get("deviceId"));
            String str = (String) map.get("process");
            if (!TextUtils.isEmpty(str)) {
                g.v(str);
            }
            String str2 = (String) map.get("appkey");
            if (!TextUtils.isEmpty(str2)) {
                g.q(str2);
            }
            HashMap<String, Object> map2 = new HashMap<>(map);
            initParams = map2;
            ALog.f(TAG, "NetworkSdkSetting init with params.", null, "params", map2);
            init(application.getApplicationContext());
            initParams = null;
        } catch (Exception e10) {
            ALog.d(TAG, "Network SDK initial failed!", null, e10, new Object[0]);
        }
    }
}
