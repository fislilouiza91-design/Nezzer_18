package com.ahe.android.hybridengine.animation;

import android.text.TextUtils;
import androidx.room.RoomDatabase;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.jni.JSValue;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AHEModule(moduleType = ModuleType.NORMAL, name = "Animation", priority = RoomDatabase.MAX_BIND_PARAMETER_CNT)
public class AnimationModule extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSExport
    public void keyframeAnimate(AHEJSContext aHEJSContext, JSONObject jSONObject, JSValue jSValue) {
        AHERootView aHERootViewT;
        a aHEAnimationManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184289746")) {
            iSurgeon.surgeon$dispatch("1184289746", new Object[]{this, aHEJSContext, jSONObject, jSValue});
            return;
        }
        if (jSONObject == null || aHEJSContext == null || !(aHEJSContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) || (aHERootViewT = ((AHERuntimeContext) aHEJSContext.getAttachEngineRuntimeContext()).T()) == null || (aHEAnimationManager = aHERootViewT.getAHEAnimationManager()) == null) {
            return;
        }
        y0 y0Var = new y0();
        y0Var.f5035a = new WeakReference<>(jSValue);
        aHEAnimationManager.h(aHERootViewT, jSONObject, y0Var);
    }

    @JSExport
    public void removeAnimation(AHEJSContext aHEJSContext, String str, String str2) {
        AHERootView aHERootViewT;
        a aHEAnimationManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745248680")) {
            iSurgeon.surgeon$dispatch("-745248680", new Object[]{this, aHEJSContext, str, str2});
        } else {
            if (aHEJSContext == null || !(aHEJSContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) || (aHERootViewT = ((AHERuntimeContext) aHEJSContext.getAttachEngineRuntimeContext()).T()) == null || (aHEAnimationManager = aHERootViewT.getAHEAnimationManager()) == null) {
                return;
            }
            aHEAnimationManager.p(aHERootViewT, str, str2);
        }
    }

    @JSExport
    public void scrollAnimate(AHEJSContext aHEJSContext, String str, JSONObject jSONObject) {
        AHERootView aHERootViewT;
        a aHEAnimationManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677346578")) {
            iSurgeon.surgeon$dispatch("-1677346578", new Object[]{this, aHEJSContext, str, jSONObject});
            return;
        }
        if (aHEJSContext == null || !(aHEJSContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) || (aHERootViewT = ((AHERuntimeContext) aHEJSContext.getAttachEngineRuntimeContext()).T()) == null || (aHEAnimationManager = aHERootViewT.getAHEAnimationManager()) == null || TextUtils.isEmpty(str)) {
            return;
        }
        aHEAnimationManager.j(aHERootViewT, jSONObject, str);
    }
}
