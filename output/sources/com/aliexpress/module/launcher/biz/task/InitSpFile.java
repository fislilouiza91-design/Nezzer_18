package com.aliexpress.module.launcher.biz.task;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeOneTimeTask;
import com.taobao.accs.common.Constants;
import com.taobao.monitor.storage.ProcedureStorage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/launcher/biz/task/InitSpFile;", "Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "module-launcher-biz_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InitSpFile extends AeOneTimeTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitSpFile";

    public InitSpFile() {
        super("InitSpFile");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521057543")) {
            iSurgeon.surgeon$dispatch("521057543", new Object[]{this, app, params});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("ae_system_splash_screen");
        arrayList.add("ae_sp_for_splash_screen_ab_feature");
        arrayList.add("ae_country_manager_config");
        arrayList.add("Alvin2");
        arrayList.add("nav_config");
        arrayList.add("saas_service_account_region");
        arrayList.add("saas_service_account_domain");
        arrayList.add("AE_StartupPerfMgr");
        arrayList.add("SRESwitcherLocal");
        arrayList.add("com.alibaba.aliexpresshd.csp");
        arrayList.add(Constants.SP_FILE_NAME);
        arrayList.add(ProcedureStorage.DEFAULT_SAVE_DIR);
        arrayList.add("com.alibaba.aliexpresshd_preferences");
        arrayList.add("com.alibaba.aliexpresshd.home");
        arrayList.add("anc_snapshot_status");
        arrayList.add(Constants.SP_COOKIE_FILE_NAME);
        arrayList.add("ae-DeviceEvaluateManager");
        arrayList.add("qualityMode");
        arrayList.add("MtopConfigStore");
        arrayList.add("ut-ab");
        arrayList.add("global_houyi_adapter_sp");
        arrayList.add("message_push_switch");
        arrayList.add("messagebox_switch");
        arrayList.add("ae_android_biz_monitor_config");
        arrayList.add("ut_setting");
        arrayList.add("device_feature_prefs_name");
        arrayList.add("monitorFpsConfig");
        arrayList.add("pha_switcher");
        if (app == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            app.getSharedPreferences((String) it.next(), 0);
        }
    }
}
