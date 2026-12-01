package org.android.agoo.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Config {
    public static final String AGOO_CLEAR_TIME = "agoo_clear_time";
    public static final String AGOO_UNREPORT_TIMES = "agoo_UnReport_times";
    private static String DEVICETOKEN = null;
    private static String DEVICETOKENV2 = null;
    public static final String KEY_DEVICE_TOKEN = "deviceId";
    public static final String KEY_DEVICE_TOKEN_V2 = "deviceIdV2";
    public static final String PREFERENCES = "Agoo_AppStore";
    public static final String PROPERTY_APP_KEY = "agoo_app_key";
    public static final String PROPERTY_APP_VERSION = "app_version";
    public static final String PROPERTY_DEVICE_TOKEN = "app_device_token";
    public static final String PROPERTY_PUSH_USER_TOKEN = "app_push_user_token";
    public static final String PROPERTY_TT_ID = "app_tt_id";
    public static final String TAG = "Config";
    public static String mAccsConfigTag;
    private static String mAgooAppkey;

    public static void clear(Context context) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putInt(PROPERTY_APP_VERSION, Integer.MIN_VALUE);
            editorEdit.remove(PROPERTY_DEVICE_TOKEN);
            editorEdit.remove(PROPERTY_APP_KEY);
            editorEdit.remove(PROPERTY_TT_ID);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void clearReportTimes(Context context) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, 0);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String getAccsConfigTag(Context context) {
        return TextUtils.isEmpty(mAccsConfigTag) ? ACCSManager.getDefaultConfig(context) : mAccsConfigTag;
    }

    public static String getAgooAppKey(Context context) {
        String string = mAgooAppkey;
        try {
            string = getAgooPreferences(context).getString(PROPERTY_APP_KEY, mAgooAppkey);
        } catch (Throwable th) {
            ALog.e(TAG, "getAgooAppKey", th, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.e(TAG, "getAgooAppKey null!!", new Object[0]);
        }
        ALog.d(TAG, "getAgooAppKey", new Object[]{"appkey", string});
        return string;
    }

    private static SharedPreferences getAgooPreferences(Context context) {
        return APreferencesManager.getSharedPreferences(context, PREFERENCES, 4);
    }

    public static String getDeviceToken(Context context) {
        boolean zIsRegIdSwitchEnableAndValid = OrangeAdapter.isRegIdSwitchEnableAndValid(context);
        String str = zIsRegIdSwitchEnableAndValid ? KEY_DEVICE_TOKEN_V2 : KEY_DEVICE_TOKEN;
        String string = zIsRegIdSwitchEnableAndValid ? DEVICETOKENV2 : DEVICETOKEN;
        try {
            string = getAgooPreferences(context).getString(str, string);
        } catch (Throwable th) {
            ALog.e(TAG, "getDeviceToken", th, new Object[0]);
        }
        ALog.i(TAG, "getDeviceToken", new Object[]{INoCaptchaComponent.token, string, "isRegIdValid", Boolean.valueOf(zIsRegIdSwitchEnableAndValid)});
        return string;
    }

    public static String getPushAliasToken(Context context) {
        try {
            return getAgooPreferences(context).getString(PROPERTY_PUSH_USER_TOKEN, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getReportCacheMsg(Context context) {
        try {
            return getAgooPreferences(context).getInt(AGOO_UNREPORT_TIMES, 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean isClearTime(Context context, long j) {
        try {
            long j2 = getAgooPreferences(context).getLong(AGOO_CLEAR_TIME, 0L);
            StringBuilder sb = new StringBuilder("now=");
            sb.append(j);
            sb.append(",now - lastTime=");
            long j3 = j - j2;
            sb.append(j3);
            sb.append(",istrue=");
            sb.append(j3 > 86400000);
            ALog.d("isClearTime", sb.toString(), new Object[0]);
            return j != 0 && j3 > 86400000;
        } catch (Throwable unused) {
        }
    }

    public static boolean isReportCacheMsg(Context context) {
        try {
            return getAgooPreferences(context).getInt(AGOO_UNREPORT_TIMES, 0) > 0;
        } catch (Throwable unused) {
        }
    }

    public static void setAgooAppKey(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                ALog.e(TAG, "setAgooAppKey appkey null", new Object[0]);
                return;
            }
            mAgooAppkey = str;
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putString(PROPERTY_APP_KEY, str);
            editorEdit.apply();
            ALog.d(TAG, "setAgooAppKey", new Object[]{"appkey", str});
        } catch (Throwable th) {
            ALog.e(TAG, "setAgooAppKey", th, new Object[0]);
        }
    }

    public static void setClearTimes(Context context, long j) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putLong(AGOO_CLEAR_TIME, j);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setDeviceToken(Context context, String str) {
        boolean zIsRegIdSwitchEnableAndValid = OrangeAdapter.isRegIdSwitchEnableAndValid(context);
        ALog.i(TAG, "setDeviceToken", new Object[]{INoCaptchaComponent.token, str, "isRegIdValid", Boolean.valueOf(zIsRegIdSwitchEnableAndValid)});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (zIsRegIdSwitchEnableAndValid) {
            DEVICETOKENV2 = str;
        } else {
            DEVICETOKEN = str;
        }
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            editorEdit.putString(zIsRegIdSwitchEnableAndValid ? KEY_DEVICE_TOKEN_V2 : KEY_DEVICE_TOKEN, str);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.e(TAG, "setDeviceToken", th, new Object[0]);
        }
    }

    public static void setPushAliasToken(Context context, String str) {
        try {
            SharedPreferences.Editor editorEdit = getAgooPreferences(context).edit();
            if (!TextUtils.isEmpty(str)) {
                editorEdit.putString(PROPERTY_PUSH_USER_TOKEN, str);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setReportTimes(Context context, int i) {
        try {
            SharedPreferences agooPreferences = getAgooPreferences(context);
            SharedPreferences.Editor editorEdit = agooPreferences.edit();
            editorEdit.putInt(AGOO_UNREPORT_TIMES, agooPreferences.getInt(AGOO_UNREPORT_TIMES, 0) + i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
