package com.aliexpress.module.launcher.biz.task;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ahe.jscore.sdk.env.EnvManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.aliexpress.module.launcher.task.AeOneTimeTask;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001b\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/aliexpress/module/launcher/biz/task/InitSecurityBridge;", "Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "<init>", "()V", "", "", "configMap", "Lkotlin/l;", "handleSecurityBridgeConfigSwitch", "(Ljava/util/Map;)V", "initAliPayToken", DictionaryKeys.V2_UMID, "updateAliPayToken", "(Ljava/lang/String;)V", "subscribeUMIDUpdateEvent", "", EnvManager.ENV, "setAPSecuritySdkEnv", "(I)V", "event", "trackAPSecurityResult", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", "", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "", "needRecordInitCost", "()Z", "Companion", "a", "module-launcher-biz_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InitSecurityBridge extends AeOneTimeTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ARGS_TID = "tid";

    @NotNull
    public static final String ARGS_UMID_TOKEN = "encodeUmid";

    @NotNull
    public static final String ARGS_USER_ID = "userId";

    @NotNull
    public static final String ARGS_UTDID = "utdid";

    @NotNull
    public static final String BLANK_STRING = "";

    @NotNull
    public static final String EVENT_ALIPAY_UPDATE_TOKEN_FINISH = "ASSSecureSdk_UpdateToken";

    @NotNull
    public static final String EVENT_UMID_TOKEN_UPDATE_NOTIFICATION = "IUMIDComponent_TOKEN_UPDATE";

    @NotNull
    public static final String ORANGE_APP_CONFIG_GROUP = "app_config";

    @NotNull
    public static final String ORANGE_APP_CONFIG_SECURITY_BRIDGE_SWITCH = "security_bridge_switch";

    @NotNull
    public static final String TAG = "SecurityBridge";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final HashMap<String, String> alipay_common_args = i0.g(new Pair("tid", ""), new Pair("utdid", ""), new Pair("userId", ""));
    private static boolean isTurnOnSecurityBridge = true;

    /* JADX INFO: renamed from: com.aliexpress.module.launcher.biz.task.InitSecurityBridge$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public InitSecurityBridge() {
        super("SecurityBridge");
    }

    private final void handleSecurityBridgeConfigSwitch(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744715372")) {
            iSurgeon.surgeon$dispatch("-744715372", new Object[]{this, configMap});
            return;
        }
        if (configMap != null) {
            try {
                Boolean boolValueOf = Boolean.valueOf(configMap.get("security_bridge_switch"));
                kotlin.jvm.internal.i.e(boolValueOf, "valueOf(configMap[ORANGE…_SECURITY_BRIDGE_SWITCH])");
                isTurnOnSecurityBridge = boolValueOf.booleanValue();
            } catch (Exception e12) {
                com.aliexpress.service.utils.l.c("SecurityBridge", kotlin.jvm.internal.i.l(e12.getLocalizedMessage(), "Orange get config error"), new Object[0]);
            }
        }
    }

    private final void initAliPayToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008634029")) {
            iSurgeon.surgeon$dispatch("-2008634029", new Object[]{this});
            return;
        }
        HashMap map = new HashMap(alipay_common_args);
        map.put("encodeUmid", "");
        String strC = ne.a.c(com.aidc.immortal.a.f8351a);
        if (strC == null) {
            com.aliexpress.service.utils.l.c("SecurityBridge", "utdid error", new Object[0]);
        } else {
            map.put("utdid", strC);
        }
        qr0.l lVarO = tr0.a.f69625a.o();
        if (lVarO != null && lVarO.a()) {
            APSecuritySdk.setGetMediaId(false);
        }
        APSecuritySdk.getInstance(com.aidc.immortal.a.f8351a).setConfiguration(Configuration.getConfiguration(Configuration.Locale.America, 0));
        APSecuritySdk.getInstance(com.aidc.immortal.a.f8351a).initToken(map, new androidx.core.util.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initAliPayToken$lambda-1, reason: not valid java name */
    public static final void m103initAliPayToken$lambda1(APSecuritySdk.TokenResult tokenResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598940207")) {
            iSurgeon.surgeon$dispatch("-598940207", new Object[]{tokenResult});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onExcute$lambda-0, reason: not valid java name */
    public static final void m104onExcute$lambda0(InitSecurityBridge this$0, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544436993")) {
            iSurgeon.surgeon$dispatch("-1544436993", new Object[]{this$0, str, map});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.handleSecurityBridgeConfigSwitch(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAPSecuritySdkEnv(int env) {
        Configuration configuration;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117013365")) {
            iSurgeon.surgeon$dispatch("1117013365", new Object[]{this, Integer.valueOf(env)});
            return;
        }
        if (env == 0) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(Configu…guration.ENV_MODE_ONLINE)");
        } else if (env == 1) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(Configu…guration.ENV_MODE_ONLINE)");
        } else if (env != 2) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(Configu…guration.ENV_MODE_ONLINE)");
        } else {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(Configu…guration.ENV_MODE_ONLINE)");
        }
        APSecuritySdk.getInstance(com.aidc.immortal.a.f8351a).setConfiguration(configuration);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.module.launcher.biz.task.InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1] */
    private final void subscribeUMIDUpdateEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142561404")) {
            iSurgeon.surgeon$dispatch("-1142561404", new Object[]{this});
        } else {
            tr0.j.a(com.aidc.immortal.a.f8351a, new BroadcastReceiver() { // from class: com.aliexpress.module.launcher.biz.task.InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, @Nullable Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1669232401")) {
                        iSurgeon2.surgeon$dispatch("-1669232401", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    if (intent != null) {
                        this.this$0.setAPSecuritySdkEnv(intent.getIntExtra(EnvManager.ENV, 0));
                        this.this$0.updateAliPayToken(intent.getStringExtra("token"));
                    }
                }
            }, androidx.appcompat.app.p.a(IUMIDComponent.NOTIFICATION_UMID_DID_CHANGED));
        }
    }

    private final void trackAPSecurityResult(String event, String umidToken) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-340474353")) {
            iSurgeon.surgeon$dispatch("-340474353", new Object[]{this, event, umidToken});
            return;
        }
        if (umidToken == null) {
            com.aliexpress.service.utils.l.c(event, "umidToken is null", new Object[0]);
            try {
                Properties properties = new Properties();
                properties.put("success", "false");
                ke.i.d(event, properties);
                return;
            } catch (Throwable th2) {
                com.aliexpress.service.utils.l.c("SecurityBridge", event + "track error" + th2, new Object[0]);
                return;
            }
        }
        com.aliexpress.service.utils.l.e(event, umidToken, new Object[0]);
        try {
            Properties properties2 = new Properties();
            properties2.put("success", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            properties2.put(DictionaryKeys.V2_UMID, umidToken);
            ke.i.d(event, properties2);
        } catch (Throwable th3) {
            com.aliexpress.service.utils.l.c("SecurityBridge", event + "track error" + th3, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAliPayToken(String umidToken) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184288042")) {
            iSurgeon.surgeon$dispatch("-184288042", new Object[]{this, umidToken});
        } else {
            d61.e.b().b(new o(umidToken, this, i12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateAliPayToken$lambda-3, reason: not valid java name */
    public static final kotlin.l m105updateAliPayToken$lambda3(String str, InitSecurityBridge this$0, d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343394372")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1343394372", new Object[]{str, this$0, bVar});
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        if (str == null) {
            this$0.trackAPSecurityResult("IUMIDComponent_TOKEN_UPDATE", str);
        } else {
            HashMap map = new HashMap(alipay_common_args);
            map.put("encodeUmid", str);
            String strC = ne.a.c(com.aidc.immortal.a.f8351a);
            if (strC == null) {
                com.aliexpress.service.utils.l.c("SecurityBridge", "utdid error", new Object[0]);
            } else {
                map.put("utdid", strC);
            }
            APSecuritySdk.getInstance(com.aidc.immortal.a.f8351a).updateToken(map, new com.aliexpress.module.cart.anc.engine.i(this$0));
        }
        return kotlin.l.f58020a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateAliPayToken$lambda-3$lambda-2, reason: not valid java name */
    public static final void m106updateAliPayToken$lambda3$lambda2(InitSecurityBridge this$0, APSecuritySdk.TokenResult tokenResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489039447")) {
            iSurgeon.surgeon$dispatch("-1489039447", new Object[]{this$0, tokenResult});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.trackAPSecurityResult("ASSSecureSdk_UpdateToken", tokenResult.umidToken);
        }
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93572152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93572152", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465438359")) {
            iSurgeon.surgeon$dispatch("1465438359", new Object[]{this, app, params});
            return;
        }
        handleSecurityBridgeConfigSwitch(zg0.a.c("app_config", new com.aliexpress.android.aehome.modules.topBar.ui.g(this, i12)));
        if (isTurnOnSecurityBridge) {
            initAliPayToken();
            subscribeUMIDUpdateEvent();
        }
    }
}
