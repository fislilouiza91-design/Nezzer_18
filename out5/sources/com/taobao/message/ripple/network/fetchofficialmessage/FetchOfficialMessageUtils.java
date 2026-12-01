package com.taobao.message.ripple.network.fetchofficialmessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.sync.util.KeyGenerator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialMessageUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean getPreUseNewIMBAFlags(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1081473319") ? ((Boolean) iSurgeon.surgeon$dispatch("1081473319", new Object[]{str, str2})).booleanValue() : SharedPreferencesUtil.getBooleanSharedPreference(KeyGenerator.generate("official_message_pre_use_new_imba_flag", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str));
    }

    public static void putPreUseNewIMBAFlags(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129760630")) {
            iSurgeon.surgeon$dispatch("-1129760630", new Object[]{str, str2, Boolean.valueOf(z)});
        } else {
            SharedPreferencesUtil.addBooleanSharedPreference(KeyGenerator.generate("official_message_pre_use_new_imba_flag", Integer.valueOf(ConfigManager.getInstance().getEnvParamsProvider().getNamespace(str)), str2, str), z);
        }
    }
}
