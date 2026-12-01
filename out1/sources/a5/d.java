package a5;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.k;
import androidx.room.j;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotActionModel;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.i;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final x4.c f28a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AHERuntimeContext f29b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final HashMap<String, Boolean> f30c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap<Rect, ArrayList<AHESnapshotActionModel.EventModel>> f32e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList<AHESnapshotActionModel.EventModel> f33f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f36i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public Handler f37j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final b f38k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final c f39l;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f41b;

        public a(String str) {
            this.f41b = str;
        }

        public final void a(@Nullable AHESnapshotModel aHESnapshotModel, @Nullable String str) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1951762465")) {
                iSurgeon.surgeon$dispatch("-1951762465", new Object[]{this, aHESnapshotModel, str});
                return;
            }
            String str2 = CodeInputView.EMPTY_TEXT;
            if (aHESnapshotModel != null) {
                aHESnapshotModel.setErrorMsg(str == null ? CodeInputView.EMPTY_TEXT : str);
            }
            d dVar = d.this;
            dVar.f28a.d(aHESnapshotModel == null ? null : aHESnapshotModel.toJSONObject(), false);
            HashMap map = new HashMap();
            map.put("errorCode", "241000");
            map.put(AHESnapshotModel.KEY_ERROR_MSG, str == null ? CodeInputView.EMPTY_TEXT : str);
            String str3 = this.f41b;
            if (str3 == null) {
                str3 = CodeInputView.EMPTY_TEXT;
            }
            map.put("templateName", str3);
            if (aHESnapshotModel != null && (string = Long.valueOf(aHESnapshotModel.getGenBitmapCost()).toString()) != null) {
                str2 = string;
            }
            map.put("genBitmapCost", str2);
            i.t("AHEMonitorImpl", "AHE_Error_Track", map);
            if (u5.f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(dVar.f().k().name);
                sb3.append(":takeSnapshot.onFailed, errorMsg = ");
                sb3.append((Object) str);
                sb3.append(", genBitmapCost = ");
                sb3.append((Object) (aHESnapshotModel != null ? Long.valueOf(aHESnapshotModel.getGenBitmapCost()).toString() : null));
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
            }
        }

        public final void b(@NotNull AHESnapshotModel aHESnapshotModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1715669063")) {
                iSurgeon.surgeon$dispatch("-1715669063", new Object[]{this, aHESnapshotModel});
                return;
            }
            kotlin.jvm.internal.i.f(aHESnapshotModel, "model");
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = aHESnapshotModel.toJSONObject();
            d dVar = d.this;
            dVar.f28a.d(jSONObject, true);
            u5.f fVar = u5.f.f16403a;
            if (fVar.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append(dVar.f().k().name + ":takeSnapshot.onSuccess cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                System.out.println((Object) sb2.toString());
            }
            d.c(dVar, aHESnapshotModel);
            if (fVar.d()) {
                StringBuilder sb3 = new StringBuilder("AHE_Snapshot_: ");
                sb3.append(dVar.f().k().name + ":takeSnapshot.saveCardActionInfo cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                System.out.println((Object) sb3.toString());
            }
        }
    }

    public d(@NotNull x4.c cVar, @NotNull AHERuntimeContext aHERuntimeContext) {
        kotlin.jvm.internal.i.f(cVar, "snapshotInterface");
        this.f28a = cVar;
        this.f29b = aHERuntimeContext;
        this.f30c = new HashMap<>();
        this.f32e = new LinkedHashMap<>();
        this.f33f = new ArrayList<>();
        this.f36i = cVar.b();
        this.f38k = new b(this, 0);
        this.f39l = new c(this, 0);
    }

    public static void a(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104003818")) {
            iSurgeon.surgeon$dispatch("2104003818", new Object[]{dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "this$0");
        boolean zD = u5.f.f16403a.d();
        boolean z10 = dVar.f36i;
        if (zD) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append(dVar.f().k().name + ' ' + z10 + " :takeSnapshot.onItemRenderFinish");
            System.out.println((Object) sb2.toString());
        }
        dVar.f28a.c();
        if (z10) {
            dVar.f34g = true;
            dVar.d();
        }
    }

    public static void b(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161771867")) {
            iSurgeon.surgeon$dispatch("-161771867", new Object[]{dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "this$0");
        boolean zD = u5.f.f16403a.d();
        boolean z10 = dVar.f36i;
        if (zD) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(dVar.f().k().name);
            sb3.append(' ');
            sb3.append(z10);
            sb3.append(" :checkSnapshotRunnable.run: ");
            System.out.println((Object) a8.a.b(sb3, dVar.f34g, sb2));
        }
        if (dVar.f34g) {
            return;
        }
        dVar.f28a.c();
        if (z10) {
            dVar.d();
            dVar.f35h = true;
        }
    }

    public static final void c(d dVar, AHESnapshotModel aHESnapshotModel) {
        Object obj;
        Object obj2;
        AHEWidgetNode expandWidgetNode;
        AHEWidgetNode expandWidgetNode2;
        l lVar;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067266218")) {
            iSurgeon.surgeon$dispatch("-1067266218", new Object[]{dVar, aHESnapshotModel});
            return;
        }
        LinkedHashMap<Rect, ArrayList<AHESnapshotActionModel.EventModel>> linkedHashMap = dVar.f32e;
        linkedHashMap.clear();
        p4.c cVar = new p4.c(18903999933159L);
        cVar.e(true);
        l lVar2 = null;
        try {
            AHERootView aHERootViewT = dVar.f().T();
            if (aHERootViewT == null || (expandWidgetNode2 = aHERootViewT.getExpandWidgetNode()) == null) {
                lVar = null;
            } else {
                expandWidgetNode2.sendBroadcastEvent(cVar);
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null && u5.f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append(dVar.f().k().name + ":tapEvent onFailure " + th3);
            System.out.println((Object) sb2.toString());
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Context contextQ = dVar.f29b.q();
        objectRef.element = contextQ;
        if (contextQ == null) {
            objectRef.element = AHEngine.p();
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        f fVar = f.f45a;
        if (!zIsEmpty) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Rect, ArrayList<AHESnapshotActionModel.EventModel>> entry : linkedHashMap.entrySet()) {
                AHESnapshotActionModel aHESnapshotActionModel = new AHESnapshotActionModel();
                aHESnapshotActionModel.setRect(entry.getKey());
                aHESnapshotActionModel.setEventList(entry.getValue());
                arrayList.add(0, aHESnapshotActionModel);
            }
            if (!arrayList.isEmpty()) {
                Object obj3 = objectRef.element;
                kotlin.jvm.internal.i.e(obj3, "context");
                fVar.b((Context) obj3, aHESnapshotModel, arrayList);
            }
        }
        ArrayList<AHESnapshotActionModel.EventModel> arrayList2 = dVar.f33f;
        arrayList2.clear();
        o oVar = new o(5288671110273408574L);
        oVar.e(true);
        oVar.f15264e = new e(dVar, objectRef, aHESnapshotModel);
        try {
            AHERootView aHERootViewT2 = dVar.f().T();
            if (aHERootViewT2 != null && (expandWidgetNode = aHERootViewT2.getExpandWidgetNode()) != null) {
                expandWidgetNode.sendBroadcastEvent(oVar);
                lVar2 = l.a;
            }
            obj2 = Result.constructor-impl(lVar2);
        } catch (Throwable th4) {
            obj2 = Result.constructor-impl(kotlin.g.a(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj2);
        if (th5 != null && u5.f.f16403a.d()) {
            StringBuilder sb3 = new StringBuilder("AHE_Snapshot_: ");
            sb3.append(dVar.f().k().name + ":appearEvent onFailure " + th5);
            System.out.println((Object) sb3.toString());
        }
        if (oVar.f15263d || arrayList2.isEmpty()) {
            return;
        }
        Object obj4 = objectRef.element;
        kotlin.jvm.internal.i.e(obj4, "context");
        fVar.a((Context) obj4, aHESnapshotModel, arrayList2);
        if (u5.f.f16403a.d()) {
            System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), dVar.f().k().name, ":cacheAppearInfo "));
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980368529")) {
            iSurgeon.surgeon$dispatch("-980368529", new Object[]{this});
            return;
        }
        AHERootView aHERootViewT = f().T();
        String strM = f().m();
        String strA = this.f28a.a();
        kotlin.jvm.internal.i.e(strM, AHESnapshotModel.KEY_BIZ_TYPE);
        y4.b bVar = new y4.b(new AHESnapshotModel(strM, strA));
        bVar.c(this.f35h);
        x4.a aVar = x4.a.f16864a;
        kotlin.jvm.internal.i.e(aHERootViewT, "view");
        aVar.a(aHERootViewT, bVar, new a(strA));
        if (u5.f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append(f().k().name + ' ' + this.f36i + " :takeSnapshot.doTakeSnapshot");
            System.out.println((Object) sb2.toString());
        }
    }

    public final Handler e() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491683339")) {
            return (Handler) iSurgeon.surgeon$dispatch("-1491683339", new Object[]{this});
        }
        try {
            if (this.f37j == null) {
                Looper looper = f().v().e().r().getLooper();
                if (looper != null) {
                    this.f37j = new Handler(looper);
                }
                if (this.f37j == null && Looper.getMainLooper() != null) {
                    AHERootView aHERootViewT = f().T();
                    this.f37j = aHERootViewT == null ? null : aHERootViewT.getHandler();
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null && u5.f.f16403a.d()) {
            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
            sb2.append(f().k().name + ":getHandler() onFailure " + th3);
            System.out.println((Object) sb2.toString());
        }
        return this.f37j;
    }

    @NotNull
    public final AHERuntimeContext f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133523914") ? (AHERuntimeContext) iSurgeon.surgeon$dispatch("133523914", new Object[]{this}) : this.f29b;
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90574734")) {
            iSurgeon.surgeon$dispatch("90574734", new Object[]{this, str});
            return;
        }
        boolean z10 = this.f36i;
        if (str == null || str.length() == 0 || this.f34g) {
            if (u5.f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append(f().k().name + ' ' + z10 + " :listenWidgetRender error:" + ((Object) str) + " :" + this.f31d);
                System.out.println((Object) sb2.toString());
                return;
            }
            return;
        }
        HashMap<String, Boolean> map = this.f30c;
        kotlin.jvm.internal.i.c(map);
        if (!map.containsKey(str)) {
            map.put(str, Boolean.FALSE);
            this.f31d++;
        }
        if (u5.f.f16403a.d()) {
            StringBuilder sb3 = new StringBuilder("AHE_Snapshot_: ");
            sb3.append(f().k().name + ' ' + z10 + " :listenWidgetRender:" + ((Object) str) + " :" + this.f31d);
            System.out.println((Object) sb3.toString());
        }
    }

    public final void h(long j10, long j11, @NotNull View view, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158588961")) {
            iSurgeon.surgeon$dispatch("158588961", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11), view, jSONObject});
            return;
        }
        if (j10 != 18903999933159L) {
            if (j10 == 5288671110273408574L || j10 == AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-203236111")) {
                    iSurgeon2.surgeon$dispatch("-203236111", new Object[]{this, Long.valueOf(j11), jSONObject});
                    return;
                }
                AHESnapshotActionModel.EventModel eventModel = new AHESnapshotActionModel.EventModel();
                eventModel.setEventId(j11);
                eventModel.setParams(jSONObject);
                this.f33f.add(eventModel);
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-167954374")) {
            iSurgeon3.surgeon$dispatch("-167954374", new Object[]{this, Long.valueOf(j11), view, jSONObject});
            return;
        }
        AHERootView aHERootViewT = this.f29b.T();
        if (aHERootViewT != null) {
            Rect rect = new Rect();
            aHERootViewT.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            int i10 = rect2.left - rect.left;
            int i11 = rect2.top - rect.top;
            Rect rect3 = new Rect(i10, i11, view.getWidth() + i10, view.getHeight() + i11);
            LinkedHashMap<Rect, ArrayList<AHESnapshotActionModel.EventModel>> linkedHashMap = this.f32e;
            ArrayList<AHESnapshotActionModel.EventModel> arrayList = linkedHashMap.get(rect3);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(rect3, arrayList);
            }
            if (arrayList.size() > 0) {
                for (AHESnapshotActionModel.EventModel eventModel2 : arrayList) {
                    if (eventModel2.getEventId() == j11) {
                        eventModel2.setParams(jSONObject);
                        return;
                    }
                }
            }
            AHESnapshotActionModel.EventModel eventModel3 = new AHESnapshotActionModel.EventModel();
            eventModel3.setEventId(j11);
            eventModel3.setParams(jSONObject);
            arrayList.add(eventModel3);
        }
    }

    public final void i(@Nullable String str, boolean z10) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073425199")) {
            iSurgeon.surgeon$dispatch("-1073425199", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            Handler handlerE = e();
            if (handlerE == null) {
                return;
            }
            handlerE.postDelayed(this.f39l, 500L);
            return;
        }
        boolean z11 = this.f36i;
        if (str == null || str.length() == 0) {
            if (u5.f.f16403a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append(((Object) f().k().name) + ": " + z11 + " :onWidgetRenderFinish error:" + ((Object) str) + " :" + this.f31d);
                System.out.println((Object) sb2.toString());
                return;
            }
            return;
        }
        boolean z12 = this.f34g;
        HashMap<String, Boolean> map = this.f30c;
        if (z12) {
            kotlin.jvm.internal.i.c(map);
            if (kotlin.jvm.internal.i.a(map.get(str), Boolean.TRUE)) {
                return;
            }
            this.f34g = false;
            return;
        }
        u5.f fVar = u5.f.f16403a;
        if (fVar.d()) {
            StringBuilder sb3 = new StringBuilder("AHE_Snapshot_: ");
            sb3.append(f().k().name + ' ' + z11 + " :onWidgetRenderFinish:" + ((Object) str) + " :" + this.f31d);
            System.out.println((Object) sb3.toString());
        }
        kotlin.jvm.internal.i.c(map);
        Boolean bool = map.get(str);
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.i.a(bool, bool2)) {
            return;
        }
        if (kotlin.jvm.internal.i.a(map.get(str), Boolean.FALSE)) {
            this.f31d--;
        }
        map.put(str, bool2);
        if (this.f31d <= 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-210544473")) {
                iSurgeon2.surgeon$dispatch("-210544473", new Object[]{this});
                return;
            }
            try {
                Handler handlerE2 = e();
                if (handlerE2 == null) {
                    lVar = null;
                } else {
                    b bVar = this.f38k;
                    handlerE2.removeCallbacks(bVar);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    handlerE2.postDelayed(bVar, InstrumentAPI.support(iSurgeon3, "-1380492508") ? ((Long) iSurgeon3.surgeon$dispatch("-1380492508", new Object[]{this})).longValue() : 100L);
                    if (fVar.d()) {
                        StringBuilder sb4 = new StringBuilder("AHE_Snapshot_: ");
                        sb4.append(f().k().name + ' ' + z11 + " :takeSnapshot.post");
                        System.out.println((Object) sb4.toString());
                    }
                    lVar = l.a;
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                if (DebugUtil.isDebuggable()) {
                    LogUtil.e(th3.getMessage());
                }
                HashMap mapB = k.b("errorCode", "241000");
                String strA = n4.a.a(th3);
                kotlin.jvm.internal.i.e(strA, "getStackTrace(it)");
                mapB.put(AHESnapshotModel.KEY_ERROR_MSG, strA);
                if (f().k() != null) {
                    String str2 = f().k().templateUrl;
                    kotlin.jvm.internal.i.e(str2, "runtimeContext.aheTemplateItem.templateUrl");
                    mapB.put("templateUrl", str2);
                    mapB.put("templateVersion", String.valueOf(f().k().version));
                    String str3 = f().k().name;
                    kotlin.jvm.internal.i.e(str3, "runtimeContext.aheTemplateItem.name");
                    mapB.put("templateName", str3);
                }
                i.t("AHEMonitorImpl", "AHE_Error_Track", mapB);
            }
        }
    }
}
