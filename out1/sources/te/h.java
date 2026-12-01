package te;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.fragment.app.g0;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.url.urlOpt.UrlInfo;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.service.utils.l;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements te.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile h f16117q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.alibaba.aliexpress.painter.util.g f16119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f16120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ef.a f16121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cf.a f16122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f16123f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16127j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16131n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f16118a = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public NetworkSpeed f16124g = NetworkSpeed.GOOD;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16125h = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f16128k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f16129l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f16130m = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16132o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16133p = 0;

    public class a implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-526305492")) {
                iSurgeon.surgeon$dispatch("-526305492", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)});
                return;
            }
            if (view != null) {
                if (view.isActivated() || (view instanceof ImageView)) {
                    int i18 = i16 - i14;
                    int i19 = i17 - i15;
                    int i20 = i12 - i10;
                    int i21 = i13 - i11;
                    Object tag = view.getTag(2131365787);
                    int i22 = i18 * i19;
                    if (i22 <= 0 || i19 == i21 || i18 == i20 || i21 * i20 <= ((double) i22) * 1.5d || !(tag instanceof RequestParams)) {
                        return;
                    }
                    h.this.w(view, (RequestParams) tag);
                    l.a("Painter", "reload: left:" + i10 + " top:" + i11 + " right:" + i12 + " bottom:" + i13 + " oldLeft:" + i14 + " oldTop:" + i15 + " oldRight:" + i16 + " oldBottom:" + i17, new Object[0]);
                }
            }
        }
    }

    public class b implements NetWorkUtil.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.alibaba.aliexpress.painter.util.NetWorkUtil.b
        public final void a(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "980044481")) {
                iSurgeon.surgeon$dispatch("980044481", new Object[]{this, connectType, mobileNetworkType});
                return;
            }
            h hVar = h.this;
            hVar.f16119b.c(NetWorkUtil.f());
            NetworkSpeed networkSpeedF = NetWorkUtil.f();
            if (networkSpeedF != hVar.f16124g) {
                hVar.f16124g = networkSpeedF;
                cf.a aVar = hVar.f16122e;
                if (aVar != null) {
                    aVar.i(networkSpeedF);
                }
            }
        }
    }

    public static void a(h hVar) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835864996")) {
            iSurgeon.surgeon$dispatch("-1835864996", new Object[]{hVar});
        }
    }

    public static h j(Context context, com.aliexpress.framework.init.image.a aVar, OkHttpClient3Factory okHttpClient3Factory) throws NullPointerException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227220188")) {
            return (h) iSurgeon.surgeon$dispatch("-1227220188", new Object[]{context, aVar, okHttpClient3Factory});
        }
        if (context == null) {
            throw new NullPointerException("Context can't be null!");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "507935985")) {
            iSurgeon2.surgeon$dispatch("507935985", new Object[]{context, aVar, okHttpClient3Factory});
        } else if (f16117q == null) {
            synchronized (h.class) {
                try {
                    if (f16117q == null) {
                        com.alibaba.aliexpress.painter.util.c.h(context);
                        f16117q = new h();
                        f16117q.f16120c = context;
                        h hVar = f16117q;
                        if (aVar == null) {
                            aVar = new xe.a(context);
                        }
                        hVar.f16123f = aVar;
                        h hVar2 = f16117q;
                        hVar2.getClass();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-991649751")) {
                            iSurgeon3.surgeon$dispatch("-991649751", new Object[]{hVar2});
                        } else if (!hVar2.f16131n) {
                            hVar2.f16131n = true;
                            new i(hVar2).start();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16117q;
    }

    public static int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962673215")) {
            return ((Integer) iSurgeon.surgeon$dispatch("962673215", new Object[0])).intValue();
        }
        return 2131232267;
    }

    public static int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976537258")) {
            return ((Integer) iSurgeon.surgeon$dispatch("976537258", new Object[0])).intValue();
        }
        return 2131232241;
    }

    public static h r() throws IllegalArgumentException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869021115")) {
            return (h) iSurgeon.surgeon$dispatch("1869021115", new Object[0]);
        }
        if (f16117q == null) {
            throw new IllegalArgumentException("Please call get() first");
        }
        if (f16117q.f16120c == null) {
            Process.killProcess(Process.myPid());
        }
        if (f16117q.f16123f != null) {
            return f16117q;
        }
        throw new IllegalArgumentException("Please call get() first,sInstance.imageLoaderEngineFactory is null");
    }

    @Deprecated
    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70674264")) {
            iSurgeon.surgeon$dispatch("-70674264", new Object[]{this});
        } else {
            p().onPause();
        }
    }

    @Deprecated
    public final void B(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795063840")) {
            iSurgeon.surgeon$dispatch("1795063840", new Object[]{this, context});
        } else {
            p().p(context);
        }
    }

    public final void C(Context context, @NonNull @Size(min = 1) List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930995436")) {
            iSurgeon.surgeon$dispatch("-1930995436", new Object[]{this, list, context});
            return;
        }
        d();
        h hVarR = r();
        hVarR.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "108309504") ? ((Boolean) iSurgeon2.surgeon$dispatch("108309504", new Object[]{hVarR})).booleanValue() : hVarR.f16125h) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                RequestParams requestParams = (RequestParams) it.next();
                if (requestParams != null && this.f16122e != null) {
                    if (!requestParams.Q()) {
                        UrlInfo urlInfoD = jf.a.d(requestParams);
                        if (urlInfoD != null) {
                            requestParams.O0(urlInfoD.b());
                            requestParams.r0(".gif".equalsIgnoreCase(urlInfoD.c()));
                        }
                        requestParams.p0(true);
                    }
                    if (!qe.g.b(requestParams.L())) {
                        qe.f fVar = new qe.f(context);
                        if (TextUtils.isEmpty(requestParams.D0())) {
                            requestParams.E0("preload");
                        }
                        P(fVar, requestParams);
                        this.f16122e.l(fVar, requestParams);
                    }
                }
            }
        }
    }

    public final void D(qe.e eVar, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265252354")) {
            iSurgeon.surgeon$dispatch("-1265252354", new Object[]{this, eVar, requestParams});
            return;
        }
        d();
        h hVarR = r();
        hVarR.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "108309504") ? ((Boolean) iSurgeon2.surgeon$dispatch("108309504", new Object[]{hVarR})).booleanValue() : hVarR.f16125h) {
            if ((requestParams.M0() > 0 || (requestParams.R0() > 0 && requestParams.O() > 0)) && this.f16122e != null) {
                if (!requestParams.Q()) {
                    UrlInfo urlInfoD = jf.a.d(requestParams);
                    if (urlInfoD != null) {
                        requestParams.O0(urlInfoD.b());
                        requestParams.r0(".gif".equalsIgnoreCase(urlInfoD.c()));
                    }
                    requestParams.p0(true);
                }
                if (qe.g.b(requestParams.L())) {
                    eVar.a();
                    return;
                }
                requestParams.E0("preload");
                P(eVar, requestParams);
                this.f16122e.l(eVar, requestParams);
            }
        }
    }

    public final void E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820945286")) {
            iSurgeon.surgeon$dispatch("1820945286", new Object[]{this});
        }
    }

    @Deprecated
    public final void F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543115681")) {
            iSurgeon.surgeon$dispatch("-543115681", new Object[]{this});
        } else {
            p().onResume();
        }
    }

    @Deprecated
    public final void G(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479774647")) {
            iSurgeon.surgeon$dispatch("-1479774647", new Object[]{this, context});
        } else {
            p().f(context);
        }
    }

    public final void H(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455418306")) {
            iSurgeon.surgeon$dispatch("-1455418306", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f16126i = z10;
        cf.a aVar = this.f16122e;
        if (aVar != null) {
            aVar.setAutoRelease(z10);
        }
    }

    public final void I(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771838315")) {
            iSurgeon.surgeon$dispatch("-1771838315", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public final void J(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933672734")) {
            iSurgeon.surgeon$dispatch("1933672734", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f16133p = i10;
        cf.a aVar = this.f16122e;
        if (aVar != null) {
            aVar.q(i10);
        }
    }

    public final void K(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26421048")) {
            iSurgeon.surgeon$dispatch("26421048", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f16132o = z10;
        cf.a aVar = this.f16122e;
        if (aVar != null) {
            aVar.k(z10);
        }
    }

    public final void L(ef.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760212191")) {
            iSurgeon.surgeon$dispatch("-1760212191", new Object[]{this, aVar});
        } else {
            this.f16121d = aVar;
        }
    }

    @Deprecated
    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398348608")) {
            iSurgeon.surgeon$dispatch("1398348608", new Object[]{this, Bitmap.Config.RGB_565});
        }
    }

    public final te.b N(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228908228")) {
            return (h) iSurgeon.surgeon$dispatch("-1228908228", new Object[]{this, Boolean.valueOf(z10)});
        }
        this.f16125h = z10;
        return this;
    }

    public final void O(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813486379")) {
            iSurgeon.surgeon$dispatch("-813486379", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public final void P(Object obj, RequestParams requestParams) {
        String strB;
        Object tag;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1596971202")) {
            iSurgeon.surgeon$dispatch("-1596971202", new Object[]{this, obj, requestParams});
            return;
        }
        if (requestParams != null) {
            if (!(obj instanceof ImageView)) {
                if (obj instanceof qe.e) {
                    qe.e eVar = (qe.e) obj;
                    if (!"NATIVE".equals(requestParams.I())) {
                        requestParams.E0(requestParams.j0());
                        return;
                    } else {
                        if (eVar.getContext() != null) {
                            requestParams.i0(t(eVar.getContext()));
                            requestParams.E0(requestParams.j0());
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            requestParams.i0(t(obj));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "384529532")) {
                strB = (String) iSurgeon2.surgeon$dispatch("384529532", new Object[]{this, obj});
            } else if (obj == null || !g0.b(obj) || (tag = ((ImageView) obj).getTag(2131363946)) == null || !(tag instanceof String)) {
                strB = obj instanceof com.alibaba.aliexpress.painter.util.f ? ((com.alibaba.aliexpress.painter.util.f) obj).b() : null;
            } else {
                strB = (String) tag;
            }
            requestParams.E0(strB);
            if (TextUtils.isEmpty(requestParams.D0())) {
                requestParams.E0(requestParams.j0());
            }
        }
    }

    public final void b(qe.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516122913")) {
            iSurgeon.surgeon$dispatch("1516122913", new Object[]{this, eVar});
        } else {
            d();
            this.f16122e.b(eVar);
        }
    }

    public final void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492882810")) {
            iSurgeon.surgeon$dispatch("492882810", new Object[]{this, context});
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869181606")) {
            iSurgeon.surgeon$dispatch("869181606", new Object[]{this});
            return;
        }
        if (this.f16118a) {
            return;
        }
        synchronized (f16117q) {
            try {
                jf.a.b(this.f16120c);
                this.f16119b = new com.alibaba.aliexpress.painter.util.g(this.f16120c);
                NetWorkUtil.b(new b());
                cf.a aVarA = this.f16123f.a();
                this.f16122e = aVarA;
                Context context = this.f16120c;
                h hVarR = r();
                f fVar = new f();
                System.currentTimeMillis();
                fVar.f16113b = Executors.newSingleThreadExecutor();
                if (context == null) {
                    throw new NullPointerException("Context can't be null!");
                }
                if (hVarR == null) {
                    throw new NullPointerException("Painter can't be null!");
                }
                context.getApplicationContext();
                fVar.f16112a = hVarR;
                aVarA.a(fVar);
                this.f16122e.k(this.f16132o);
                this.f16122e.q(this.f16133p);
                this.f16122e.o();
                this.f16122e.setAutoRelease(this.f16126i);
                this.f16122e.i(this.f16124g);
                this.f16122e.g(this.f16128k);
                this.f16122e.e(this.f16129l);
                if (this.f16127j) {
                    this.f16122e.s();
                }
                this.f16118a = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371216533")) {
            iSurgeon.surgeon$dispatch("-1371216533", new Object[]{this, imageView});
            return;
        }
        cf.a aVar = this.f16122e;
        if (aVar != null) {
            aVar.j(imageView);
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-147165288") ? ((Boolean) iSurgeon.surgeon$dispatch("-147165288", new Object[]{this})).booleanValue() : p().r();
    }

    public final String g(String str, int i10, int i11, com.alibaba.aliexpress.painter.util.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107555375")) {
            return (String) iSurgeon.surgeon$dispatch("107555375", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), fVar});
        }
        RequestParams requestParamsP = RequestParams.p();
        requestParamsP.O0(str);
        requestParamsP.S0(i10);
        requestParamsP.P(i11);
        requestParamsP.u0(true);
        requestParamsP.s0(fVar);
        UrlInfo urlInfoD = jf.a.d(requestParamsP);
        if (urlInfoD == null) {
            return str;
        }
        String strB = urlInfoD.b();
        urlInfoD.l();
        return strB;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536012506")) {
            iSurgeon.surgeon$dispatch("-536012506", new Object[]{this});
            return;
        }
        this.f16127j = true;
        cf.a aVar = this.f16122e;
        if (aVar != null) {
            aVar.s();
        }
    }

    public final boolean i(File file, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177250931")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-177250931", new Object[]{this, str, file})).booleanValue();
        }
        d();
        if (str != null && str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "https:".concat(str);
        }
        boolean zM = this.f16122e.m(file, str);
        if (zM) {
            com.alibaba.aliexpress.painter.util.c.g(this.f16120c, file.getPath());
        }
        return zM;
    }

    public final double k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906565207") ? ((Double) iSurgeon.surgeon$dispatch("-1906565207", new Object[]{this})).doubleValue() : p().c();
    }

    public final te.a l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717228009")) {
            return (te.a) iSurgeon.surgeon$dispatch("-1717228009", new Object[]{this});
        }
        return null;
    }

    public final Context m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "909122571") ? (Context) iSurgeon.surgeon$dispatch("909122571", new Object[]{this}) : this.f16120c;
    }

    public final cf.a p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824981257")) {
            return (cf.a) iSurgeon.surgeon$dispatch("-1824981257", new Object[]{this});
        }
        d();
        return this.f16122e;
    }

    public final e q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "495177905") ? (e) iSurgeon.surgeon$dispatch("495177905", new Object[]{this}) : this.f16123f;
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "747861207") ? ((Integer) iSurgeon.surgeon$dispatch("747861207", new Object[]{this})).intValue() : this.f16133p;
    }

    public final String t(Object obj) {
        Context baseContext;
        ef.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892893013")) {
            return (String) iSurgeon.surgeon$dispatch("-1892893013", new Object[]{this, obj});
        }
        if (obj instanceof ImageView) {
            baseContext = ((ImageView) obj).getContext();
        } else {
            baseContext = obj instanceof Context ? (Context) obj : null;
        }
        if (baseContext != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1050634387")) {
                baseContext = (Context) iSurgeon2.surgeon$dispatch("-1050634387", new Object[]{baseContext});
            } else {
                while (!(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper) && (baseContext = ((ContextWrapper) baseContext).getBaseContext()) != null) {
                }
            }
            if (baseContext != null && (aVar = this.f16121d) != null) {
                String strC = aVar.c(baseContext);
                return strC == null ? baseContext.getClass().getSimpleName() : strC;
            }
        }
        return null;
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2077905111") ? ((Boolean) iSurgeon.surgeon$dispatch("2077905111", new Object[]{this})).booleanValue() : this.f16128k;
    }

    public final boolean v() {
        ConnectivityManager connectivityManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688317507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1688317507", new Object[]{this})).booleanValue();
        }
        Context context = this.f16120c;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f16120c.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) this.f16120c.getSystemService("connectivity")) != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        return activeNetworkInfo.isConnected();
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public final void w(Object obj, RequestParams requestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264904868")) {
            iSurgeon.surgeon$dispatch("-1264904868", new Object[]{this, obj, requestParams});
            return;
        }
        d();
        if (obj == null || requestParams == null || this.f16122e == null) {
            return;
        }
        try {
            if (!requestParams.Q()) {
                UrlInfo urlInfoD = jf.a.d(requestParams);
                if (urlInfoD != null) {
                    requestParams.O0(urlInfoD.b());
                    requestParams.r0(".gif".equalsIgnoreCase(urlInfoD.c()));
                }
                requestParams.u0(requestParams.Y() && (obj instanceof qe.e));
                requestParams.p0(true);
            }
        } catch (Exception e10) {
            l.d("Painter", e10, new Object[0]);
        }
        if (requestParams.Y() && (obj instanceof qe.e)) {
            if (qe.g.b(requestParams.L())) {
                ((qe.e) obj).a();
                return;
            }
            qe.e eVar = (qe.e) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "316775208")) {
                iSurgeon2.surgeon$dispatch("316775208", new Object[]{this, eVar, requestParams});
                return;
            } else {
                P(eVar, requestParams);
                this.f16122e.d(eVar, requestParams);
                return;
            }
        }
        if (!(obj instanceof ImageView)) {
            if (obj instanceof qe.e) {
                if (qe.g.b(requestParams.L())) {
                    ((qe.e) obj).a();
                    return;
                } else {
                    P(obj, requestParams);
                    this.f16122e.n((qe.e) obj, requestParams);
                    return;
                }
            }
            return;
        }
        ImageView imageView = (ImageView) obj;
        P(imageView, requestParams);
        if (qe.g.b(requestParams.L())) {
            if (requestParams.z() != null) {
                requestParams.z().b(imageView);
            }
        } else {
            imageView.setTag(2131365787, requestParams);
            imageView.addOnLayoutChangeListener(this.f16130m);
            this.f16122e.h(imageView, requestParams);
        }
    }

    public final void x(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130768161")) {
            iSurgeon.surgeon$dispatch("2130768161", new Object[]{this, str, map});
            return;
        }
        ef.a aVar = this.f16121d;
        if (aVar != null) {
            aVar.a(str, map);
        }
    }

    public final void y(@NonNull HashMap map, @NonNull HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057667342")) {
            iSurgeon.surgeon$dispatch("1057667342", new Object[]{this, "painter", "dns", map, map2});
            return;
        }
        ef.a aVar = this.f16121d;
        if (aVar != null) {
            aVar.b(map, map2);
        }
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813853304")) {
            iSurgeon.surgeon$dispatch("-813853304", new Object[]{this});
        } else {
            p().onLowMemory();
        }
    }
}
