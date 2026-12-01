package com.aliexpress.adc.sre.white;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.aliexpresshd.home.ui.x;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.v;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.s0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WhiteScreenDetectorV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final VisibilityLifecycle a;

    @NotNull
    public final Lifecycle b;

    @Nullable
    public WeakReference<View> c;

    @Nullable
    public com.aliexpress.adc.sre.white.b d;

    @Nullable
    public e e;
    public boolean f;
    public boolean g;

    @NotNull
    public final kotlin.e h = kotlin.f.b(new kv1.a<List<String>>() { // from class: com.aliexpress.adc.sre.white.WhiteScreenDetectorV2$mPageStates$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-119096080") ? (List) iSurgeon.surgeon$dispatch("-119096080", new Object[]{this}) : new ArrayList();
        }
    });

    @NotNull
    public final kotlin.e i = kotlin.f.b(new kv1.a<List<String>>() { // from class: com.aliexpress.adc.sre.white.WhiteScreenDetectorV2$mDetectTimings$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1926834777") ? (List) iSurgeon.surgeon$dispatch("1926834777", new Object[]{this}) : new ArrayList();
        }
    });

    @NotNull
    public final Handler j = new Handler(Looper.getMainLooper());

    @NotNull
    public final a k;
    public boolean l;
    public long m;
    public long n;
    public long o;
    public final int p;
    public boolean q;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/adc/sre/white/WhiteScreenDetectorV2$DetectState;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "STATE_DETECT_INIT", "STATE_DETECT_ING", "STATE_DETECTING_SUCCESS", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum DetectState {
        STATE_DETECT_INIT,
        STATE_DETECT_ING,
        STATE_DETECTING_SUCCESS
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public AdcPageFragment.b a;

        @NotNull
        public DetectState b;

        @NotNull
        public DetectState c;

        @Nullable
        public c d;

        @Nullable
        public c e;
        public boolean f;

        public final void a(@NotNull DetectType detectType, @Nullable c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1108286313")) {
                iSurgeon.surgeon$dispatch("1108286313", new Object[]{this, detectType, cVar});
                return;
            }
            kotlin.jvm.internal.i.f(detectType, "type");
            if (detectType == DetectType.TYPE_CV) {
                this.b = DetectState.STATE_DETECT_INIT;
                this.d = cVar;
            } else if (detectType == DetectType.TYPE_JS) {
                this.c = DetectState.STATE_DETECT_INIT;
                this.e = cVar;
            }
        }

        public final void b(@NotNull DetectType detectType, @NotNull c cVar) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1958303398")) {
                iSurgeon.surgeon$dispatch("-1958303398", new Object[]{this, detectType, cVar});
                return;
            }
            kotlin.jvm.internal.i.f(detectType, "type");
            kotlin.jvm.internal.i.f(cVar, "result");
            if (detectType == DetectType.TYPE_CV) {
                this.b = DetectState.STATE_DETECTING_SUCCESS;
                this.d = cVar;
            } else if (detectType == DetectType.TYPE_JS) {
                this.c = DetectState.STATE_DETECTING_SUCCESS;
                this.e = cVar;
            }
            try {
                com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
                StringBuilder sb = new StringBuilder("isCallback: ");
                sb.append(this.a != null);
                dVar.g(sb.toString());
                AdcPageFragment.b bVar = this.a;
                if (bVar != null) {
                    c cVarC = c();
                    if (cVarC == null || !cVarC.g()) {
                        e();
                    } else {
                        this.f = true;
                        bVar.a(cVarC);
                    }
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.adc.utils.d.a.g("detectSuccess error: " + th2.getMessage());
            }
        }

        @Nullable
        public final c c() {
            c cVar;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1693685230")) {
                return (c) iSurgeon.surgeon$dispatch("1693685230", new Object[]{this});
            }
            c cVar2 = this.d;
            if (cVar2 == null || (cVar = this.e) == null) {
                return null;
            }
            c cVar3 = new c();
            cVar3.e = DetectType.TYPE_CV;
            DetectTiming detectTiming = DetectTiming.TIME_ON_PAGE_RENDER_END;
            cVar3.h = detectTiming;
            cVar3.i = detectTiming;
            cVar3.u = InitSecurityBridge.BLANK_STRING;
            cVar3.e = DetectType.TYPE_ALL;
            if (cVar2 != null) {
                cVar3.a = cVar2.a;
                cVar3.b = cVar2.b;
                cVar3.i = cVar2.i;
                cVar3.o = cVar2.o;
                cVar3.m = cVar2.m;
                cVar3.q = cVar2.q;
            }
            if (cVar != null) {
                cVar3.c = cVar.c;
                cVar3.d = cVar.d;
                cVar3.h = cVar.h;
                cVar3.g = cVar.g;
                cVar3.f = cVar.f;
                cVar3.n = cVar.n;
                cVar3.l = cVar.l;
                cVar3.p = cVar.p;
                cVar3.u = cVar.u;
            }
            WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
            if (whiteDetectConfig.b0()) {
                cVar3.j = cVar != null && cVar.j;
            } else if (whiteDetectConfig.z()) {
                cVar3.j = cVar2 != null && cVar2.j && cVar != null && cVar.j;
            } else {
                cVar3.j = (cVar2 != null && cVar2.j) || (cVar != null && cVar.j);
            }
            if (cVar2 != null && cVar != null) {
                z = true;
            }
            cVar3.k = z;
            return cVar3;
        }

        public final boolean d(@NotNull DetectType detectType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86206585")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-86206585", new Object[]{this, detectType})).booleanValue();
            }
            kotlin.jvm.internal.i.f(detectType, "type");
            return !this.f && (detectType != DetectType.TYPE_CV ? detectType == DetectType.TYPE_JS && this.c == DetectState.STATE_DETECT_INIT : this.b == DetectState.STATE_DETECT_INIT);
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-5339125")) {
                iSurgeon.surgeon$dispatch("-5339125", new Object[]{this});
                return;
            }
            this.f = false;
            DetectState detectState = DetectState.STATE_DETECT_INIT;
            this.b = detectState;
            this.c = detectState;
        }

        public final void f(@Nullable AdcPageFragment.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-165442754")) {
                iSurgeon.surgeon$dispatch("-165442754", new Object[]{this, bVar});
            } else {
                this.a = bVar;
            }
        }

        public final void g(@NotNull DetectType detectType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1001136127")) {
                iSurgeon.surgeon$dispatch("1001136127", new Object[]{this, detectType});
                return;
            }
            kotlin.jvm.internal.i.f(detectType, "type");
            if (detectType == DetectType.TYPE_CV) {
                this.b = DetectState.STATE_DETECT_ING;
            } else if (detectType == DetectType.TYPE_JS) {
                this.c = DetectState.STATE_DETECT_ING;
            }
        }
    }

    public static class b implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final DetectTiming a;

        @NotNull
        public final DetectType b;

        @NotNull
        public final a c;
        public long d;

        public b(@NotNull DetectTiming detectTiming, @NotNull DetectType detectType, @NotNull a aVar) {
            kotlin.jvm.internal.i.f(detectTiming, "timing");
            kotlin.jvm.internal.i.f(detectType, "type");
            kotlin.jvm.internal.i.f(aVar, "detectStatus");
            this.a = detectTiming;
            this.b = detectType;
            this.c = aVar;
            Long lA = v.a();
            kotlin.jvm.internal.i.e(lA, "uptimeMillis()");
            this.d = lA.longValue();
        }

        @Override // com.aliexpress.adc.sre.white.f
        public final void a(@Nullable c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876209973")) {
                iSurgeon.surgeon$dispatch("-876209973", new Object[]{this, cVar});
                return;
            }
            DetectTiming detectTiming = this.a;
            if (cVar != null) {
                cVar.n(detectTiming);
            }
            if (cVar != null) {
                cVar.m(this.d);
            }
            long jLongValue = v.a().longValue() - this.d;
            if (cVar != null) {
                cVar.k(jLongValue);
            }
            com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
            StringBuilder sb = new StringBuilder("detect ");
            DetectType detectType = this.b;
            sb.append(detectType.getMsg());
            sb.append(" at ");
            sb.append(detectTiming.getMsg());
            sb.append(",  cost: ");
            sb.append(jLongValue);
            sb.append(", result:");
            sb.append(cVar);
            dVar.g(sb.toString());
            a aVar = this.c;
            if (cVar == null) {
                aVar.a(detectType, null);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1142975821")) {
                iSurgeon2.surgeon$dispatch("-1142975821", new Object[]{this, cVar});
            } else if (cVar.g()) {
                aVar.b(detectType, cVar);
            } else {
                aVar.a(detectType, cVar);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1405372162")) {
                iSurgeon.surgeon$dispatch("1405372162", new Object[]{this});
                return;
            }
            this.c.g(this.b);
            Long lA = v.a();
            kotlin.jvm.internal.i.e(lA, "uptimeMillis()");
            this.d = lA.longValue();
        }
    }

    public WhiteScreenDetectorV2(@NotNull VisibilityLifecycle visibilityLifecycle, @NotNull Lifecycle lifecycle) {
        this.a = visibilityLifecycle;
        this.b = lifecycle;
        a aVar = new a();
        DetectState detectState = DetectState.STATE_DETECT_INIT;
        aVar.b = detectState;
        aVar.c = detectState;
        this.k = aVar;
        this.l = true;
        this.o = -1L;
        this.p = WhiteDetectConfig.d.S();
    }

    public static void a(WhiteScreenDetectorV2 whiteScreenDetectorV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476905647")) {
            iSurgeon.surgeon$dispatch("-476905647", new Object[]{whiteScreenDetectorV2});
        } else {
            kotlin.jvm.internal.i.f(whiteScreenDetectorV2, "this$0");
            whiteScreenDetectorV2.e(DetectTiming.TIME_ON_ENTER_DELAY);
        }
    }

    public static void b(WhiteScreenDetectorV2 whiteScreenDetectorV2, DetectTiming detectTiming) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524208037")) {
            iSurgeon.surgeon$dispatch("1524208037", new Object[]{whiteScreenDetectorV2, detectTiming});
            return;
        }
        kotlin.jvm.internal.i.f(whiteScreenDetectorV2, "this$0");
        kotlin.jvm.internal.i.f(detectTiming, "$timing");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "144405939")) {
            iSurgeon2.surgeon$dispatch("144405939", new Object[]{whiteScreenDetectorV2, detectTiming});
            return;
        }
        b bVar = new b(detectTiming, DetectType.TYPE_JS, whiteScreenDetectorV2.k);
        WeakReference<View> weakReference = whiteScreenDetectorV2.c;
        View view = weakReference != null ? weakReference.get() : null;
        e eVar = whiteScreenDetectorV2.e;
        if (eVar != null) {
            eVar.a(view, bVar);
        }
    }

    public final void c(@NotNull View view, @Nullable ViewGroup viewGroup, @Nullable AdcPageFragment.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439791737")) {
            iSurgeon.surgeon$dispatch("-1439791737", new Object[]{this, view, viewGroup, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1387160775")) {
            iSurgeon2.surgeon$dispatch("1387160775", new Object[]{this});
        } else {
            this.a.b(new l(this));
            this.b.a(new w() { // from class: com.aliexpress.adc.sre.white.WhiteScreenDetectorV2$init$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1679518815")) {
                        iSurgeon3.surgeon$dispatch("1679518815", new Object[]{this});
                        return;
                    }
                    WhiteScreenDetectorV2 whiteScreenDetectorV2 = this.a;
                    whiteScreenDetectorV2.f = true;
                    whiteScreenDetectorV2.c = null;
                    whiteScreenDetectorV2.k.f(null);
                    whiteScreenDetectorV2.j.removeCallbacksAndMessages(null);
                }
            });
            this.j.postDelayed(new x(this, 1), this.p);
        }
        this.c = new WeakReference<>(view);
        new WeakReference(viewGroup);
        this.d = new com.aliexpress.adc.sre.white.b(AdcConfigManager.a.f(225, "white_binary_threshold"), WhiteDetectConfig.d.u());
        if (view instanceof android.taobao.windvane.webview.h) {
            e eVar = new e();
            eVar.a = 1;
            this.e = eVar;
        }
        this.k.f(bVar);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1517402087")) {
            iSurgeon3.surgeon$dispatch("-1517402087", new Object[]{this});
            return;
        }
        WeakReference<View> weakReference = this.c;
        View view2 = weakReference != null ? weakReference.get() : null;
        as.g gVar = view2 instanceof as.g ? (as.g) view2 : null;
        if (gVar != null) {
            gVar.addInteractionListener(new j(this));
            gVar.addRenderListener(new k(this));
        }
    }

    public final void d(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748188774")) {
            iSurgeon.surgeon$dispatch("748188774", new Object[]{this, Long.valueOf(j)});
            return;
        }
        long j2 = this.o;
        if (j2 <= 0 || j <= 0) {
            return;
        }
        long j3 = j - j2;
        this.n += j3;
        this.o = -1L;
        if (this.l) {
            this.l = false;
            this.m = j3;
        }
    }

    public final void e(final DetectTiming detectTiming) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360832947")) {
            iSurgeon.surgeon$dispatch("360832947", new Object[]{this, detectTiming});
            return;
        }
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
        if (whiteDetectConfig.C()) {
            if (this.q) {
                com.aliexpress.adc.utils.d.a.g("detect " + detectTiming.getCode() + " finish");
                return;
            }
            if (!whiteDetectConfig.E(detectTiming)) {
                com.aliexpress.adc.utils.d.a.g("detect " + detectTiming.getCode() + " disable");
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            List list = InstrumentAPI.support(iSurgeon2, "521698467") ? (List) iSurgeon2.surgeon$dispatch("521698467", new Object[]{this}) : (List) this.i.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(detectTiming.getCode());
            sb.append(':');
            sb.append(v.a());
            list.add(sb.toString());
            DetectType detectType = DetectType.TYPE_CV;
            a aVar = this.k;
            if (aVar.d(detectType)) {
                com.aliexpress.adc.utils.d.a.g("begin detect " + detectTiming.getCode() + " cv");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1091046054")) {
                    iSurgeon3.surgeon$dispatch("1091046054", new Object[]{this, detectTiming});
                } else {
                    b bVar = new b(detectTiming, detectType, aVar);
                    WeakReference<View> weakReference = this.c;
                    View view = weakReference != null ? weakReference.get() : null;
                    com.aliexpress.adc.sre.white.b bVar2 = this.d;
                    if (bVar2 != null) {
                        bVar2.b(view, bVar);
                    }
                }
            } else {
                com.aliexpress.adc.utils.d.a.g("ignore detect " + detectTiming.getCode() + " cv ");
            }
            if (!aVar.d(DetectType.TYPE_JS)) {
                com.aliexpress.adc.utils.d.a.g("ignore detect " + detectTiming.getCode() + " js");
                return;
            }
            com.aliexpress.adc.utils.d.a.g("begin detect " + detectTiming.getCode() + " js");
            TaskUtil.l(new Runnable() { // from class: com.aliexpress.adc.sre.white.i
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            WhiteScreenDetectorV2.b((WhiteScreenDetectorV2) this, (DetectTiming) detectTiming);
                            break;
                        default:
                            s0.d((SkyLoginOrRegisterFragment) this, (LoginInfo) detectTiming);
                            break;
                    }
                }
            });
        }
    }

    @Nullable
    public final c f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680356609")) {
            return (c) iSurgeon.surgeon$dispatch("1680356609", new Object[]{this});
        }
        if (this.f) {
            return null;
        }
        c cVarC = this.k.c();
        if (cVarC != null) {
            boolean z = this.g;
            List<String> listH = h();
            ISurgeon iSurgeon2 = $surgeonFlag;
            cVarC.l(listH, InstrumentAPI.support(iSurgeon2, "521698467") ? (List) iSurgeon2.surgeon$dispatch("521698467", new Object[]{this}) : (List) this.i.getValue(), z);
        }
        return cVarC;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702114398") ? ((Long) iSurgeon.surgeon$dispatch("-1702114398", new Object[]{this})).longValue() : this.m;
    }

    public final List<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830098280") ? (List) iSurgeon.surgeon$dispatch("-1830098280", new Object[]{this}) : (List) this.h.getValue();
    }

    @Nullable
    public final Bitmap i() {
        WeakReference<Bitmap> weakReferenceC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025019866")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1025019866", new Object[]{this});
        }
        com.aliexpress.adc.sre.white.b bVar = this.d;
        if (!(bVar != null)) {
            bVar = null;
        }
        if (bVar == null || (weakReferenceC = bVar.c()) == null) {
            return null;
        }
        return weakReferenceC.get();
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823467906")) {
            return ((Long) iSurgeon.surgeon$dispatch("823467906", new Object[]{this})).longValue();
        }
        Long lA = v.a();
        kotlin.jvm.internal.i.e(lA, "uptimeMillis()");
        d(lA.longValue());
        return this.n;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120465304")) {
            iSurgeon.surgeon$dispatch("1120465304", new Object[]{this});
        } else {
            this.k.e();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366291909")) {
            iSurgeon.surgeon$dispatch("-366291909", new Object[]{this});
        } else {
            this.q = true;
        }
    }
}
