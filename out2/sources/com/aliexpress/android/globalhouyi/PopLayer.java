package com.aliexpress.android.globalhouyi;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelper;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.d;
import com.aliexpress.android.globalhouyi.norm.ICheckValidConfigAdapter;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.norm.IFaceAdapter;
import com.aliexpress.android.globalhouyi.norm.ILogAdapter;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.norm.IPopLayerViewAdapter;
import com.aliexpress.android.globalhouyi.norm.ITriggerAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyi.trigger.o;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.AEPopLayer;
import com.aliexpress.android.globalhouyiadapter.a;
import com.aliexpress.android.globalhouyiadapter.b;
import com.aliexpress.android.globalhouyiadapter.e;
import com.aliexpress.android.globalhouyiadapter.t;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import r30.c;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopLayer<K extends BaseConfigItem> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean p = false;
    public static AEPopLayer q = null;
    public static String r = "undefined";
    public final CopyOnWriteArraySet<String> a = new CopyOnWriteArraySet<>();
    public final e b;
    public final HashMap c;
    public Application d;

    @Monitor.TargetField(name = "version")
    public String e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;

    @Monitor.TargetField
    public final t j;

    @Monitor.TargetField
    public InternalTriggerController k;
    public a l;
    public ArrayList<ILogAdapter> m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface PopupAllowedFromFragment {
        String tag() default "";
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface PopupOnlyManually {
        String tag() default "";
    }

    public PopLayer(e eVar, b bVar, t tVar) {
        HashMap map = new HashMap(3);
        this.c = map;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.m = null;
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.b = eVar;
        map.put(2, bVar);
        this.j = tVar;
        if (q == null) {
            q = (AEPopLayer) this;
        }
    }

    public static String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1257048129") ? (String) iSurgeon.surgeon$dispatch("1257048129", new Object[0]) : r;
    }

    public static PopLayer m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1053085316") ? (PopLayer) iSurgeon.surgeon$dispatch("-1053085316", new Object[0]) : q;
    }

    public static boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1608463966") ? ((Boolean) iSurgeon.surgeon$dispatch("-1608463966", new Object[0])).booleanValue() : p;
    }

    public final boolean A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355635443")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1355635443", new Object[]{this})).booleanValue();
        }
        if (x20.a.f().d() != null) {
            return x20.a.f().d().isShouldBind();
        }
        return false;
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400918822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("400918822", new Object[]{this})).booleanValue();
        }
        if (x20.a.f().d() != null) {
            return x20.a.f().d().isSubProcessShouldPop();
        }
        return false;
    }

    public boolean C(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627981980")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1627981980", new Object[]{this, activity})).booleanValue();
        }
        return true;
    }

    public boolean D(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359845202")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1359845202", new Object[]{this, baseConfigItem})).booleanValue();
        }
        return true;
    }

    public final boolean E(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854402569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("854402569", new Object[]{this, baseConfigItem})).booleanValue();
        }
        return true;
    }

    public final Pair<Boolean, String> F(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126556574") ? (Pair) iSurgeon.surgeon$dispatch("-2126556574", new Object[]{this, baseConfigItem}) : new Pair<>(Boolean.TRUE, InitSecurityBridge.BLANK_STRING);
    }

    public final void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823568534")) {
            iSurgeon.surgeon$dispatch("1823568534", new Object[]{this});
        }
    }

    public void H(String str, String str2, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159348543")) {
            iSurgeon.surgeon$dispatch("-159348543", new Object[]{this, str, str2, kVar});
        }
    }

    public void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723389430")) {
        }
    }

    public final void J(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134823198")) {
            iSurgeon.surgeon$dispatch("1134823198", new Object[]{this, activity});
        }
    }

    public final void K(int i, Activity activity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538815911")) {
            iSurgeon.surgeon$dispatch("538815911", new Object[]{this, Integer.valueOf(i), activity, view});
        } else {
            f.f("PopLayer.onPopped", new Object[0]);
        }
    }

    public void L(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14104610")) {
            iSurgeon.surgeon$dispatch("-14104610", new Object[]{this, str, str2});
        }
    }

    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547329930")) {
            iSurgeon.surgeon$dispatch("547329930", new Object[]{this, "com.alibaba.aliexpresshd.home.ui.MainActivity.HomeFragment", "poplayer", "splashHomeFloorAnim"});
        } else {
            g30.a.b.a();
        }
    }

    public final void N(ILogAdapter iLogAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319014856")) {
            iSurgeon.surgeon$dispatch("1319014856", new Object[]{this, iLogAdapter});
            return;
        }
        if (this.m == null) {
            this.m = new ArrayList<>();
        }
        if (!this.m.contains(iLogAdapter)) {
            this.m.add(iLogAdapter);
        }
        f.f("PopLayer.registerLogAdapter.", new Object[0]);
    }

    public final void O(Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369665903")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1369665903", new Object[]{this, cls})).getClass();
        } else {
            String name = cls.getName();
            f.f("PopLayer.registerManualPopPage?activityClazz=%s.return?add=%s", name, Boolean.valueOf(this.a.add(name)));
        }
    }

    @Deprecated
    public final void P(Class<? extends PopLayerBaseView> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442532804")) {
            iSurgeon.surgeon$dispatch("-1442532804", new Object[]{this, cls});
            return;
        }
        try {
            z20.a.c().e(cls);
            f.f("PopLayerAction.registerViewType success!", new Object[0]);
        } catch (Throwable th) {
            f.h("PopLayerAction.registerViewType fail!", th);
        }
    }

    public final void Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414841376")) {
            iSurgeon.surgeon$dispatch("1414841376", new Object[]{this});
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.aliexpress.android.globalhouyi.PopLayer.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.lang.Runnable
                public void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2074284183")) {
                        iSurgeon2.surgeon$dispatch("-2074284183", new Object[]{this});
                    } else {
                        PopLayer.this.a();
                    }
                }
            });
        } else {
            a();
        }
    }

    public final void R(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083033571")) {
            iSurgeon.surgeon$dispatch("-1083033571", new Object[]{this, popRequest});
        } else if (popRequest != null && popRequest.e() == 2) {
            c.L().z(popRequest);
        }
    }

    public final void S(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587475941")) {
            iSurgeon.surgeon$dispatch("-587475941", new Object[]{this, aVar});
        } else {
            this.l = aVar;
        }
    }

    public final void T(AEHouyiProcessor aEHouyiProcessor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095645637")) {
            iSurgeon.surgeon$dispatch("2095645637", new Object[]{this, aEHouyiProcessor});
        } else {
            x20.a.f().g(aEHouyiProcessor);
        }
    }

    public final void U(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935778236")) {
            iSurgeon.surgeon$dispatch("935778236", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.g) {
            f.f("PopLayer.setFatigueUsWestEnabled.ignored, current=%s, incoming=%s", Boolean.valueOf(this.f), Boolean.valueOf(z));
        } else {
            this.f = z;
            this.g = true;
        }
    }

    public final void V(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674980560")) {
            iSurgeon.surgeon$dispatch("674980560", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.i) {
            f.f("PopLayer.setRemoveOnlyOwnLayerViewEnabled.ignored, current=%s, incoming=%s", Boolean.valueOf(this.h), Boolean.valueOf(z));
        } else {
            this.h = z;
            this.i = true;
        }
    }

    public final void W(Application application, boolean z) {
        AtomicBoolean atomicBoolean = this.n;
        e eVar = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297870913")) {
            iSurgeon.surgeon$dispatch("-297870913", new Object[]{this, application, Boolean.valueOf(z)});
            return;
        }
        try {
            if (atomicBoolean.getAndSet(true)) {
                f.e("sdkLifeCycle", "PopLayer.setup.alreadySetup");
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.d = application;
            p = z;
            r = t30.k.o(application);
            y20.a.X().f();
            this.k = new InternalTriggerController(application);
            c.L();
            new d(this.j).e();
            eVar.registerNavPreprocessor(application, this);
            eVar.registerTrackViewTypes(application, this);
            IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
            boolean z2 = iModuleSwitchAdapterC != null && iModuleSwitchAdapterC.isFileHelperFixEnable();
            if (z2) {
                try {
                    if (m().x()) {
                        com.aliexpress.android.globalhouyi.info.increment.b.c().a();
                        PopMiscInfoFileHelper.m().a();
                        com.aliexpress.android.globalhouyi.info.frequency.c.r().a();
                        PopPageControlManager.m().a();
                    }
                } catch (Throwable th) {
                    f.h("PopLayer.setup.newReadAndSetup.error.", th);
                }
            }
            HashMap map = this.c;
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                IConfigAdapter iConfigAdapter = (IConfigAdapter) map.get(it.next());
                iConfigAdapter.initializeConfigContainer(application, this);
                iConfigAdapter.addConfigObserver(application, this);
            }
            try {
                this.e = c().getString(2131888039);
            } catch (Throwable th2) {
                this.e = InitSecurityBridge.BLANK_STRING;
                f.h("PopLayer.setup.version.error", th2);
            }
            try {
                I();
            } catch (Throwable th3) {
                f.h("PopLayer.setup.adapter_version.error", th3);
            }
            if (!z2) {
                try {
                    if (m().x()) {
                        com.aliexpress.android.globalhouyi.info.increment.b.c().a();
                        PopMiscInfoFileHelper.m().a();
                        com.aliexpress.android.globalhouyi.info.frequency.c.r().a();
                        PopPageControlManager.m().a();
                    }
                } catch (Throwable th4) {
                    f.h("PopLayer.setup.oldReadAndSetup.error.", th4);
                }
            }
            this.o.set(true);
            f.f("PopLayer.setup.finished, costTime: %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            eVar.onSetUpFinished();
        } catch (Throwable th5) {
            atomicBoolean.set(false);
            f.h("PopLayer.setup.fail.", th5);
        }
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127524192")) {
            iSurgeon.surgeon$dispatch("1127524192", new Object[]{this, Boolean.TRUE});
        } else {
            f.a = true;
        }
    }

    public final void Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903352927")) {
            iSurgeon.surgeon$dispatch("-903352927", new Object[]{this, Boolean.TRUE});
        } else {
            f.b = true;
        }
    }

    public final ArrayList<k> Z(ArrayList<k> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1798634416") ? (ArrayList) iSurgeon.surgeon$dispatch("1798634416", new Object[]{this, arrayList}) : arrayList;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217102197")) {
            iSurgeon.surgeon$dispatch("-1217102197", new Object[]{this});
            return;
        }
        try {
            String strE = InternalTriggerController.e();
            c.L().v(strE, strE, true, true);
            d.f().h();
            m().J(r());
        } catch (Throwable th) {
            f.h("PopLayer.release.error.", th);
        }
    }

    public final void a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293891551")) {
            iSurgeon.surgeon$dispatch("-293891551", new Object[]{this, 2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1758014037")) {
            iSurgeon2.surgeon$dispatch("-1758014037", new Object[]{this, 2, InitSecurityBridge.BLANK_STRING});
            return;
        }
        try {
            f.f("PopLayer.updateCacheConfigAsync.Domain : %s.", Domain.toString(2));
            c.L().H(this.d);
        } catch (Throwable th) {
            f.h("PopLayer.updateCacheConfigAsync.fail.", th);
        }
    }

    public final String b(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152638150")) {
            return (String) iSurgeon.surgeon$dispatch("-152638150", new Object[]{this, activity});
        }
        if (activity == null || activity.getIntent() == null) {
            return null;
        }
        return activity.getIntent().getDataString();
    }

    public final Application c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-808512473") ? (Application) iSurgeon.surgeon$dispatch("-808512473", new Object[]{this}) : this.d;
    }

    public final ICheckValidConfigAdapter d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "221233317") ? (ICheckValidConfigAdapter) iSurgeon.surgeon$dispatch("221233317", new Object[]{this}) : this.l;
    }

    public final IConfigAdapter e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "849733786") ? (IConfigAdapter) iSurgeon.surgeon$dispatch("849733786", new Object[]{this, 2}) : (IConfigAdapter) this.c.get(2);
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447263064") ? ((Long) iSurgeon.surgeon$dispatch("-447263064", new Object[]{this})).longValue() : g(true);
    }

    public final long g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980206956")) {
            return ((Long) iSurgeon.surgeon$dispatch("-980206956", new Object[]{this, Boolean.valueOf(z)})).longValue();
        }
        e eVar = this.b;
        return z ? (e30.c.g().getTimeTravelSec() * 1000) + eVar.getCurrentTimeStamp(this.d) : eVar.getCurrentTimeStamp(this.d);
    }

    public final IFaceAdapter h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1450268485") ? (IFaceAdapter) iSurgeon.surgeon$dispatch("1450268485", new Object[]{this}) : this.b;
    }

    public final Application.ActivityLifecycleCallbacks i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "470172546")) {
            return (Application.ActivityLifecycleCallbacks) iSurgeon.surgeon$dispatch("470172546", new Object[]{this});
        }
        InternalTriggerController internalTriggerController = this.k;
        if (internalTriggerController == null) {
            return null;
        }
        return internalTriggerController;
    }

    public final ArrayList<ILogAdapter> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770556427") ? (ArrayList) iSurgeon.surgeon$dispatch("1770556427", new Object[]{this}) : this.m;
    }

    public final IPopLayerViewAdapter k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117330875")) {
            return (IPopLayerViewAdapter) iSurgeon.surgeon$dispatch("-1117330875", new Object[]{this});
        }
        return null;
    }

    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459656210")) {
            return (String) iSurgeon.surgeon$dispatch("459656210", new Object[]{this});
        }
        return null;
    }

    public final ITriggerAdapter o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916812027")) {
            return (ITriggerAdapter) iSurgeon.surgeon$dispatch("916812027", new Object[]{this});
        }
        return null;
    }

    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1096821375") ? (String) iSurgeon.surgeon$dispatch("1096821375", new Object[]{this}) : this.e;
    }

    public final void q(Set set, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726234461")) {
            iSurgeon.surgeon$dispatch("-726234461", new Object[]{this, Integer.valueOf(i), set});
            return;
        }
        try {
            f.f("PopLayer.initCacheConfigIncrementalAsync.Domain: %s , configsJson: %s.", Domain.toString(i), set);
            c.L().r(set);
        } catch (Throwable th) {
            f.h("PopLayer.initCacheConfigIncrementalAsync.fail.", th);
        }
    }

    @Nullable
    public final Activity r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1910267788") ? (Activity) iSurgeon.surgeon$dispatch("-1910267788", new Object[]{this}) : this.k.h();
    }

    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2032415511") ? (String) iSurgeon.surgeon$dispatch("2032415511", new Object[]{this}) : InternalTriggerController.g();
    }

    public final void t(PopLayerBaseView popLayerBaseView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1901267")) {
            iSurgeon.surgeon$dispatch("-1901267", new Object[]{this, popLayerBaseView});
            return;
        }
        o.b(popLayerBaseView);
        Context context = popLayerBaseView.getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1570455940")) {
            iSurgeon2.surgeon$dispatch("1570455940", new Object[]{this, context, popLayerBaseView});
        } else {
            f.f("PopLayer.onDismissed", new Object[0]);
        }
    }

    public final void u(PopLayerBaseView popLayerBaseView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730935963")) {
            iSurgeon.surgeon$dispatch("-730935963", new Object[]{this, popLayerBaseView});
            return;
        }
        o.c(popLayerBaseView);
        Context context = popLayerBaseView.getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-647389620")) {
            iSurgeon2.surgeon$dispatch("-647389620", new Object[]{this, context, popLayerBaseView});
        } else {
            f.f("PopLayer.onDisplayed", new Object[0]);
        }
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1871550992") ? ((Boolean) iSurgeon.surgeon$dispatch("-1871550992", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140252769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2140252769", new Object[]{this})).booleanValue();
        }
        if (x20.a.f().d() != null) {
            return true ^ x20.a.f().d().isSubProcess();
        }
        return true;
    }

    public final boolean y(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1941922822") ? ((Boolean) iSurgeon.surgeon$dispatch("-1941922822", new Object[]{this, str})).booleanValue() : this.a.contains(str);
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2085738700") ? ((Boolean) iSurgeon.surgeon$dispatch("-2085738700", new Object[]{this})).booleanValue() : this.h;
    }
}
