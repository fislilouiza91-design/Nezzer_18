package com.aliexpress.android.globalhouyiadapter;

import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.norm.ICrowdCheckRequestListener;
import com.aliexpress.android.globalhouyi.norm.IFaceAdapter;
import com.aliexpress.android.globalhouyi.norm.IUserCheckRequestListener;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PoplayerCheckResult;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerABPlaceHolderView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerAHEView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerIconView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerWebView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements IFaceAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements Nav.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean hook(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1382691930")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1382691930", new Object[]{this, context, intent})).booleanValue();
            }
            try {
                String dataString = intent.getDataString();
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "BroadcastTrigger.PopLayerHooker.url={%s}", dataString);
                if (!dataString.startsWith("poplayer")) {
                    return true;
                }
                Intent intent2 = new Intent("com.alibaba.poplayer.PopLayer.action.POP");
                intent2.putExtra("event", dataString);
                intent2.putExtra("param", dataString);
                intent2.putExtra("triggetSrouce", "navUrl");
                l2.a.b(context).d(intent2);
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "BroadcastTrigger.PopLayerHooker.hook.success", new Object[0]);
                return false;
            } catch (Throwable th) {
                c40.l.b("PopLayerHooker_hook", th);
                LogUtil.e("AEFaceAdapter", "PopLayerHooker.hook.error", new Object[0]);
                return true;
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean cancelCrowdPopCheckRequest(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650082686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-650082686", new Object[]{this, popRequest})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean cancelPopCheckRequest(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1530642001")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1530642001", new Object[]{this, popRequest})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean doneConstraintMockRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128500006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2128500006", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final String getCurAppVersion(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1759019097") ? (String) iSurgeon.surgeon$dispatch("1759019097", new Object[]{this, context}) : wa0.b.a();
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final long getCurrentTimeStamp(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559139609") ? ((Long) iSurgeon.surgeon$dispatch("-1559139609", new Object[]{this, context})).longValue() : System.currentTimeMillis();
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final String getDeviceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547620447")) {
            return (String) iSurgeon.surgeon$dispatch("547620447", new Object[]{this});
        }
        return (PopLayer.m().c() == null || PopLayer.m().c().getBaseContext() == null) ? InitSecurityBridge.BLANK_STRING : ne.a.c(PopLayer.m().c().getBaseContext());
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198226732")) {
            return (String) iSurgeon.surgeon$dispatch("-1198226732", new Object[]{this});
        }
        try {
            return j61.a.b().c().loginId;
        } catch (Throwable th) {
            c40.l.b("AEFaceAdapter_getUserId", th);
            th.printStackTrace();
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void navToUrl(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149361569")) {
            iSurgeon.surgeon$dispatch("149361569", new Object[]{this, context, str});
        } else {
            Nav.d(context).z(str);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void onSetUpFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023932616")) {
            iSurgeon.surgeon$dispatch("-1023932616", new Object[]{this});
        } else {
            if (com.aliexpress.service.utils.t.a) {
                return;
            }
            AEHouyiProcessor.s().c0(null, true, null);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void prepareCrowdPopCheckRequest(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666829353")) {
            iSurgeon.surgeon$dispatch("-1666829353", new Object[]{this, popRequest});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void preparePopCheckRequest(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305914034")) {
            iSurgeon.surgeon$dispatch("305914034", new Object[]{this, popRequest});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void registerNavPreprocessor(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157353551")) {
            iSurgeon.surgeon$dispatch("157353551", new Object[]{this, context, popLayer});
        } else {
            Nav.m(new a());
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final void registerTrackViewTypes(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447345652")) {
            iSurgeon.surgeon$dispatch("-1447345652", new Object[]{this, context, popLayer});
            return;
        }
        popLayer.P(PopLayerWebView.class);
        popLayer.P(PopLayerImageView.class);
        popLayer.P(PopLayerIconView.class);
        popLayer.P(PopLayerABPlaceHolderView.class);
        popLayer.P(PopLayerAHEView.class);
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean runNewRunnable(final Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369236302")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1369236302", new Object[]{this, runnable})).booleanValue();
        }
        try {
            d61.e.b().f(new d61.f.a() { // from class: com.aliexpress.android.globalhouyiadapter.d
                public final Object run(d61.f.b bVar) {
                    runnable.run();
                    return null;
                }
            }, d61.d.a.e);
            return true;
        } catch (Throwable th) {
            c40.l.b("AEFaceAdapter_runNewRunnable", th);
            LogUtil.e("AEFaceAdapter", "runNewRunnable error", th, new Object[0]);
            return false;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean startCrowdPopCheckRequest(PopRequest popRequest, ICrowdCheckRequestListener iCrowdCheckRequestListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6600320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("6600320", new Object[]{this, popRequest, iCrowdCheckRequestListener})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IFaceAdapter
    public final boolean startPopCheckRequest(final PopRequest popRequest, final IUserCheckRequestListener iUserCheckRequestListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901662041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1901662041", new Object[]{this, popRequest, iUserCheckRequestListener})).booleanValue();
        }
        try {
            BaseConfigItem baseConfigItemV = com.aliexpress.android.globalhouyi.trigger.k.v(popRequest);
            final String str = baseConfigItemV.trackUuid;
            final JSONObject object = JSON.parseObject(baseConfigItemV.popPreCheckParams);
            String string = object.getString("name");
            String string2 = object.getString("version");
            String string3 = object.getString("requestParams");
            z30.a aVar = new z30.a("NSBizPreCheck", string, string2, NetType.POST);
            aVar.putRequest("checkParams", string3);
            final PopRequest.Status statusL = popRequest.l();
            aVar.asyncRequest(new b61.b() { // from class: com.aliexpress.android.globalhouyiadapter.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    boolean z = (businessResult.isSuccessful() && (businessResult.getData() instanceof PoplayerCheckResult)) ? ((PoplayerCheckResult) businessResult.getData()).result : false;
                    String str2 = str;
                    PopRequest popRequest2 = popRequest;
                    if (!z) {
                        String string4 = object.getString("falseAction");
                        t30.f.a("startPopCheckRequest, falseAction: %s, trackUuid: %s", string4, str2);
                        if ("increaseTime".equals(string4)) {
                            popRequest2.n();
                        } else if ("finishPop".equals(string4)) {
                            popRequest2.b();
                        }
                        b40.f.g(popRequest2, "Failed_PreCheck", null);
                    }
                    if (z) {
                        try {
                            b40.f.f(popRequest2, "AEPLNeedPreCheckSuccess", null);
                            boolean z2 = (popRequest2.l() == statusL && popRequest2.f().equals(InternalTriggerController.f())) ? false : true;
                            boolean zP = popRequest2.p();
                            if (z2 || zP) {
                                b40.f.g(popRequest2, "Failed_ViewDestroyed_PreCheckFinish", null);
                                t30.f.c("startPopCheckRequest, view destroyed, hasSwitchPage: %s, isStatusRemoved: %s, trackUuid: %s", Boolean.valueOf(z2), Boolean.valueOf(zP), str2);
                            }
                        } catch (Throwable th) {
                            LogUtil.e("AEFaceAdapter", th, new Object[0]);
                            c40.l.b("AEFaceAdapter_startPopCheckRequest_asyncRequest", th);
                        }
                    }
                    iUserCheckRequestListener.onFinished(z, InitSecurityBridge.BLANK_STRING, OnePopModule.OnePopLoseReasonCode.MtopPreCheckNoPop, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null);
                }
            });
            b40.f.f(popRequest, "AEPLNeedPreCheckStarted", null);
            return true;
        } catch (Throwable th) {
            c40.l.b("AEFaceAdapter_startPopCheckRequest", th);
            LogUtil.e("AEFaceAdapter", th, new Object[0]);
            return false;
        }
    }
}
