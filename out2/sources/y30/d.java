package y30;

import android.app.Activity;
import android.view.View;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActivityBean;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PoplayerCheckResult;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static ArrayList<ISearchService.IAddonViewListener> b;

    @Nullable
    public static WeakReference<View> c;

    @Nullable
    public static k d;

    @Nullable
    public static String e;

    @Nullable
    public static ActivityBean f;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final a g = new a();

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
            JSONObject object;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "895520199")) {
                return (z0.c) iSurgeon.surgeon$dispatch("895520199", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005 || objArr.length <= 0) {
                return null;
            }
            try {
                Object obj = objArr[0];
                if (!(obj instanceof String) || (object = JSON.parseObject((String) obj)) == null || !"SurpriseRedPacketPopClose".equals(object.getString("event"))) {
                    return null;
                }
                d.a.i(true);
                return null;
            } catch (Exception e) {
                l.a("h5ToNativeListener", e);
                return null;
            }
        }
    }

    public static void a(boolean z, BusinessResult businessResult) {
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780364894")) {
            iSurgeon.surgeon$dispatch("-780364894", new Object[]{Boolean.valueOf(z), businessResult});
            return;
        }
        i.f(businessResult, "businessResult");
        if (businessResult.isSuccessful() && (businessResult.getData() instanceof PoplayerCheckResult)) {
            Object data = businessResult.getData();
            if (data == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.globalhouyiadapter.service.pojo.PoplayerCheckResult");
            }
            z2 = ((PoplayerCheckResult) data).result;
        }
        try {
            a.j(z2, z);
        } catch (Exception e2) {
            l.a("sendSearchSnackbarView", e2);
        }
    }

    public final void b(@NotNull ISearchService.IAddonViewListener iAddonViewListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953407381")) {
            iSurgeon.surgeon$dispatch("953407381", new Object[]{this, iAddonViewListener});
            return;
        }
        if (b == null) {
            b = new ArrayList<>();
        }
        ArrayList<ISearchService.IAddonViewListener> arrayList = b;
        if (arrayList == null || arrayList.contains(iAddonViewListener)) {
            return;
        }
        arrayList.add(iAddonViewListener);
    }

    public final k c(ActivityBean activityBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277496387")) {
            return (k) iSurgeon.surgeon$dispatch("277496387", new Object[]{this, activityBean});
        }
        try {
            String str = activityBean.data;
            if (str == null) {
                return null;
            }
            BaseConfigItem baseConfigItem = (BaseConfigItem) JSON.parseObject(str, BaseConfigItem.class);
            b40.f.l("dataValid", baseConfigItem.uuid);
            String str2 = activityBean.uuid;
            baseConfigItem.trackUuid = str2;
            baseConfigItem.indexID = str2;
            Event eventK = r30.c.K(InternalTriggerController.g(), InitSecurityBridge.BLANK_STRING, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
            ConfigItem configItem = new ConfigItem();
            PopRequest.a aVar = new PopRequest.a();
            aVar.c = true;
            aVar.b = true;
            k kVar = new k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
            kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
            return kVar;
        } catch (Exception e2) {
            l.a("createRequestByData", e2);
            return null;
        }
    }

    public final View d(Activity activity, ActivityBean activityBean) {
        BaseConfigItem baseConfigItemW;
        BaseConfigItem baseConfigItemW2;
        BaseConfigItem baseConfigItemW3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638614117")) {
            return (View) iSurgeon.surgeon$dispatch("-1638614117", new Object[]{this, activity, activityBean});
        }
        try {
            k kVarC = c(activityBean);
            d = kVarC;
            e = (kVarC == null || (baseConfigItemW = kVarC.w()) == null) ? null : baseConfigItemW.trackUuid;
            if (x.c((kVarC == null || (baseConfigItemW2 = kVarC.w()) == null) ? null : baseConfigItemW2.type)) {
                d = null;
                e = null;
                return null;
            }
            PopLayerBaseView popLayerBaseViewA = z20.a.c().a(activity, (kVarC == null || (baseConfigItemW3 = kVarC.w()) == null) ? null : baseConfigItemW3.type);
            if (kVarC != null) {
                kVarC.r(popLayerBaseViewA);
            }
            popLayerBaseViewA.setPopRequest(kVarC);
            try {
                popLayerBaseViewA.init(activity, kVarC);
                try {
                    popLayerBaseViewA.onViewAdded(activity);
                    popLayerBaseViewA.displayMe();
                    return popLayerBaseViewA;
                } catch (Throwable th) {
                    l.b("getPopPureView_onViewAdded_error", th);
                    t30.f.h("PopLayerView onViewAdded fail.", th);
                    d = null;
                    e = null;
                    return null;
                }
            } catch (Throwable th2) {
                l.b("getPopPureView_init_error", th2);
                t30.f.h("PopLayerView init fail.", th2);
            }
        } catch (Exception e2) {
            l.a("createSnackBarByData", e2);
            return null;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "188176842")) {
            iSurgeon.surgeon$dispatch("188176842", new Object[]{this});
            return;
        }
        b = null;
        WeakReference<View> weakReference = c;
        if (weakReference != null) {
            weakReference.clear();
        }
        c = null;
        d = null;
        e = null;
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-107629418") ? (String) iSurgeon.surgeon$dispatch("-107629418", new Object[]{this}) : e;
    }

    @Nullable
    public final View g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485807412")) {
            return (View) iSurgeon.surgeon$dispatch("485807412", new Object[]{this});
        }
        ActivityBean activityBean = f;
        if (activityBean != null && activityBean != null) {
            View viewD = a.d(PopLayer.m().r(), activityBean);
            c = viewD != null ? new WeakReference<>(viewD) : null;
        }
        WeakReference<View> weakReference = c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void h(@NotNull ArrayList<JSONObject> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "279899073")) {
            iSurgeon.surgeon$dispatch("279899073", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        z0.d.c().a(g);
        ActivityBean activityBean = (ActivityBean) JSON.parseObject(arrayList.get(0).toString(), ActivityBean.class);
        f = activityBean;
        if (activityBean != null) {
            View viewD = d(PopLayer.m().r(), activityBean);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1434172752")) {
                iSurgeon2.surgeon$dispatch("-1434172752", new Object[]{this, viewD});
            } else {
                c = viewD != null ? new WeakReference<>(viewD) : null;
                i(false);
            }
        }
    }

    public final void i(final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536832634")) {
            iSurgeon.surgeon$dispatch("1536832634", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            z0.d.c().f(g);
            try {
                j(true, z);
                return;
            } catch (Exception e2) {
                l.a("sendSearchSnackbarView", e2);
                return;
            }
        }
        k kVar = d;
        if (kVar == null) {
            return;
        }
        BaseConfigItem baseConfigItemV = k.v(kVar);
        String str = baseConfigItemV.trackUuid;
        String str2 = baseConfigItemV.popPreCheckParams;
        d dVar = a;
        if (str2 == null) {
            dVar.j(true, z);
            return;
        }
        try {
            JSONObject object = JSON.parseObject(str2);
            if (object == null) {
                dVar.j(true, z);
                return;
            }
            String string = object.getString("name");
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = object.getString("version");
            if (string2 != null) {
                str3 = string2;
            }
            String string3 = object.getString("requestParams");
            z30.a aVar = new z30.a("NSBizPreCheck", string, str3, NetType.POST);
            aVar.putRequest("checkParams", string3);
            aVar.asyncRequest(new b61.b() { // from class: y30.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    d.a(z, businessResult);
                }
            });
        } catch (Exception e3) {
            l.a("sendSearchSnackbarView_parse_json_error", e3);
            dVar.j(true, z);
        }
    }

    public final void j(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314789674")) {
            iSurgeon.surgeon$dispatch("1314789674", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        ArrayList<ISearchService.IAddonViewListener> arrayList = b;
        if (arrayList == null) {
            return;
        }
        for (ISearchService.IAddonViewListener iAddonViewListener : arrayList) {
            WeakReference<View> weakReference = c;
            if ((weakReference == null ? null : weakReference.get()) == null || !z) {
                iAddonViewListener.onRemoveView(null);
            } else {
                WeakReference<View> weakReference2 = c;
                iAddonViewListener.onAddView(weakReference2 != null ? weakReference2.get() : null, Boolean.valueOf(z2));
            }
        }
    }
}
