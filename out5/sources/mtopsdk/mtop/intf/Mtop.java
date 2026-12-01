package mtopsdk.mtop.intf;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.g;
import aq0.a0;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import dc.h;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.global.init.IExtendMtopInitTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Mtop {
    public static boolean k = false;
    public static final ConcurrentHashMap l = new ConcurrentHashMap();
    public final ConcurrentHashMap a;
    public volatile long b;
    public final String c;
    public final tx1.a d;
    public final ux1.a e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public final byte[] i;
    public final byte[] j;

    public class a implements Runnable {

        /* JADX INFO: renamed from: mtopsdk.mtop.intf.Mtop$a$a, reason: collision with other inner class name */
        public class RunnableC0128a implements Runnable {
            public RunnableC0128a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    Mtop mtop = Mtop.this;
                    mtop.e.executeExtraTask(mtop.d);
                } catch (Throwable th) {
                    TBSdkLog.e("mtopsdk.Mtop", null, a0.b(new StringBuilder(), Mtop.this.c, " [init] executeExtraTask error."), th);
                }
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                synchronized (Mtop.this.i) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            Mtop.a(Mtop.this);
                            Mtop mtop = Mtop.this;
                            ux1.a aVar = mtop.e;
                            if (aVar instanceof IExtendMtopInitTask) {
                                ((IExtendMtopInitTask) aVar).executeSignTask(mtop.d);
                            }
                            mtopsdk.mtop.util.e.h(new RunnableC0128a());
                            TBSdkLog.g("mtopsdk.Mtop", null, Mtop.this.c + " [init]do executeAllTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            Mtop.this.g = true;
                            Mtop mtop2 = Mtop.this;
                            Mtop.b(mtop2, mtop2.d);
                            Mtop.this.i.notifyAll();
                        } catch (Throwable th) {
                            TBSdkLog.g("mtopsdk.Mtop", null, Mtop.this.c + " [init]do executeAllTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            Mtop.this.g = true;
                            Mtop mtop3 = Mtop.this;
                            Mtop.b(mtop3, mtop3.d);
                            Mtop.this.i.notifyAll();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.Mtop", null, a0.b(new StringBuilder(), Mtop.this.c, " [init] executeCoreTask error."), e);
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Mtop(String str, @NonNull tx1.a aVar) {
        this.a = new ConcurrentHashMap();
        this.b = System.currentTimeMillis();
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = new byte[0];
        this.j = new byte[0];
        this.c = str;
        this.d = aVar;
        ux1.a aVarA = ux1.b.a(0, str);
        this.e = aVarA;
        if (aVarA == null) {
            throw new RuntimeException(android.taobao.windvane.embed.a.c("IMtopInitTask is null,instanceId=", str));
        }
        try {
            String str2 = SceneIdentifier.TAG;
            int i = ABTestCenter.a;
            k = true;
        } catch (Throwable unused) {
            k = false;
        }
    }

    public static void a(Mtop mtop) {
        mtop.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            synchronized (mtop.j) {
                try {
                    try {
                        mtop.m();
                        mtop.e.executeCoreTask(mtop.d);
                        tx1.a aVar = mtop.d;
                        if (aVar == null) {
                            TBSdkLog.i("mtopsdk.Mtop", null, mtop.c + " notifyMtopCoreTaskFinsh mtopConfig is null.");
                        } else {
                            h hVar = aVar.G;
                            if (hVar != null) {
                                hVar.a(mtop);
                            }
                        }
                        TBSdkLog.g("mtopsdk.Mtop", null, mtop.c + " [init]do executeCoreTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        mtop.h = true;
                        mtop.j.notifyAll();
                    } catch (Throwable th) {
                        TBSdkLog.g("mtopsdk.Mtop", null, mtop.c + " [init]do executeCoreTask cost[ms]: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        mtop.h = true;
                        mtop.j.notifyAll();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            TBSdkLog.d("mtopsdk.Mtop", null, mtop.c + " [init]do executeCoreTask " + th3.getMessage());
        }
    }

    public static void b(Mtop mtop, tx1.a aVar) {
        if (aVar == null) {
            TBSdkLog.i("mtopsdk.Mtop", null, mtop.c + " notifyMtopInitFinsh mtopConfig is null.");
            return;
        }
        mtop.getClass();
        h hVar = aVar.G;
        if (hVar != null) {
            hVar.b(mtop);
        }
    }

    public static void d(Context context, Mtop mtop) {
        String str;
        if (tx1.c.r.N && "com.taobao.taobao:channel".equals(mtopsdk.common.util.c.c(context))) {
            String str2 = mtop.c;
            if ("INNER".equals(str2)) {
                mtopsdk.mtop.intf.b.a("INNER", "taobao");
                return;
            }
            String str3 = "MTOP_ID_ELEME";
            if ("MTOP_ID_ELEME".equals(str2)) {
                str = "eleme";
            } else {
                str3 = "MTOP_ID_XIANYU";
                if ("MTOP_ID_XIANYU".equals(str2)) {
                    str = "xianyu";
                } else {
                    str3 = "MTOP_ID_KOUBEI";
                    if ("MTOP_ID_KOUBEI".equals(str2)) {
                        str = "koubei";
                    } else {
                        str3 = "";
                        str = "";
                    }
                }
            }
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
                return;
            }
            mtopsdk.mtop.intf.b.a(str3, str);
            try {
                RemoteLogin.setLoginImpl(mtop, (IRemoteLogin) Class.forName("com.ali.user.open.mtop.UccRemoteLogin").getMethod("getUccLoginImplWithSite", String.class).invoke(null, str));
            } catch (ClassNotFoundException e) {
                TBSdkLog.d("mtopsdk.Mtop", null, e.toString());
            } catch (IllegalAccessException e2) {
                TBSdkLog.d("mtopsdk.Mtop", null, e2.toString());
            } catch (NoSuchMethodException e3) {
                TBSdkLog.d("mtopsdk.Mtop", null, e3.toString());
            } catch (InvocationTargetException e4) {
                TBSdkLog.d("mtopsdk.Mtop", null, e4.toString());
            }
        }
    }

    @Deprecated
    public static Mtop g(String str) {
        if (!c3.e(str)) {
            str = "INNER";
        }
        return (Mtop) l.get(str);
    }

    @Deprecated
    public static Mtop instance(Context context) {
        return instance(null, context, null);
    }

    public MtopBuilder build(sx1.a aVar, String str) {
        return new MtopBuilder(this, aVar, str);
    }

    public final void c(@NonNull MtopBuilder mtopBuilder, String str) {
        Mtop mtop;
        if (this.a.size() >= 50 && (mtop = mtopBuilder.mtopInstance) != null && !mtop.a.isEmpty() && 15000 < System.currentTimeMillis() - mtop.b) {
            synchronized (c.class) {
                try {
                    if (!mtop.a.isEmpty()) {
                        Iterator it = mtop.a.keySet().iterator();
                        while (it.hasNext()) {
                            MtopBuilder mtopBuilder2 = (MtopBuilder) mtop.a.get((String) it.next());
                            if (mtopBuilder2 != null && System.currentTimeMillis() - mtopBuilder2.getMtopPrefetch().b > mtopBuilder2.getMtopPrefetch().a) {
                                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                                    TBSdkLog.b("mtopsdk.MtopPrefetch", null, "clean prefetch cache " + mtopBuilder2.request.getKey());
                                }
                                c.b(mtopBuilder2.mtopContext, "TYPE_CLEAR", null, mtopBuilder2.getMtopPrefetch());
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    TBSdkLog.d("mtopsdk.MtopPrefetch", "clean cache builder error ", th.toString());
                }
            }
        }
        if (this.a.size() >= 50) {
            c.b(mtopBuilder.getMtopContext(), "TYPE_FULL", null, mtopBuilder.getMtopPrefetch());
        }
        this.a.put(str, mtopBuilder);
    }

    public final void e() {
        if (this.g) {
            return;
        }
        synchronized (this.i) {
            try {
                if (!this.g) {
                    this.i.wait(60000L);
                    if (!this.g) {
                        TBSdkLog.d("mtopsdk.Mtop", null, this.c + " [checkMtopSDKInit]Didn't call Mtop.instance(...),please execute global init.");
                    }
                }
            } catch (Exception e) {
                TBSdkLog.d("mtopsdk.Mtop", null, this.c + " [checkMtopSDKInit] wait Mtop initLock failed---" + e.toString());
            }
        }
    }

    public final tx1.a f() {
        return this.d;
    }

    public final String h(String str) {
        if (c3.c(str)) {
            str = "DEFAULT";
        }
        return mtopsdk.xstate.b.b(c3.a(this.c, str), "sid");
    }

    public final String i(String str) {
        if (c3.c(str)) {
            str = "DEFAULT";
        }
        return mtopsdk.xstate.b.b(c3.a(this.c, str), "uid");
    }

    public final synchronized void j(Context context, String str) {
        if (this.f) {
            return;
        }
        if (context == null) {
            TBSdkLog.d("mtopsdk.Mtop", null, this.c + " [init] The Parameter context can not be null.");
            return;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.Mtop", null, this.c + " [init] context=" + context + ", ttid=" + str);
        }
        this.d.e = context.getApplicationContext();
        if (c3.e(str)) {
            this.d.k = str;
        }
        mtopsdk.mtop.util.e.h(new a());
        this.f = true;
    }

    public final void k() {
        String strA = c3.a(this.c, "DEFAULT");
        mtopsdk.xstate.b.e(strA, "sid");
        mtopsdk.xstate.b.e(strA, "uid");
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(32);
            sb.append(strA);
            sb.append(" [logout] remove sessionInfo succeed.");
            TBSdkLog.g("mtopsdk.Mtop", null, sb.toString());
        }
        vx1.c cVar = this.d.t;
        if (cVar != null) {
            cVar.b(null);
        }
    }

    public final void l(@Nullable String str, String str2, String str3, String str4) {
        String str5 = this.c;
        if (c3.c(str)) {
            str = "DEFAULT";
        }
        String strA = c3.a(str5, str);
        mtopsdk.xstate.b.f(strA, "sid", str2);
        mtopsdk.xstate.b.f(strA, "uid", str3);
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(strA);
            sb.append(" [registerSessionInfo]register sessionInfo succeed: sid=");
            sb.append(str2);
            sb.append(",uid=");
            sb.append(str3);
            if (str4 != null) {
                sb.append(",country=");
                sb.append(str4);
            }
            TBSdkLog.g("mtopsdk.Mtop", null, sb.toString());
        }
        vx1.c cVar = this.d.t;
        if (cVar != null) {
            if (TextUtils.isEmpty(str4)) {
                cVar.b(str3);
            } else {
                TBSdkLog.g("mtopsdk.NetworkPropertyServiceImpl", null, m.c("[setUserIdAndCountry] set NetworkProperty userId =", str3, ",country=", str4));
                g.A(str3, str4);
            }
        }
    }

    public final void m() {
        tx1.a aVar = this.d;
        EnvModeEnum envModeEnum = aVar.c;
        if (envModeEnum == null) {
            return;
        }
        int i = b.a[envModeEnum.ordinal()];
        if (i == 1 || i == 2) {
            aVar.i = aVar.f;
        } else if (i == 3 || i == 4) {
            aVar.i = aVar.g;
        }
    }

    @Deprecated
    public static Mtop instance(Context context, String str) {
        return instance(null, context, str);
    }

    public MtopBuilder build(MtopRequest mtopRequest, String str) {
        return new MtopBuilder(this, mtopRequest, str);
    }

    public static Mtop instance(String str, @NonNull Context context) {
        return instance(str, context, null);
    }

    @Deprecated
    public MtopBuilder build(Object obj, String str) {
        return new MtopBuilder(this, obj, str);
    }

    public static Mtop instance(String str, @NonNull Context context, String str2) {
        if (!c3.e(str)) {
            str = "INNER";
        }
        ConcurrentHashMap concurrentHashMap = l;
        Mtop mtop = (Mtop) concurrentHashMap.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) concurrentHashMap.get(str);
                    if (mtop == null) {
                        tx1.a aVar = (tx1.a) e.a.get(str);
                        if (aVar == null) {
                            aVar = new tx1.a(str);
                        }
                        Mtop mtop2 = new Mtop(str, aVar);
                        aVar.b = mtop2;
                        concurrentHashMap.put(str, mtop2);
                        d(context, mtop2);
                        mtop = mtop2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!mtop.f) {
            mtop.j(context, str2);
        }
        return mtop;
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i) {
        if (!c3.e(str)) {
            str = "INNER";
        }
        ConcurrentHashMap concurrentHashMap = l;
        Mtop mtop = (Mtop) concurrentHashMap.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) concurrentHashMap.get(str);
                    if (mtop == null) {
                        tx1.a aVar = (tx1.a) e.a.get(str);
                        if (aVar == null) {
                            aVar = new tx1.a(str);
                        }
                        Mtop mtop2 = new Mtop(str, i, aVar);
                        aVar.b = mtop2;
                        concurrentHashMap.put(str, mtop2);
                        d(context, mtop2);
                        mtop = mtop2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!mtop.f) {
            mtop.j(context, str2);
        }
        return mtop;
    }

    public Mtop(String str, int i, @NonNull tx1.a aVar) {
        this.a = new ConcurrentHashMap();
        this.b = System.currentTimeMillis();
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = new byte[0];
        this.j = new byte[0];
        this.c = str;
        this.d = aVar;
        ux1.a aVarA = ux1.b.a(i, str);
        this.e = aVarA;
        if (aVarA != null) {
            try {
                String str2 = SceneIdentifier.TAG;
                int i2 = ABTestCenter.a;
                k = true;
                return;
            } catch (Throwable unused) {
                k = false;
                return;
            }
        }
        throw new RuntimeException(android.taobao.windvane.embed.a.c("IMtopInitTask is null,instanceId=", str));
    }

    public static Mtop instance(String str, @NonNull Context context, String str2, int i, tx1.a aVar) {
        if (!c3.e(str)) {
            str = "INNER";
        }
        ConcurrentHashMap concurrentHashMap = l;
        Mtop mtop = (Mtop) concurrentHashMap.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) concurrentHashMap.get(str);
                    if (mtop == null) {
                        tx1.a aVar2 = (tx1.a) e.a.get(str);
                        if (aVar2 != null) {
                            aVar = aVar2;
                        } else if (aVar == null) {
                            aVar = new tx1.a(str);
                        }
                        mtop = new Mtop(str, i, aVar);
                        aVar.b = mtop;
                        concurrentHashMap.put(str, mtop);
                        d(context, mtop);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!mtop.f) {
            mtop.j(context, str2);
        }
        return mtop;
    }
}
