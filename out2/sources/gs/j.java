package gs;

import android.R;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.home.manager.n;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.base.detect.WhiteScreenRecorder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final gs.b a;

    @NotNull
    public final hs.a b;

    @NotNull
    public final hs.c c;

    @NotNull
    public final hs.b d;
    public boolean e;

    @NotNull
    public final AtomicBoolean f;
    public long g;

    @Nullable
    public m h;

    public interface a {
        void a();
    }

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEBasicActivity b;

        public b(AEBasicActivity aEBasicActivity) {
            this.b = aEBasicActivity;
        }

        @Override // gs.j.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-896796511")) {
                iSurgeon.surgeon$dispatch("-896796511", new Object[]{this});
                return;
            }
            WhiteScreenRecorder whiteScreenRecorder = this.b.getWhiteScreenRecorder();
            kotlin.jvm.internal.i.e(whiteScreenRecorder, "activity.whiteScreenRecorder");
            j.d(j.this, whiteScreenRecorder);
        }
    }

    public static final class c implements gs.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEBasicActivity a;
        public final /* synthetic */ String b;
        public final /* synthetic */ j c;

        public c(AEBasicActivity aEBasicActivity, String str, j jVar) {
            this.a = aEBasicActivity;
            this.b = str;
            this.c = jVar;
        }

        @Override // gs.d
        public final void a(@NotNull m mVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1167710558")) {
                iSurgeon.surgeon$dispatch("1167710558", new Object[]{this, mVar});
                return;
            }
            String str = this.b;
            mVar.w(str);
            mVar.a();
            j jVar = this.c;
            jVar.h = mVar;
            AEBasicActivity aEBasicActivity = this.a;
            aEBasicActivity.getWhiteScreenRecorder().l(!mVar.r());
            com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
            StringBuilder sbA = androidx.appcompat.view.a.a("detect activity success, className = ", str, ", detectType = ");
            sbA.append(mVar.f());
            sbA.append(", isWhite = ");
            sbA.append(true ^ mVar.r());
            sbA.append(" result = ");
            sbA.append(mVar);
            dVar.g(sbA.toString());
            if (kotlin.jvm.internal.i.a(mVar.f(), "leavePage")) {
                WhiteScreenRecorder whiteScreenRecorder = aEBasicActivity.getWhiteScreenRecorder();
                kotlin.jvm.internal.i.e(whiteScreenRecorder, "activity.whiteScreenRecorder");
                j.d(jVar, whiteScreenRecorder);
            }
        }

        @Override // gs.d
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "664877061")) {
                iSurgeon.surgeon$dispatch("664877061", new Object[]{this});
            } else {
                this.a.getWhiteScreenRecorder().f();
            }
        }
    }

    public static final class d implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEBasicFragment b;

        public d(AEBasicFragment aEBasicFragment) {
            this.b = aEBasicFragment;
        }

        @Override // gs.j.a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1796051234")) {
                iSurgeon.surgeon$dispatch("1796051234", new Object[]{this});
                return;
            }
            WhiteScreenRecorder whiteScreenRecorder = this.b.getWhiteScreenRecorder();
            kotlin.jvm.internal.i.e(whiteScreenRecorder, "fragment.whiteScreenRecorder");
            j.d(j.this, whiteScreenRecorder);
        }
    }

    public static final class e implements gs.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AEBasicFragment a;
        public final /* synthetic */ String b;
        public final /* synthetic */ j c;

        public e(AEBasicFragment aEBasicFragment, String str, j jVar) {
            this.a = aEBasicFragment;
            this.b = str;
            this.c = jVar;
        }

        @Override // gs.d
        public final void a(@NotNull m mVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-289271939")) {
                iSurgeon.surgeon$dispatch("-289271939", new Object[]{this, mVar});
                return;
            }
            com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
            StringBuilder sb = new StringBuilder("detect fragment success, className = ");
            String str = this.b;
            sb.append(str);
            sb.append(", result = ");
            sb.append(mVar);
            dVar.g(sb.toString());
            mVar.w(str);
            mVar.a();
            j jVar = this.c;
            jVar.h = mVar;
            AEBasicFragment aEBasicFragment = this.a;
            aEBasicFragment.getWhiteScreenRecorder().l(true ^ mVar.r());
            if (kotlin.jvm.internal.i.a(mVar.f(), "leavePage")) {
                WhiteScreenRecorder whiteScreenRecorder = aEBasicFragment.getWhiteScreenRecorder();
                kotlin.jvm.internal.i.e(whiteScreenRecorder, "fragment.whiteScreenRecorder");
                j.d(jVar, whiteScreenRecorder);
            }
        }

        @Override // gs.d
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1373719482")) {
                iSurgeon.surgeon$dispatch("-1373719482", new Object[]{this});
            } else {
                this.a.getWhiteScreenRecorder().f();
            }
        }
    }

    public j() {
        gs.b bVar = new gs.b();
        bVar.c = new AtomicBoolean(false);
        this.a = bVar;
        this.b = new hs.a();
        hs.c cVar = new hs.c();
        cVar.b = new AtomicBoolean(false);
        this.c = cVar;
        hs.b bVar2 = new hs.b();
        bVar2.a = new AtomicBoolean(false);
        this.d = bVar2;
        this.f = new AtomicBoolean(false);
    }

    public static void a(m mVar, WhiteScreenRecorder whiteScreenRecorder, LinkedHashMap linkedHashMap, j jVar) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727268659")) {
            iSurgeon.surgeon$dispatch("-1727268659", new Object[]{mVar, whiteScreenRecorder, linkedHashMap, jVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "$result");
        kotlin.jvm.internal.i.f(jVar, "this$0");
        if (!mVar.r()) {
            LinkedHashMap linkedHashMapS = i0.s(whiteScreenRecorder.b());
            linkedHashMapS.put("totalViewCount", String.valueOf(mVar.m()));
            linkedHashMapS.put("validTypeCount", String.valueOf(mVar.o()));
            linkedHashMapS.put("validInfoCount", String.valueOf(mVar.n()));
            linkedHashMap.put("extraInfo", String.valueOf(JSON.toJSONString(linkedHashMapS)));
            String str = (String) linkedHashMapS.get("traceId");
            if (str != null && str.length() != 0) {
                linkedHashMap.put("traceId", str);
            }
            String str2 = (String) linkedHashMapS.get("renderType");
            if (str2 != null && str2.length() != 0) {
                linkedHashMap.put("renderType", str2);
            }
            List<WhiteScreenRecorder.a> listG0 = y.g0(15, whiteScreenRecorder.a());
            if (listG0.isEmpty()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "16040873")) {
                    iSurgeon2.surgeon$dispatch("16040873", new Object[]{jVar, mVar, linkedHashMap, whiteScreenRecorder});
                } else if (!mVar.p()) {
                    try {
                        if (kotlin.jvm.internal.i.a(mVar.h(), "0")) {
                            linkedHashMap.put("fatalCode", String.valueOf(WhiteScreenRecorder.WhiteScreenErrorType.TYPE_NO_NETWORK.getType()));
                            linkedHashMap.put("fatalSubcode", "20000001");
                        } else {
                            List listC = whiteScreenRecorder.c();
                            if (listC.isEmpty()) {
                                linkedHashMap.put("fatalCode", String.valueOf(WhiteScreenRecorder.WhiteScreenErrorType.TYPE_REQUEST.getType()));
                                linkedHashMap.put("fatalSubcode", "30000001");
                            } else {
                                linkedHashMap.put("requestStages", String.valueOf(JSON.toJSONString(listC)));
                                List listM = w.M((CharSequence) y.P(listC), new String[]{":"}, 0, 6);
                                if (!listM.isEmpty() && listM.size() == 2 && kotlin.jvm.internal.i.a(listM.get(0), String.valueOf(WhiteScreenRecorder.RequestStage.STAGE_START.getType()))) {
                                    linkedHashMap.put("fatalCode", String.valueOf(WhiteScreenRecorder.WhiteScreenErrorType.TYPE_REQUEST.getType()));
                                    linkedHashMap.put("fatalSubcode", "30000002");
                                }
                                Result.constructor-impl(kotlin.l.a);
                            }
                        }
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1848720097")) {
                    jSONString = (String) iSurgeon3.surgeon$dispatch("-1848720097", new Object[]{jVar, listG0});
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        for (WhiteScreenRecorder.a aVar : listG0) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(INoCaptchaComponent.errorCode, Integer.valueOf(aVar.a()));
                            jSONObject.put("errorMsg", aVar.b());
                            jSONObject.put("errorType", Integer.valueOf(aVar.c().getType()));
                            jSONArray.add(jSONObject);
                        }
                        jSONString = jSONArray.toJSONString();
                        kotlin.jvm.internal.i.e(jSONString, "jsonArray.toJSONString()");
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                        jSONString = InitSecurityBridge.BLANK_STRING;
                    }
                }
                linkedHashMap.put("errorList", jSONString);
                WhiteScreenRecorder.a aVar2 = (WhiteScreenRecorder.a) y.P(listG0);
                int iA = aVar2.a();
                if (iA <= 10000000) {
                    int type = aVar2.c().getType() * 10000000;
                    if (iA < 0) {
                        type += ErrorInfo.SUB_CODE_BASE;
                        iA = -iA;
                    }
                    iA += type;
                }
                linkedHashMap.put("fatalSubcode", String.valueOf(iA));
                linkedHashMap.put("fatalMessage", String.valueOf(aVar2.b()));
                linkedHashMap.put("fatalCode", String.valueOf(aVar2.c().getType()));
            }
        }
        com.aliexpress.adc.monitor.i.a.e(linkedHashMap);
    }

    public static void b(j jVar, AEBasicFragment aEBasicFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307982531")) {
            iSurgeon.surgeon$dispatch("1307982531", new Object[]{jVar, aEBasicFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        hs.a aVar = jVar.b;
        gs.b bVar = jVar.a;
        kotlin.jvm.internal.i.f(aEBasicFragment, "$fragment");
        try {
            com.aliexpress.adc.utils.d.a.g("startDetectFragment post");
            jVar.g = System.currentTimeMillis();
            FragmentActivity activity = aEBasicFragment.getActivity();
            String simpleName = activity != null ? activity.getClass().getSimpleName() : null;
            if (simpleName == null) {
                simpleName = InitSecurityBridge.BLANK_STRING;
            }
            String str = simpleName + '.' + aEBasicFragment.getClass().getSimpleName();
            aVar.c(aEBasicFragment, bVar);
            aVar.e(jVar.new d(aEBasicFragment));
            jVar.c.c(aEBasicFragment, bVar);
            jVar.d.c(aEBasicFragment, bVar);
            bVar.i(view, new e(aEBasicFragment, str, jVar));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void c(j jVar, AEBasicActivity aEBasicActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050250109")) {
            iSurgeon.surgeon$dispatch("-2050250109", new Object[]{jVar, aEBasicActivity, view});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        hs.a aVar = jVar.b;
        gs.b bVar = jVar.a;
        kotlin.jvm.internal.i.f(aEBasicActivity, "$activity");
        try {
            com.aliexpress.adc.utils.d.a.g("startDetectActivity post");
            jVar.g = System.currentTimeMillis();
            String simpleName = aEBasicActivity.getClass().getSimpleName();
            aVar.b(aEBasicActivity, bVar);
            aVar.e(jVar.new b(aEBasicActivity));
            jVar.c.b(aEBasicActivity, bVar);
            jVar.d.b(aEBasicActivity, bVar);
            bVar.i(view, new c(aEBasicActivity, simpleName, jVar));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void d(final j jVar, final WhiteScreenRecorder whiteScreenRecorder) {
        jVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774183548")) {
            iSurgeon.surgeon$dispatch("-774183548", new Object[]{jVar, whiteScreenRecorder});
            return;
        }
        final m mVar = jVar.h;
        if (mVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = jVar.f;
        if (atomicBoolean.get()) {
            com.aliexpress.adc.utils.d.a.g("hasUploadMonitor = true");
            return;
        }
        if (!mVar.r()) {
            if (!kotlin.jvm.internal.i.a(mVar.f(), "leavePage")) {
                com.aliexpress.adc.utils.d.a.g(mVar.f() + " detect white, ignore upload");
                return;
            }
            if (mVar.q()) {
                long jE = mVar.e() - jVar.g;
                if (jE < 5000) {
                    com.aliexpress.adc.utils.d.a.g("home page detect duration = " + jE + ", less than 5s, ignore upload");
                    return;
                }
            }
        }
        if (!atomicBoolean.compareAndSet(false, true)) {
            com.aliexpress.adc.utils.d.a.g("hasUploadMonitor = true");
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("className", mVar.j());
        linkedHashMap.put("detectType", mVar.f());
        linkedHashMap.put("alias", mVar.i());
        linkedHashMap.put("enterTime", String.valueOf(jVar.g));
        linkedHashMap.put("detectTime", String.valueOf(mVar.e()));
        linkedHashMap.put("stayTime", String.valueOf(System.currentTimeMillis() - jVar.g));
        linkedHashMap.put("mainThreadDurationMs", String.valueOf(mVar.g()));
        com.aliexpress.adc.utils.m mVar2 = com.aliexpress.adc.utils.m.a;
        linkedHashMap.put("deviceLevel", String.valueOf(mVar2.a()));
        linkedHashMap.put("deviceScore", String.valueOf(mVar2.b()));
        linkedHashMap.put("viewRects", mVar.d());
        linkedHashMap.put("isWhite", String.valueOf(true ^ mVar.r()));
        linkedHashMap.put("topContentRatio", String.valueOf(mVar.l()));
        linkedHashMap.put("bottomContentRatio", String.valueOf(mVar.c()));
        linkedHashMap.put("amdcBadNet", mVar.b());
        linkedHashMap.put("networkValid", mVar.h());
        linkedHashMap.put("realNetSpeed", mVar.k());
        TaskUtil.j(new Runnable() { // from class: gs.i
            @Override // java.lang.Runnable
            public final void run() {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                j.a(mVar, whiteScreenRecorder, linkedHashMap2, jVar);
            }
        }, "updateNativeWhite");
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956922233")) {
            iSurgeon.surgeon$dispatch("1956922233", new Object[]{this});
            return;
        }
        this.a.e();
        this.b.a();
        this.c.a();
        this.d.a();
    }

    public final void f(@NotNull AEBasicActivity aEBasicActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615036807")) {
            iSurgeon.surgeon$dispatch("1615036807", new Object[]{this, aEBasicActivity});
            return;
        }
        kotlin.jvm.internal.i.f(aEBasicActivity, "activity");
        if (this.e) {
            return;
        }
        this.e = true;
        com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
        dVar.g("startDetectActivity");
        View viewFindViewById = aEBasicActivity.findViewById(R.id.content);
        if (viewFindViewById == null) {
            dVar.g("rootView is null");
        } else {
            viewFindViewById.post(new n(this, aEBasicActivity, viewFindViewById, 1));
        }
    }

    public final void g(@NotNull final AEBasicFragment aEBasicFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354452569")) {
            iSurgeon.surgeon$dispatch("-354452569", new Object[]{this, aEBasicFragment});
            return;
        }
        kotlin.jvm.internal.i.f(aEBasicFragment, "fragment");
        if (this.e) {
            return;
        }
        this.e = true;
        com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
        dVar.g("startDetectFragment");
        final View view = aEBasicFragment.getView();
        if (view == null) {
            dVar.g("rootView is null");
        } else {
            view.post(new Runnable() { // from class: gs.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.b(this.a, aEBasicFragment, view);
                }
            });
        }
    }
}
