package i40;

import aj1.j;
import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import c40.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.config.model.HouyiTriggerInfo;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p30.d;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static k d;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static ArrayList b = new ArrayList();

    @NotNull
    public static ArrayList c = new ArrayList();

    @NotNull
    public static final Handler e = new Handler(Looper.getMainLooper());

    public static void a(Ref.ObjectRef objectRef) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231269664")) {
            iSurgeon.surgeon$dispatch("1231269664", new Object[]{objectRef});
            return;
        }
        c cVar = a;
        cVar.d();
        BaseConfigItem data = ((HouyiTriggerInfo) objectRef.element).getData();
        i.e(data, "houyiTriggerInfo.data");
        cVar.i(data);
    }

    public static void b(c cVar, ArrayList arrayList) {
        HouyiTriggerInfo houyiTriggerInfo;
        BaseConfigItem data;
        BaseConfigItem data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581737950")) {
            iSurgeon.surgeon$dispatch("-1581737950", new Object[]{cVar, arrayList});
            return;
        }
        i.f(cVar, "this$0");
        b = arrayList.isEmpty() ? new ArrayList() : arrayList;
        d.b.b(b);
        if ("true".equals(OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "isNeedTriggerTypeOpen", "true"))) {
            c cVar2 = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "297708386")) {
                iSurgeon2.surgeon$dispatch("297708386", new Object[]{cVar2});
                return;
            }
            if (!c.isEmpty()) {
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).h();
                }
                c = new ArrayList();
            }
            if (b.isEmpty()) {
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1078694112")) {
                houyiTriggerInfo = (HouyiTriggerInfo) iSurgeon3.surgeon$dispatch("-1078694112", new Object[]{cVar2});
            } else {
                HouyiTriggerInfo houyiTriggerInfo2 = null;
                for (HouyiTriggerInfo houyiTriggerInfo3 : b) {
                    if (houyiTriggerInfo3.getAction() != null && houyiTriggerInfo3.getAction().getParams() != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long endTime = houyiTriggerInfo3.getAction().getParams().getEndTime();
                        if (jCurrentTimeMillis >= houyiTriggerInfo3.getAction().getParams().getStartTime() && jCurrentTimeMillis <= endTime && !x.c(houyiTriggerInfo3.getActivityUuid()) && (data = houyiTriggerInfo3.getData()) != null) {
                            String strG = InternalTriggerController.g();
                            if (data.uris != null) {
                                i.e(strG, "uri");
                                String[] strArr = data.uris;
                                i.e(strArr, "data.uris");
                                ISurgeon iSurgeon4 = $surgeonFlag;
                                if (!(InstrumentAPI.support(iSurgeon4, "-1995753629") ? ((Boolean) iSurgeon4.surgeon$dispatch("-1995753629", new Object[]{cVar2, strG, strArr})).booleanValue() : o.k(strG, strArr))) {
                                    i.l(data.activityUuid, "isPopMatched: uri match failed");
                                }
                            }
                            if (!cVar2.f(Integer.valueOf(data.times), data.uuid)) {
                                i.l(data.activityUuid, "isPopMatched: times match failed");
                            } else if (houyiTriggerInfo2 == null || houyiTriggerInfo2.getData() == null || data.priority > houyiTriggerInfo2.getData().priority) {
                                if (h.d()) {
                                    i.l(data.activityUuid, "isPopMatched: isManualPopShowing match failed");
                                } else if (cVar2.e(data.priority)) {
                                    houyiTriggerInfo2 = houyiTriggerInfo3;
                                }
                            }
                        }
                    }
                }
                houyiTriggerInfo = houyiTriggerInfo2;
            }
            objectRef.element = houyiTriggerInfo;
            if (houyiTriggerInfo != null && houyiTriggerInfo.getData() != null) {
                e.post(new com.aliexpress.android.aehome.modules.motion.b(objectRef, 2));
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "2078909487")) {
                iSurgeon5.surgeon$dispatch("2078909487", new Object[]{cVar2});
                return;
            }
            String str = InitSecurityBridge.BLANK_STRING;
            for (HouyiTriggerInfo houyiTriggerInfo4 : b) {
                if (houyiTriggerInfo4.getAction() != null && houyiTriggerInfo4.getAction().getParams() != null) {
                    long endTime2 = houyiTriggerInfo4.getAction().getParams().getEndTime();
                    if (endTime2 >= System.currentTimeMillis()) {
                        String activityUuid = houyiTriggerInfo4.getActivityUuid();
                        if (!x.c(activityUuid) && (data2 = houyiTriggerInfo4.getData()) != null) {
                            if (cVar2.f(Integer.valueOf(data2.times), data2.uuid)) {
                                long startTime = houyiTriggerInfo4.getAction().getParams().getStartTime();
                                b bVar = new b();
                                a aVar = new a();
                                aVar.d = startTime;
                                aVar.f = endTime2;
                                HandlerThread handlerThread = new HandlerThread(android.taobao.windvane.embed.a.c("DynamicTimerThread", activityUuid));
                                aVar.b = handlerThread;
                                handlerThread.start();
                                aVar.a = new Handler(handlerThread.getLooper());
                                aVar.e = false;
                                aVar.i = bVar;
                                aVar.g = activityUuid;
                                aVar.h = data2;
                                aVar.g();
                                c.add(aVar);
                                str = str + ',' + ((Object) houyiTriggerInfo4.getActivityUuid());
                            } else {
                                i.l(data2.activityUuid, "isPopMatched: times match failed");
                            }
                        }
                    }
                }
            }
            j.e("AEHouyiTriggerUpdate", i0.k(new Pair[]{new Pair("triggerActivity", str), new Pair("popTrackTag", "true")}));
        }
    }

    public static final boolean c(BaseConfigItem baseConfigItem, a aVar) {
        c cVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744652993")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-744652993", new Object[]{cVar, baseConfigItem, aVar})).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < aVar.d() || jCurrentTimeMillis > aVar.c()) {
            i.l(aVar.a(), "isPopMatched: time match failed");
            return false;
        }
        String strG = InternalTriggerController.g();
        i.e(strG, "uri");
        String[] strArr = baseConfigItem.uris;
        i.e(strArr, "configItem.uris");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-1995753629") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1995753629", new Object[]{cVar, strG, strArr})).booleanValue() : o.k(strG, strArr))) {
            i.l(aVar.a(), "isPopMatched: uri match failed");
            return false;
        }
        if (!cVar.f(Integer.valueOf(baseConfigItem.times), baseConfigItem.uuid)) {
            i.l(aVar.a(), "isPopMatched: times match failed");
            return false;
        }
        if (!cVar.e(baseConfigItem.priority)) {
            i.l(aVar.a(), "isPopMatched: isPriorityHigherThanShowingPop match failed ");
            return false;
        }
        if (h.d()) {
            i.l(aVar.a(), "isPopMatched: isManualPopShowing match failed");
            return false;
        }
        i.l(aVar.a(), "isPopMatched: all matched");
        return true;
    }

    public final void d() {
        BaseConfigItem baseConfigItemW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432219539")) {
            iSurgeon.surgeon$dispatch("1432219539", new Object[]{this});
            return;
        }
        try {
            synchronized (this) {
                try {
                    k kVar = d;
                    if (kVar != null) {
                        BaseConfigItem baseConfigItemW2 = kVar.w();
                        String str = null;
                        i.l(baseConfigItemW2 == null ? null : baseConfigItemW2.activityUuid, "close showing trigger pop ");
                        if (PopLayer.v()) {
                            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                            k kVar2 = d;
                            if (kVar2 != null && (baseConfigItemW = kVar2.w()) != null) {
                                str = baseConfigItemW.activityUuid;
                            }
                            ToastUtil.b(baseInitApplication, 1, i.l(str, "close showing trigger pop "));
                        }
                        PopLayer.m().R(d);
                        a.g();
                    }
                    h.i();
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            HashMap map = new HashMap();
            map.put("reason", e2.getMessage());
            map.put("popTrackTag", "true");
            j.e("closeShowingTriggerPopFailed", map);
            c40.l.a("HouyiTriggerTypePopAdapter_closeShowingTriggerPop", e2);
        }
    }

    public final boolean e(int i) {
        BaseConfigItem baseConfigItemW;
        BaseConfigItem baseConfigItemW2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809408600")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1809408600", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        synchronized (this) {
            k kVar = d;
            if (kVar != null) {
                Integer numValueOf = null;
                if ((kVar == null ? null : kVar.w()) != null) {
                    k kVar2 = d;
                    if (((kVar2 == null || (baseConfigItemW = kVar2.w()) == null) ? null : Integer.valueOf(baseConfigItemW.priority)) != null) {
                        k kVar3 = d;
                        if (kVar3 != null && (baseConfigItemW2 = kVar3.w()) != null) {
                            numValueOf = Integer.valueOf(baseConfigItemW2.priority);
                        }
                        if (numValueOf != null && i <= numValueOf.intValue()) {
                            z = false;
                        }
                        return z;
                    }
                }
            }
            return true;
        }
    }

    public final boolean f(Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510389424")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1510389424", new Object[]{this, str, num})).booleanValue();
        }
        if (num.intValue() <= 0) {
            j(str, -1, "times_lte_zero", num);
            return false;
        }
        int popCountsFor = f30.b.d().getPopCountsFor(str, 0);
        if (num.intValue() > popCountsFor) {
            return true;
        }
        j(str, popCountsFor, "times_exceeded", num);
        return false;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190915317")) {
            iSurgeon.surgeon$dispatch("1190915317", new Object[]{this});
            return;
        }
        synchronized (this) {
            d = null;
            l lVar = l.a;
        }
    }

    public final void h(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582233997")) {
            iSurgeon.surgeon$dispatch("-582233997", new Object[]{this, arrayList});
        } else {
            synchronized (this) {
                e.post(new androidx.lifecycle.j(this, arrayList, 4));
            }
        }
    }

    public final void i(BaseConfigItem baseConfigItem) {
        BaseConfigItem baseConfigItemW;
        BaseConfigItem baseConfigItemW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571588286")) {
            iSurgeon.surgeon$dispatch("1571588286", new Object[]{this, baseConfigItem});
            return;
        }
        synchronized (this) {
            try {
                baseConfigItem.trackUuid = baseConfigItem.activityUuid;
                String str = null;
                k kVar = new k(r30.c.K(baseConfigItem.uri, baseConfigItem.params, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d()), baseConfigItem, PopLayer.m().r(), null);
                ConfigItem configItem = new ConfigItem();
                configItem.level = 4;
                if (!(kVar.j() instanceof com.aliexpress.android.globalhouyi.layermanager.b)) {
                    kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(kVar.j(), configItem));
                }
                kVar.u(PopRequest.Status.WAITING);
                Activity activityR = AEHouyiProcessor.s().r();
                PopLayerBaseView popLayerBaseViewA = z20.a.c().a(activityR, baseConfigItem.type);
                kVar.r(popLayerBaseViewA);
                popLayerBaseViewA.setPopRequest(kVar);
                d = kVar;
                try {
                    popLayerBaseViewA.init(activityR, kVar);
                } catch (Throwable th) {
                    c40.l.b("HouyiTriggerTypePopAdapter_showTriggerPop", th);
                    f.h("Trigger PopLayerView init fail.", th);
                }
                try {
                    popLayerBaseViewA.onViewAdded(activityR);
                } catch (Throwable th2) {
                    c40.l.b("HouyiTriggerTypePopAdapter_showTriggerPop", th2);
                    f.h("Trigger PopLayerView onViewAdded fail.", th2);
                }
                ArrayList<? extends PopRequest> arrayList = new ArrayList<>();
                arrayList.add(kVar);
                if (PopLayer.v()) {
                    BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                    k kVar2 = d;
                    ToastUtil.b(baseInitApplication, 1, i.l((kVar2 == null || (baseConfigItemW2 = kVar2.w()) == null) ? null : baseConfigItemW2.activityUuid, "showing trigger pop "));
                }
                k kVar3 = d;
                if (kVar3 != null && (baseConfigItemW = kVar3.w()) != null) {
                    str = baseConfigItemW.activityUuid;
                }
                i.l(str, "showing trigger pop ");
                j.e("AEHouyiTriggerActivityExposure", i0.k(new Pair[]{new Pair("uuid", baseConfigItem.trackUuid), new Pair("popTrackTag", "true")}));
                com.aliexpress.android.globalhouyi.layermanager.d.f().m(arrayList);
                l lVar = l.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void j(String str, int i, String str2, Integer num) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385642108")) {
            iSurgeon.surgeon$dispatch("-385642108", new Object[]{this, str, num, Integer.valueOf(i), str2});
            return;
        }
        try {
            HashMap map = new HashMap(8);
            map.put("popTrackTag", "true");
            String str3 = "none_value";
            if (str == null) {
                str = "none_value";
            }
            map.put("uuid", str);
            map.put("reason", str2);
            if (num != null && (string = num.toString()) != null) {
                str3 = string;
            }
            map.put("cfg_times", str3);
            map.put("actual_count", String.valueOf(i));
            b40.b.b("Failed_TriggerTypeRemainTimes", map);
        } catch (Throwable unused) {
        }
    }
}
