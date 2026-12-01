package com.aliexpress.android.aehome.page.preload;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.motion.HomeMotionViewModel;
import com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl;
import com.aliexpress.android.aehome.page.repo.RemoteHomeDataSource;
import com.aliexpress.android.aehome.page.repo.i;
import com.aliexpress.android.aehome.page.repo.r;
import com.aliexpress.android.aehome.page.repo.s;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.ut.mini.UTAnalytics;
import dh0.o;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x40.c;
import x40.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeFirstScreenRequester {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HomeFirstScreenRequester a = new HomeFirstScreenRequester();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final e c = f.b(new kv1.a<HomeRepositoryImpl>() { // from class: com.aliexpress.android.aehome.page.preload.HomeFirstScreenRequester$repository$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final HomeRepositoryImpl m273invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-475534868") ? (HomeRepositoryImpl) iSurgeon.surgeon$dispatch("-475534868", new Object[]{this}) : new HomeRepositoryImpl(new RemoteHomeDataSource(), 2);
        }
    });

    public static final class a implements i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void a(@NotNull JSONObject jSONObject, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "798513750")) {
                iSurgeon.surgeon$dispatch("798513750", new Object[]{this, str, jSONObject});
            } else {
                kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            }
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onError(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "573983818")) {
                iSurgeon.surgeon$dispatch("573983818", new Object[]{this, str, str2});
            }
        }

        @Override // com.aliexpress.android.aehome.page.repo.i
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1706872153")) {
                iSurgeon.surgeon$dispatch("1706872153", new Object[]{this});
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841431343")) {
            iSurgeon.surgeon$dispatch("-841431343", new Object[0]);
            return;
        }
        HomeFirstScreenRequester homeFirstScreenRequester = a;
        try {
            Pair<String, String> pairA = s.a.a(true);
            com.aliexpress.android.aehome.page.repo.f fVarD = com.aliexpress.android.aehome.page.repo.f.a.d((String) pairA.component1(), (String) pairA.component2());
            homeFirstScreenRequester.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-1512081275") ? (r) iSurgeon2.surgeon$dispatch("-1512081275", new Object[]{homeFirstScreenRequester}) : (r) c.getValue()).a(fVarD, a.a);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String str = "[FirstScreenRequest] fire enter streamId=" + fVarD.g() + " (fire-and-forget)";
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[FirstScreenRequest] fire enter streamId=" + fVarD.g() + " (fire-and-forget)");
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@Nullable String str) {
        String string;
        String string2;
        Object obj;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330667566")) {
            iSurgeon.surgeon$dispatch("-1330667566", new Object[]{this, str});
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("isNewHome2026", String.valueOf(d.a.r()));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1018648025")) {
            iSurgeon2.surgeon$dispatch("-1018648025", new Object[]{this, str});
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            Integer numH = null;
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        JSONObject object = JSON.parseObject(str);
                        if (object == null || (string = object.getString("bootScreenRecall")) == null || string.length() <= 0) {
                            string = null;
                        }
                        objectRef.element = string;
                        JSONArray array = JSON.parseArray(string);
                        JSONObject jSONObject = array != null ? array.getJSONObject(0) : null;
                        if (jSONObject == null || (string2 = jSONObject.getString("itemId")) == null || string2.length() <= 0) {
                            string2 = null;
                        }
                        objectRef2.element = string2;
                        if (jSONObject != null && (obj = jSONObject.get("pos")) != null && (string3 = obj.toString()) != null) {
                            numH = kotlin.text.s.h(string3);
                        }
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            Result.constructor-impl(l.a);
            s.a.b((String) objectRef.element);
            HomeMotionViewModel.a aVar = HomeMotionViewModel.w;
            aVar.c((String) objectRef2.element);
            if (numH == null) {
                numH = 1;
            }
            aVar.d(numH);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[GYL 1/5] fire: first=");
                sb.append(str == null ? "empty" : str);
                sb.append(", itemId=");
                sb.append(aVar.a());
                sb.append(", slotPosition=");
                sb.append(aVar.b());
                String string4 = sb.toString();
                StringBuilder sb2 = new StringBuilder("FloorMotion_AESplash: ");
                StringBuilder sb3 = new StringBuilder("[GYL 1/5] fire: first=");
                if (str == null) {
                    str = "empty";
                }
                sb3.append(str);
                sb3.append(", itemId=");
                sb3.append(aVar.a());
                sb3.append(", slotPosition=");
                sb3.append(aVar.b());
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string4);
                }
            }
        }
        if (b.compareAndSet(false, true)) {
            if (c.a.i("skipPreRequest", false)) {
                return;
            }
            o.b.b(new ba0.g(1));
            return;
        }
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [FirstScreenRequest] fire already started, skipped !!!");
            if (eVar2.g()) {
                eVar2.a().add("[FirstScreenRequest] fire already started, skipped !!!");
            }
        }
    }
}
