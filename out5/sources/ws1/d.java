package ws1;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.uc.crashsdk.export.ICrashClient;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static ICrashClient a;
    public static volatile ArrayList b;
    public static volatile ArrayList c;
    public static volatile ArrayList d;
    public static volatile ArrayList e;
    public static final Object f = new Object();

    public static void a(int i, int i2, String str) {
        ICrashClient iCrashClient = a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i, i2);
        }
        if (e != null) {
            synchronized (e) {
                try {
                    for (ValueCallback valueCallback : e) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString("processName", str);
                            bundle.putInt("key", i);
                            bundle.putInt(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, i2);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th) {
                            xs1.f.h(false, th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void b(String str, String str2, String str3) {
        if (xs1.f.l(str)) {
            l7.a.c("onLogGenerated file name is null!", (Exception) null);
            return;
        }
        boolean zEquals = e.h0().equals(str2);
        if (a != null) {
            File file = new File(str);
            try {
                if (zEquals) {
                    a.onLogGenerated(file, str3);
                } else {
                    a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
        }
        ArrayList<ValueCallback> arrayList = b;
        if (!zEquals) {
            arrayList = c;
        }
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    for (ValueCallback valueCallback : arrayList) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString("filePathName", str);
                            if (!zEquals) {
                                bundle.putString("processName", str2);
                            }
                            bundle.putString("logType", str3);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th2) {
                            xs1.f.h(false, th2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static void c(boolean z) {
        ICrashClient iCrashClient = a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z);
            } catch (Throwable th) {
                xs1.f.h(false, th);
            }
        }
        if (d != null) {
            synchronized (d) {
                try {
                    for (ValueCallback valueCallback : d) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("isJava", z);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th2) {
                            xs1.f.h(false, th2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static boolean d(ValueCallback<Bundle> valueCallback) {
        if (b == null) {
            synchronized (f) {
                try {
                    if (b == null) {
                        b = new ArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (b) {
            try {
                if (b.size() >= 3) {
                    return false;
                }
                b.add(valueCallback);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean e(ValueCallback<Bundle> valueCallback) {
        if (d == null) {
            synchronized (f) {
                try {
                    if (d == null) {
                        d = new ArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (d) {
            try {
                if (d.size() >= 3) {
                    return false;
                }
                d.add(valueCallback);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean f(ValueCallback<Bundle> valueCallback) {
        if (e == null) {
            synchronized (f) {
                try {
                    if (e == null) {
                        e = new ArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (e) {
            try {
                if (e.size() >= 3) {
                    return false;
                }
                e.add(valueCallback);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
