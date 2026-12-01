package ta0;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.fc.FCAction;
import com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.utils.l;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.s;
import za0.i;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class e extends va0.a<ec.f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile CopyOnWriteArrayList<e> n = new CopyOnWriteArrayList<>();
    public final boolean a;
    public final String b;
    public final String c;
    public final HashMap d;
    public final IFCComponent e;
    public final db0.a f;
    public final WeakReference<Activity> g;
    public final IUnifiedSecurityComponent h;
    public final String i;
    public final String j;
    public boolean k;
    public long l;
    public ec.f m;

    public class a implements IFCActionCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: ta0.e$a$a, reason: collision with other inner class name */
        public class C0208a implements mb0.b.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // mb0.b.a
            public final void d1() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1266003581")) {
                    iSurgeon.surgeon$dispatch("1266003581", new Object[]{this});
                }
            }

            @Override // mb0.b.a
            public final void e0() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2024031082")) {
                    iSurgeon.surgeon$dispatch("-2024031082", new Object[]{this});
                }
            }
        }

        public class b implements mb0.b.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
            @Override // mb0.b.a
            public final void d1() throws GdmBaseException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-811205762")) {
                    iSurgeon.surgeon$dispatch("-811205762", new Object[]{this});
                } else {
                    e.d(e.this);
                }
            }

            @Override // mb0.b.a
            public final void e0() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2091037835")) {
                    iSurgeon.surgeon$dispatch("-2091037835", new Object[]{this});
                } else {
                    e.c(e.this);
                }
            }
        }

        public a() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
        @Override // com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback
        public final void onAction(long j, FCAction.FCMainAction fCMainAction, long j2, HashMap map) throws GdmBaseException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "845220161")) {
                iSurgeon.surgeon$dispatch("845220161", new Object[]{this, Long.valueOf(j), fCMainAction, Long.valueOf(j2), map});
                return;
            }
            CopyOnWriteArrayList<e> copyOnWriteArrayList = e.n;
            l.c("e", "FCProcess status mainAction: " + fCMainAction + " subAction: " + j2, new Object[0]);
            int i = b.a[fCMainAction.ordinal()];
            e eVar = e.this;
            if (i == 1) {
                if (j2 == FCAction.FCSubAction.LOGIN.getValue()) {
                    Activity activityB = e.b(eVar);
                    if (activityB != null) {
                        ((mb0.b) k.d(mb0.b.class)).k(activityB, new C0208a());
                    }
                    e.c(eVar);
                    return;
                }
                if (j2 != FCAction.FCSubAction.FL.getValue()) {
                    e.c(eVar);
                    return;
                } else {
                    eVar.l = map.containsKey(IFCComponent.KEY_BX_SLEEP) ? ((Long) map.get(IFCComponent.KEY_BX_SLEEP)).longValue() : 0L;
                    e.c(eVar);
                    return;
                }
            }
            if (i != 2) {
                if (i != 3) {
                    e.c(eVar);
                    return;
                } else {
                    e.c(eVar);
                    return;
                }
            }
            if (j2 != FCAction.FCSubAction.LOGIN.getValue()) {
                e.d(eVar);
                return;
            }
            Activity activityB2 = e.b(eVar);
            if (activityB2 != null) {
                ((mb0.b) k.d(mb0.b.class)).k(activityB2, new b());
            } else {
                e.c(eVar);
            }
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.IFCActionCallback
        public final void onPreAction(long j, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1782974087")) {
                iSurgeon.surgeon$dispatch("1782974087", new Object[]{this, Long.valueOf(j), Boolean.valueOf(z)});
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FCAction.FCMainAction.values().length];
            a = iArr;
            try {
                iArr[FCAction.FCMainAction.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FCAction.FCMainAction.RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FCAction.FCMainAction.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a = true;
        public String b = null;
        public String c = InitSecurityBridge.BLANK_STRING;
        public String d = "data2sign";
        public HashMap e;
        public db0.a f;
        public Activity g;

        public final e a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1873131327")) {
                return (e) iSurgeon.surgeon$dispatch("-1873131327", new Object[]{this});
            }
            HashMap map = this.e;
            if (map == null || map.isEmpty()) {
                CopyOnWriteArrayList<e> copyOnWriteArrayList = e.n;
                l.c("e", "build failed: file not exist", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.c)) {
                CopyOnWriteArrayList<e> copyOnWriteArrayList2 = e.n;
                l.c("e", "build failed: bizCode is empty", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.b)) {
                CopyOnWriteArrayList<e> copyOnWriteArrayList3 = e.n;
                l.c("e", "build failed: host is empty", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.d)) {
                this.d = "data2sign";
            }
            return new e(this.g, this.b, this.c, this.e, this.a, this.d, this.f);
        }

        public final c b(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1475469927")) {
                return (c) iSurgeon.surgeon$dispatch("-1475469927", new Object[]{this, Boolean.valueOf(z)});
            }
            this.a = z;
            return this;
        }

        public final c c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1669434024")) {
                return (c) iSurgeon.surgeon$dispatch("-1669434024", new Object[]{this, str});
            }
            this.c = str;
            return this;
        }

        public final c d(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489043953")) {
                return (c) iSurgeon.surgeon$dispatch("489043953", new Object[]{this, activity});
            }
            this.g = activity;
            return this;
        }

        public final c e(HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-162422552")) {
                return (c) iSurgeon.surgeon$dispatch("-162422552", new Object[]{this, map});
            }
            this.e = map;
            return this;
        }

        public final c f(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "64679704")) {
                return (c) iSurgeon.surgeon$dispatch("64679704", new Object[]{this, str});
            }
            this.b = str;
            return this;
        }

        public final c g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1948009945")) {
                return (c) iSurgeon.surgeon$dispatch("1948009945", new Object[]{this, null});
            }
            this.d = null;
            return this;
        }

        public final c h(db0.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "723354258")) {
                return (c) iSurgeon.surgeon$dispatch("723354258", new Object[]{this, aVar});
            }
            this.f = aVar;
            return this;
        }
    }

    public e(Activity activity, String str, String str2, HashMap map, boolean z, String str3, db0.a aVar) {
        super("NSUploadPhoto3", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, NetType.POST);
        this.i = InitSecurityBridge.BLANK_STRING;
        this.k = false;
        this.l = 0L;
        if (activity != null) {
            this.g = new WeakReference<>(activity);
        }
        this.b = str;
        this.c = str2;
        this.d = map;
        this.j = str3;
        this.a = z;
        this.f = aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627403758")) {
            iSurgeon.surgeon$dispatch("627403758", new Object[]{this});
            return;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(com.aidc.immortal.a.a);
            this.h = (IUnifiedSecurityComponent) securityGuardManager.getInterface(IUnifiedSecurityComponent.class);
            this.e = (IFCComponent) securityGuardManager.getInterface(IFCComponent.class);
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("authCode", InitSecurityBridge.BLANK_STRING);
            this.h.init(map2);
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put(IFCComponent.KEY_LOGIN_MODULE, Boolean.TRUE);
            g.a().b(this.e, this.g, map3);
            this.i = this.e.getFCPluginVersion();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Activity b(e eVar) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734144983")) {
            return (Activity) iSurgeon.surgeon$dispatch("-1734144983", new Object[]{eVar});
        }
        WeakReference<Activity> weakReference = eVar.g;
        return (weakReference == null || weakReference.get() == null) ? kb0.a.c().f() : weakReference.get();
    }

    public static void c(e eVar) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467382378")) {
            iSurgeon.surgeon$dispatch("467382378", new Object[]{eVar});
            return;
        }
        l.c("e", "FCProcess sendAllResponse", new Object[0]);
        for (e eVar2 : n) {
            if (eVar2 != null) {
                eVar2.h(eVar2.f, eVar2.m, eVar2.l);
            }
        }
        n.clear();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    public static void d(e eVar) throws GdmBaseException {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529956558")) {
            iSurgeon.surgeon$dispatch("1529956558", new Object[]{eVar});
            return;
        }
        l.c("e", "FCProcess retryAllRequest", new Object[0]);
        for (e eVar2 : n) {
            if (eVar2 != null) {
                try {
                    if (eVar2.k) {
                        eVar.g(eVar2.f, eVar2.m);
                    } else {
                        eVar2.k = true;
                        eVar2.request();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    eVar.g(eVar2.f, eVar2.m);
                }
            }
        }
        n.clear();
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18762665")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("18762665", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final HashMap<String, Object> e(s sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567196743")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1567196743", new Object[]{this, sVar});
        }
        HashMap<String, Object> map = new HashMap<>();
        if (sVar != null) {
            for (String str : sVar.d()) {
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, sVar.a(str));
                }
            }
        }
        return map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    @Override // va0.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ec.f request() throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617434676")) {
            return (ec.f) iSurgeon.surgeon$dispatch("-617434676", new Object[]{this});
        }
        putRequest(PhotoPickerActivity.BIZ_CODE, this.c);
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            File file = (File) ((Map.Entry) it.next()).getValue();
            if (file == null || !file.exists()) {
                l.c("e", "file not exist", new Object[0]);
                throw new GdmBaseException("file not exist");
            }
        }
        ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.a.h(this.d);
        ec.f fVar = (ec.f) super.request();
        int i = fVar.d;
        try {
            HashMap<String, Object> mapE = e(fVar.i);
            IFCComponent iFCComponent = this.e;
            IFCComponent.ResponseHeaderType responseHeaderType = IFCComponent.ResponseHeaderType.KVO;
            if (!iFCComponent.needFCProcessOrNot(i, mapE, responseHeaderType)) {
                g(this.f, fVar);
                return fVar;
            }
            synchronized (e.class) {
                try {
                    this.m = fVar;
                    AppMonitor.Alarm.commitSuccess("NSUploadPhoto3", "needFCProcess");
                    l.c("e", "needFCProcess", new Object[0]);
                    if (n.size() == 0) {
                        this.e.processFCContent(i, mapE, new a(), responseHeaderType);
                    }
                    n.add(this);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fVar;
        } catch (SecException e) {
            e.printStackTrace();
            g(this.f, fVar);
            return fVar;
        }
    }

    public final void g(db0.a aVar, ec.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519340266")) {
            iSurgeon.surgeon$dispatch("519340266", new Object[]{this, aVar, fVar});
        } else {
            h(aVar, fVar, 0L);
        }
    }

    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422778826")) {
            return (ec.g) iSurgeon.surgeon$dispatch("-1422778826", new Object[]{this});
        }
        ec.g.a aVar = new ec.g.a();
        aVar.f("x-sid", ((i) k.d(i.class)).m());
        aVar.f("x-appKey", um.a.a);
        WeakReference<Activity> weakReference = this.g;
        aVar.f("wua", h.g(weakReference != null ? (Context) weakReference.get() : com.aidc.immortal.a.a));
        aVar.f("x-devid", ne.a.c(com.aidc.immortal.a.a));
        aVar.f("x-bx-version", this.i);
        aVar.f("User-Agent", "Android AliExpress/" + wa0.b.c());
        aVar.f("Cookie", CookieManager.getInstance().getCookie(this.b));
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(AHEWrapperView.DATA, this.j);
            map.put("env", 0);
            map.put("appkey", um.a.a);
            ISurgeon iSurgeon2 = $surgeonFlag;
            map.put("api", InstrumentAPI.support(iSurgeon2, "501470263") ? (String) iSurgeon2.surgeon$dispatch("501470263", new Object[]{this}) : this.a ? "/a/upload" : "/a/pupload");
            map.put("useWua", Boolean.TRUE);
            for (Map.Entry<String, String> entry : this.h.getSecurityFactors(map).entrySet()) {
                aVar.f(entry.getKey(), URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aVar.c();
    }

    public final String getProfile() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1288601395") ? (String) iSurgeon.surgeon$dispatch("-1288601395", new Object[]{this}) : "com.alibaba.aliexpress.gundam.ocean.net.GdmNetOriginResponsePhotoImpl";
    }

    @Override // va0.a
    public final ec.f getResponse() throws GdmRequestException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999136884")) {
            return (ec.f) iSurgeon.surgeon$dispatch("999136884", new Object[]{this});
        }
        Object obj = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.a;
        if (obj != null) {
            return (ec.f) obj;
        }
        return null;
    }

    public final String getUrl() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217072621")) {
            return (String) iSurgeon.surgeon$dispatch("-1217072621", new Object[]{this});
        }
        String str2 = this.b;
        Uri.Builder builderScheme = Uri.parse(str2).buildUpon().authority(str2).scheme("https");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "501470263")) {
            str = (String) iSurgeon2.surgeon$dispatch("501470263", new Object[]{this});
        } else {
            str = this.a ? "/a/upload" : "/a/pupload";
        }
        return builderScheme.path(str).build().toString();
    }

    public final void h(db0.a aVar, ec.f fVar, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080290534")) {
            iSurgeon.surgeon$dispatch("-1080290534", new Object[]{this, aVar, fVar, Long.valueOf(j)});
        } else {
            db0.b.x(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, fVar);
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853327973")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("853327973", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
