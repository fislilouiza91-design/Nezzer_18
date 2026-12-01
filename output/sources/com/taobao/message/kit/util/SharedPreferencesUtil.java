package com.taobao.message.kit.util;

import android.app.Application;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.provider.KVStoreProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SharedPreferencesUtil implements KVStoreProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "msgcenter:SharedPreferencesUtil";

    public static void addBooleanSharedPreference(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77145912")) {
            iSurgeon.surgeon$dispatch("-77145912", new Object[]{str, Boolean.valueOf(z12)});
        } else {
            if (Env.getApplication() == null || TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
            editorEdit.putBoolean(str, z12);
            editorEdit.apply();
        }
    }

    public static void addCustomeSharedPreferenceByCommit(String str, String str2) {
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553460580")) {
            iSurgeon.surgeon$dispatch("-553460580", new Object[]{str, str2});
            return;
        }
        if (str == null || (application = Env.getApplication()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = application.getSharedPreferences("msgBox", 0).edit();
        if (str2 == null) {
            editorEdit.remove(str);
        } else {
            editorEdit.putString(str, str2);
        }
        editorEdit.commit();
    }

    public static void addDefaltSharedPreference(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688297840")) {
            iSurgeon.surgeon$dispatch("688297840", new Object[]{str, str2});
        } else {
            addSharedPreference(str, str2);
        }
    }

    public static boolean addDefaltSharedPreferenceByCommit(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1033030618") ? ((Boolean) iSurgeon.surgeon$dispatch("-1033030618", new Object[]{str, str2})).booleanValue() : addSharedPreferenceByCommit(str, str2);
    }

    public static void addIntSharedPreference(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460484866")) {
            iSurgeon.surgeon$dispatch("-1460484866", new Object[]{str, Integer.valueOf(i12)});
        } else {
            if (Env.getApplication() == null || TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
            editorEdit.putInt(str, i12);
            editorEdit.apply();
        }
    }

    public static void addLongSharedPreference(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144685718")) {
            iSurgeon.surgeon$dispatch("144685718", new Object[]{str, Long.valueOf(j12)});
        } else {
            if (Env.getApplication() == null || TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
            editorEdit.putLong(str, j12);
            editorEdit.apply();
        }
    }

    public static void addSharedPreference(String str, String str2) {
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190039084")) {
            iSurgeon.surgeon$dispatch("-190039084", new Object[]{str, str2});
            return;
        }
        if (Env.isDebug()) {
            MessageLog.d(TAG, "addSharedPreference;key=" + str + ";value=" + str2);
        }
        if (str == null || (application = Env.getApplication()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(application).edit();
        if (str2 == null) {
            editorEdit.remove(str);
        } else {
            editorEdit.putString(str, str2);
        }
        editorEdit.apply();
    }

    public static boolean addSharedPreferenceByCommit(String str, String str2) {
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622185334")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-622185334", new Object[]{str, str2})).booleanValue();
        }
        if (str == null || (application = Env.getApplication()) == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(application).edit();
        if (str2 == null) {
            editorEdit.remove(str);
        } else {
            editorEdit.putString(str, str2);
        }
        return editorEdit.commit();
    }

    public static void addStringSharedPreference(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612886461")) {
            iSurgeon.surgeon$dispatch("-612886461", new Object[]{str, str2});
        } else {
            if (Env.getApplication() == null || TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }

    public static void clearSharepreferencesByCommit(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812013417")) {
            iSurgeon.surgeon$dispatch("-812013417", new Object[]{str});
            return;
        }
        Application application = Env.getApplication();
        if (application == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(application).edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public static boolean getBooleanSharedPreference(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89177521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-89177521", new Object[]{str, str2})).booleanValue();
        }
        if (Env.getApplication() == null) {
            return false;
        }
        return Env.getApplication().getSharedPreferences(str, 0).getBoolean(str2, false);
    }

    public static String getCustomeSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259795477")) {
            return (String) iSurgeon.surgeon$dispatch("-259795477", new Object[]{str});
        }
        Application application = Env.getApplication();
        if (application == null) {
            return null;
        }
        return application.getSharedPreferences("msgBox", 0).getString(str, null);
    }

    public static String getDefaultSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1209763160") ? (String) iSurgeon.surgeon$dispatch("1209763160", new Object[]{str}) : getSharedPreference(str);
    }

    public static int getIntSharedPreference(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777205796")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1777205796", new Object[]{str, Integer.valueOf(i12)})).intValue();
        }
        return Env.getApplication() == null ? i12 : PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).getInt(str, i12);
    }

    public static long getLongSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350513357")) {
            return ((Long) iSurgeon.surgeon$dispatch("1350513357", new Object[]{str})).longValue();
        }
        if (Env.getApplication() == null) {
            return 0L;
        }
        return PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).getLong(str, 0L);
    }

    public static String getSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947344971")) {
            return (String) iSurgeon.surgeon$dispatch("947344971", new Object[]{str});
        }
        Application application = Env.getApplication();
        if (application == null) {
            return null;
        }
        String string = PreferenceManager.getDefaultSharedPreferences(application).getString(str, null);
        if (Env.isDebug()) {
            MessageLog.d(TAG, "getSharedPreference;key=" + str + ";value=" + string);
        }
        return string;
    }

    public static String getStringSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855480892")) {
            return (String) iSurgeon.surgeon$dispatch("1855480892", new Object[]{str});
        }
        return Env.getApplication() == null ? "" : PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).getString(str, "");
    }

    public static void removeLongSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949158483")) {
            iSurgeon.surgeon$dispatch("949158483", new Object[]{str});
        } else {
            if (Env.getApplication() == null || TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public boolean addStringKV(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1691938500") ? ((Boolean) iSurgeon.surgeon$dispatch("-1691938500", new Object[]{this, str, str2})).booleanValue() : addDefaltSharedPreferenceByCommit(str, str2);
    }

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public void addStringKVByApply(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539352349")) {
            iSurgeon.surgeon$dispatch("-539352349", new Object[]{this, str, str2});
        } else {
            addDefaltSharedPreference(str, str2);
        }
    }

    @Override // com.taobao.message.kit.provider.KVStoreProvider
    public String getStringKV(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1695353191") ? (String) iSurgeon.surgeon$dispatch("1695353191", new Object[]{this, str}) : getStringSharedPreference(str);
    }

    public static boolean getBooleanSharedPreference(String str, String str2, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530509805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1530509805", new Object[]{str, str2, Boolean.valueOf(z12)})).booleanValue();
        }
        return Env.getApplication() == null ? z12 : Env.getApplication().getSharedPreferences(str, 0).getBoolean(str2, z12);
    }

    public static void addBooleanSharedPreference(String str, String str2, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437805762")) {
            iSurgeon.surgeon$dispatch("-1437805762", new Object[]{str, str2, Boolean.valueOf(z12)});
            return;
        }
        if (Env.getApplication() == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = Env.getApplication().getSharedPreferences(str, 0).edit();
        editorEdit.putBoolean(str2, z12);
        editorEdit.apply();
    }

    public static boolean getBooleanSharedPreference(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916199739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-916199739", new Object[]{str})).booleanValue();
        }
        if (Env.getApplication() == null) {
            return false;
        }
        return PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).getBoolean(str, false);
    }

    public static boolean getBooleanSharedPreference(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662624823")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1662624823", new Object[]{str, Boolean.valueOf(z12)})).booleanValue();
        }
        return Env.getApplication() == null ? z12 : PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).getBoolean(str, z12);
    }
}
