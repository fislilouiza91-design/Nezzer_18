package nw;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.m;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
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

    @Nullable
    public static volatile JSONObject c;

    @Nullable
    public static volatile JSONArray d;
    public static boolean e;
    public static boolean f;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public static final c g = new c();

    @NotNull
    public static final m h = new m(1);

    public static void a(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18138946")) {
            iSurgeon.surgeon$dispatch("-18138946", new Object[]{jSONObject});
            return;
        }
        try {
            e eVar = e.a;
            if (eVar.f()) {
                String str = "[HomeCacheSaver] executeSaveCache start size=" + jSONObject.toJSONString().length();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[HomeCacheSaver] executeSaveCache start size=" + jSONObject.toJSONString().length());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            HomePreloadManager.a.s(jSONObject);
            b.a.f(jSONObject);
            f.a.f();
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] executeSaveCache done");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] executeSaveCache done");
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null || !e.a.f()) {
            return;
        }
        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[HomeCacheSaver] executeSaveCache error: "), new StringBuilder("HomeFlowLog_New: ")));
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30925341")) {
            iSurgeon.surgeon$dispatch("30925341", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-411847500")) {
            iSurgeon2.surgeon$dispatch("-411847500", new Object[]{a});
            return;
        }
        JSONObject jSONObject = c;
        e = false;
        c = null;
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
            iSurgeon2.surgeon$dispatch("-1506334534", new Object[]{a});
            return;
        }
        JSONArray jSONArray = d;
        f = false;
        d = null;
        if (jSONArray == null) {
            return;
        }
        new Thread((Runnable) new com.aliexpress.module.global.wallet.ae.a(jSONArray, 4), "home-cache-save-recommend").start();
    }

    public static void d(JSONArray jSONArray) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948694438")) {
            iSurgeon.surgeon$dispatch("-1948694438", new Object[]{jSONArray});
            return;
        }
        try {
            e eVar = e.a;
            if (eVar.f()) {
                String str = "[HomeCacheSaver] executeSaveRecommend start size=" + jSONArray.size();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[HomeCacheSaver] executeSaveRecommend start size=" + jSONArray.size());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            HomePreloadManager.a.t(jSONArray);
            b.a.g(jSONArray);
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] executeSaveRecommend done");
                if (eVar.g()) {
                    eVar.a().add("[HomeCacheSaver] executeSaveRecommend done");
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null || !e.a.f()) {
            return;
        }
        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[HomeCacheSaver] executeSaveRecommend error: "), new StringBuilder("HomeFlowLog_New: ")));
    }

    public final void e(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390360536")) {
            iSurgeon.surgeon$dispatch("390360536", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, AHEWrapperView.DATA);
        c = jSONObject;
        if (e) {
            e eVar = e.a;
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
        e = true;
        e eVar2 = e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveCache armed delay=5000ms");
            if (eVar2.g()) {
                eVar2.a().add("[HomeCacheSaver] scheduleSaveCache armed delay=5000ms");
            }
        }
        b.postDelayed(g, 5000L);
    }

    public final void f(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977849530")) {
            iSurgeon.surgeon$dispatch("-977849530", new Object[]{this, jSONArray});
            return;
        }
        d = jSONArray;
        if (f) {
            e eVar = e.a;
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
        f = true;
        e eVar2 = e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [HomeCacheSaver] scheduleSaveRecommend armed delay=5000ms");
            if (eVar2.g()) {
                eVar2.a().add("[HomeCacheSaver] scheduleSaveRecommend armed delay=5000ms");
            }
        }
        b.postDelayed(h, 5000L);
    }
}
