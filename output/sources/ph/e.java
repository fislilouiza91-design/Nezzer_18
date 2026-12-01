package ph;

import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import com.ut.mini.internal.LogAdapter;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f65685a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static LogAdapter f65686b;

    public static String a(String str, Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[" + str + "] ");
        if (map != null) {
            int size = map.size();
            int i12 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey() + " : " + entry.getValue());
                i12++;
                if (i12 < size) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    public static String b(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb2.append("[" + str + "] ");
        if (objArr != null) {
            int length = objArr.length;
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i13 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i12];
                Object obj2 = objArr[i13];
                if (obj == null) {
                    obj = "";
                }
                if (obj2 == null) {
                    obj2 = "";
                }
                sb2.append(String.format("%s:%s", obj, obj2));
                if (i13 < length - 1) {
                    sb2.append(",");
                }
                i12 += 2;
            }
            if (i12 == objArr.length - 1) {
                sb2.append(objArr[i12]);
            }
        }
        return sb2.toString();
    }

    public static String c() {
        String methodName;
        boolean z12 = f65685a;
        if (!z12) {
            return "Analytics";
        }
        StackTraceElement stackTraceElement = null;
        if (z12) {
            try {
                for (StackTraceElement stackTraceElement2 : Thread.currentThread().getStackTrace()) {
                    if (!stackTraceElement2.isNativeMethod() && !stackTraceElement2.getClassName().equals(Thread.class.getName()) && !stackTraceElement2.getClassName().equals(e.class.getName())) {
                        stackTraceElement = stackTraceElement2;
                        break;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        String strSubstring = "";
        if (stackTraceElement != null) {
            String className = stackTraceElement.getClassName();
            strSubstring = TextUtils.isEmpty(className) ? "" : className.substring(className.lastIndexOf(46) + 1);
            methodName = stackTraceElement.getMethodName();
        } else {
            methodName = "";
        }
        return com.facebook.m.c("Analytics.", strSubstring, TrackImpl.PARAM_INTERNAL_SPM_SPLIT, methodName);
    }

    public static void d() {
        if (k(4)) {
            f65686b.logd(c(), b(null, new Object[0]));
        } else if (f65685a) {
            c();
            b(null, new Object[0]);
        }
    }

    public static void e(String str, Map<String, String> map) {
        if (k(4)) {
            f65686b.logd(c(), a(str, map));
        } else if (f65685a) {
            c();
            a(str, map);
        }
    }

    public static void f(String str, Object... objArr) {
        if (k(4)) {
            f65686b.logd(c(), b(str, objArr));
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }

    public static void g() {
        if (k(1)) {
            f65686b.loge(c(), b(null, new Object[0]));
        } else if (f65685a) {
            c();
            b(null, new Object[0]);
        }
    }

    public static void h(String str, Throwable th2, Object... objArr) {
        if (k(1)) {
            f65686b.loge(c(), b(str, objArr), th2);
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }

    public static void i(String str, Object... objArr) {
        if (k(1)) {
            f65686b.loge(c(), b(str, objArr));
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }

    public static void j(String str, Object... objArr) {
        if (k(3)) {
            f65686b.logi(c(), b(str, objArr));
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }

    public static boolean k(int i12) {
        LogAdapter logAdapter = f65686b;
        return logAdapter != null && logAdapter.isValid() && i12 < f65686b.getLogLevel();
    }

    public static void l(String str, Throwable th2, Object... objArr) {
        if (k(2)) {
            f65686b.logw(c(), b(str, objArr), th2);
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }

    public static void m(String str, Object... objArr) {
        if (k(2)) {
            f65686b.logw(c(), b(str, objArr));
        } else if (f65685a) {
            c();
            b(str, objArr);
        }
    }
}
