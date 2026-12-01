package com.taobao.mtop;

import com.aliexpress.framework.base.a;
import java.lang.reflect.Method;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTAdapter {
    private static final String COMMIT_EVENT_METHOD = "commitEvent";
    private static final String TAG = "MtopWVPlugin.UTAdapter";
    private static final String TBS_EXT_CLASS_NAME = "com.taobao.statistic.TBS$Ext";
    private static Class<?> cls;
    private static Method utCommitMethod;

    public static void commit(String str, int i12, Object obj, Object obj2, Object obj3, String... strArr) {
        Class<?> cls2;
        try {
            if (getUtCommitMethod() == null || (cls2 = cls) == null) {
                return;
            }
            utCommitMethod.invoke(cls2, str, Integer.valueOf(i12), obj, obj2, obj3, strArr);
        } catch (Exception e12) {
            TBSdkLog.d(TAG, null, "UTAdapter commit(String pageName,int eventId, Object arg1,Object arg2,Object arg3,String ... kvs) failed ---" + e12.toString());
        }
    }

    public static Method getUtCommitMethod() {
        Method method = utCommitMethod;
        if (method != null) {
            return method;
        }
        try {
            Class<?> clsLoadClass = UTAdapter.class.getClassLoader().loadClass(TBS_EXT_CLASS_NAME);
            cls = clsLoadClass;
            if (clsLoadClass != null) {
                utCommitMethod = clsLoadClass.getDeclaredMethod(COMMIT_EVENT_METHOD, String.class, Integer.TYPE, Object.class, Object.class, Object.class, String[].class);
            }
        } catch (Exception e12) {
            TBSdkLog.d(TAG, null, "Connot Found \"TBS.Ext.commitEvent(String, int, Object, Object, Object, String...)\" Method ---" + e12.toString());
        }
        return utCommitMethod;
    }

    private static String[] mapToArray(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        String[] strArr = new String[map.size()];
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                strArr[0] = "";
            } else {
                strArr[0] = a.a(key, "=", value);
            }
        }
        return strArr;
    }

    public static void commit(String str, int i12, String str2, String str3, String str4, Map<String, String> map) {
        try {
            commit(str, i12, str2, str3, str4, mapToArray(map));
        } catch (Throwable unused) {
        }
    }
}
