package mtopsdk.mtop.intf;

import com.braintreepayments.api.c3;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static final HashMap a = new HashMap();

    public static tx1.a a(String str) {
        tx1.a aVar;
        if (!c3.e(str)) {
            str = "INNER";
        }
        ConcurrentHashMap concurrentHashMap = Mtop.l;
        Mtop mtop = (Mtop) concurrentHashMap.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) concurrentHashMap.get(str);
                    if (mtop == null) {
                        HashMap map = a;
                        tx1.a aVar2 = (tx1.a) map.get(str);
                        if (aVar2 == null) {
                            synchronized (e.class) {
                                try {
                                    aVar = (tx1.a) map.get(str);
                                    if (aVar == null) {
                                        aVar = new tx1.a(str);
                                        map.put(str, aVar);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            aVar2 = aVar;
                        }
                        return aVar2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mtop.d;
    }

    public static void b(String str, String str2) {
        tx1.a aVarA = a(str);
        aVarA.h = str2;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopSetting", null, b.b.a(aVarA.a, " [setAppKey] appKey=", str2, new StringBuilder()));
        }
    }

    public static void c(int i, int i2, String str) {
        tx1.a aVarA = a(str);
        aVarA.f = i;
        aVarA.g = i2;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopSetting", null, aVarA.a + " [setAppKeyIndex] onlineAppKeyIndex=" + i + ",dailyAppkeyIndex=" + i2);
        }
    }

    public static void d(String str, String str2) {
        tx1.a aVarA = a(str);
        aVarA.m = str2;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopSetting", null, b.b.a(aVarA.a, " [setAppVersion] appVersion=", str2, new StringBuilder()));
        }
    }

    public static void e(String str, d4.a aVar) {
        tx1.a aVarA = a(str);
        aVarA.q = aVar;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopSetting", null, aVarA.a + " [setCacheImpl] set CacheImpl succeed.cacheImpl=" + aVar);
        }
    }

    public static void f(String str) {
        tx1.a aVarA = a(str);
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.MtopSetting", null, aVarA.a + "[setEnableProperty] set enableProperty succeed.property=ENABLE_NEW_DEVICE_ID,enable=false");
        }
        aVarA.v = false;
    }
}
