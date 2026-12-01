package mtopsdk.xstate;

import android.content.Context;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.ta.utdid2.device.UTDevice;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.d;
import mtopsdk.xstate.aidl.IXState;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static a b;
    public static final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static volatile AtomicBoolean d = new AtomicBoolean(false);
    public static Context e = null;

    public static class a extends mtopsdk.common.util.a<IXState> {
    }

    public static boolean a() {
        a aVar = b;
        if (aVar == null) {
            return false;
        }
        if (aVar.a != 0) {
            return true;
        }
        b.a(e);
        return false;
    }

    public static String b(String str, String str2) {
        if (c3.c(str2)) {
            return null;
        }
        if (c3.e(str)) {
            str2 = c3.a(str, str2);
        }
        if (!a() || !d.get()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return a.get(str2);
        }
        try {
            return ((IXState) b.a).getValue(str2);
        } catch (Exception e2) {
            TBSdkLog.e("mtopsdk.XState", null, "[getValue] IXState.getValue(Key) failed,key:" + str2, e2);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return a.get(str2);
        }
    }

    public static void c(Context context) {
        String utdid;
        if (context == null) {
            TBSdkLog.d("mtopsdk.XState", null, "[init]init error,context is null");
            return;
        }
        if (c.compareAndSet(false, true)) {
            e = context.getApplicationContext();
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, "[init]XState init called");
            }
            d dVarB = d.b();
            Context applicationContext = context.getApplicationContext();
            dVarB.getClass();
            mtopsdk.common.util.b.b().getClass();
            String strA = mtopsdk.common.util.b.a(applicationContext, "MtopConfigStore", "", "uaAddDeviceType");
            if (c3.e(strA)) {
                dVarB.X = Boolean.parseBoolean(strA);
            }
            try {
                String strA2 = oy1.a.a(context);
                ConcurrentHashMap<String, String> concurrentHashMap = a;
                if (strA2 != null) {
                    concurrentHashMap.put("ua", strA2);
                }
                if (concurrentHashMap.get("utdid") == null && (utdid = UTDevice.getUtdid(context)) != null) {
                    concurrentHashMap.put("utdid", utdid);
                }
                concurrentHashMap.put("t_offset", "0");
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.XState", null, "[initPhoneInfo]initPhoneInfo error", th);
            }
            try {
                d.b().e(context.getApplicationContext());
                if (tx1.c.r.O) {
                    String strC = mtopsdk.common.util.c.c(context);
                    if (!"com.taobao.taobao:widget".equals(strC)) {
                        if ("com.taobao.taobao:widgetProvider".equals(strC)) {
                        }
                    }
                    TBSdkLog.d("mtopsdk.XState", null, "[widgetProcess] use local data, process=" + strC);
                    return;
                }
            } catch (Throwable th2) {
                TBSdkLog.d("mtopsdk.XState", null, "[widgetProcess] use local data error: " + th2.getMessage());
            }
            if (b != null) {
                g();
                return;
            }
            a aVar = new a();
            b = aVar;
            aVar.a(context);
        }
    }

    public static boolean d() {
        String strB = b(null, "AppBackground");
        if (strB == null) {
            return false;
        }
        try {
            return Boolean.valueOf(strB).booleanValue();
        } catch (Exception unused) {
            TBSdkLog.d("mtopsdk.XState", null, "[isAppBackground] parse KEY_APP_BACKGROUND error");
            return false;
        }
    }

    public static void e(String str, String str2) {
        if (c3.c(str2)) {
            return;
        }
        if (c3.e(str)) {
            str2 = c3.a(str, str2);
        }
        if (!a() || !d.get()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, "[removeKey]Attention :Use XState Local Mode: key:" + str2);
            }
            a.remove(str2);
            return;
        }
        try {
            ((IXState) b.a).removeKey(str2);
        } catch (Exception e2) {
            TBSdkLog.e("mtopsdk.XState", null, "[removeKey] IXState.removeKey(key) failed,key:" + str2, e2);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, "[removeKey]Attention :Use XState Local Mode: key:" + str2);
            }
            a.remove(str2);
        }
    }

    public static void f(String str, String str2, String str3) {
        if (c3.c(str2) || c3.c(str3)) {
            return;
        }
        if (c3.e(str)) {
            str2 = c3.a(str, str2);
        }
        if (!a() || !d.get()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, m.c("[setValue]Attention :Use XState Local Mode: key:", str2, ",value:", str3));
            }
            a.put(str2, str3);
            return;
        }
        try {
            ((IXState) b.a).setValue(str2, str3);
        } catch (Exception e2) {
            TBSdkLog.e("mtopsdk.XState", null, m.c("[setValue] IXState.setValue(key,value) failed,key:", str2, ",value:", str3), e2);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.XState", null, m.c("[setValue]Attention :Use XState Local Mode: key:", str2, ",value:", str3));
            }
            a.put(str2, str3);
        }
    }

    public static void g() {
        if (a()) {
            IXState iXState = (IXState) b.a;
            try {
                iXState.init();
                for (Map.Entry<String, String> entry : a.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    try {
                        iXState.setValue(key, value);
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.XState", null, "[syncToRemote] sync succeed, key:" + key + ",value:" + value);
                        }
                    } catch (Exception e2) {
                        TBSdkLog.e("mtopsdk.XState", null, "[syncToRemote] sync error, key:" + key + ",value:" + value, e2);
                    }
                }
                d.compareAndSet(false, true);
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.XState", null, "syncToRemote error.", th);
            }
        }
    }
}
