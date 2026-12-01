package com.aliexpress.app.optimize.startup.tasks;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitSpFile;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInitSpFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitSpFile.kt\ncom/aliexpress/app/optimize/startup/tasks/InitSpFile\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1869#2,2:76\n*S KotlinDebug\n*F\n+ 1 InitSpFile.kt\ncom/aliexpress/app/optimize/startup/tasks/InitSpFile\n*L\n70#1:76,2\n*E\n"})
public final class InitSpFile extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitSpFile";

    public InitSpFile() {
        super(TAG);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504278604")) {
            iSurgeon.surgeon$dispatch("-1504278604", new Object[]{this, app, params});
            return;
        }
        if (StartupAB.G().e0()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("Alvin2");
        arrayList.add("nav_config");
        arrayList.add("saas_service_account_region");
        arrayList.add("saas_service_account_domain");
        arrayList.add("AE_StartupPerfMgr");
        arrayList.add("SRESwitcherLocal");
        arrayList.add("safemode");
        arrayList.add("safemode_native");
        arrayList.add("com.alibaba.aliexpresshd.csp");
        arrayList.add("ACCS_SDK");
        arrayList.add("apm");
        arrayList.add("com.alibaba.aliexpresshd_preferences");
        arrayList.add("com.alibaba.aliexpresshd.home");
        arrayList.add("com.alibaba.aliexpresshd.home.image");
        arrayList.add("ACCS_COOKIE");
        arrayList.add("ae-DeviceEvaluateManager");
        arrayList.add("qualityMode");
        arrayList.add("MtopConfigStore");
        arrayList.add(InitRemoteLaunchConfig.SP_NS_REMOTE_LAUNCH_CONFIG);
        arrayList.add("ut-ab");
        arrayList.add("global_houyi_adapter_sp");
        arrayList.add("message_push_switch");
        arrayList.add("messagebox_switch");
        arrayList.add("ae_global_exps");
        arrayList.add("ae_android_biz_monitor_config");
        arrayList.add("ut_setting");
        arrayList.add("device_feature_prefs_name");
        arrayList.add("pha_switcher");
        if (app != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                app.getSharedPreferences((String) it.next(), 0);
            }
        }
    }
}
