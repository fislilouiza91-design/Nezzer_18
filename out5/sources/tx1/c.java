package tx1;

import android.content.Context;
import com.aliexpress.module.cart.anc.engine.f;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static final c q;
    public static final d r;
    public static final fx1.b s;
    public static gx1.c t;
    public static volatile ConcurrentHashMap u;
    public static final ConcurrentHashMap v;
    public static final HashSet<String> w;
    public volatile HashSet a;
    public volatile HashSet b;
    public volatile HashSet c;
    public volatile HashSet d;
    public volatile HashSet e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public volatile boolean m;
    public Class n;
    public Method o;
    public f p;

    static {
        c cVar = new c();
        cVar.a = null;
        cVar.b = null;
        cVar.c = null;
        cVar.d = null;
        cVar.e = null;
        cVar.f = false;
        cVar.g = false;
        cVar.h = false;
        cVar.i = false;
        cVar.j = false;
        cVar.k = false;
        cVar.l = false;
        cVar.m = false;
        q = cVar;
        r = d.b();
        if (fx1.b.a == null) {
            synchronized (fx1.b.class) {
                try {
                    if (fx1.b.a == null) {
                        fx1.b.a = new fx1.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        s = fx1.b.a;
        t = null;
        u = new ConcurrentHashMap(8);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        v = concurrentHashMap;
        HashSet<String> hashSet = new HashSet<>(8);
        w = hashSet;
        concurrentHashMap.put("NETWORK_ERROR_MAPPING", "网络竟然崩溃了");
        concurrentHashMap.put("FLOW_LIMIT_ERROR_MAPPING", "前方拥挤，亲稍等再试试");
        concurrentHashMap.put("SERVICE_ERROR_MAPPING", "服务竟然出错了");
        hashSet.add("FAIL_SYS_ACCESS_TOKEN_EXPIRED");
        hashSet.add("FAIL_SYS_ILLEGAL_ACCESS_TOKEN");
    }

    public static boolean c() {
        return r.Y;
    }

    public final String a(String str) {
        String string;
        f fVar = this.p;
        String str2 = null;
        if (fVar != null) {
            try {
                ConcurrentHashMap concurrentHashMap = dc.b.a;
                if (concurrentHashMap.containsKey(str)) {
                    string = (String) concurrentHashMap.get(str);
                } else {
                    boolean zEquals = "NETWORK_ERROR_MAPPING".equals(str);
                    Context context = (Context) fVar.b;
                    if (zEquals) {
                        string = context.getResources().getString(2131889823);
                    } else {
                        string = ("FLOW_LIMIT_ERROR_MAPPING".equals(str) || "SERVICE_ERROR_MAPPING".equals(str)) ? context.getResources().getString(2131890696) : null;
                    }
                    if (string != null) {
                        concurrentHashMap.put(str, string);
                    }
                }
                str2 = string;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str2 == null ? (String) v.get(str) : str2;
    }

    public final void b(Context context) {
        gx1.c cVar = t;
        if (cVar != null) {
            cVar.a(context);
        }
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            this.n = cls;
            Method method = cls.getMethod("isFeatureOpened", Context.class, String.class);
            this.o = method;
            this.f = ((Boolean) method.invoke(this.n, context, "mtop_ignorePrefetch")).booleanValue();
            this.g = ((Boolean) this.o.invoke(this.n, context, "mtop_sign_degraded")).booleanValue();
            this.h = ((Boolean) this.o.invoke(this.n, context, "mtop_js_bridge_timeout")).booleanValue();
            this.i = ((Boolean) this.o.invoke(this.n, context, "mtop_cancel_conn_read_timeout")).booleanValue();
            this.j = ((Boolean) this.o.invoke(this.n, context, "mtop_zstd")).booleanValue();
            this.k = ((Boolean) this.o.invoke(this.n, context, "mtop_opt_thread")).booleanValue();
            this.l = ((Boolean) this.o.invoke(this.n, context, "mtop_opt_stream_parse")).booleanValue();
            this.m = ((Boolean) this.o.invoke(this.n, context, "wait_main_thread")).booleanValue();
            TBSdkLog.d("mtopsdk.SwitchConfig", null, "[initABGlobal]enablePrefetchIgnore = " + this.f + ", enableSignDegraded = " + this.g + ", enableJsBridgeTimeout = " + this.h + ", cancelDefaultConnTimeout = " + this.i + ", supportZstd = " + this.j + ", optThreadAliveTime = " + this.k + ", waitMainThread = " + this.m + ", optStreamParse = " + this.l);
        } catch (Throwable unused) {
        }
    }
}
