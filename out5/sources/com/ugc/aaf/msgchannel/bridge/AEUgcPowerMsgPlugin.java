package com.ugc.aaf.msgchannel.bridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import au1.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.view.settings.i;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import com.uc.webview.export.media.MessageID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import za0.k;
import zt1.b;
import zt1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003R#\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/ugc/aaf/msgchannel/bridge/AEUgcPowerMsgPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "", "bizCode", "", "topic", "nickName", "", "stopDispatch", "(ILjava/lang/String;Ljava/lang/String;)Z", "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", FullExecuteInfo.OperationRecorder.OP_EXECUTE, "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Lkotlin/l;", MessageID.onDestroy, "Lzt1/a;", "kotlin.jvm.PlatformType", "powerMsgManager$delegate", "Lkotlin/e;", "getPowerMsgManager", "()Lzt1/a;", "powerMsgManager", "I", "Ljava/lang/String;", "Companion", "a", "ugc-power-msg-component_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AEUgcPowerMsgPlugin extends WVApiPlugin {

    @NotNull
    private static final String PLUGIN_NAME = "AEUgcPowerMsg";

    @NotNull
    private static final String TAG = "AEUgcPowerMsgPlugin";
    private int bizCode;

    @Nullable
    private String nickName;

    /* JADX INFO: renamed from: powerMsgManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final e powerMsgManager = f.b(new kv1.a<zt1.a>() { // from class: com.ugc.aaf.msgchannel.bridge.AEUgcPowerMsgPlugin$powerMsgManager$2
        @Override // kv1.a
        public final zt1.a invoke() {
            b bVar = b.b;
            if (bVar.a == null) {
                bVar.a = new c();
            }
            return bVar.a;
        }
    });

    @Nullable
    private String topic;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute$lambda-10$lambda-9, reason: not valid java name */
    public static final void m39execute$lambda10$lambda9(WVCallBackContext wVCallBackContext, String str) {
        WVStandardEventCenter.postNotificationToJS(wVCallBackContext != null ? wVCallBackContext.getWebview() : null, PLUGIN_NAME, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute$lambda-6$lambda-5, reason: not valid java name */
    public static final void m40execute$lambda6$lambda5(WVCallBackContext wVCallBackContext, String str) {
        WVStandardEventCenter.postNotificationToJS(wVCallBackContext != null ? wVCallBackContext.getWebview() : null, PLUGIN_NAME, str);
    }

    private final zt1.a getPowerMsgManager() {
        return (zt1.a) this.powerMsgManager.getValue();
    }

    private final boolean stopDispatch(int bizCode, String topic, String nickName) {
        if (bizCode <= 0 || topic == null || topic.length() == 0) {
            return false;
        }
        getPowerMsgManager().d(bizCode);
        getPowerMsgManager().g();
        getPowerMsgManager().b(bizCode, topic, nickName);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable final WVCallBackContext callback) {
        Object objM42constructorimpl;
        Object objM42constructorimpl2;
        Object objM42constructorimpl3;
        Object objM42constructorimpl4;
        Object objM42constructorimpl5;
        Object objM42constructorimpl6;
        try {
            objM42constructorimpl = Result.m42constructorimpl(JSON.parseObject(params));
        } catch (Throwable th) {
            objM42constructorimpl = Result.m42constructorimpl(g.a(th));
        }
        if (Result.m48isFailureimpl(objM42constructorimpl)) {
            objM42constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM42constructorimpl;
        if (jSONObject == null || action == null) {
            return false;
        }
        switch (action.hashCode()) {
            case -888500580:
                if (!action.equals("stopDispatch")) {
                    return false;
                }
                if (stopDispatch(this.bizCode, this.topic, this.nickName)) {
                    if (callback != null) {
                        callback.success();
                    }
                } else if (callback != null) {
                    callback.error("Param is invalid");
                }
                return true;
            case -584478558:
                if (!action.equals("registerParser")) {
                    return false;
                }
                try {
                    objM42constructorimpl2 = Result.m42constructorimpl(Integer.valueOf(jSONObject.getIntValue("type")));
                    break;
                } catch (Throwable th2) {
                    objM42constructorimpl2 = Result.m42constructorimpl(g.a(th2));
                }
                if (Result.m45exceptionOrNullimpl(objM42constructorimpl2) != null) {
                    objM42constructorimpl2 = 0;
                }
                int iIntValue = ((Number) objM42constructorimpl2).intValue();
                if (this.bizCode > 0 && iIntValue > 0) {
                    zt1.a powerMsgManager = getPowerMsgManager();
                    int i = this.bizCode;
                    d dVar = new d();
                    dVar.a = new i(callback);
                    l lVar = l.a;
                    powerMsgManager.h(iIntValue, null, i, dVar);
                    if (callback != null) {
                        callback.success();
                    }
                } else if (callback != null) {
                    callback.error("Param is invalid");
                }
                return true;
            case 411888380:
                if (!action.equals("startDispatch")) {
                    return false;
                }
                try {
                    objM42constructorimpl3 = Result.m42constructorimpl(Integer.valueOf(jSONObject.getIntValue("bizCode")));
                    break;
                } catch (Throwable th3) {
                    objM42constructorimpl3 = Result.m42constructorimpl(g.a(th3));
                }
                if (Result.m45exceptionOrNullimpl(objM42constructorimpl3) != null) {
                    objM42constructorimpl3 = 0;
                }
                int iIntValue2 = ((Number) objM42constructorimpl3).intValue();
                if (iIntValue2 > 0) {
                    this.bizCode = iIntValue2;
                    getPowerMsgManager().f(iIntValue2);
                    if (callback != null) {
                        callback.success();
                    }
                } else if (callback != null) {
                    callback.error("Param is invalid");
                }
                return true;
            case 1187947816:
                if (!action.equals("registerHighPriorityParser")) {
                    return false;
                }
                try {
                    objM42constructorimpl4 = Result.m42constructorimpl(Integer.valueOf(jSONObject.getIntValue("type")));
                    break;
                } catch (Throwable th4) {
                    objM42constructorimpl4 = Result.m42constructorimpl(g.a(th4));
                }
                if (Result.m45exceptionOrNullimpl(objM42constructorimpl4) != null) {
                    objM42constructorimpl4 = 0;
                }
                int iIntValue3 = ((Number) objM42constructorimpl4).intValue();
                if (this.bizCode > 0 && iIntValue3 > 0) {
                    zt1.a powerMsgManager2 = getPowerMsgManager();
                    int i2 = this.bizCode;
                    d dVar2 = new d();
                    dVar2.a = new d.b() { // from class: com.ugc.aaf.msgchannel.bridge.a
                        @Override // au1.d.b
                        public final void a(String str) {
                            AEUgcPowerMsgPlugin.m39execute$lambda10$lambda9(callback, str);
                        }
                    };
                    l lVar2 = l.a;
                    powerMsgManager2.e(iIntValue3, null, i2, dVar2);
                    if (callback != null) {
                        callback.success();
                    }
                } else if (callback != null) {
                    callback.error("Param is invalid");
                }
                return true;
            case 1489812997:
                if (!action.equals("subscribeTopic")) {
                    return false;
                }
                try {
                    objM42constructorimpl5 = Result.m42constructorimpl(jSONObject.getString("topic"));
                    break;
                } catch (Throwable th5) {
                    objM42constructorimpl5 = Result.m42constructorimpl(g.a(th5));
                }
                if (Result.m48isFailureimpl(objM42constructorimpl5)) {
                    objM42constructorimpl5 = null;
                }
                String str = (String) objM42constructorimpl5;
                try {
                    objM42constructorimpl6 = Result.m42constructorimpl(jSONObject.getString("nickName"));
                    break;
                } catch (Throwable th6) {
                    objM42constructorimpl6 = Result.m42constructorimpl(g.a(th6));
                }
                String str2 = (String) (Result.m48isFailureimpl(objM42constructorimpl6) ? null : objM42constructorimpl6);
                if (this.bizCode > 0 && str != null && str.length() != 0) {
                    this.topic = str;
                    this.nickName = str2;
                    getPowerMsgManager().a(this.bizCode, str, str2);
                    if (callback != null) {
                        callback.success();
                    }
                } else if (callback != null) {
                    callback.error("Param is invalid");
                }
                return true;
            default:
                return false;
        }
    }

    public void onDestroy() {
        super.onDestroy();
        stopDispatch(this.bizCode, this.topic, this.nickName);
        k.d(za0.g.class).v();
    }
}
