package qk;

import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import aq0.a0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.resource.patch.PatchResultEnum;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.l;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Param;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import java.io.File;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import uu1.m;
import uu1.n;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static qk.d f15540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Resources f15541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f15542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f15543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f15544e = new g();

    public static final class a implements zg0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f15545a = new a();

        public final void onConfigUpdate(String str, Map<String, String> map) {
            Object obj;
            if (map != null) {
                try {
                    if (i.a(map.get("isEnable"), "false")) {
                        ib0.a.c().u("ae_resource_patch_enable", false);
                        return;
                    }
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            boolean z10 = true;
            ib0.a.c().u("ae_resource_patch_enable", true);
            l.a("resourcePatch", "orange callback, running = " + g.f15543d, new Object[0]);
            if (g.f15543d) {
                l.a("resourcePatch", "orange callback handle running, return", new Object[0]);
                return;
            }
            if (map == null || TextUtils.isEmpty(map.get("patch"))) {
                z10 = false;
            }
            if (z10) {
                String str2 = map.get("patch");
                StringBuilder sb2 = new StringBuilder("orange patch info = ");
                sb2.append(str2);
                sb2.append(", tread = ");
                Thread threadCurrentThread = Thread.currentThread();
                i.b(threadCurrentThread, "Thread.currentThread()");
                sb2.append(threadCurrentThread.getName());
                l.a("resourcePatch", sb2.toString(), new Object[0]);
                g.a(str2);
            }
            obj = Result.constructor-impl(kotlin.l.a);
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                g.f15543d = false;
                qk.b.a("handleResourcePatch", th3.getMessage());
            }
        }
    }

    public static final class b<T> implements n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ qk.d f15546a;

        public b(qk.d dVar) {
            this.f15546a = dVar;
        }

        public final void subscribe(@NotNull m<e> mVar) {
            qk.d dVar = this.f15546a;
            try {
                TimeTracer.TimeRecord timeRecordA = TimeTracer.a("loadPatchStart");
                if (TextUtils.isEmpty(dVar.f15532b)) {
                    mVar.onNext(new e(PatchResultEnum.RESULT_FAILURE_RESOURCE_FILE_PATH_EMPTY, null));
                    return;
                }
                String str = dVar.f15532b;
                if (str == null || !new File(str).exists()) {
                    mVar.onNext(new e(PatchResultEnum.RESULT_FAILURE_RESOURCE_FILE_NOT_EXIST, null));
                    return;
                }
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.b(aEApp, "ApplicationContext.getContext()");
                String str2 = aEApp.getPackageManager().getPackageArchiveInfo(dVar.f15532b, 1).packageName;
                AssetManager assetManager = (AssetManager) AssetManager.class.newInstance();
                assetManager.getClass().getMethod("addAssetPath", String.class).invoke(assetManager, dVar.f15532b);
                AEApp aEApp2 = com.aidc.immortal.a.f6247a;
                i.b(aEApp2, "ApplicationContext.getContext()");
                Resources resources = aEApp2.getResources();
                if (resources != null) {
                    g.f15541b = new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                    g.f15542c = str2;
                    h.a(dVar);
                    mVar.onNext(new e(PatchResultEnum.RESULT_SUCCESS, dVar));
                } else {
                    mVar.onNext(new e(PatchResultEnum.RESULT_FAILURE_CONTEXT_NULL, null));
                }
                TimeTracer.b(timeRecordA);
                StringBuilder sb2 = new StringBuilder("loadPatchCache cost: ");
                i.b(timeRecordA, "timeTracer");
                sb2.append(timeRecordA.getTime());
                l.a("resourcePatch", sb2.toString(), new Object[0]);
            } catch (Throwable th2) {
                th2.printStackTrace();
                qk.b.a("loadPatchCache", th2.getMessage());
                mVar.onNext(new e(PatchResultEnum.RESULT_FAILURE_LOAD_THROWABLE, null));
            }
        }
    }

    public static final class c<T> implements yu1.g<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ qk.d f15547a;

        public c(qk.d dVar) {
            this.f15547a = dVar;
        }

        public final void accept(Object obj) {
            e eVar = (e) obj;
            if ((eVar != null ? eVar.f15537b : null) != null) {
                g.f15540a = this.f15547a;
            }
            if (eVar == null || eVar.f15536a != PatchResultEnum.RESULT_SUCCESS) {
                qk.b.a("loadPatchCache", eVar != null ? String.valueOf(eVar.f15536a) : null);
            } else {
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                i.b(aEApp, "ApplicationContext.getContext()");
                AppMonitor.Alarm.commitSuccess("resourcePatch", "loadPatchCache", qk.c.a(2131886687, aEApp));
            }
            StringBuilder sb2 = new StringBuilder("patch load finish ******* : ");
            sb2.append(eVar);
            sb2.append(", debugString = ");
            AEApp aEApp2 = com.aidc.immortal.a.f6247a;
            i.b(aEApp2, "ApplicationContext.getContext()");
            sb2.append(qk.c.a(2131886687, aEApp2));
            l.a("resourcePatch", sb2.toString(), new Object[0]);
        }
    }

    public static final class d<T> implements yu1.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f15548a = new d();

        public final void accept(Object obj) {
            Throwable th2 = (Throwable) obj;
            qk.b.a("loadPatchCache", th2 != null ? th2.toString() : null);
        }
    }

    public static final void a(String str) {
        String str2;
        f15543d = true;
        Map map = (Map) JSON.parseObject(str, Map.class);
        i.b(map, "infoMap");
        Object obj = map.get("appVersion");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str3 = (String) obj;
        Object obj2 = map.get("patchVersion");
        if (!(obj2 instanceof Integer)) {
            obj2 = null;
        }
        Integer num = (Integer) obj2;
        int iIntValue = num != null ? num.intValue() : 0;
        Object obj3 = map.get("url");
        qk.d dVar = new qk.d(str3, iIntValue, (String) (obj3 instanceof String ? obj3 : null));
        if (!dVar.a()) {
            l.a("resourcePatch", "patch is invalid, return", new Object[0]);
            f15543d = false;
            return;
        }
        qk.d dVar2 = f15540a;
        if (iIntValue <= (dVar2 != null ? dVar2.f15534d : 0)) {
            l.a("resourcePatch", androidx.core.os.l.c(iIntValue, "patch version = ", " is not new, return"), new Object[0]);
            f15543d = false;
            return;
        }
        String strB = c1.d.b(dVar.f15535e);
        dVar.f15531a = strB;
        Application application = y.a.f16949n;
        i.b(application, "GlobalConfig.context");
        File externalCacheDir = application.getExternalCacheDir();
        if (externalCacheDir == null) {
            Application application2 = y.a.f16949n;
            i.b(application2, "GlobalConfig.context");
            externalCacheDir = application2.getCacheDir();
            str2 = "cacheDir";
        } else {
            str2 = "externalCacheDir";
        }
        StringBuilder sb2 = new StringBuilder();
        String str4 = File.separator;
        File file = new File(externalCacheDir, a0.b(sb2, str4, "resource-patch"));
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            if (!zMkdirs) {
                qk.b.a("download", "create" + str2 + "Fail");
            }
            l.a("resourcePatch", androidx.p004work.impl.utils.d.a("cacheDir not exits, create it result = ", zMkdirs), new Object[0]);
        }
        String absolutePath = file.getAbsolutePath();
        i.b(absolutePath, "dir.absolutePath");
        DownloadRequest downloadRequest = new DownloadRequest(dVar.f15535e);
        Param param = downloadRequest.downloadParam;
        param.bizId = "resourcePatch";
        param.callbackCondition = 0;
        param.fileStorePath = com.aliexpress.framework.base.a.a(absolutePath, str4, strB);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CodeInputView.EMPTY_TEXT;
        Downloader.getInstance().download(downloadRequest, new f(objectRef, dVar));
    }

    public final void b() {
        Object obj;
        Map mapC = zg0.a.c("ae_resource_patch", a.f15545a);
        if ((mapC == null || TextUtils.isEmpty((CharSequence) mapC.get("patch"))) && f15540a == null) {
            qk.d dVar = null;
            Object obj2 = null;
            dVar = null;
            try {
                String strN = ib0.a.c().n("resource_patch_current", (String) null);
                l.a("resourcePatch", "load cache patch = " + strN, new Object[0]);
                if (strN != null) {
                    Map map = (Map) JSON.parseObject(strN, Map.class);
                    qk.d dVar2 = new qk.d(CodeInputView.EMPTY_TEXT, 0, CodeInputView.EMPTY_TEXT);
                    if (map != null) {
                        try {
                            obj = map.get("patchVersion");
                        } catch (Throwable th2) {
                            th = th2;
                            dVar = dVar2;
                            l.a("resourcePatch", i.a.a(th, new StringBuilder("load cache patch error: ")), new Object[0]);
                            qk.b.a("readPatchCache", th.getMessage());
                            th.printStackTrace();
                        }
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof Integer)) {
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    dVar2.f15534d = num != null ? num.intValue() : 0;
                    Object obj3 = map != null ? map.get("appVersion") : null;
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    dVar2.f15533c = (String) obj3;
                    Object obj4 = map != null ? map.get("id") : null;
                    if (!(obj4 instanceof String)) {
                        obj4 = null;
                    }
                    String str = (String) obj4;
                    String str2 = CodeInputView.EMPTY_TEXT;
                    if (str == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    dVar2.f15531a = str;
                    Object obj5 = map != null ? map.get(AHESnapshotModel.KEY_FILE_PATH) : null;
                    if (!(obj5 instanceof String)) {
                        obj5 = null;
                    }
                    String str3 = (String) obj5;
                    if (str3 == null) {
                        str3 = CodeInputView.EMPTY_TEXT;
                    }
                    dVar2.f15532b = str3;
                    Object obj6 = map != null ? map.get("url") : null;
                    if (obj6 instanceof String) {
                        obj2 = obj6;
                    }
                    String str4 = (String) obj2;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    dVar2.f15535e = str2;
                    dVar = dVar2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (dVar == null || !dVar.a()) {
                return;
            }
            l.a("resourcePatch", "reload latestPatch = " + dVar, new Object[0]);
            c(dVar);
        }
    }

    public final synchronized void c(@NotNull qk.d dVar) {
        if (!ib0.a.c().a("ae_resource_patch_enable", true)) {
            l.a("resourcePatch", "resource patch disable, return", new Object[0]);
            return;
        }
        ObservableSubscribeOn observableSubscribeOnK = new ObservableCreate(new b(dVar)).k(cv1.a.c);
        r rVar = wu1.a.a;
        ar1.e.b(rVar);
        observableSubscribeOnK.g(rVar).i(new c(dVar), d.f15548a, Functions.c);
    }
}
