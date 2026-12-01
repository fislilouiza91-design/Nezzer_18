package y90;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHighPrioritySpFileInit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighPrioritySpFileInit.kt\ncom/aliexpress/app/optimize/startup/highpriority/HighPrioritySpFileInit\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1869#2,2:56\n*S KotlinDebug\n*F\n+ 1 HighPrioritySpFileInit.kt\ncom/aliexpress/app/optimize/startup/highpriority/HighPrioritySpFileInit\n*L\n50#1:56,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358512123")) {
            iSurgeon.surgeon$dispatch("-1358512123", new Object[]{this, aEApp});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.alibaba.aliexpresshd");
        arrayList.add("safemode_native");
        arrayList.add("ae_on_board_sp");
        arrayList.add("AE_DeviceID");
        arrayList.add("com.alibaba.aliexpresshd.traffic.newDDL");
        q.e("ae_device_score_sp", "tsconfig", "Painter_Orange_init_Config", "CustomFontSPConfig", arrayList);
        q.e("tnet_android_config", "networksdk_core", "network_core_init_config", "ae_global_exps", arrayList);
        q.e("ae_country_manager_config", "CRASH_SDK", InitRemoteLaunchConfig.SP_NS_REMOTE_LAUNCH_CONFIG, "network_ab", arrayList);
        q.e("safemode", "AE_StartupPerfMgr", "Alvin2", "SRESwitcherLocal", arrayList);
        q.e("com.alibaba.aliexpresshd.csp", "ACCS_SDK", "apm", "com.alibaba.aliexpresshd_preferences", arrayList);
        q.e("com.alibaba.aliexpresshd.home", "anc_snapshot_status", "ae-DeviceEvaluateManager", "MtopConfigStore", arrayList);
        q.e("ahe_sp_file", "adc_switcher", "ae_sp_for_splash_screen_ab_feature", "ae_splash_screen_frequency_records", arrayList);
        if (aEApp != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                aEApp.getSharedPreferences((String) it.next(), 0);
            }
        }
    }
}
