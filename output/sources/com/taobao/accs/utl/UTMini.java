package com.taobao.accs.utl;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.module.launcher.biz.task.s;
import com.ta.utdid2.device.UTDevice;
import com.ut.mini.IUTApplication;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import com.ut.mini.core.sign.IUTRequestAuthentication;
import com.ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.ut.mini.crashhandler.IUTCrashCaughtListner;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class UTMini implements UT {
    public static final int EVENTID_AGOO = 19999;
    public static final String PAGE_AGOO = "Page_Push";
    private static final String TAG = "UTMini";
    private static UTMini instance = new UTMini();

    private String _convertStringAToKVSString(String... strArr) {
        if (strArr != null && strArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr != null && strArr.length > 0) {
            boolean z12 = false;
            for (int i12 = 0; i12 < strArr.length; i12++) {
                if (!TextUtils.isEmpty(strArr[i12])) {
                    if (z12) {
                        stringBuffer.append(",");
                    }
                    stringBuffer.append(strArr[i12]);
                    z12 = true;
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String convertObjectToString(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Integer) {
            return "" + ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return "" + ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return "" + ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return "" + ((Float) obj).floatValue();
        }
        if (obj instanceof Short) {
            return "" + ((int) ((Short) obj).shortValue());
        }
        if (obj instanceof Byte) {
            return "" + ((int) ((Byte) obj).byteValue());
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return obj instanceof Character ? ((Character) obj).toString() : obj.toString();
    }

    public static String getCommitInfo(int i12, String str, String str2, String str3, Map<String, String> map) {
        StringBuilder sbB = s.b(i12, "eventId=", ";arg1=", str, ";arg2=");
        ah0.a.a(str2, ";arg3=", str3, sbB);
        if (map != null) {
            sbB.append(";args=");
            sbB.append(map.toString());
        }
        return sbB.toString();
    }

    public static UTMini getInstance() {
        return instance;
    }

    private static String[] mapToArray(Map<String, String> map) {
        int i12 = 0;
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        String[] strArr = new String[map.size()];
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                strArr[i12] = "";
            } else {
                strArr[i12] = com.aliexpress.framework.base.a.a(key, "=", value);
            }
            i12++;
        }
        return strArr;
    }

    @Override // com.taobao.accs.utl.UT
    public final void commitEvent(int i12, String str, Object obj) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i12, convertObjectToString(obj), null, null, null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.UT
    public final String getUtdId(Context context) {
        try {
            return UTDevice.getUtdid(context);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.taobao.accs.utl.UT
    public final void onCaughException(Throwable th2) {
    }

    @Override // com.taobao.accs.utl.UT
    public final void start(Application application, final String str, String str2, final String str3) {
        try {
            UTAnalytics.getInstance().setAppApplicationInstance(application, new IUTApplication() { // from class: com.taobao.accs.utl.UTMini.1
                @Override // com.ut.mini.IUTApplication
                public String getUTAppVersion() {
                    return null;
                }

                @Override // com.ut.mini.IUTApplication
                public String getUTChannel() {
                    return str3;
                }

                @Override // com.ut.mini.IUTApplication
                public IUTCrashCaughtListner getUTCrashCraughtListener() {
                    return null;
                }

                @Override // com.ut.mini.IUTApplication
                public IUTRequestAuthentication getUTRequestAuthInstance() {
                    return new UTSecuritySDKRequestAuthentication(str);
                }

                @Override // com.ut.mini.IUTApplication
                public boolean isAliyunOsSystem() {
                    return false;
                }

                @Override // com.ut.mini.IUTApplication
                public boolean isUTCrashHandlerDisable() {
                    return false;
                }

                @Override // com.ut.mini.IUTApplication
                public boolean isUTLogEnable() {
                    return false;
                }
            });
            ALog.d(TAG, "start success", new Object[0]);
        } catch (Throwable th2) {
            ALog.e(TAG, "start fail ", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.utl.UT
    public final void stop(Context context) {
    }

    @Override // com.taobao.accs.utl.UT
    public final void commitEvent(int i12, String str, Object obj, Object obj2) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i12, convertObjectToString(obj), convertObjectToString(obj2), null, null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.UT
    public final void commitEvent(int i12, String str, Object obj, Object obj2, Object obj3) {
        try {
            UTAnalytics.getInstance().getTracker("accs").send(new UTOriginalCustomHitBuilder(str, i12, convertObjectToString(obj), convertObjectToString(obj2), convertObjectToString(obj3), null).build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.accs.utl.UT
    public final void commitEvent(int i12, String str, Object obj, Object obj2, Object obj3, String... strArr) {
        try {
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(str, i12, convertObjectToString(obj), convertObjectToString(obj2), convertObjectToString(obj3), null);
            uTOriginalCustomHitBuilder.setProperty(UTHitBuilders.UTHitBuilder.FIELD_ARGS, _convertStringAToKVSString(strArr));
            UTAnalytics.getInstance().getTracker("accs").send(uTOriginalCustomHitBuilder.build());
        } catch (Throwable unused) {
        }
    }

    public final void commitEvent(int i12, String str, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        try {
            commitEvent(i12, str, obj, obj2, obj3, mapToArray(map));
        } catch (Throwable unused) {
        }
    }

    public static String getCommitInfo(int i12, String str, String str2, String str3, String str4) {
        StringBuilder sbB = s.b(i12, "eventId=", ";arg1=", str, ";arg2=");
        ah0.a.a(str2, ";arg3=", str3, sbB);
        if (str4 != null) {
            sbB.append(";args=");
            sbB.append(str4);
        }
        return sbB.toString();
    }
}
