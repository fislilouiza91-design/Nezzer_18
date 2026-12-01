package com.aliexpress.android.globalhouyi.layermanager;

import android.app.Activity;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.exception.PoplayerException;
import com.aliexpress.android.globalhouyi.layermanager.config.BizConfig;
import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;
import com.aliexpress.android.globalhouyi.layermanager.view.PopLayerViewContainer;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyiadapter.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static d h;
    public final com.aliexpress.android.globalhouyi.layermanager.config.a a;
    public final t b;
    public BizConfig c;
    public final ArrayList<PopRequest> d;
    public final HashMap e;
    public final a f = new a();
    public final b g = new b();

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final Map<String, i30.a> a(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "377181983")) {
                return (Map) iSurgeon.surgeon$dispatch("377181983", new Object[]{this, activity});
            }
            if (activity == null) {
                return null;
            }
            String strC = InternalTriggerController.c(activity);
            d dVar = d.this;
            if (dVar.e.containsKey(strC)) {
                return (Map) dVar.e.get(strC);
            }
            HashMap map = new HashMap();
            dVar.e.put(strC, map);
            return map;
        }

        public final i30.a b(PopRequest popRequest) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "336581565")) {
                return (i30.a) iSurgeon.surgeon$dispatch("336581565", new Object[]{this, popRequest});
            }
            Activity activityC = popRequest.c();
            if (popRequest.e() != 2 || activityC == null) {
                return null;
            }
            return d.this.f.d(activityC, popRequest.f());
        }

        public final PopLayerViewContainer c(Activity activity) {
            PopLayerViewContainer popLayerViewContainer;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1098165186")) {
                return (PopLayerViewContainer) iSurgeon.surgeon$dispatch("1098165186", new Object[]{this, activity});
            }
            a aVar = d.this.f;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1797369264")) {
                popLayerViewContainer = (PopLayerViewContainer) iSurgeon2.surgeon$dispatch("1797369264", new Object[]{aVar, activity});
            } else {
                popLayerViewContainer = (PopLayerViewContainer) (k.m(activity) ? activity.getParent() : activity).getWindow().findViewById(2131363691);
            }
            if (popLayerViewContainer != null) {
                return popLayerViewContainer;
            }
            if (k.m(activity)) {
                activity = activity.getParent();
            }
            PopLayerViewContainer popLayerViewContainer2 = new PopLayerViewContainer(activity);
            popLayerViewContainer2.setId(2131363691);
            popLayerViewContainer2.setVisibility(0);
            (k.m(activity) ? activity.getParent().getWindow() : activity.getWindow()).addContentView(popLayerViewContainer2, new LinearLayout.LayoutParams(-1, -1));
            popLayerViewContainer2.bringToFront();
            return popLayerViewContainer2;
        }

        public final e d(Activity activity, String str) {
            i30.a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1783654479")) {
                return (e) iSurgeon.surgeon$dispatch("-1783654479", new Object[]{this, activity, str});
            }
            if (TextUtils.isEmpty(str) || (aVar = d.this.f.a(activity).get(e(str))) == null) {
                return null;
            }
            return (e) aVar;
        }

        public final String e(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-353519676") ? (String) iSurgeon.surgeon$dispatch("-353519676", new Object[]{this, str}) : android.taobao.windvane.jsbridge.api.d.b(str, "_pagecvm");
        }
    }

    public class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(Activity activity, e eVar, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2110945775")) {
                iSurgeon.surgeon$dispatch("-2110945775", new Object[]{this, activity, eVar, str});
                return;
            }
            Map<String, i30.a> mapA = d.this.f.a(activity);
            if (mapA != null) {
                mapA.put(str, eVar);
            }
        }
    }

    public d(t tVar) {
        this.b = tVar;
        com.aliexpress.android.globalhouyi.layermanager.config.a aVar = new com.aliexpress.android.globalhouyi.layermanager.config.a();
        aVar.d = false;
        aVar.b = tVar;
        this.a = aVar;
        this.d = new ArrayList<>();
        this.e = new HashMap();
    }

    public static d f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181510231") ? (d) iSurgeon.surgeon$dispatch("1181510231", new Object[0]) : h;
    }

    public final void a(com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658803923")) {
            iSurgeon.surgeon$dispatch("658803923", new Object[]{this, kVar});
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new PoplayerException("Please execute on UI Thread.");
        }
        if (kVar.l() != PopRequest.Status.READY) {
            f.f("LayerManager.viewReadyNotify=> add but status != READY.", new Object[0]);
            return;
        }
        if (!(kVar.j() instanceof com.aliexpress.android.globalhouyi.layermanager.b)) {
            f.f("LayerManager.viewReadyNotify=> add but popParam not InnerPopParam", new Object[0]);
            return;
        }
        if (kVar.g() == null) {
            f.f("LayerManager.viewReadyNotify=>layer is empty.", new Object[0]);
            return;
        }
        i30.a aVarB = this.f.b(kVar);
        if (aVarB == null) {
            f.f("LayerManager.viewReadyNotify=>findCanvasViewModel cvm is null.", new Object[0]);
        } else {
            aVarB.d(kVar);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249517181")) {
            iSurgeon.surgeon$dispatch("-249517181", new Object[]{this, str});
        } else {
            this.e.remove(str);
        }
    }

    public final com.aliexpress.android.globalhouyi.layermanager.config.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-88861675") ? (com.aliexpress.android.globalhouyi.layermanager.config.a) iSurgeon.surgeon$dispatch("-88861675", new Object[]{this}) : this.a;
    }

    public final void d(ArrayList<? extends PopRequest> arrayList) {
        k30.a aVar;
        ConfigItem configItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798104542")) {
            iSurgeon.surgeon$dispatch("1798104542", new Object[]{this, arrayList});
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new PoplayerException("Please execute on UI Thread.");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-29820968")) {
            aVar = (k30.a) iSurgeon2.surgeon$dispatch("-29820968", new Object[]{this, arrayList});
        } else {
            k30.a aVar2 = new k30.a();
            for (PopRequest popRequest : arrayList) {
                if (popRequest.l() != PopRequest.Status.SHOWING) {
                    f.f("%s.tryAdjustRequests=> saveEmbed but status not in showing", "d");
                } else {
                    BizConfig bizConfig = this.c;
                    if (bizConfig == null || (configItem = bizConfig.findConfig(popRequest.h())) == null) {
                        f.f("%s.tryAdjustRequests.not find ConfigRule,use default.", "d");
                        configItem = new ConfigItem();
                    }
                    i30.a aVarB = this.f.b(popRequest);
                    if (aVarB == null) {
                        f.f("%s.tryAdjustRequests=> find canvas view model fail.", "d");
                    } else {
                        if (!(popRequest.j() instanceof com.aliexpress.android.globalhouyi.layermanager.b)) {
                            popRequest.t(new com.aliexpress.android.globalhouyi.layermanager.b(popRequest.j(), configItem));
                        }
                        aVar2.c(aVarB, popRequest);
                    }
                }
            }
            aVar = aVar2;
        }
        for (i30.a aVar3 : aVar.b().keySet()) {
            aVar3.e(aVar.a(aVar3));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518770457")) {
            iSurgeon.surgeon$dispatch("-1518770457", new Object[]{this});
            return;
        }
        if (h == null) {
            h = this;
        }
        t tVar = this.b;
        tVar.c(this);
        tVar.a(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-682206548")) {
            iSurgeon2.surgeon$dispatch("-682206548", new Object[]{this});
        } else {
            this.a.d();
        }
    }

    public final int g(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130869330")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-130869330", new Object[]{this, popRequest})).intValue();
        }
        i30.a aVarB = this.f.b(popRequest);
        if (aVarB != null) {
            return aVarB.a(popRequest);
        }
        f.f("LayerManager.notifyDisplay=>findCanvasViewModel cvm is null.", new Object[0]);
        return -1;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314877516")) {
            iSurgeon.surgeon$dispatch("1314877516", new Object[]{this});
        }
    }

    public final void i(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233933140")) {
            iSurgeon.surgeon$dispatch("1233933140", new Object[]{this, popRequest});
        } else {
            if (popRequest == null) {
                return;
            }
            ArrayList<? extends PopRequest> arrayList = new ArrayList<>();
            arrayList.add(popRequest);
            j(arrayList);
        }
    }

    public final void j(ArrayList<? extends PopRequest> arrayList) {
        k30.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866510569")) {
            iSurgeon.surgeon$dispatch("-866510569", new Object[]{this, arrayList});
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new PoplayerException("Please execute on UI Thread.");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-331107955")) {
            aVar = (k30.a) iSurgeon2.surgeon$dispatch("-331107955", new Object[]{this, arrayList});
        } else {
            k30.a aVar2 = new k30.a();
            for (PopRequest popRequest : arrayList) {
                ArrayList<PopRequest> arrayList2 = this.d;
                if (!arrayList2.isEmpty() && arrayList2.contains(popRequest)) {
                    arrayList2.remove(popRequest);
                } else if (popRequest.p()) {
                    f.f("LayerManager.removeAdjustRequests=> but status = remove.uuid=%s", com.aliexpress.android.globalhouyi.trigger.k.E(popRequest));
                } else if (popRequest.j() == null || !(popRequest.j() instanceof com.aliexpress.android.globalhouyi.layermanager.b)) {
                    f.f("LayerManager.removeAdjustRequests=> but popParam is empty or but InnerPopParam.uuid=%s", com.aliexpress.android.globalhouyi.trigger.k.E(popRequest));
                } else {
                    i30.a aVarB = this.f.b(popRequest);
                    if (aVarB == null) {
                        f.f("LayerManager.removeAdjustRequests=> find canvas view model fail.uuid=%s", com.aliexpress.android.globalhouyi.trigger.k.E(popRequest));
                    } else {
                        aVar2.c(aVarB, popRequest);
                    }
                }
            }
            aVar = aVar2;
        }
        for (i30.a aVar3 : aVar.b().keySet()) {
            aVar3.b(aVar.a(aVar3));
        }
    }

    public final i30.a k(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457518112")) {
            return (i30.a) iSurgeon.surgeon$dispatch("457518112", new Object[]{this, activity, str});
        }
        a aVar = this.f;
        e eVarD = aVar.d(activity, str);
        f.f("%s.resetActivityViewModels: find pageVM : %s.", "d", Boolean.valueOf(eVarD != null));
        if (eVarD == null) {
            eVarD = new e();
            eVarD.c = false;
            eVarD.d = this;
            eVarD.b = new WeakReference<>(activity);
            com.aliexpress.android.globalhouyi.layermanager.a aVar2 = new com.aliexpress.android.globalhouyi.layermanager.a();
            aVar2.a = new LayerInfoOrderList(aVar2);
            eVarD.a = aVar2;
            this.g.a(activity, eVarD, aVar.e(str));
        }
        eVarD.g(activity);
        return eVarD;
    }

    public final void l(Activity activity, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804270173")) {
            iSurgeon.surgeon$dispatch("1804270173", new Object[]{this, activity, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
            return;
        }
        try {
            if (z3 && z) {
                f.f("%s.touchActivity.is same page.", "d");
                return;
            }
            i30.a aVarK = k(activity, InternalTriggerController.f());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "918553823")) {
                iSurgeon2.surgeon$dispatch("918553823", new Object[]{this, aVarK});
            } else {
                aVarK.f();
            }
            f.f("%s.currentActivity is: %s. curUri is %s", "d", InternalTriggerController.g(), InternalTriggerController.g());
            if (z3 && z2) {
                return;
            }
            n();
        } catch (Throwable th) {
            f.h("LayerManager.touchActivity.error.", th);
        }
    }

    public final void m(ArrayList<? extends PopRequest> arrayList) throws PoplayerException {
        k30.a aVar;
        ConfigItem configItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641745028")) {
            iSurgeon.surgeon$dispatch("-1641745028", new Object[]{this, arrayList});
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new PoplayerException("Please execute on UI Thread.");
        }
        if (j30.b.a().isLMConfigUpdating()) {
            f.f("%s.tryOpen,but LayerMgr`configs not ready.Saving", "d");
            this.d.addAll(arrayList);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "450284040")) {
            aVar = (k30.a) iSurgeon2.surgeon$dispatch("450284040", new Object[]{this, arrayList});
        } else {
            k30.a aVar2 = new k30.a();
            for (PopRequest popRequest : arrayList) {
                if (popRequest.l() == PopRequest.Status.WAITING || popRequest.l() == PopRequest.Status.SHOWING) {
                    BizConfig bizConfig = this.c;
                    if (bizConfig == null || (configItem = bizConfig.findConfig(popRequest.h())) == null) {
                        f.f("%s.tryAdjustRequests.not find ConfigRule,use default.", "d");
                        configItem = new ConfigItem();
                    }
                    i30.a aVarB = this.f.b(popRequest);
                    if (aVarB == null) {
                        f.f("%s.tryAdjustRequests=> find canvas view model fail.", "d");
                    } else {
                        if (!(popRequest.j() instanceof com.aliexpress.android.globalhouyi.layermanager.b)) {
                            popRequest.t(new com.aliexpress.android.globalhouyi.layermanager.b(popRequest.j(), configItem));
                        }
                        aVar2.c(aVarB, popRequest);
                    }
                } else {
                    f.f("%s.tryAdjustRequests=> add but status not in (waiting or showing)", "d");
                }
            }
            aVar = aVar2;
        }
        for (i30.a aVar3 : aVar.b().keySet()) {
            aVar3.c(aVar.a(aVar3));
        }
    }

    public final void n() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065973127")) {
            iSurgeon.surgeon$dispatch("-1065973127", new Object[]{this});
            return;
        }
        String strG = InternalTriggerController.g();
        if (TextUtils.isEmpty(strG)) {
            f.f("%s.currentActivity is empty.updateBizConfig fail.", "d");
        } else {
            BizConfig lMBizConfig = j30.b.a().getLMBizConfig(strG);
            this.c = lMBizConfig;
            if (lMBizConfig == null) {
                obj = lMBizConfig;
                obj = "empty";
            }
            obj = lMBizConfig;
            f.f("%s.update BizConfig: %s.", "d", obj);
        }
        ArrayList<PopRequest> arrayList = this.d;
        if (arrayList.isEmpty()) {
            return;
        }
        f.f("%s.config update. deal waitting list ,size:{%s}.", "d", Integer.valueOf(arrayList.size()));
        m(arrayList);
        arrayList.clear();
    }
}
