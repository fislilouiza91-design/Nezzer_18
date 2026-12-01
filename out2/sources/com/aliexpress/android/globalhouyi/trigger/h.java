package com.aliexpress.android.globalhouyi.trigger;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.ICrowdCheckRequestListener;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.push.service.INotificationService;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public abstract class h implements PopRequest.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Monitor.TargetField
    public r30.b b;
    public p c;
    public final s30.b a = s30.e.g();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final Handler e = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public a(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1654787667")) {
                iSurgeon.surgeon$dispatch("-1654787667", new Object[]{this});
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(this.a);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public b(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "832725166")) {
                iSurgeon.surgeon$dispatch("832725166", new Object[]{this});
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(this.a);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public c(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-974729297")) {
                iSurgeon.surgeon$dispatch("-974729297", new Object[]{this});
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().d(this.a);
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public d(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1512783536")) {
                iSurgeon.surgeon$dispatch("1512783536", new Object[]{this});
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().j(this.a);
            }
        }
    }

    public h() {
        s();
    }

    public abstract void A(Event event);

    public final void B(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588482752")) {
            iSurgeon.surgeon$dispatch("588482752", new Object[]{this, kVar});
            return;
        }
        String strF = InternalTriggerController.f();
        ConcurrentHashMap concurrentHashMap = this.d;
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(strF);
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList = new ArrayList();
        }
        arrayList.add(kVar);
        concurrentHashMap.put(strF, arrayList);
    }

    public final void C(k kVar) {
        INotificationService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770530797")) {
            iSurgeon.surgeon$dispatch("770530797", new Object[]{this, kVar});
            return;
        }
        String str = kVar.w().clientPreCheckType;
        if (!TextUtils.isEmpty(str)) {
            if (!"pushPermission".equals(str) || (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class)) == null || kVar.c() == null || serviceInstance.isSystemPushEnabled(kVar.c())) {
                return;
            }
            j(kVar);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1423212463")) {
            iSurgeon2.surgeon$dispatch("1423212463", new Object[]{this, kVar});
            return;
        }
        try {
            PopLayer.m().h().preparePopCheckRequest(kVar);
        } catch (Throwable th) {
            t30.f.h("startPopCheckRequest.preparePopCheckRequest.error", th);
        }
        if (TextUtils.isEmpty(kVar.w().popPreCheckParams)) {
            kVar.i().k = CyPrCtPickerV2ResultParams.TYPE_SKIP;
            kVar.i().f = "true";
            j(kVar);
            return;
        }
        kVar.i().K = SystemClock.elapsedRealtime();
        kVar.i().getClass();
        if (PopLayer.m().h().startPopCheckRequest(kVar, new com.aliexpress.android.globalhouyi.trigger.d(this, kVar, kVar.l()))) {
            return;
        }
        kVar.i().f = "true";
        F(kVar, "MtopCheck");
        j(kVar);
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180454144")) {
            iSurgeon.surgeon$dispatch("1180454144", new Object[]{this});
        } else {
            this.c.b(InternalTriggerController.f(), true);
            t30.f.f("%s: activity pause,stop all timer.", getClass().getSimpleName());
        }
    }

    public final void E(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509368276")) {
            iSurgeon.surgeon$dispatch("1509368276", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            k kVar = (k) arrayList.get(i);
            if (kVar != null) {
                kVar.i().c = "true";
            }
        }
    }

    public final void F(k kVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024452815")) {
            iSurgeon.surgeon$dispatch("2024452815", new Object[]{this, kVar, str});
            return;
        }
        try {
            BaseConfigItem baseConfigItemW = kVar.w();
            Event eventY = kVar.y();
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            String str2 = InitSecurityBridge.BLANK_STRING;
            map.put("uuid", baseConfigItemW != null ? baseConfigItemW.uuid : InitSecurityBridge.BLANK_STRING);
            map.put("indexId", baseConfigItemW != null ? baseConfigItemW.indexID : InitSecurityBridge.BLANK_STRING);
            map.put("checkType", str);
            map.put("pageName", eventY != null ? eventY.curPage : InitSecurityBridge.BLANK_STRING);
            if (baseConfigItemW != null) {
                str2 = baseConfigItemW.bizId;
            }
            map.put("bizId", str2);
            aj1.j.e(str.concat("_Bypass"), map);
        } catch (Throwable th) {
            t30.f.h("BaseTriggerService.trackPreCheckBypass.error.", th);
        }
    }

    public final void G(String str, Event event, ArrayList<k> arrayList, ArrayList<k> arrayList2) {
        k kVar;
        int i = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113433714")) {
            iSurgeon.surgeon$dispatch("-1113433714", new Object[]{this, str, event, arrayList, arrayList2});
            return;
        }
        ArrayList<k> arrayListZ = PopLayer.m().Z(arrayList);
        ConcurrentHashMap concurrentHashMap = this.d;
        t30.f.f("tryOpenRequest requestMap:%s", concurrentHashMap);
        ArrayList<k> arrayList3 = (ArrayList) concurrentHashMap.get(str);
        ArrayList<? extends PopRequest> arrayList4 = new ArrayList<>();
        if (arrayList3 == null || arrayList3.isEmpty()) {
            boolean z = arrayListZ == null || arrayListZ.isEmpty();
            ArrayList arrayList5 = z ? new ArrayList() : new ArrayList(arrayListZ);
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList5.addAll(arrayList2);
            }
            concurrentHashMap.put(str, arrayList5);
            if (z) {
                return;
            }
            arrayList4.addAll(arrayListZ);
            E(arrayList4);
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(arrayList4));
                return;
            } else {
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(arrayList4);
                return;
            }
        }
        boolean z2 = event != null && event.source == 2;
        t30.f.f("tryOpenRequest.event.source:{%s}.", event != null ? Integer.valueOf(event.source) : "null");
        ArrayList arrayList6 = new ArrayList();
        if (z2) {
            for (k kVar2 : arrayList3) {
                if (kVar2 != null && kVar2.o() && kVar2.l() == PopRequest.Status.SHOWING) {
                    arrayList4.add(kVar2);
                    arrayList6.add(kVar2);
                    t30.f.f("tryOpenRequest.add origin embed hanging request{%s}", k.E(kVar2));
                }
            }
        }
        if (arrayListZ != null) {
            int i2 = 0;
            while (i2 < arrayListZ.size()) {
                k kVar3 = arrayListZ.get(i2);
                if (z2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1317071454")) {
                        Object[] objArr = new Object[i];
                        objArr[0] = this;
                        objArr[1] = arrayList3;
                        objArr[2] = kVar3;
                        kVar = (k) iSurgeon2.surgeon$dispatch("-1317071454", objArr);
                    } else if (arrayList3.isEmpty() || kVar3 == null) {
                        kVar = null;
                    } else {
                        Iterator it = arrayList3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                k kVar4 = (k) it.next();
                                BaseConfigItem baseConfigItemW = kVar4.w();
                                if (TextUtils.isEmpty(baseConfigItemW.indexID)) {
                                    if (baseConfigItemW.uuid.equals(kVar3.w().uuid)) {
                                        kVar = kVar4;
                                    }
                                } else if (baseConfigItemW.indexID.equals(kVar3.w().indexID)) {
                                    kVar = kVar4;
                                }
                            } else {
                                kVar = null;
                            }
                        }
                    }
                    t30.f.f("tryOpenRequest.isPopRequestContains:{%s}.uuid{%s}", Boolean.valueOf(kVar != null), k.E(kVar));
                    if (kVar == null) {
                        arrayList4.add(kVar3);
                        arrayList3.add(kVar3);
                        t30.f.f("tryOpenRequest.add pageSwitchType request{%s}", k.E(kVar3));
                    }
                } else {
                    arrayList4.add(kVar3);
                    arrayList3.add(kVar3);
                    t30.f.f("tryOpenRequest.add otherType request{%s}", k.E(kVar3));
                }
                i2++;
                i = 3;
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            arrayList3.addAll(arrayList2);
        }
        E(arrayList4);
        if (arrayList4.isEmpty()) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new b(arrayList4));
        } else {
            com.aliexpress.android.globalhouyi.layermanager.d.f().m(arrayList4);
        }
    }

    public final void H(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020595640")) {
            iSurgeon.surgeon$dispatch("-2020595640", new Object[]{this, Boolean.FALSE, InitSecurityBridge.BLANK_STRING, context});
        } else {
            this.b.x(context);
        }
    }

    public final void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184606148")) {
            iSurgeon.surgeon$dispatch("-184606148", new Object[]{this});
            return;
        }
        h(InternalTriggerController.f(), InternalTriggerController.e(), false, false, true);
        if (PopLayer.m().x() == InternalTriggerController.k()) {
            List<Event> listB = this.a.b();
            if (listB.isEmpty()) {
                return;
            }
            for (Event event : listB) {
                if (event.source == 2) {
                    g(event, "updateWhenConfigChanged");
                }
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.c
    public final void a(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374495883")) {
            iSurgeon.surgeon$dispatch("1374495883", new Object[]{this, popRequest});
            return;
        }
        if (popRequest instanceof k) {
            try {
                OnePopModule onePopModuleI = popRequest.i();
                if (PopLayer.m().h().cancelCrowdPopCheckRequest(popRequest) && !onePopModuleI.f.equals("true") && !onePopModuleI.g.equals("true") && !onePopModuleI.h.equals("true")) {
                    onePopModuleI.o = (SystemClock.elapsedRealtime() - onePopModuleI.J) + InitSecurityBridge.BLANK_STRING;
                    onePopModuleI.B = OnePopModule.OnePopLoseReasonCode.CrowdPreCheckCancel;
                    l30.c.d((k) popRequest);
                }
                if (PopLayer.m().h().cancelPopCheckRequest(popRequest) && !onePopModuleI.g.equals("true") && !onePopModuleI.h.equals("true")) {
                    onePopModuleI.p = (SystemClock.elapsedRealtime() - onePopModuleI.K) + InitSecurityBridge.BLANK_STRING;
                    onePopModuleI.B = OnePopModule.OnePopLoseReasonCode.MtopPreCheckCancel;
                    l30.c.d((k) popRequest);
                }
                if (onePopModuleI.g.equals("false") && onePopModuleI.f.equals("true") && onePopModuleI.I > 0) {
                    onePopModuleI.n = (SystemClock.elapsedRealtime() - onePopModuleI.I) + InitSecurityBridge.BLANK_STRING;
                }
            } catch (Throwable th) {
                t30.f.h("onRemoved.error.", th);
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.b
    public final void b(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608197232")) {
            iSurgeon.surgeon$dispatch("608197232", new Object[]{this, popRequest});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.b
    public final void c(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863729844")) {
            iSurgeon.surgeon$dispatch("-1863729844", new Object[]{this, popRequest});
            return;
        }
        try {
            PopLayer.m().h().cancelCrowdPopCheckRequest(popRequest);
            PopLayer.m().h().cancelPopCheckRequest(popRequest);
        } catch (Throwable th) {
            t30.f.h("onForceRemoved.error.", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.b
    public final void d(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744613960")) {
            iSurgeon.surgeon$dispatch("1744613960", new Object[]{this, popRequest});
            return;
        }
        try {
            if (e30.c.g().isConstraintMocking()) {
                e30.c.g().b(popRequest.e(), ((k) popRequest).w().indexID);
                if (e30.c.g().isConstraintMockingDone()) {
                    PopLayer.m().h().doneConstraintMockRequest();
                    e30.c.g().clearMockCheckInfo();
                }
            }
        } catch (Throwable th) {
            t30.f.h("onRecovered.check.isConstraintMocking.error.{uuid:" + k.E(popRequest) + "}", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.b
    public final void e(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-243521496")) {
            iSurgeon.surgeon$dispatch("-243521496", new Object[]{this, popRequest});
            return;
        }
        if (popRequest instanceof k) {
            try {
                if (e30.c.g().isConstraintMocking() && !e30.c.g().isConstraintMockingForceCheck()) {
                    e30.c.g().b(popRequest.e(), ((k) popRequest).w().indexID);
                    if (e30.c.g().isConstraintMockingDone()) {
                        PopLayer.m().h().doneConstraintMockRequest();
                        e30.c.g().clearMockCheckInfo();
                    }
                }
            } catch (Throwable th) {
                t30.f.h("onReady.check.isConstraintMocking.error.{uuid:" + k.E(popRequest) + "}", th);
            }
            try {
                popRequest.i().d = "true";
                popRequest.i().B = null;
                if (popRequest.i().H == 0) {
                    popRequest.i().l = "0";
                }
            } catch (Throwable th2) {
                t30.f.h("BaseTriggerService.onReady.track.error.", th2);
            }
            final k kVar = (k) popRequest;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-150479462")) {
                iSurgeon2.surgeon$dispatch("-150479462", new Object[]{this, kVar});
                return;
            }
            try {
                PopLayer.m().h().prepareCrowdPopCheckRequest(kVar);
            } catch (Throwable th3) {
                t30.f.h("startPopCheckRequest.prepareCrowdPopCheckRequest.error", th3);
            }
            if (TextUtils.isEmpty(kVar.w().localCrowd)) {
                kVar.i().j = CyPrCtPickerV2ResultParams.TYPE_SKIP;
                kVar.i().e = "true";
                C(kVar);
                return;
            }
            kVar.i().J = SystemClock.elapsedRealtime();
            final PopRequest.Status statusL = kVar.l();
            if (PopLayer.m().h().startCrowdPopCheckRequest(kVar, new ICrowdCheckRequestListener() { // from class: com.aliexpress.android.globalhouyi.trigger.c
                @Override // com.aliexpress.android.globalhouyi.norm.ICrowdCheckRequestListener
                public final void onFinished(boolean z, final OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode, final String str, final String str2, final Map map) {
                    final boolean z2;
                    final k kVar2 = kVar;
                    final h hVar = this.a;
                    hVar.getClass();
                    try {
                        t30.f.f("startCrowdPopCheckRequest.FaceAdapter.startCrowdPopCheckRequest.onFinished.shouldPop=%s uuid=%s", Boolean.valueOf(z), k.E(kVar2));
                        if (!z) {
                            kVar2.i().B = onePopLoseReasonCode;
                            kVar2.i().C = str;
                            kVar2.i().D = str2;
                        }
                        if ((!z || kVar2.l() == statusL) && kVar2.f().equals(InternalTriggerController.f())) {
                            z2 = z;
                        } else {
                            t30.f.f("startPopCheckRequest.FaceAdapter.sendUserCheckRequest.onFinished.keyCode check failed!!shouldPop=%s uuid=%s", Boolean.valueOf(z), k.E(kVar2));
                            kVar2.i().B = OnePopModule.OnePopLoseReasonCode.CrowdPreCheckFail;
                            kVar2.i().C = "switchPage";
                            kVar2.i().D = null;
                            z2 = false;
                        }
                        Runnable runnable = new Runnable() { // from class: com.aliexpress.android.globalhouyi.trigger.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                k kVar3 = kVar2;
                                Map<String, Object> map2 = map;
                                OnePopModule.OnePopLoseReasonCode onePopLoseReasonCode2 = onePopLoseReasonCode;
                                String str3 = str;
                                String str4 = str2;
                                h hVar2 = hVar;
                                hVar2.getClass();
                                try {
                                    t30.f.f("startCrowdPopCheckRequest.FaceAdapter.startCrowdPopCheckRequest.handler.UiThread.", new Object[0]);
                                    kVar3.i().o = (SystemClock.elapsedRealtime() - kVar3.i().J) + InitSecurityBridge.BLANK_STRING;
                                    kVar3.q(map2);
                                    if (z2) {
                                        kVar3.i().e = "true";
                                        hVar2.C(kVar3);
                                        return;
                                    }
                                    kVar3.i().e = "false";
                                    kVar3.i().B = onePopLoseReasonCode2;
                                    kVar3.i().C = str3;
                                    kVar3.i().D = str4;
                                    if (onePopLoseReasonCode2 == OnePopModule.OnePopLoseReasonCode.CrowdPreCheckNoPop) {
                                        l30.c.d(kVar3);
                                    }
                                    if (onePopLoseReasonCode2 == OnePopModule.OnePopLoseReasonCode.CrowdPreCheckFail) {
                                        l30.c.d(kVar3);
                                        l30.c.e(kVar3);
                                    }
                                    hVar2.z(kVar3);
                                } catch (Throwable th4) {
                                    t30.f.h("startCrowdPopCheckRequest.onFinished.postMainThread.run.error", th4);
                                }
                            }
                        };
                        if (Looper.getMainLooper() != Looper.myLooper()) {
                            hVar.e.post(runnable);
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th4) {
                        t30.f.h("startCrowdPopCheckRequest.onFinished.error", th4);
                    }
                }
            })) {
                return;
            }
            kVar.i().e = "true";
            F(kVar, "CrowdCheck");
            C(kVar);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest.c
    public final void f(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807953949")) {
            iSurgeon.surgeon$dispatch("-807953949", new Object[]{this, popRequest});
            return;
        }
        try {
            popRequest.i().B = OnePopModule.OnePopLoseReasonCode.LMLifeCycleEnqueue;
            popRequest.i().H = SystemClock.elapsedRealtime();
            t30.f.g("pageLifeCycle", k.E(popRequest), "onReady.enqueue. In Layer:{%s}", popRequest.h());
            HashMap map = new HashMap();
            map.put("pageOpenEvent", "onReady.enqueue");
            map.put("uuid", k.E(popRequest));
            l30.e.a().c("pageLifeCycle", InternalTriggerController.g(), k.v(popRequest), map);
        } catch (Throwable th) {
            t30.f.h("BaseTriggerService.onEnqueue.error.", th);
        }
    }

    public abstract void g(Event event, String str);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(String str, String str2, boolean z, boolean z2, boolean z3) {
        ArrayList<k> arrayListM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273820446")) {
            iSurgeon.surgeon$dispatch("273820446", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.d;
        if (z) {
            if (TextUtils.isEmpty(str2)) {
                return;
            } else {
                arrayListM = m(str2);
            }
        } else if (TextUtils.isEmpty(str)) {
            return;
        } else {
            arrayListM = (ArrayList) concurrentHashMap.get(str);
        }
        if (arrayListM == null || arrayListM.isEmpty()) {
            return;
        }
        ArrayList<k> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (k kVar : arrayListM) {
            if (PopRequest.Status.SHOWING == kVar.l()) {
                if (!z3) {
                    if (!kVar.o() || z2) {
                        arrayList.add(kVar);
                        t30.f.f("[%s].remove {%s}. - remove showing but unEmbed . ", str, kVar.toString());
                    } else {
                        arrayList2.add(kVar);
                        t30.f.f("[%s].hangEmbed {%s}. - hang embed showing. ", str, kVar.toString());
                    }
                }
            } else if (z3 && kVar.p()) {
                t30.f.f("[%s].isUpdate and request.getStatus == PopRequest.Status.REMOVED. request=[%s]", str, kVar.toString());
            } else {
                arrayList.add(kVar);
                t30.f.f("[%s].[remove {%s}. - waitting and ready . ", str, kVar.toString());
            }
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((k) it.next()).i().B = OnePopModule.OnePopLoseReasonCode.OnViewPageSwitchClose;
            }
            handler.post(new c(arrayList2));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (k kVar2 : arrayList) {
            if (!z && !z3 && InternalTriggerController.l(str)) {
                PopLayer.m().H(str, str2, kVar2);
            }
            if (kVar2.i().B == null) {
                kVar2.i().B = OnePopModule.OnePopLoseReasonCode.OnViewPageSwitchClose;
            }
        }
        handler.post(new d(arrayList));
        for (k kVar3 : arrayList) {
            l30.c.d(kVar3);
            k(kVar3);
        }
        arrayListM.removeAll(arrayList);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-948823156")) {
            iSurgeon2.surgeon$dispatch("-948823156", new Object[]{this, str2, arrayList});
            return;
        }
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                for (String str3 : concurrentHashMap.keySet()) {
                    List list = (List) concurrentHashMap.get(str3);
                    if (list != null) {
                        list.removeAll(arrayList);
                    }
                    if (list != null && list.isEmpty()) {
                        concurrentHashMap.remove(str3);
                    }
                }
            } else {
                for (String str4 : concurrentHashMap.keySet()) {
                    List list2 = (List) concurrentHashMap.get(str4);
                    if (str4.equals(str2)) {
                        if (list2 != null) {
                            list2.removeAll(arrayList);
                        }
                    } else if (str4.startsWith(str2) && InternalTriggerController.l(str4) && list2 != null) {
                        list2.removeAll(arrayList);
                    }
                    if (list2 != null && list2.isEmpty()) {
                        concurrentHashMap.remove(str4);
                    }
                }
            }
            t30.f.f("removeRequestsByActivity requestMap:%s", concurrentHashMap);
        } catch (Throwable th) {
            t30.f.h("removeRequestsByActivity.error.", th);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251897566")) {
            iSurgeon.surgeon$dispatch("251897566", new Object[]{this});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.d;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            com.aliexpress.android.globalhouyi.layermanager.d.f().j(new ArrayList<>((ArrayList) concurrentHashMap.get((String) it.next())));
        }
        concurrentHashMap.clear();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(PopRequest popRequest) {
        final PopLayerBaseView popLayerBaseViewA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170401680")) {
            iSurgeon.surgeon$dispatch("170401680", new Object[]{this, popRequest});
            return;
        }
        if (popRequest instanceof k) {
            final k kVar = (k) popRequest;
            final Activity activityC = popRequest.c();
            if (kVar.g() == null) {
                popLayerBaseViewA = z20.a.c().a(activityC, kVar.w().type);
                if (popLayerBaseViewA == null) {
                    t30.f.f("createLayerAndAddRequest fail.Create layer Fail.", new Object[0]);
                    boolean z = activityC == null;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2049730654")) {
                        iSurgeon2.surgeon$dispatch("2049730654", new Object[]{this, kVar, Boolean.valueOf(z)});
                    } else {
                        try {
                            BaseConfigItem baseConfigItemW = kVar.w();
                            Event eventY = kVar.y();
                            HashMap map = new HashMap();
                            map.put("popTrackTag", "true");
                            String str = InitSecurityBridge.BLANK_STRING;
                            map.put("uuid", baseConfigItemW != null ? baseConfigItemW.uuid : InitSecurityBridge.BLANK_STRING);
                            map.put("indexId", baseConfigItemW != null ? baseConfigItemW.indexID : InitSecurityBridge.BLANK_STRING);
                            map.put("layerType", baseConfigItemW != null ? baseConfigItemW.type : InitSecurityBridge.BLANK_STRING);
                            map.put("activityIsNull", String.valueOf(z));
                            if (eventY != null) {
                                str = eventY.curPage;
                            }
                            map.put("pageName", str);
                            aj1.j.e("ViewCreate_Failed", map);
                        } catch (Throwable th) {
                            t30.f.h("BaseTriggerService.trackViewCreateFailed.error.", th);
                        }
                    }
                    popRequest.i().B = OnePopModule.OnePopLoseReasonCode.OnViewErrorClose;
                    popRequest.i().C = "initError";
                    z(popRequest);
                    t30.f.f("createLayerAndAddRequest fail.Removed.", new Object[0]);
                    return;
                }
                kVar.r(popLayerBaseViewA);
                popLayerBaseViewA.setPopRequest(kVar);
            } else {
                popLayerBaseViewA = (PopLayerBaseView) kVar.g();
            }
            if (kVar.w().viewLoadDelayTime <= 0) {
                l(kVar, activityC, popLayerBaseViewA);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.aliexpress.android.globalhouyi.trigger.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.l(kVar, activityC, popLayerBaseViewA);
                    }
                }, kVar.w().viewLoadDelayTime * SecExceptionCode.SEC_ERROR_ATLAS_ENC);
                kVar.i().I = SystemClock.elapsedRealtime();
            }
        }
    }

    public final void k(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484676243")) {
            iSurgeon.surgeon$dispatch("-484676243", new Object[]{this, popRequest});
        } else {
            if (popRequest == null || popRequest.g() == null || !(popRequest.g() instanceof PopLayerBaseView)) {
                return;
            }
            ((PopLayerBaseView) popRequest.g()).destroyView();
        }
    }

    public final void l(k kVar, Activity activity, PopLayerBaseView popLayerBaseView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355546550")) {
            iSurgeon.surgeon$dispatch("1355546550", new Object[]{this, kVar, activity, popLayerBaseView});
            return;
        }
        OnePopModule onePopModuleI = kVar.i();
        if (onePopModuleI.I > 0) {
            onePopModuleI.n = a50.a.d(new StringBuilder(), SystemClock.elapsedRealtime() - onePopModuleI.I, InitSecurityBridge.BLANK_STRING);
        }
        try {
            popLayerBaseView.init(activity, kVar);
        } catch (Throwable th) {
            t30.f.h("PopLayerView init fail.", th);
        }
        com.aliexpress.android.globalhouyi.layermanager.d.f().a(kVar);
        try {
            popLayerBaseView.onViewAdded(activity);
        } catch (Throwable th2) {
            t30.f.h("PopLayerView onViewAdded fail.", th2);
        }
        try {
            PopLayer.m().K(kVar.e(), activity, kVar.g());
        } catch (Throwable th3) {
            t30.f.h("PopLayerView onLayerPopped notify fail.", th3);
        }
        if (t30.e.a(kVar.w())) {
            ((PopLayerBaseView) kVar.g()).displayMe();
        }
    }

    public final ArrayList<k> m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054971054")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("2054971054", new Object[]{this, str});
        }
        ArrayList<k> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap concurrentHashMap = this.d;
            for (String str2 : concurrentHashMap.keySet()) {
                if (str2.equals(str)) {
                    arrayList.addAll((Collection) concurrentHashMap.get(str2));
                } else if (str2.startsWith(str) && InternalTriggerController.l(str2)) {
                    arrayList.addAll((Collection) concurrentHashMap.get(str2));
                }
            }
        }
        return arrayList;
    }

    public final com.aliexpress.android.globalhouyi.trigger.b n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1339543828") ? (com.aliexpress.android.globalhouyi.trigger.b) iSurgeon.surgeon$dispatch("-1339543828", new Object[]{this}) : this.b;
    }

    public final List<BaseConfigItem> o(Event event) {
        List<k> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177720370")) {
            return (List) iSurgeon.surgeon$dispatch("-177720370", new Object[]{this, event});
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (event.source == 2 && (list = (List) this.d.get(event.attachKeyCode)) != null) {
                for (k kVar : list) {
                    arrayList.add(kVar.w());
                    t30.f.a("getPageSwitchOriginRequestConfigs.add origin config{%s}", k.E(kVar));
                }
            }
        } catch (Throwable th) {
            t30.f.h("getPageSwitchOriginRequestConfigs.fail.", th);
        }
        return arrayList;
    }

    public final long p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816049194")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1816049194", new Object[]{this})).longValue();
        }
        long createTimeStamp = 0;
        for (Event event : this.a.b()) {
            if (event.source == 2) {
                createTimeStamp = event.getCreateTimeStamp();
            }
        }
        return createTimeStamp;
    }

    public final boolean q(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992047116")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-992047116", new Object[]{this, event})).booleanValue();
        }
        if (event != null && !TextUtils.isEmpty(event.originUri) && Event.b.a(event.source) && event.originUri.contains("__popPageUris") && event.originUri.contains("__popEndTime")) {
            try {
                Uri uri = Uri.parse(event.originUri);
                String queryParameter = uri.getQueryParameter("__popPageUris");
                String queryParameter2 = uri.getQueryParameter("__popPageParamContains");
                String queryParameter3 = uri.getQueryParameter("__popEndTime");
                if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter3)) {
                    try {
                        long j = Long.parseLong(queryParameter3) * 1000;
                        if (PopLayer.m().f() > j) {
                            return true;
                        }
                        try {
                            String[] strArrSplit = URLDecoder.decode(queryParameter, "utf-8").split(",");
                            if (strArrSplit.length != 0) {
                                for (String str : strArrSplit) {
                                    if (!str.equals(event.curPage) || !CommonConfigRule.c(null, event.curPageUrl, queryParameter2)) {
                                    }
                                }
                                this.a.d(new FutureEvent(event.originUri, event.param, strArrSplit, queryParameter2, j));
                                return true;
                            }
                        } catch (Throwable th) {
                            t30.f.f("isEventShouldHanging.decode uri failed.", new Object[0]);
                            t30.j.b("handleEventHanging_decode_error", th);
                            return false;
                        }
                    } catch (Throwable th2) {
                        t30.f.f("isEventShouldHanging.parse popEndTime failed.", new Object[0]);
                        t30.j.b("handleEventHanging_parseLong_error", th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                t30.f.h("isEventShouldHanging.parseUri.error.", th3);
            }
        }
        return false;
    }

    public final void r(Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037598376")) {
            iSurgeon.surgeon$dispatch("2037598376", new Object[]{this, set});
        } else {
            this.b.k(set);
        }
    }

    public abstract void s();

    public final void t(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350472099")) {
            iSurgeon.surgeon$dispatch("350472099", new Object[]{this, activity});
            return;
        }
        ArrayList<k> arrayListM = m(InternalTriggerController.c(activity));
        if (arrayListM == null || arrayListM.isEmpty()) {
            return;
        }
        for (k kVar : arrayListM) {
            if (kVar != null) {
                try {
                    if (kVar.l() == PopRequest.Status.SHOWING && kVar.g() != null && (kVar.g() instanceof PopLayerBaseView)) {
                        ((PopLayerBaseView) kVar.g()).onActivityPaused(activity.isFinishing());
                    }
                } catch (Throwable th) {
                    t30.f.h("notifyShowingViewsOnActivityPaused error", th);
                }
            }
        }
    }

    public final void u(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886198854")) {
            iSurgeon.surgeon$dispatch("1886198854", new Object[]{this, activity});
            return;
        }
        ArrayList<k> arrayListM = m(InternalTriggerController.c(activity));
        if (arrayListM == null || arrayListM.isEmpty()) {
            return;
        }
        for (k kVar : arrayListM) {
            if (kVar != null) {
                try {
                    if (kVar.l() == PopRequest.Status.SHOWING && kVar.g() != null && (kVar.g() instanceof PopLayerBaseView)) {
                        ((PopLayerBaseView) kVar.g()).onActivityResumed();
                    }
                } catch (Throwable th) {
                    t30.f.h("notifyShowingViewsOnActivityResumed error", th);
                }
            }
        }
    }

    public void v(String str, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612695525")) {
            iSurgeon.surgeon$dispatch("1612695525", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
    }

    public void w(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495807972")) {
            iSurgeon.surgeon$dispatch("-495807972", new Object[]{this, activity, str});
        }
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767632403")) {
            iSurgeon.surgeon$dispatch("-767632403", new Object[]{this});
            return;
        }
        t30.f.f("%s: restart current page switch event.", getClass().getSimpleName());
        for (Event event : this.a.b()) {
            if (event.source == 2) {
                A(event);
            }
        }
    }

    public final void y() {
        s30.b bVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416749558")) {
            iSurgeon.surgeon$dispatch("-416749558", new Object[]{this});
            return;
        }
        try {
            for (FutureEvent futureEvent : bVar.c()) {
                if (futureEvent != null) {
                    if (PopLayer.m().f() <= futureEvent.getPopEndTimeStamp()) {
                        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
                        for (String str : futureEvent.getPopPageUris()) {
                            if (!TextUtils.isEmpty(str) && str.equals(InternalTriggerController.g()) && CommonConfigRule.c(null, futureEvent.getParam(), futureEvent.getPopPageParamContains())) {
                                intent.removeExtra("event");
                                intent.removeExtra("param");
                                intent.removeExtra("triggetSrouce");
                                intent.putExtra("event", futureEvent.getUri());
                                intent.putExtra("param", futureEvent.getParam());
                                intent.putExtra("triggetSrouce", "reTrigger");
                                l2.a.b(PopLayer.m().c()).d(intent);
                                bVar.e(futureEvent);
                                break;
                            }
                        }
                    } else {
                        bVar.e(futureEvent);
                    }
                }
            }
        } catch (Throwable th) {
            t30.f.f("reTriggerFutureBroadcastEvent.error.", new Object[0]);
            t30.j.b("reTriggerFutureBroadcastEvent_error", th);
        }
    }

    public final void z(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531160479")) {
            iSurgeon.surgeon$dispatch("-1531160479", new Object[]{this, popRequest});
            return;
        }
        com.aliexpress.android.globalhouyi.layermanager.d.f().i(popRequest);
        k(popRequest);
        popRequest.r(null);
    }
}
