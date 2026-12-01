package com.lazada.msg.ui.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488963835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-488963835", new Object[]{str})).booleanValue();
        }
        if (ConfigManager.getInstance().getConfigParams() != null) {
            String str2 = (String) ConfigManager.getInstance().getConfigParams().get(str);
            if (!TextUtils.isEmpty(str2) && "1".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079787264")) {
            return (String) iSurgeon.surgeon$dispatch("-1079787264", new Object[0]);
        }
        if (ConfigManager.getInstance().getConfigParams() != null) {
            return (String) ConfigManager.getInstance().getConfigParams().get("config_param_key_cur_country");
        }
        return null;
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115318850")) {
            return (String) iSurgeon.surgeon$dispatch("1115318850", new Object[0]);
        }
        if (ConfigManager.getInstance().getConfigParams() != null) {
            return (String) ConfigManager.getInstance().getConfigParams().get("config_param_key_message_panel_emojis");
        }
        return null;
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184665529")) {
            return (String) iSurgeon.surgeon$dispatch("1184665529", new Object[0]);
        }
        return ConfigManager.getInstance().getConfigParams() != null ? (String) ConfigManager.getInstance().getConfigParams().get("config_param_key_access_token") : "";
    }

    public static String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240613761")) {
            return (String) iSurgeon.surgeon$dispatch("-240613761", new Object[0]);
        }
        return ConfigManager.getInstance().getConfigParams() != null ? (String) ConfigManager.getInstance().getConfigParams().get("config_param_key_access_key") : "";
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992441028")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-992441028", new Object[0])).booleanValue();
        }
        if (ConfigManager.getInstance().getConfigParams() != null) {
            String str = (String) ConfigManager.getInstance().getConfigParams().get("config_param_key_use_local_config");
            if (!TextUtils.isEmpty(str) && "1".equals(str)) {
                return true;
            }
        }
        return false;
    }
}
