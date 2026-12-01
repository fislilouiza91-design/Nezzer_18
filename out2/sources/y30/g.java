package y30;

import android.app.Activity;
import android.view.View;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActivityBean;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    @JvmStatic
    @Nullable
    public static final View a(@Nullable Activity activity, @NotNull ActivityBean activityBean) {
        BaseConfigItem baseConfigItemW;
        BaseConfigItem baseConfigItemW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1011495015")) {
            return (View) iSurgeon.surgeon$dispatch("1011495015", new Object[]{activity, activityBean});
        }
        i.f(activityBean, "activityBean");
        try {
            k kVarB = a.b(activityBean);
            if (!x.c((kVarB == null || (baseConfigItemW = kVarB.w()) == null) ? null : baseConfigItemW.type)) {
                PopLayerBaseView popLayerBaseViewA = z20.a.c().a(activity, (kVarB == null || (baseConfigItemW2 = kVarB.w()) == null) ? null : baseConfigItemW2.type);
                if (kVarB != null) {
                    kVarB.r(popLayerBaseViewA);
                }
                popLayerBaseViewA.setPopRequest(kVarB);
                try {
                    popLayerBaseViewA.init(activity, kVarB);
                    try {
                        popLayerBaseViewA.setBackgroundColor(0);
                        popLayerBaseViewA.setPenetrateAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
                        popLayerBaseViewA.onViewAdded(activity);
                        return popLayerBaseViewA;
                    } catch (Throwable th) {
                        l.b("getPopPureView_onViewAdded_error", th);
                        t30.f.h("PopLayerView onViewAdded fail.", th);
                    }
                } catch (Throwable th2) {
                    l.b("getPopPureView_init_error", th2);
                    t30.f.h("PopLayerView init fail.", th2);
                }
            }
            return null;
        } catch (Exception e) {
            l.a("createSnackBarByData", e);
            return null;
        }
    }

    public final k b(ActivityBean activityBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768066563")) {
            return (k) iSurgeon.surgeon$dispatch("-1768066563", new Object[]{this, activityBean});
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
            baseConfigItem.modalThreshold = 1.0d;
            Event eventK = r30.c.K(InternalTriggerController.g(), InitSecurityBridge.BLANK_STRING, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
            ConfigItem configItem = new ConfigItem();
            PopRequest.a aVar = new PopRequest.a();
            aVar.c = true;
            aVar.b = true;
            k kVar = new k(eventK, baseConfigItem, PopLayer.m().r(), r30.c.L());
            kVar.t(new com.aliexpress.android.globalhouyi.layermanager.b(aVar, configItem));
            return kVar;
        } catch (Exception e) {
            l.a("createRequestByData", e);
            return null;
        }
    }
}
