package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001b\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/aliexpress/app/init/tasks/InitSecurityBridge;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "configMap", "Lkotlin/l;", "handleSecurityBridgeConfigSwitch", "(Ljava/util/Map;)V", "initAliPayToken", "umidToken", "updateAliPayToken", "(Ljava/lang/String;)V", "subscribeUMIDUpdateEvent", InitSecurityBridge.BLANK_STRING, "env", "setAPSecuritySdkEnv", "(I)V", "event", "trackAPSecurityResult", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitSecurityBridge extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ARGS_UMID_TOKEN = "encodeUmid";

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
    public static final String ARGS_TID = "tid";

    @NotNull
    public static final String BLANK_STRING = "";

    @NotNull
    public static final String ARGS_UTDID = "utdid";

    @NotNull
    public static final String ARGS_USER_ID = "userId";

    @NotNull
    private static final HashMap<String, String> alipay_common_args = i0.g(new Pair[]{new Pair(ARGS_TID, BLANK_STRING), new Pair(ARGS_UTDID, BLANK_STRING), new Pair(ARGS_USER_ID, BLANK_STRING)});
    private static boolean isTurnOnSecurityBridge = true;

    /* JADX INFO: renamed from: com.aliexpress.app.init.tasks.InitSecurityBridge$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public InitSecurityBridge() {
        super(TAG);
    }

    private final void handleSecurityBridgeConfigSwitch(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443609507")) {
            iSurgeon.surgeon$dispatch("443609507", new Object[]{this, configMap});
            return;
        }
        if (configMap != null) {
            try {
                Boolean boolValueOf = Boolean.valueOf(configMap.get(ORANGE_APP_CONFIG_SECURITY_BRIDGE_SWITCH));
                kotlin.jvm.internal.i.e(boolValueOf, "valueOf(...)");
                isTurnOnSecurityBridge = boolValueOf.booleanValue();
            } catch (Exception e) {
                com.aliexpress.service.utils.l.c(TAG, "Orange get config error" + e.getLocalizedMessage(), new Object[0]);
            }
        }
    }

    private final void initAliPayToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182855326")) {
            iSurgeon.surgeon$dispatch("-1182855326", new Object[]{this});
            return;
        }
        HashMap map = new HashMap(alipay_common_args);
        map.put(ARGS_UMID_TOKEN, BLANK_STRING);
        String strC = ne.a.c(com.aidc.immortal.a.a);
        if (strC == null) {
            com.aliexpress.service.utils.l.c(TAG, "utdid error", new Object[0]);
        } else {
            map.put(ARGS_UTDID, strC);
        }
        if (StartupAB.G().a()) {
            APSecuritySdk.setGetMediaId(false);
        }
        APSecuritySdk.getInstance(com.aidc.immortal.a.a).setConfiguration(Configuration.getConfiguration(Configuration.Locale.America, 0));
        APSecuritySdk.getInstance(com.aidc.immortal.a.a).initToken(map, new android.taobao.windvane.webview.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAliPayToken$lambda$1(APSecuritySdk.TokenResult tokenResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304949129")) {
            iSurgeon.surgeon$dispatch("1304949129", new Object[]{tokenResult});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$0(InitSecurityBridge initSecurityBridge, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082382057")) {
            iSurgeon.surgeon$dispatch("2082382057", new Object[]{initSecurityBridge, str, map});
        } else {
            initSecurityBridge.handleSecurityBridgeConfigSwitch(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAPSecuritySdkEnv(int env) {
        Configuration configuration;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759630534")) {
            iSurgeon.surgeon$dispatch("1759630534", new Object[]{this, Integer.valueOf(env)});
            return;
        }
        if (env == 0) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(...)");
        } else if (env == 1) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(...)");
        } else if (env != 2) {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(...)");
        } else {
            configuration = Configuration.getConfiguration(Configuration.Locale.America, 0);
            kotlin.jvm.internal.i.e(configuration, "getConfiguration(...)");
        }
        APSecuritySdk.getInstance(com.aidc.immortal.a.a).setConfiguration(configuration);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.app.init.tasks.InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1] */
    private final void subscribeUMIDUpdateEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683056043")) {
            iSurgeon.surgeon$dispatch("-683056043", new Object[]{this});
        } else {
            dh.u.a(com.aidc.immortal.a.a, (InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1) new BroadcastReceiver() { // from class: com.aliexpress.app.init.tasks.InitSecurityBridge$subscribeUMIDUpdateEvent$receiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1031020800")) {
                        iSurgeon2.surgeon$dispatch("-1031020800", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    if (intent != null) {
                        this.this$0.setAPSecuritySdkEnv(intent.getIntExtra("env", 0));
                        this.this$0.updateAliPayToken(intent.getStringExtra(INoCaptchaComponent.token));
                    }
                }
            }, androidx.appcompat.app.p.a(IUMIDComponent.NOTIFICATION_UMID_DID_CHANGED));
        }
    }

    private final void trackAPSecurityResult(String event, String umidToken) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842862754")) {
            iSurgeon.surgeon$dispatch("-1842862754", new Object[]{this, event, umidToken});
            return;
        }
        if (umidToken == null) {
            com.aliexpress.service.utils.l.c(event, "umidToken is null", new Object[0]);
            try {
                Properties properties = new Properties();
                properties.put("success", "false");
                ke.i.d(event, properties);
                return;
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.c(TAG, event + "track error" + th, new Object[0]);
                return;
            }
        }
        com.aliexpress.service.utils.l.e(event, umidToken, new Object[0]);
        try {
            Properties properties2 = new Properties();
            properties2.put("success", "true");
            properties2.put("umidToken", umidToken);
            ke.i.d(event, properties2);
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.c(TAG, event + "track error" + th2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAliPayToken(final String umidToken) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523728027")) {
            iSurgeon.surgeon$dispatch("-1523728027", new Object[]{this, umidToken});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.app.init.tasks.n
                public final Object run(d61.f.b bVar) {
                    switch (i) {
                        case 0:
                            return InitSecurityBridge.updateAliPayToken$lambda$3((String) umidToken, (InitSecurityBridge) this, (d61.f.e) bVar);
                        default:
                            vg.c.a((ArrayList) umidToken, (ug.a.c) this);
                            return null;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.l updateAliPayToken$lambda$3(String str, InitSecurityBridge initSecurityBridge, d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803795412")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1803795412", new Object[]{str, initSecurityBridge, bVar});
        }
        if (str == null) {
            initSecurityBridge.trackAPSecurityResult(EVENT_UMID_TOKEN_UPDATE_NOTIFICATION, str);
        } else {
            HashMap map = new HashMap(alipay_common_args);
            map.put(ARGS_UMID_TOKEN, str);
            String strC = ne.a.c(com.aidc.immortal.a.a);
            if (strC == null) {
                com.aliexpress.service.utils.l.c(TAG, "utdid error", new Object[0]);
            } else {
                map.put(ARGS_UTDID, strC);
            }
            APSecuritySdk.getInstance(com.aidc.immortal.a.a).updateToken(map, new l(initSecurityBridge));
        }
        return kotlin.l.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAliPayToken$lambda$3$lambda$2(InitSecurityBridge initSecurityBridge, APSecuritySdk.TokenResult tokenResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285704566")) {
            iSurgeon.surgeon$dispatch("-285704566", new Object[]{initSecurityBridge, tokenResult});
        } else {
            initSecurityBridge.trackAPSecurityResult(EVENT_ALIPAY_UPDATE_TOKEN_FINISH, tokenResult.umidToken);
        }
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705758263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-705758263", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559026664")) {
            iSurgeon.surgeon$dispatch("1559026664", new Object[]{this, app, params});
            return;
        }
        handleSecurityBridgeConfigSwitch(zg0.a.c(ORANGE_APP_CONFIG_GROUP, new m(this)));
        if (isTurnOnSecurityBridge) {
            initAliPayToken();
            subscribeUMIDUpdateEvent();
        }
    }
}
