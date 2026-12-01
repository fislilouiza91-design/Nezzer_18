package com.aliexpress.android.globalhouyiadapter.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import c40.l;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.HouyiEventConstants;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEBatchCollectionEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHECouponCodeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEGHAPopGetCouponByCodeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeOnTextChangeEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopCodeRedeemEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponBenefitEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHEPopGetCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.ahetool.AHESendByStrategyEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.PopxCommonParamUtil;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEAeGetAHEViewNotificationEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEGotoSystemPushPermissionPageEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEPopCloseEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEPopNoticeCloseEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHEReportEventEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHERiseShipToPanelEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.AHETryFatigueConsumeEventHandler;
import com.aliexpress.android.globalhouyiadapter.view.ahetool.js.GHAPoplayerJSModule;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.push.service.INotificationService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@PLViewInfo(type = IGlobalHouyiService.Constant.TYPE_AHE)
public class PopLayerAHEView extends AEBasePopLayerView<View, com.aliexpress.android.globalhouyi.trigger.k> implements View.OnClickListener, GetCouponPhaseCallback, d40.a, com.aliexpress.service.eventcenter.a, Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public String B;
    public int C;
    public AHERootView D;
    public x0 E;
    public AHEngine F;
    public boolean G;
    public boolean H;
    public g I;
    public final Handler J;
    public boolean u;
    public d v;
    public String w;
    public boolean x;
    public g40.g y;
    public boolean z;

    public PopLayerAHEView(Context context) {
        super(context);
        this.u = false;
        this.z = false;
        this.C = 1;
        this.G = false;
        this.H = false;
        this.J = new Handler(Looper.getMainLooper(), new c());
    }

    public static void access$400(PopLayerAHEView popLayerAHEView, MotionEvent motionEvent) {
        AHERootView aHERootView;
        popLayerAHEView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533783717")) {
            iSurgeon.surgeon$dispatch("-533783717", new Object[]{popLayerAHEView, motionEvent});
            return;
        }
        if (popLayerAHEView.G || popLayerAHEView.H || (aHERootView = popLayerAHEView.D) == null || !aHERootView.isAttachedToWindow()) {
            return;
        }
        if (motionEvent.getX() <= aHERootView.getLeft() || motionEvent.getX() >= aHERootView.getRight() || motionEvent.getY() <= aHERootView.getTop() || motionEvent.getY() >= aHERootView.getBottom()) {
            float width = ((float) (((double) aHERootView.getWidth()) * 0.8d)) + com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 12.0f);
            if (popLayerAHEView.l()) {
                width = -width;
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(aHERootView, "translationX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width).setDuration(250L);
            duration.setInterpolator(new AccelerateDecelerateInterpolator());
            duration.addListener(popLayerAHEView);
            duration.start();
            popLayerAHEView.H = true;
        }
    }

    private AHEngine getAHEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452483709")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("-1452483709", new Object[]{this});
        }
        if (this.F == null) {
            synchronized (this) {
                try {
                    if (this.F == null || this.E == null) {
                        x0 x0VarK = k();
                        this.E = x0VarK;
                        this.F = x0VarK.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.F;
    }

    private x0 getAHEngineRouter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468193615")) {
            return (x0) iSurgeon.surgeon$dispatch("-468193615", new Object[]{this});
        }
        if (this.E == null) {
            synchronized (this) {
                try {
                    if (this.E == null) {
                        x0 x0VarK = k();
                        this.E = x0VarK;
                        this.F = x0VarK.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.E;
    }

    public static boolean j(Message message) {
        AHERootView aHERootView;
        if (message.what != 0) {
            return false;
        }
        PopLayerAHEView popLayerAHEView = (PopLayerAHEView) message.obj;
        popLayerAHEView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947712929")) {
            iSurgeon.surgeon$dispatch("-947712929", new Object[]{popLayerAHEView});
        } else if (!popLayerAHEView.G && popLayerAHEView.H && (aHERootView = popLayerAHEView.D) != null && aHERootView.isAttachedToWindow()) {
            float width = ((float) (((double) aHERootView.getWidth()) * 0.8d)) + com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 12.0f);
            if (popLayerAHEView.l()) {
                width = -width;
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(aHERootView, "translationX", width, CommonSearchBar.STYLE_ALPHA_TRANSPARENT).setDuration(250L);
            duration.setInterpolator(new AccelerateDecelerateInterpolator());
            duration.addListener(popLayerAHEView);
            duration.start();
            popLayerAHEView.H = false;
        }
        return true;
    }

    public void display(com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500409102")) {
            iSurgeon.surgeon$dispatch("500409102", new Object[]{this, kVar});
            return;
        }
        setPenetrateAlpha((int) (kVar.w().modalThreshold * 255.0d));
        displayMe();
        PopxCommonParamUtil.saveAsacAndLoginRefferAndExtParam(JSON.parseObject(kVar.w().params));
        this.z = g40.h.f(kVar);
        if (1 == this.C) {
            increaseReadTimes();
            Request request = this.mPopRequest;
            b40.b.c(request != 0 ? ((com.aliexpress.android.globalhouyi.trigger.k) request).w() : null, "PopLayerAHEView#displayMe");
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40394535")) {
            return (String) iSurgeon.surgeon$dispatch("-40394535", new Object[]{this});
        }
        return null;
    }

    public final x0 k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393301618")) {
            return (x0) iSurgeon.surgeon$dispatch("393301618", new Object[]{this});
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x0 x0Var = new x0(new AHEEngineConfig.a("AEPoplayer").k(true).d().b(new AHEJSContextConfig.Builder().registerJSModule(GHAPoplayerJSModule.class).build()).a());
        x0Var.n(AHEPopNoticeCloseEventHandler.AHE_EVENT_POPNOTICECLOSE, new AHEPopNoticeCloseEventHandler(this));
        x0Var.n(AHEPopCloseEventHandler.AHE_EVENT_POPLAYERCLOSE, new AHEPopCloseEventHandler());
        x0Var.n(AHETryFatigueConsumeEventHandler.AHE_EVENT_TRYFATIGUECONSUME, new AHETryFatigueConsumeEventHandler());
        x0Var.n(AHEReportEventEventHandler.AHE_EVENT_REPORTEVENT, new AHEReportEventEventHandler());
        x0Var.n(AHERiseShipToPanelEventHandler.AHE_EVENT_RISESHIPTOPANEL, new AHERiseShipToPanelEventHandler());
        x0Var.n(AHEAeGetAHEViewNotificationEventHandler.AHE_EVENT_AEGETAHEVIEWNOTIFICATION, new AHEAeGetAHEViewNotificationEventHandler());
        x0Var.n(AHEGotoSystemPushPermissionPageEventHandler.AHE_EVENT_GOTOSYSTEMPUSHPERMISSIONPAGE, new AHEGotoSystemPushPermissionPageEventHandler());
        x0Var.n(AHEPopGetCouponEventHandler.AHE_EVENT_POPGETCOUPON, new AHEPopGetCouponEventHandler(this));
        x0Var.n(AHESendByStrategyEventHandler.AHE_EVENT_SENDBYSTRATEGY, new AHESendByStrategyEventHandler(this));
        x0Var.n(AHEBatchCollectionEventHandler.AHE_EVENT_BATCHCOLLECTION, new AHEBatchCollectionEventHandler(this));
        x0Var.n(AHEPopGetCouponBenefitEventHandler.AHE_EVENT_POPGETCOUPONBENEFIT, new AHEPopGetCouponBenefitEventHandler(this));
        x0Var.n(AHECouponCodeEventHandler.AHE_EVENT_POPGETUNIONCOUPONCODE, new AHECouponCodeEventHandler(this));
        x0Var.n(AHEGHAPopGetCouponByCodeEventHandler.AHE_EVENT_GHAPOPGETCOUPONBYCODE, new AHEGHAPopGetCouponByCodeEventHandler(this));
        x0Var.n(AHEHTapEventHandler.getDX_EVENT_HTAP(), new AHEHTapEventHandler());
        HashMap map = new HashMap();
        x0Var.n(AHEPopCodeRedeemEventHandler.AHE_EVENT_POPCODEREDEEM, new AHEPopCodeRedeemEventHandler(map, this));
        x0Var.n(AHEPopCodeOnTextChangeEventHandler.AHE_EVENT_POPCODEONTEXTCHANGE, new AHEPopCodeOnTextChangeEventHandler(map));
        t30.f.a("initAHEEngine, costTime: %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return x0Var;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2085171024")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2085171024", new Object[]{this})).booleanValue();
        }
        return getLayoutDirection() == 1;
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [InnerView, android.view.View, android.view.ViewGroup] */
    public final void m(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar, JSONObject jSONObject, JSONObject jSONObject2, AHEngine aHEngine, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140122586")) {
            iSurgeon.surgeon$dispatch("2140122586", new Object[]{this, context, kVar, jSONObject, jSONObject2, aHEngine, aHETemplateItem});
            return;
        }
        if (this.x) {
            LogUtil.w("PopLayerAHEView", "renderDataTemplate, hasRenderData true, return, trackUuid: " + this.w, new Object[0]);
            return;
        }
        this.x = true;
        b40.f.f(kVar, "AEPLContentLoadStarted", null);
        f0 f0VarJ = aHEngine.j(context, aHETemplateItem);
        if (f0VarJ.a == null || f0VarJ.c()) {
            HashMap map = new HashMap();
            if (f0VarJ.a() != null) {
                map.put("reason", f0VarJ.a().toString());
            } else {
                map.put("reason", "ahe_create_view_failed");
            }
            b40.f.f(kVar, "AEPLContentLoadAHERenderError", map);
            LogUtil.w("PopLayerAHEView", "renderDataTemplate, engine.createView error: " + f0VarJ.a() + ", trackUuid: " + this.w, new Object[0]);
            return;
        }
        f0 f0VarX = aHEngine.X(context, (AHERootView) f0VarJ.a, aHETemplateItem, jSONObject2, -1, new AHERenderOptions.a().c(o6.d.e()).k(o6.d.f()).a());
        if (f0VarX.a == null || f0VarX.c()) {
            HashMap map2 = new HashMap();
            if (f0VarX.a() != null) {
                map2.put("reason", f0VarX.a().toString());
            } else {
                map2.put("reason", "ahe_render_failed");
            }
            b40.f.f(kVar, "AEPLContentLoadAHERenderError", map2);
            LogUtil.w("PopLayerAHEView", "renderDataTemplate, engine.renderTemplate error: " + f0VarX.a() + ", trackUuid: " + this.w, new Object[0]);
            return;
        }
        LogUtil.d("PopLayerAHEView", "renderDataTemplate, render success, trackUuid: " + this.w, new Object[0]);
        HashMap map3 = new HashMap();
        map3.put("loadType", IGlobalHouyiService.Constant.TYPE_AHE);
        b40.f.f(kVar, "AEPLContentLoadSuccess", map3);
        ((AHERootView) f0VarX.a).setTag(2131365476, kVar);
        AHERootView aHERootView = (AHERootView) f0VarX.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1939228734")) {
            iSurgeon2.surgeon$dispatch("1939228734", new Object[]{this, context, kVar, jSONObject, aHERootView});
            return;
        }
        if (y30.f.c().a(this.A)) {
            if (!g40.h.a(kVar, jSONObject) || kVar.w().trackUuid.equals(y30.d.a.f())) {
                ?? r2 = (ViewGroup) LayoutInflater.from(context).inflate(2131559424, (ViewGroup) null);
                if (jSONObject != null && (r2 instanceof RelativeLayout)) {
                    RelativeLayout relativeLayout = (RelativeLayout) r2;
                    String string = jSONObject.getString("positionId");
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1293735688")) {
                        iSurgeon3.surgeon$dispatch("-1293735688", new Object[]{this, relativeLayout, string});
                    } else if (!TextUtils.isEmpty(string)) {
                        if ("bottom".equals(string)) {
                            relativeLayout.setGravity(80);
                        } else if ("center".equals(string)) {
                            relativeLayout.setGravity(17);
                        }
                    }
                }
                r2.setOnTouchListener(new f());
                r2.addView(aHERootView);
                this.mInnerView = r2;
                addInnerView();
                setBackgroundColor(getContext().getResources().getColor(2131100289));
                x30.a.h().a(kVar);
                display(kVar);
            } else {
                display(kVar);
                this.y = g40.h.k(context, kVar, jSONObject, this, aHERootView);
                x30.a.h().d(this.A, this.y);
            }
            this.D = aHERootView;
            if (c40.a.a().b()) {
                getAHEngine().F(aHERootView);
            } else {
                AEHouyiProcessor.s().o().F(aHERootView);
            }
        }
    }

    public final void n(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687737510")) {
            iSurgeon.surgeon$dispatch("1687737510", new Object[]{this, context, kVar});
            return;
        }
        this.z = g40.h.f(kVar);
        this.A = com.aliexpress.android.globalhouyi.trigger.k.C(kVar);
        this.C = g40.h.c(kVar);
        this.B = kVar.w().clientPreCheckType;
        if (g40.h.g(kVar) || this.z) {
            kVar.w().enableFullScreenInImmersive = true;
        }
        this.w = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
        JSONObject object = JSON.parseObject(kVar.w().params);
        c40.j.a.f(kVar, this.w);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1958726700")) {
            iSurgeon2.surgeon$dispatch("1958726700", new Object[]{this, context, kVar, object});
            return;
        }
        String string = object.getString("name");
        Long l = object.getLong("version");
        String string2 = object.getString(DialogData.ActionBtn.ACTION_URL);
        JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
        if (TextUtils.isEmpty(string) || l == null || TextUtils.isEmpty(string2) || jSONObject == null) {
            HashMap map = new HashMap();
            map.put("reason", "name, version, url, data is null or empty");
            b40.f.f(kVar, "AEPLLoadFailed", map);
            LogUtil.w("PopLayerAHEView", "loadDataTemplate, name|version|url|data is null, trackUuid: " + this.w, new Object[0]);
            return;
        }
        jSONObject.put("uuid", com.aliexpress.android.globalhouyi.trigger.k.D(kVar));
        jSONObject.put("uri", kVar.w() != null ? kVar.w().uri : InitSecurityBridge.BLANK_STRING);
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = string;
        aHETemplateItem.version = l.longValue();
        aHETemplateItem.templateUrl = string2;
        AHEngine aHEngine = c40.a.a().b() ? getAHEngine() : AEHouyiProcessor.s().o();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        aHEngine.k(arrayList);
        AHETemplateItem aHETemplateItemM = aHEngine.m(aHETemplateItem);
        if (aHETemplateItemM != null) {
            m(context, kVar, object, jSONObject, aHEngine, aHETemplateItemM);
            return;
        }
        LogUtil.w("PopLayerAHEView", "loadDataTemplate, templateItem == null, trackUuid: " + this.w, new Object[0]);
        this.v = new d(this, context, kVar, object, jSONObject, aHEngine, aHETemplateItem);
        if (c40.a.a().b()) {
            getAHEngineRouter().o(new e(this));
        } else {
            AEHouyiProcessor.s().g(this.v);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760359926")) {
            iSurgeon.surgeon$dispatch("-1760359926", new Object[]{this, animator});
        } else {
            this.G = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698659685")) {
            iSurgeon.surgeon$dispatch("1698659685", new Object[]{this, animator});
        } else {
            this.G = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553215689")) {
            iSurgeon.surgeon$dispatch("553215689", new Object[]{this, animator});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120017026")) {
            iSurgeon.surgeon$dispatch("-1120017026", new Object[]{this, animator});
        } else {
            this.G = true;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383694929")) {
            iSurgeon.surgeon$dispatch("-383694929", new Object[]{this, view});
        }
    }

    @Override // d40.a
    public void onClose() {
        Request request;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694555603")) {
            iSurgeon.surgeon$dispatch("1694555603", new Object[]{this});
            return;
        }
        if (2 == this.C) {
            increaseReadTimes();
            Request request2 = this.mPopRequest;
            b40.b.c(request2 != 0 ? ((com.aliexpress.android.globalhouyi.trigger.k) request2).w() : null, "PopLayerAHEView#onClose");
        }
        g40.h.j(this.y, 0);
        if (!this.z || (request = this.mPopRequest) == 0 || ((com.aliexpress.android.globalhouyi.trigger.k) request).j() == null || !((com.aliexpress.android.globalhouyi.trigger.k) this.mPopRequest).j().d) {
            return;
        }
        r30.c.L().z(this.mPopRequest);
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, u30.a
    public void onEnterForeground() {
        INotificationService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875241680")) {
            iSurgeon.surgeon$dispatch("-875241680", new Object[]{this});
            return;
        }
        super.onEnterForeground();
        if ("pushPermission".equals(this.B) && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class)) != null && serviceInstance.isSystemPushEnabled(getContext())) {
            g40.h.j(this.y, 0);
        }
    }

    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740192829")) {
            iSurgeon.surgeon$dispatch("1740192829", new Object[]{this, eventBean});
            return;
        }
        LogUtil.d("PopLayerAHEView", "onEventHandler, eventName: , eventId: ", eventBean.getEventName(), Integer.valueOf(eventBean.getEventId()));
        if (HouyiEventConstants.ON_APP_SWITCH_BACKGROUND_EVENT.equals(eventBean.getEventName())) {
            onEnterBackground();
        } else if (HouyiEventConstants.ON_APP_SWITCH_FOREGROUND_EVENT.equals(eventBean.getEventName())) {
            onEnterForeground();
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
    public void onNetRequestCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230033266")) {
            iSurgeon.surgeon$dispatch("1230033266", new Object[]{this});
        } else {
            g40.h.j(this.y, SecExceptionCode.SEC_ERROR_ORANGE);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.dxtool.GetCouponPhaseCallback
    public void onNetRequestStarted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163167612")) {
            iSurgeon.surgeon$dispatch("163167612", new Object[]{this});
        } else {
            if ("snackBar".equals(this.A)) {
                return;
            }
            g40.h.j(this.y, 9000);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "746028847")) {
            iSurgeon.surgeon$dispatch("746028847", new Object[]{this});
            return;
        }
        super.onPopLayerViewDisplayed();
        LogUtil.d("PopLayerAHEView", "onPopLayerViewDisplayed, trackUuid: " + this.w, new Object[0]);
        this.u = true;
        if (c40.a.a().b()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-222893950")) {
                iSurgeon2.surgeon$dispatch("-222893950", new Object[]{this});
            } else {
                EventCenter.b().e(this, new EventType[]{EventType.build(HouyiEventConstants.ON_APP_SWITCH_BACKGROUND_EVENT, HouyiEventConstants.ON_APP_SWITCH_BACKGROUND_EVENT_ID)});
                EventCenter.b().e(this, new EventType[]{EventType.build(HouyiEventConstants.ON_APP_SWITCH_FOREGROUND_EVENT, HouyiEventConstants.ON_APP_SWITCH_FOREGROUND_EVENT_ID)});
            }
        } else {
            AEHouyiProcessor.s().i(this);
            AEHouyiProcessor.s().h(this);
        }
        c40.h.a((com.aliexpress.android.globalhouyi.trigger.k) this.mPopRequest, com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
        b40.f.f(this.mPopRequest, "AEPLDisplay", null);
        if (this.z) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "105334532")) {
                iSurgeon3.surgeon$dispatch("105334532", new Object[]{this});
            } else if (getContext() instanceof dg0.c) {
                this.I = new g(this, com.aliexpress.android.globalhouyiadapter.g.e().b());
                getContext().subscribeGlobalTouchEvent(this.I);
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121536016")) {
            iSurgeon.surgeon$dispatch("2121536016", new Object[]{this});
            return;
        }
        super.onPopLayerViewRemoved();
        LogUtil.d("PopLayerAHEView", "onPopLayerViewRemoved, trackUuid: " + this.w, new Object[0]);
        g40.h.b(this.y);
        AEHouyiProcessor.s().O(this);
        AEHouyiProcessor.s().N(this);
        AEHouyiProcessor.s().M(this.v);
        if (this.D != null) {
            if (c40.a.a().b()) {
                this.F.H(this.D);
            } else {
                AEHouyiProcessor.s().o().H(this.D);
            }
        }
        if (p30.d.b.a(this.w)) {
            i40.c.a.g();
        }
        if (this.u) {
            if (g40.h.h((com.aliexpress.android.globalhouyi.trigger.k) this.mPopRequest)) {
                x30.f.b().d(getHeight(), InternalTriggerController.g() != null ? InternalTriggerController.g() : InitSecurityBridge.BLANK_STRING);
            }
            c40.h.h(com.aliexpress.android.globalhouyi.trigger.k.D(this.mPopRequest));
        } else {
            b40.f.f(this.mPopRequest, "AEPLDontDisplay", androidx.appcompat.widget.k.b("reason", "removed_before_display"));
        }
        this.F = null;
        this.E = null;
        AEHouyiProcessor.s().l();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1802399781")) {
            iSurgeon2.surgeon$dispatch("-1802399781", new Object[]{this});
        } else {
            EventCenter.b().f(this);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void showCloseButton(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018663701")) {
            iSurgeon.surgeon$dispatch("2018663701", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void init(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975034178")) {
            iSurgeon.surgeon$dispatch("-975034178", new Object[]{this, context, kVar});
            return;
        }
        super.init(context, kVar);
        setPopRequest(kVar);
        if (c40.a.a().b()) {
            k();
        }
        b40.f.f(kVar, "AEPLShouldDisplay", null);
        this.x = false;
        try {
            n(context, kVar);
        } catch (Throwable th) {
            LogUtil.e("PopLayerAHEView", "tryRenderView error", th, new Object[0]);
            HashMap map = new HashMap();
            map.put("reason", th.getMessage());
            b40.f.f(kVar, "AEPLLoadFailed", map);
            l.b("PopLayerAHEView_init", th);
        }
    }
}
