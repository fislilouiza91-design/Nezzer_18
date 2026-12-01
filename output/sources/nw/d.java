package nw;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.m;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tw.f;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static volatile JSONObject f63411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile JSONArray f63412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f63413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f63414f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f63409a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Handler f63410b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final c f63415g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final m f63416h = new m(1);

    public static void a(JSONObject jSONObject) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18138946")) {
            iSurgeon.surgeon$dispatch("-18138946", new Object[]{jSONObject});
            return;
        }
        try {
            e eVar = e.f71779a;
            if (eVar.f()) {
                String str = "[HomeCacheSaver] executeSaveCache start size=" + jSONObject.toJSONString().length();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[HomeCacheSaver] executeSaveCache start size=" + jSONObject.toJSONString().length());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            HomePreloadManager.f18088a.s(jSONObject);
            b.f63408a.f(jSONObject);
            f.f70044a.f();
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] executeSaveCache done");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] executeSaveCache done");
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl == null || !e.f71779a.f()) {
            return;
        }
        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(thM200exceptionOrNullimpl, new StringBuilder("[HomeCacheSaver] executeSaveCache error: "), new StringBuilder("HomeFlowLog_New: ")));
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30925341")) {
            iSurgeon.surgeon$dispatch("30925341", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-411847500")) {
            iSurgeon2.surgeon$dispatch("-411847500", new Object[]{f63409a});
            return;
        }
        JSONObject jSONObject = f63411c;
        f63413e = false;
        f63411c = null;
        if (jSONObject == null) {
            return;
        }
        new Thread(new com.aliexpress.component.ahe.event.b(jSONObject, 2), "home-cache-save").start();
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744722890")) {
            iSurgeon.surgeon$dispatch("-1744722890", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1506334534")) {
            iSurgeon2.surgeon$dispatch("-1506334534", new Object[]{f63409a});
            return;
        }
        JSONArray jSONArray = f63412d;
        f63414f = false;
        f63412d = null;
        if (jSONArray == null) {
            return;
        }
        new Thread(new com.aliexpress.module.global.wallet.ae.a(jSONArray, 4), "home-cache-save-recommend").start();
    }

    public static void d(JSONArray jSONArray) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948694438")) {
            iSurgeon.surgeon$dispatch("-1948694438", new Object[]{jSONArray});
            return;
        }
        try {
            e eVar = e.f71779a;
            if (eVar.f()) {
                String str = "[HomeCacheSaver] executeSaveRecommend start size=" + jSONArray.size();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                sb2.append("[HomeCacheSaver] executeSaveRecommend start size=" + jSONArray.size());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            HomePreloadManager.f18088a.t(jSONArray);
            b.f63408a.g(jSONArray);
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] executeSaveRecommend done");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] executeSaveRecommend done");
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl == null || !e.f71779a.f()) {
            return;
        }
        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(thM200exceptionOrNullimpl, new StringBuilder("[HomeCacheSaver] executeSaveRecommend error: "), new StringBuilder("HomeFlowLog_New: ")));
    }

    public final void e(@NotNull JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390360536")) {
            iSurgeon.surgeon$dispatch("390360536", new Object[]{this, data});
            return;
        }
        i.f(data, "data");
        f63411c = data;
        if (f63413e) {
            e eVar = e.f71779a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveCache pending refreshed (already scheduled)");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] scheduleSaveCache pending refreshed (already scheduled)");
                    return;
                }
                return;
            }
            return;
        }
        f63413e = true;
        e eVar2 = e.f71779a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveCache armed delay=5000ms");
            if (eVar2.g()) {
                eVar2.a().add("[HomeCacheSaver] scheduleSaveCache armed delay=5000ms");
            }
        }
        f63410b.postDelayed(f63415g, 5000L);
    }

    public final void f(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977849530")) {
            iSurgeon.surgeon$dispatch("-977849530", new Object[]{this, jSONArray});
            return;
        }
        f63412d = jSONArray;
        if (f63414f) {
            e eVar = e.f71779a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveRecommend pending refreshed (already scheduled)");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] scheduleSaveRecommend pending refreshed (already scheduled)");
                    return;
                }
                return;
            }
            return;
        }
        f63414f = true;
        e eVar2 = e.f71779a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveRecommend armed delay=5000ms");
            if (eVar2.g()) {
                eVar2.a().add("[HomeCacheSaver] scheduleSaveRecommend armed delay=5000ms");
            }
        }
        f63410b.postDelayed(f63416h, 5000L);
    }
}
