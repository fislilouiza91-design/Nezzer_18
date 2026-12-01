package com.taobao.analysis.abtest;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import anet.channel.g;
import anet.channel.util.ALog;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.speed.TBSpeed;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import u3.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class ABTestCenter {
    private static final String SPEED_BUCKET_DEFAULT = "";
    private static final String SP_UTABTEST_PRE = "nw_abtest_";
    private static final String TAG = "analysis.ABTestManager";
    private static final String UTABTEST_NAMESPACE = "middleware_yixiu";
    public static final /* synthetic */ int a = 0;
    private static Method getExperimentBucketIdMethod;
    private static Method getValueMethod;
    private static Method getVariationMethod;
    private static Method isSpeedEditionMethod;
    private static boolean isTbSpeedSdkValid;
    private static boolean isUTABTestValid;
    private static volatile String tbSpeedBucket;
    private static Class tbSpeedClazz;
    private static Class utABTestClazz;
    private static Method utABTestMethod;
    private static Map<String, UTABTestInfo> utabTestInfos = new ConcurrentHashMap();
    private static Class variationClazz;
    private static Class variationSetClazz;

    static {
        try {
            utABTestClazz = UTABTest.class;
            utABTestMethod = UTABTest.class.getMethod("activate", String.class, String.class);
            variationSetClazz = VariationSet.class;
            getVariationMethod = VariationSet.class.getMethod("getVariation", String.class);
            getExperimentBucketIdMethod = variationSetClazz.getMethod("getExperimentBucketId", new Class[0]);
            variationClazz = Variation.class;
            getValueMethod = Variation.class.getMethod("getValueAsString", String.class);
            isUTABTestValid = true;
        } catch (Exception e) {
            isUTABTestValid = false;
            ALog.d(TAG, "UTABTest not support.", (String) null, e, new Object[0]);
        }
        try {
            String str = TBSpeed.TAO_SUB_EDITION_DEFAULT;
            tbSpeedClazz = TBSpeed.class;
            isSpeedEditionMethod = TBSpeed.class.getDeclaredMethod("isSpeedEdition", Context.class, String.class);
            isTbSpeedSdkValid = true;
        } catch (Exception e2) {
            isTbSpeedSdkValid = false;
            ALog.d(TAG, "TBSpeed not support.", (String) null, e2, new Object[0]);
        }
        d.e(new d.d() { // from class: com.taobao.analysis.abtest.ABTestCenter.1
            public void background() {
                ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.abtest.ABTestCenter.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ABTestCenter.updateUTABTestInfo();
                    }
                });
            }

            public void forground() {
            }
        });
    }

    private static String getString(String str) {
        Context contextD;
        if (TextUtils.isEmpty(str) || (contextD = g.d()) == null) {
            return null;
        }
        return PreferenceManager.getDefaultSharedPreferences(contextD).getString(str, null);
    }

    public static String getTBSpeedBucket() {
        String str = "";
        if (!isTbSpeedSdkValid) {
            return null;
        }
        String str2 = tbSpeedBucket;
        if (str2 != null) {
            return str2;
        }
        try {
            Method declaredMethod = tbSpeedClazz.getDeclaredMethod("getSubEdition", new Class[0]);
            if (declaredMethod != null) {
                str2 = (String) declaredMethod.invoke(tbSpeedClazz, new Object[0]);
            }
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception e) {
            ALog.d(TAG, "getTbSpeedInfo fail.", (String) null, e, new Object[0]);
            if (str2 != null) {
            }
        }
        tbSpeedBucket = str;
        return str;
    }

    public static String getUTABTestBucketId(String str) {
        String strValueOf;
        if (!isUTABTestValid || TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (ABTestCenter.class) {
            try {
                Map<String, UTABTestInfo> map = utabTestInfos;
                UTABTestInfo uTABTestInfo = map.get(str);
                if (uTABTestInfo == null) {
                    uTABTestInfo = new UTABTestInfo(str, getString(SP_UTABTEST_PRE + str));
                    map.put(str, uTABTestInfo);
                    utabTestInfos = map;
                }
                strValueOf = String.valueOf(uTABTestInfo.bucketId);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strValueOf;
    }

    public static String getUTABTestValue(String str, String str2) {
        String str3;
        if (!isUTABTestValid || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (ABTestCenter.class) {
            try {
                Map<String, UTABTestInfo> map = utabTestInfos;
                UTABTestInfo uTABTestInfo = map.get(str);
                if (uTABTestInfo == null) {
                    uTABTestInfo = new UTABTestInfo(str, getString(SP_UTABTEST_PRE + str));
                }
                if (!uTABTestInfo.configMap.containsKey(str2)) {
                    uTABTestInfo.configMap.put(str2, null);
                }
                map.put(str, uTABTestInfo);
                utabTestInfos = map;
                str3 = uTABTestInfo.configMap.get(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str3;
    }

    public static boolean isTBSpeedEdition(String str) {
        Method method;
        if (isTbSpeedSdkValid && !TextUtils.isEmpty(str)) {
            try {
                Context contextD = g.d();
                if (contextD != null && (method = isSpeedEditionMethod) != null) {
                    return ((Boolean) method.invoke(tbSpeedClazz, contextD, str)).booleanValue();
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static void putString(String str, String str2) {
        Context contextD;
        if (TextUtils.isEmpty(str) || (contextD = g.d()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(contextD).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateUTABTestInfo() {
        UTABTestInfo value;
        if (isUTABTestValid) {
            try {
                for (Map.Entry<String, UTABTestInfo> entry : utabTestInfos.entrySet()) {
                    String key = entry.getKey();
                    Object objInvoke = utABTestMethod.invoke(utABTestClazz, UTABTEST_NAMESPACE, key);
                    if (objInvoke != null && (value = entry.getValue()) != null) {
                        UTABTestInfo uTABTestInfo = new UTABTestInfo(key);
                        boolean z = false;
                        for (Map.Entry<String, String> entry2 : value.configMap.entrySet()) {
                            String key2 = entry2.getKey();
                            Object objInvoke2 = getVariationMethod.invoke(objInvoke, key2);
                            if (objInvoke2 == null) {
                                break;
                            }
                            String str = (String) getValueMethod.invoke(objInvoke2, "");
                            uTABTestInfo.configMap.put(key2, str);
                            if (!TextUtils.isEmpty(str) && !str.equals(entry2.getValue())) {
                                z = true;
                            }
                        }
                        long jLongValue = ((Long) getExperimentBucketIdMethod.invoke(objInvoke, new Object[0])).longValue();
                        uTABTestInfo.bucketId = jLongValue;
                        if (jLongValue != value.bucketId) {
                            z = true;
                        }
                        if (z) {
                            putString(SP_UTABTEST_PRE + key, uTABTestInfo.toString());
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                ALog.d(TAG, "updateUTABTestInfo error.", (String) null, th, new Object[0]);
            }
        }
    }
}
