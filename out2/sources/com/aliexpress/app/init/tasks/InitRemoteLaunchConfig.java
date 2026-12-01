package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006*\u0003\"%(\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\f\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\nJA\u0010\u0013\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2&\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0004JI\u0010 \u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\u0018\b\u0002\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitRemoteLaunchConfig;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "Lcom/taobao/orange/OConfigListener;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "configMap", "Lkotlin/l;", "saveStartupConfig2SP", "(Ljava/util/Map;)V", "saveFixApSecuritySdkConfig2SP", "saveCrashDetectorConfig2SP", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "nameSpace", "onConfigUpdate", "(Ljava/lang/String;Ljava/util/Map;)V", "writeConfigIntoSP", "storeABTestData", "component", "module", "variable", "defaultValue", InitSecurityBridge.BLANK_STRING, "attributes", "getABTest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "com/aliexpress/app/init/tasks/InitRemoteLaunchConfig$d", "startupOptConfigListener", "Lcom/aliexpress/app/init/tasks/InitRemoteLaunchConfig$d;", "com/aliexpress/app/init/tasks/InitRemoteLaunchConfig$c", "fixApSecuritySdkConfigListener", "Lcom/aliexpress/app/init/tasks/InitRemoteLaunchConfig$c;", "com/aliexpress/app/init/tasks/InitRemoteLaunchConfig$b", "crashDetectorConfigListener", "Lcom/aliexpress/app/init/tasks/InitRemoteLaunchConfig$b;", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInitRemoteLaunchConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitRemoteLaunchConfig.kt\ncom/aliexpress/app/init/tasks/InitRemoteLaunchConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n"})
public final class InitRemoteLaunchConfig extends AeTaggedTask implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAMESPACE_ARCH_DAILY_MODIFY_CONFIG = "2025_ae_android_arch_daily_modify_config";

    @NotNull
    public static final String NAMESPACE_FIX_AP_SECURITY_SDK_DEVICE_LIST = "2025_fix_ap_security_sdk_device_list";

    @NotNull
    public static final String NAMESPACE_STARTUP_OPTIMIZE_CONFIG = "2023_startup_optimize_config";

    @NotNull
    public static final String ORANGE_KEY_REMOTE_LAUNCHER_CONFIG = "launcher_config_all";

    @NotNull
    public static final String SP_LAUNCH_CRASH_DETECTOR = "launch_crash_detector";

    @NotNull
    public static final String SP_NS_REMOTE_LAUNCH_CONFIG = "launcher_config_sp";

    @NotNull
    public static final String TAG = "RemoteLaunchConfig";

    @NotNull
    private final b crashDetectorConfigListener;

    @NotNull
    private final c fixApSecuritySdkConfigListener;

    @NotNull
    private final d startupOptConfigListener;

    public static final class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-325521766")) {
                iSurgeon.surgeon$dispatch("-325521766", new Object[]{this, str, map});
                return;
            }
            Map configs = OrangeConfig.getInstance().getConfigs(InitRemoteLaunchConfig.SP_LAUNCH_CRASH_DETECTOR);
            com.aliexpress.module.launcher.monitor.util.a.b(InitRemoteLaunchConfig.TAG, "onConfigUpdate, get crashDetectorConfig: %s, args: %s", new Object[]{configs, map});
            InitRemoteLaunchConfig.this.saveCrashDetectorConfig2SP(configs);
        }
    }

    public static final class c implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1644445425")) {
                iSurgeon.surgeon$dispatch("1644445425", new Object[]{this, str, map});
                return;
            }
            Map configs = OrangeConfig.getInstance().getConfigs(InitRemoteLaunchConfig.NAMESPACE_FIX_AP_SECURITY_SDK_DEVICE_LIST);
            com.aliexpress.module.launcher.monitor.util.a.b(InitRemoteLaunchConfig.TAG, "onConfigUpdate, get fixApSecuritySdkVal: %s, args: %s", new Object[]{configs, map});
            InitRemoteLaunchConfig.this.saveFixApSecuritySdkConfig2SP(configs);
        }
    }

    public static final class d implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-784377839")) {
                iSurgeon.surgeon$dispatch("-784377839", new Object[]{this, str, map});
                return;
            }
            boolean zA = kotlin.jvm.internal.i.a(str, InitRemoteLaunchConfig.NAMESPACE_STARTUP_OPTIMIZE_CONFIG);
            InitRemoteLaunchConfig initRemoteLaunchConfig = InitRemoteLaunchConfig.this;
            if (zA) {
                Map configs = OrangeConfig.getInstance().getConfigs(InitRemoteLaunchConfig.NAMESPACE_STARTUP_OPTIMIZE_CONFIG);
                com.aliexpress.module.launcher.monitor.util.a.b(InitRemoteLaunchConfig.TAG, "onConfigUpdate, get startupOptVal: %s, args: %s", new Object[]{configs, map});
                initRemoteLaunchConfig.saveStartupConfig2SP(configs);
            }
            if (kotlin.jvm.internal.i.a(str, InitRemoteLaunchConfig.NAMESPACE_ARCH_DAILY_MODIFY_CONFIG)) {
                Map configs2 = OrangeConfig.getInstance().getConfigs(InitRemoteLaunchConfig.NAMESPACE_ARCH_DAILY_MODIFY_CONFIG);
                com.aliexpress.module.launcher.monitor.util.a.b(InitRemoteLaunchConfig.TAG, "onConfigUpdate, get archDailyConfigVal: %s, args: %s", new Object[]{configs2, map});
                initRemoteLaunchConfig.saveStartupConfig2SP(configs2);
            }
        }
    }

    public InitRemoteLaunchConfig() {
        super(TAG);
        this.startupOptConfigListener = new d();
        this.fixApSecuritySdkConfigListener = new c();
        this.crashDetectorConfigListener = new b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String getABTest$default(InitRemoteLaunchConfig initRemoteLaunchConfig, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = "false";
        }
        String str5 = str4;
        if ((i & 16) != 0) {
            map = null;
        }
        return initRemoteLaunchConfig.getABTest(str, str2, str3, str5, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveCrashDetectorConfig2SP(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004351083")) {
            iSurgeon.surgeon$dispatch("1004351083", new Object[]{this, configMap});
            return;
        }
        if (!com.aliexpress.service.utils.u.a(com.aidc.immortal.a.a) || configMap == null) {
            return;
        }
        for (Map.Entry<String, String> entry : configMap.entrySet()) {
            try {
                lv.i.a.v(entry.getKey(), entry.getValue());
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveFixApSecuritySdkConfig2SP(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808268436")) {
            iSurgeon.surgeon$dispatch("-808268436", new Object[]{this, configMap});
            return;
        }
        if (!com.aliexpress.service.utils.u.a(com.aidc.immortal.a.a) || configMap == null) {
            return;
        }
        for (Map.Entry<String, String> entry : configMap.entrySet()) {
            try {
                if (kotlin.jvm.internal.i.a(entry.getKey(), "fix_crash_for_ap_security_sdk_device_list")) {
                    StartupAB.G().p(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void saveStartupConfig2SP(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494415035")) {
            iSurgeon.surgeon$dispatch("1494415035", new Object[]{this, configMap});
            return;
        }
        if (com.aliexpress.service.utils.u.a(com.aidc.immortal.a.a) && configMap != null) {
            for (Map.Entry<String, String> entry : configMap.entrySet()) {
                try {
                    if (!kotlin.jvm.internal.i.a(entry.getKey(), "fix_crash_for_ap_security_sdk_device_list")) {
                        StartupAB.G().p(entry.getKey(), entry.getValue());
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @NotNull
    public final String getABTest(@NotNull String component, @NotNull String module, @NotNull String variable, @NotNull String defaultValue, @Nullable Map<String, ? extends Object> attributes) {
        Variation variation;
        String valueAsString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620073581")) {
            return (String) iSurgeon.surgeon$dispatch("620073581", new Object[]{this, component, module, variable, defaultValue, attributes});
        }
        kotlin.jvm.internal.i.f(component, "component");
        kotlin.jvm.internal.i.f(module, "module");
        kotlin.jvm.internal.i.f(variable, "variable");
        kotlin.jvm.internal.i.f(defaultValue, "defaultValue");
        VariationSet variationSetB = wf0.a.c().b(component, module, attributes);
        return (variationSetB == null || (variation = variationSetB.getVariation(variable)) == null || (valueAsString = variation.getValueAsString(defaultValue)) == null) ? "false" : valueAsString;
    }

    public void onConfigUpdate(@Nullable String nameSpace, @Nullable Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909558482")) {
            iSurgeon.surgeon$dispatch("-1909558482", new Object[]{this, nameSpace, configMap});
        } else {
            writeConfigIntoSP(OrangeConfig.getInstance().getConfigs(ORANGE_KEY_REMOTE_LAUNCHER_CONFIG));
            OrangeConfig.getInstance().unregisterListener(new String[]{ORANGE_KEY_REMOTE_LAUNCHER_CONFIG}, this);
        }
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026958806")) {
            iSurgeon.surgeon$dispatch("2026958806", new Object[]{this, app, params});
            return;
        }
        if (app == null) {
            return;
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(ORANGE_KEY_REMOTE_LAUNCHER_CONFIG);
        if (configs != null) {
            writeConfigIntoSP(configs);
        }
        OrangeConfig.getInstance().registerListener(new String[]{ORANGE_KEY_REMOTE_LAUNCHER_CONFIG}, this, true);
        Map<String, String> configs2 = OrangeConfig.getInstance().getConfigs(NAMESPACE_STARTUP_OPTIMIZE_CONFIG);
        com.aliexpress.module.launcher.monitor.util.a.b(TAG, "get startupOptVal: %s", new Object[]{configs2});
        saveStartupConfig2SP(configs2);
        Map<String, String> configs3 = OrangeConfig.getInstance().getConfigs(NAMESPACE_ARCH_DAILY_MODIFY_CONFIG);
        com.aliexpress.module.launcher.monitor.util.a.b(TAG, "get archDailyConfigVal: %s", new Object[]{configs3});
        saveStartupConfig2SP(configs3);
        OrangeConfig.getInstance().registerListener(new String[]{NAMESPACE_STARTUP_OPTIMIZE_CONFIG, NAMESPACE_ARCH_DAILY_MODIFY_CONFIG}, this.startupOptConfigListener, true);
        Map<String, String> configs4 = OrangeConfig.getInstance().getConfigs(NAMESPACE_FIX_AP_SECURITY_SDK_DEVICE_LIST);
        com.aliexpress.module.launcher.monitor.util.a.b(TAG, "get fixApSecuritySdkVal: %s", new Object[]{configs4});
        saveFixApSecuritySdkConfig2SP(configs4);
        OrangeConfig.getInstance().registerListener(new String[]{NAMESPACE_FIX_AP_SECURITY_SDK_DEVICE_LIST}, this.fixApSecuritySdkConfigListener, true);
        com.aliexpress.module.launcher.monitor.util.a.b(TAG, "get crashDetectorConfig: %s", new Object[]{OrangeConfig.getInstance().getConfigs(SP_LAUNCH_CRASH_DETECTOR)});
        saveCrashDetectorConfig2SP(configs2);
        OrangeConfig.getInstance().registerListener(new String[]{SP_LAUNCH_CRASH_DETECTOR}, this.crashDetectorConfigListener, true);
    }

    public final void storeABTestData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800366293")) {
            iSurgeon.surgeon$dispatch("800366293", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put("deeplink_detail", getABTest$default(this, "launch", "deeplink_detail", "optimization", null, null, 24, null));
        m7.a aVar = m7.b.a.a.a;
        if (aVar == null) {
            return;
        }
        if (m7.c.a) {
            try {
                map = new HashMap(map);
            } catch (Exception unused) {
                map = new HashMap();
            }
        }
        aVar.pubAB("launch", map);
    }

    public final void writeConfigIntoSP(@Nullable Map<String, String> configMap) {
        SharedPreferences.Editor editorEdit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460376720")) {
            iSurgeon.surgeon$dispatch("-460376720", new Object[]{this, configMap});
            return;
        }
        com.aliexpress.service.utils.l.a(TAG, "AELauncherController: onWriteToSP: " + configMap, new Object[0]);
        if (configMap == null || (editorEdit = com.aidc.immortal.a.a.getSharedPreferences(SP_NS_REMOTE_LAUNCH_CONFIG, 0).edit()) == null) {
            return;
        }
        for (Map.Entry<String, String> entry : configMap.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.apply();
    }
}
