package com.aliexpress.android.globalhouyiadapter;

import android.app.Activity;
import android.app.Application;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyiadapter.service.Constants;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AEPopLayer extends PopLayer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean s = false;

    public static class WVTBPopLayerPlugin extends WVApiPlugin {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1592957626")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1592957626", new Object[]{this, str, str2, wVCallBackContext})).booleanValue();
            }
            try {
                boolean zEquals = "getClipboardContent".equals(str);
                String string = InitSecurityBridge.BLANK_STRING;
                if (zEquals) {
                    ClipboardManager clipboardManager = (ClipboardManager) ((WVApiPlugin) this).mContext.getSystemService("clipboard");
                    if (clipboardManager.getPrimaryClip().getItemCount() != 0) {
                        string = clipboardManager.getPrimaryClip().getItemAt(0).getText().toString();
                    }
                    wVCallBackContext.success(new JSONObject().put("clipboardText", string).toString());
                    return true;
                }
                if ("info".equals(str)) {
                    wVCallBackContext.success(new JSONObject().toString());
                    return true;
                }
                if (!"alphaStatistics".equals(str)) {
                    wVCallBackContext.error();
                    return false;
                }
                ViewGroup viewGroup = (ViewGroup) ((WVApiPlugin) this).mWebView.getView().getParent();
                if (viewGroup == null) {
                    wVCallBackContext.error("targetView is null");
                    return false;
                }
                viewGroup.destroyDrawingCache();
                viewGroup.buildDrawingCache();
                int iAlpha = Color.alpha(viewGroup.getDrawingCache().getPixel(1, 1));
                t30.f.f("alpha:" + iAlpha, new Object[0]);
                UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("Poplayer_AlphaStatistics");
                uTCustomHitBuilder.setProperty("alpha", iAlpha + InitSecurityBridge.BLANK_STRING);
                UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
                wVCallBackContext.success();
                return true;
            } catch (Throwable th) {
                c40.l.b("WVTBPopLayerPlugin_execute", th);
                t30.f.h("WVTBPopLayerPlugin.execute.error", th);
                wVCallBackContext.error();
                return false;
            }
        }
    }

    @Override // com.aliexpress.android.globalhouyi.PopLayer
    public final boolean C(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944892555")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("944892555", new Object[]{this, activity})).booleanValue();
        }
        if (!PopLayer.v() || !s) {
            return super.C(activity);
        }
        t30.f.a("isValidActivity, sForbiddenAllPopInDebugMode true, return false", new Object[0]);
        return false;
    }

    @Override // com.aliexpress.android.globalhouyi.PopLayer
    public final boolean D(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207009539")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("207009539", new Object[]{this, baseConfigItem})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.android.globalhouyi.PopLayer
    public final void H(String str, String str2, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681840848")) {
            iSurgeon.surgeon$dispatch("-1681840848", new Object[]{this, str, str2, kVar});
            return;
        }
        if (kVar == null) {
            return;
        }
        String strD = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
        Event eventZ = com.aliexpress.android.globalhouyi.trigger.k.z(kVar);
        boolean z = kVar.l() == PopRequest.Status.SHOWING;
        LogUtil.d("AEPopLayer", "onFragmentRequestRemoved, keyCode: %s, activityKeyCode: %s, event: %s, isShowing: %s, trackUuid: %s", str, str2, eventZ, Boolean.valueOf(z), strD);
        if (z && kVar.F()) {
            b40.f.m(kVar);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.PopLayer
    public final void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909039515")) {
            return;
        }
        try {
            c().getResources().getString(c().getResources().getIdentifier("globalhouyi_adapter_version", "string", c().getPackageName()));
        } catch (Throwable th) {
            c40.l.b("AEPopLayer_onGenarateAdapterVersion_error", th);
            t30.f.h("AEPopLayer.onGenarateAdapterVersion.error", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.PopLayer
    public final void L(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517608499")) {
            iSurgeon.surgeon$dispatch("-517608499", new Object[]{this, str, str2});
            return;
        }
        super.L(str, str2);
        Intent intent = new Intent(Constants.SWITCH_PAGE_EVENT);
        intent.putExtra(Constants.PRE_KEY_CODE, str);
        intent.putExtra(Constants.CURRENT_KEY_CODE, str2);
        intent.putExtra(Constants.CURRENT_URI, InternalTriggerController.g());
        l2.a.b(com.aidc.immortal.a.a).d(intent);
        Nav.d(r()).z("aecmd://app/login/googlecredentials?bizCode=houyiOnPageSwitch");
    }

    public final void b0(Application application) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155102374")) {
            iSurgeon.surgeon$dispatch("155102374", new Object[]{this, application});
            return;
        }
        try {
            LogUtil.d("AEPopLayer", "setup,application:" + application, new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1611404131")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1611404131", new Object[]{application})).booleanValue();
            } else {
                try {
                    zBooleanValue = (2 & application.getApplicationInfo().flags) != 0;
                } catch (Throwable th) {
                    c40.l.b("AEPopLayer_debuggable", th);
                }
            }
            if (zBooleanValue) {
                X();
                N(new p());
            }
            Y();
            N(new s());
            x20.a.f().h(new u());
            l30.a.a().b(new b40.a());
            l30.e.a().b(new b40.g());
            l30.b.a().b(new b40.c());
            S(new a());
            r.a().f();
            b40.d.c();
            boolean zA = g.e().a();
            U(zA);
            LogUtil.sysOut("AEPopLayer", "setup, fatigueUsWestEnabled: %s", Boolean.valueOf(zA));
            boolean zD = g.e().d();
            V(zD);
            LogUtil.sysOut("AEPopLayer", "setup, removeOnlyOwnLayerViewEnabled: %s", Boolean.valueOf(zD));
            W(application, zBooleanValue);
            try {
                WVPluginManager.registerPlugin("WVTBPopLayer", WVTBPopLayerPlugin.class, true);
            } catch (Throwable th2) {
                c40.l.b("AEPopLayer_setup_WVTBPopLayerPlugin_error", th2);
                t30.f.h("AEPopLayer.setup.WVTBPopLayerPlugin.fail", th2);
            }
            if (zBooleanValue) {
                try {
                    WVPluginManager.registerPlugin("WVPopLayerManager", Class.forName("com.aliexpress.android.globalhouyidebugtool.debug.PopLayerDebugManager"), true);
                } catch (Throwable th3) {
                    c40.l.b("AEPopLayer_setup_PopLayerDebugManager_error", th3);
                    t30.f.h("AEPopLayer.setup.PopLayerDebugManager.fail", th3);
                }
            }
        } catch (Throwable th4) {
            c40.l.b("AEPopLayer_setup_error", th4);
            t30.f.h("AEPopLayer.setup.error", th4);
        }
    }
}
