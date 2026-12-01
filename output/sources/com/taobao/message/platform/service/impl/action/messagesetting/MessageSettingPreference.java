package com.taobao.message.platform.service.impl.action.messagesetting;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSettingPreference {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEFAULT_SP_NAME = "laz_message_default";
    public static final String SETTING_DATA = "setting_data_key";

    public static String getString(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "21981000") ? (String) iSurgeon.surgeon$dispatch("21981000", new Object[]{context, str, str2}) : context.getSharedPreferences(DEFAULT_SP_NAME, 0).getString(str, str2);
    }

    public static void putString(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283096401")) {
            iSurgeon.surgeon$dispatch("283096401", new Object[]{context, str, str2});
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(DEFAULT_SP_NAME, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
