package com.lazada.msg.ui.util;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.OpenKVStore;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String a;

    public static String a(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095598761")) {
            return (String) iSurgeon.surgeon$dispatch("-1095598761", new Object[]{context, str});
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_source_breviary" + str);
        if (!TextUtils.isEmpty(stringKV)) {
            return stringKV;
        }
        if (context == null) {
            context = Env.getApplication();
        }
        return context.getString(2131889095);
    }

    public static String b(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405353779")) {
            return (String) iSurgeon.surgeon$dispatch("-1405353779", new Object[]{context, str});
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_target_breviary" + str);
        if (!TextUtils.isEmpty(stringKV)) {
            return stringKV;
        }
        if (context == null) {
            context = Env.getApplication();
        }
        return context.getString(2131889097);
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982484725")) {
            return (String) iSurgeon.surgeon$dispatch("982484725", new Object[0]);
        }
        if (TextUtils.isEmpty(a)) {
            String str = "1.0.0";
            try {
                Application application = Env.getApplication();
                if (application != null) {
                    PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
                    if (!TextUtils.isEmpty(packageInfo.versionName)) {
                        str = packageInfo.versionName;
                    }
                }
                a = str;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return str;
            }
        }
        return a;
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118499502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("118499502", new Object[0])).booleanValue();
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_new_guide_agreement_btn_agree" + ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (TextUtils.isEmpty(stringKV)) {
            return false;
        }
        return "1".equals(stringKV);
    }

    public static boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782327666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1782327666", new Object[0])).booleanValue();
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_new_guide_agreement_btn_cancel" + ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (TextUtils.isEmpty(stringKV)) {
            return false;
        }
        return "1".equals(stringKV);
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337737275")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("337737275", new Object[0])).booleanValue();
        }
        StringBuilder sb = new StringBuilder("sp_translation_icon_open");
        sb.append(ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        return TextUtils.isEmpty(OpenKVStore.getStringKV(sb.toString()));
    }

    public static boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455176840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1455176840", new Object[0])).booleanValue();
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_new_guide_optn_tip_no_thanks" + ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (TextUtils.isEmpty(stringKV)) {
            return false;
        }
        return "1".equals(stringKV);
    }

    public static boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262151174")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1262151174", new Object[0])).booleanValue();
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_new_guide_open_tip_show" + ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (TextUtils.isEmpty(stringKV)) {
            return false;
        }
        return "1".equals(stringKV);
    }

    public static boolean i() {
        boolean zEquals;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280773415")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-280773415", new Object[0])).booleanValue();
        }
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-656172642")) {
            zEquals = ((Boolean) iSurgeon2.surgeon$dispatch("-656172642", new Object[0])).booleanValue();
        } else {
            zEquals = "1".equals(OpenKVStore.getStringKV("sp_translation_icon_open" + ConfigManager.getInstance().getLoginAdapter().getIdentifier()));
        }
        return zEquals && p(identifier);
    }

    public static void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022371562")) {
            iSurgeon.surgeon$dispatch("-2022371562", new Object[]{"1"});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_new_guide_agreement_btn_agree" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), "1");
    }

    public static void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280871666")) {
            iSurgeon.surgeon$dispatch("280871666", new Object[]{"1"});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_new_guide_agreement_btn_cancel" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), "1");
    }

    public static void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827389172")) {
            iSurgeon.surgeon$dispatch("-1827389172", new Object[]{str});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_icon_open" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), str);
    }

    public static void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804071444")) {
            iSurgeon.surgeon$dispatch("-1804071444", new Object[]{"1"});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_new_guide_optn_tip_no_thanks" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), "1");
    }

    public static void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178285846")) {
            iSurgeon.surgeon$dispatch("-178285846", new Object[]{"1"});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_new_guide_open_tip_show" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), "1");
    }

    public static void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387623035")) {
            iSurgeon.surgeon$dispatch("387623035", new Object[]{str});
            return;
        }
        OpenKVStore.addStringKV("sp_translation_icon_user_open_" + ConfigManager.getInstance().getLoginAdapter().getIdentifier(), str);
    }

    public static boolean p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716855383")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1716855383", new Object[]{str})).booleanValue();
        }
        String stringKV = OpenKVStore.getStringKV("sp_translation_icon_user_open_" + ConfigManager.getInstance().getLoginAdapter().getIdentifier());
        if (TextUtils.isEmpty(stringKV)) {
            return false;
        }
        return "1".equals(stringKV);
    }
}
