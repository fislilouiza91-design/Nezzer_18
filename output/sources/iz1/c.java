package iz1;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f56728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Object f56729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Method f56730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Method f56731d;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (c.class) {
                try {
                    if (c.f56729b == null || c.f56730c == null || c.f56731d == null) {
                        int i12 = 1;
                        while (true) {
                            if (i12 <= 3) {
                                try {
                                    spduLog.Tloge("tnetsdk.ABConfigUtils", null, "initializeGabReflection attempt", "attempt", Integer.valueOf(i12));
                                    if (c.c()) {
                                        boolean z12 = u3.a.f70247a;
                                        Field declaredField = u3.a.class.getDeclaredField("iabTest");
                                        declaredField.setAccessible(true);
                                        Object obj = declaredField.get(null);
                                        if (obj != null) {
                                            Method declaredMethod = obj.getClass().getDeclaredMethod("getABGlobalFeature", String.class, String.class, String.class);
                                            declaredMethod.setAccessible(true);
                                            Method declaredMethod2 = obj.getClass().getDeclaredMethod("getABGlobalExperimentBucketId", String.class, String.class);
                                            declaredMethod2.setAccessible(true);
                                            c.f56729b = obj;
                                            c.f56730c = declaredMethod;
                                            c.f56731d = declaredMethod2;
                                            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB Reflection init success", "attempt", Integer.valueOf(i12));
                                            break;
                                        }
                                        spduLog.Tloge("tnetsdk.ABConfigUtils", null, "iabTest object is null", new Object[0]);
                                    } else {
                                        spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB not initialized yet, waiting...", "attempt", Integer.valueOf(i12));
                                        if (i12 < 3) {
                                            Thread.sleep(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                                            i12++;
                                        } else {
                                            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB initialization failed after max retries", new Object[0]);
                                        }
                                    }
                                } catch (InterruptedException e12) {
                                    spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB Reflection init interrupted", "attempt", Integer.valueOf(i12), e12);
                                    Thread.currentThread().interrupt();
                                } catch (Throwable th2) {
                                    spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB Reflection init failed", "attempt", Integer.valueOf(i12), th2);
                                    if (i12 < 3) {
                                        try {
                                            Thread.sleep(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                                        } catch (InterruptedException unused) {
                                            Thread.currentThread().interrupt();
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                c.f56729b = null;
                                c.f56730c = null;
                                c.f56731d = null;
                            }
                            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB initialization failed, skip fetching config", new Object[0]);
                            return;
                        }
                    }
                    spduLog.Tloge("tnetsdk.ABConfigUtils", null, "GAB initialized successfully, start fetching config", new Object[0]);
                    try {
                        String strB = c.b("gab_switch");
                        if (strB != null) {
                            c.e("gab_switch", strB);
                            e.k(Integer.parseInt(strB));
                        }
                        long jLongValue = c.a().longValue();
                        if (jLongValue > 0) {
                            c.e("gab_bucket_number", String.valueOf(jLongValue));
                            ArrayList arrayList = e.f56735a;
                            spduLog.Tloge("tnetsdk.SwitchConfig", null, "GabBucketNumber=" + jLongValue, new Object[0]);
                            e.Z = jLongValue;
                        }
                        String strB2 = c.b("quic_cc_type");
                        if (strB2 != null) {
                            c.e("quic_cc_type", strB2);
                            e.w(Integer.parseInt(strB2));
                        }
                        String strB3 = c.b("quic_cc_min_window");
                        if (strB3 != null) {
                            c.e("quic_cc_min_window", strB3);
                            e.v(Integer.parseInt(strB3));
                        }
                        String strB4 = c.b("quic_cc_init_window");
                        if (strB4 != null) {
                            c.e("quic_cc_init_window", strB4);
                            e.t(Integer.parseInt(strB4));
                        }
                        String strB5 = c.b("quic_cc_loss_factor");
                        if (strB5 != null) {
                            c.e("quic_cc_loss_factor", strB5);
                            e.u(Float.parseFloat(strB5));
                        }
                        String strB6 = c.b("quic_cc_increase_factor");
                        if (strB6 != null) {
                            c.e("quic_cc_increase_factor", strB6);
                            e.s(Float.parseFloat(strB6));
                        }
                        String strB7 = c.b("quic_cc_fullbw_thresh");
                        if (strB7 != null) {
                            c.e("quic_cc_fullbw_thresh", strB7);
                            e.r(Float.parseFloat(strB7));
                        }
                        String strB8 = c.b("quic_cc_fullbw_cnt");
                        if (strB8 != null) {
                            c.e("quic_cc_fullbw_cnt", strB8);
                            e.q(Integer.parseInt(strB8));
                        }
                        spduLog.Tloge("tnetsdk.ABConfigUtils", null, "fetchGabConfigAsync completed", new Object[0]);
                    } catch (Throwable th3) {
                        spduLog.Tloge("tnetsdk.ABConfigUtils", null, "fetchGabConfigAsync failed", th3);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public static Long a() {
        try {
            if (f56729b != null && f56731d != null) {
                Object objInvoke = f56731d.invoke(f56729b, "aidc", "cctype-Android");
                if (!(objInvoke instanceof Long)) {
                    return 0L;
                }
                spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabBucketNumber", "result", objInvoke);
                return (Long) objInvoke;
            }
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabBucketNumber failed: not initialized", new Object[0]);
            return 0L;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabBucketNumber", "error", th2);
            return 0L;
        }
    }

    public static String b(String str) {
        try {
            if (f56729b != null && f56730c != null) {
                Object objInvoke = f56730c.invoke(f56729b, "aidc", "cctype-Android", str);
                if (!(objInvoke instanceof String)) {
                    return null;
                }
                spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabFeature", "featureName", str, "result", objInvoke);
                return (String) objInvoke;
            }
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabFeature failed: not initialized", "featureName", str);
            return null;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "getGabFeature", "featureName", str, "error", th2);
            return null;
        }
    }

    public static boolean c() {
        try {
            boolean z12 = u3.a.f70247a;
            Field declaredField = u3.a.class.getDeclaredField("isGABTestInitialized");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj instanceof AtomicBoolean) {
                return ((AtomicBoolean) obj).get();
            }
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof String) {
                return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase((String) obj);
            }
            return false;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "Check isGABTestInitialized failed", th2);
            return false;
        }
    }

    public static void d(Context context) {
        if (context == null) {
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "Context is null", new Object[0]);
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("tnet_android_ab_config", 0);
        f56728a = sharedPreferences;
        if (sharedPreferences != null) {
            try {
                String string = sharedPreferences.getString("gab_switch", null);
                if (string != null) {
                    e.k(Integer.parseInt(string));
                }
                String string2 = f56728a.getString("gab_bucket_number", null);
                if (string2 != null) {
                    long j12 = Long.parseLong(string2);
                    ArrayList arrayList = e.f56735a;
                    spduLog.Tloge("tnetsdk.SwitchConfig", null, "GabBucketNumber=" + j12, new Object[0]);
                    e.Z = j12;
                }
                String string3 = f56728a.getString("quic_cc_type", null);
                if (string3 != null) {
                    e.w(Integer.parseInt(string3));
                }
                String string4 = f56728a.getString("quic_cc_min_window", null);
                if (string4 != null) {
                    e.v(Integer.parseInt(string4));
                }
                String string5 = f56728a.getString("quic_cc_init_window", null);
                if (string5 != null) {
                    e.t(Integer.parseInt(string5));
                }
                String string6 = f56728a.getString("quic_cc_loss_factor", null);
                if (string6 != null) {
                    e.u(Float.parseFloat(string6));
                }
                String string7 = f56728a.getString("quic_cc_increase_factor", null);
                if (string7 != null) {
                    e.s(Float.parseFloat(string7));
                }
                String string8 = f56728a.getString("quic_cc_fullbw_thresh", null);
                if (string8 != null) {
                    e.r(Float.parseFloat(string8));
                }
                String string9 = f56728a.getString("quic_cc_fullbw_cnt", null);
                if (string9 != null) {
                    e.q(Integer.parseInt(string9));
                }
                spduLog.Tloge("tnetsdk.ABConfigUtils", null, "loadConfigFromSP completed", new Object[0]);
            } catch (Throwable th2) {
                spduLog.Tloge("tnetsdk.ABConfigUtils", null, "loadConfigFromSP failed", th2);
            }
        }
        f.a(new a());
    }

    public static void e(String str, String str2) {
        SharedPreferences sharedPreferences = f56728a;
        if (sharedPreferences == null || str2 == null) {
            return;
        }
        try {
            sharedPreferences.edit().putString(str, str2).apply();
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.ABConfigUtils", null, "saveConfigToSP failed", "key", str, "value", str2, th2);
        }
    }
}
