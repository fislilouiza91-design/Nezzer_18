package com.taobao.accs.utl;

import android.content.SharedPreferences;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LoadSoFailUtil {
    public static final int MAX_FAIL_TIMES = 3;
    private static final String TAG = "LoadSoFailUtil";

    public static boolean enableSoFailCheck() {
        return true;
    }

    public static int getSoFailTimes() {
        int i;
        try {
            if (!enableSoFailCheck()) {
                return 0;
            }
            i = APreferencesManager.getSharedPreferences(GlobalClientInfo.getContext(), Constants.SP_LOAD_SO_FILE_NAME, 0).getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0);
            try {
                ALog.i(TAG, "getSoFailTimes", Constants.KEY_TIMES, Integer.valueOf(i));
                return i;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
        ALog.e(TAG, "getSoFailTimes", th, new Object[0]);
        return i;
    }

    public static void loadSoFail() {
        try {
            SharedPreferences sharedPreferences = APreferencesManager.getSharedPreferences(GlobalClientInfo.getContext(), Constants.SP_LOAD_SO_FILE_NAME, 0);
            int i = sharedPreferences.getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0) + 1;
            if (i > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(Constants.SP_KEY_LOAD_SO_TIMES, i);
                editorEdit.apply();
            }
            ALog.e(TAG, "loadSoFail", Constants.KEY_TIMES, Integer.valueOf(i));
        } catch (Throwable th) {
            ALog.e(TAG, "loadSoFail", th, new Object[0]);
        }
    }

    public static void loadSoSuccess() {
        try {
            int soFailTimes = getSoFailTimes();
            if (soFailTimes > 0) {
                SharedPreferences.Editor editorEdit = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
                ALog.i(TAG, "loadSoSuccess", "fail times", Integer.valueOf(soFailTimes));
            }
        } catch (Throwable th) {
            ALog.e(TAG, "loadSoSuccess", th, new Object[0]);
        }
    }
}
