package wf;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import eu0.i;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f16805a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f16806b;

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081995526")) {
            iSurgeon.surgeon$dispatch("-2081995526", new Object[]{str, map});
        } else if (x.a("push_config_v2", str)) {
            f16805a.i(OrangeConfig.getInstance().getConfigs("push_config_v2"));
        }
    }

    @JvmStatic
    public static final boolean c(@NotNull String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492456271")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1492456271", new Object[]{str, Boolean.valueOf(z10)})).booleanValue();
        }
        String strH = f16805a.h(str);
        return TextUtils.isEmpty(strH) ? z10 : "true".equals(strH);
    }

    @JvmStatic
    public static final int d(int i10, @NotNull String str) {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800324648")) {
            return ((Integer) iSurgeon.surgeon$dispatch("800324648", new Object[]{str, Integer.valueOf(i10)})).intValue();
        }
        String strH = f16805a.h(str);
        return (strH == null || TextUtils.isEmpty(strH) || (numH = s.h(strH)) == null) ? i10 : numH.intValue();
    }

    @JvmStatic
    public static final void j(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742408326")) {
            iSurgeon.surgeon$dispatch("-742408326", new Object[]{application});
            return;
        }
        sf.a.a("push_flow_push_orange_manager_v2", " initChannelOrangeConfig ");
        if (application == null || !kg.a.a()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "687434619")) {
            iSurgeon2.surgeon$dispatch("687434619", new Object[0]);
            return;
        }
        if (f16806b) {
            return;
        }
        sf.a.a("push_flow_push_orange_manager_v2", " registerOrangeConfigChanged success");
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("push_config_v2");
        OrangeConfig.getInstance().registerListener(new String[]{"push_config_v2"}, new d(), true);
        f16805a.i(configs);
        f16806b = true;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452074781") ? ((Boolean) iSurgeon.surgeon$dispatch("1452074781", new Object[]{this})).booleanValue() : c("enable_cancel_push_pull_up_worker", true);
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-6060516") ? ((Integer) iSurgeon.surgeon$dispatch("-6060516", new Object[]{this})).intValue() : d(10, "push_pull_up_worker_interval");
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341871168") ? ((Boolean) iSurgeon.surgeon$dispatch("-1341871168", new Object[]{this})).booleanValue() : c("push_pull_up_worker_test", false);
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "423318377") ? ((Integer) iSurgeon.surgeon$dispatch("423318377", new Object[]{this})).intValue() : d(2, "push_pull_up_worker_times");
    }

    public final String h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864012568")) {
            return (String) iSurgeon.surgeon$dispatch("-1864012568", new Object[]{this, str, CodeInputView.EMPTY_TEXT});
        }
        try {
            return com.aidc.immortal.a.f6247a.getSharedPreferences("ae_push_channel_sp_v2", 0).getString(str, CodeInputView.EMPTY_TEXT);
        } catch (Throwable th2) {
            i.b("ChannelSharedPrefsUtil_putString", th2);
            th2.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public final void i(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122138623")) {
            iSurgeon.surgeon$dispatch("-1122138623", new Object[]{this, map});
            return;
        }
        sf.a.a("push_flow_push_orange_manager_v2", kotlin.jvm.internal.i.l(map, " channel push orange data = : "));
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                com.aidc.immortal.a.f6247a.getSharedPreferences("ae_push_channel_sp_v2", 0).edit().putString(entry.getKey(), entry.getValue()).apply();
            } catch (Throwable th2) {
                i.b("ChannelSharedPrefsUtil_putString", th2);
                th2.printStackTrace();
            }
        }
    }
}
