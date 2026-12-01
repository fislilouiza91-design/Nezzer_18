package ph;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ut.mini.internal.LogAdapter;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15322a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static LogAdapter f15323b;

    public static String a(String str, Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[" + str + "] ");
        if (map != null) {
            int size = map.size();
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb2.append(entry.getKey() + " : " + entry.getValue());
                i10++;
                if (i10 < size) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    public static String b(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb2.append("[" + str + "] ");
        if (objArr != null) {
            int length = objArr.length;
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i10];
                Object obj2 = objArr[i11];
                if (obj == null) {
                    obj = CodeInputView.EMPTY_TEXT;
                }
                if (obj2 == null) {
                    obj2 = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(String.format("%s:%s", obj, obj2));
                if (i11 < length - 1) {
                    sb2.append(",");
                }
                i10 += 2;
            }
            if (i10 == objArr.length - 1) {
                sb2.append(objArr[i10]);
            }
        }
        return sb2.toString();
    }

    public static String c() {
        String methodName;
        boolean z10 = f15322a;
        if (!z10) {
            return "Analytics";
        }
        StackTraceElement stackTraceElement = null;
        if (z10) {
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
        String strSubstring = CodeInputView.EMPTY_TEXT;
        if (stackTraceElement != null) {
            String className = stackTraceElement.getClassName();
            if (!TextUtils.isEmpty(className)) {
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
            }
            methodName = stackTraceElement.getMethodName();
        } else {
            methodName = CodeInputView.EMPTY_TEXT;
        }
        return com.facebook.m.c("Analytics.", strSubstring, ".", methodName);
    }

    public static void d() {
        if (k(4)) {
            f15323b.logd(c(), b(null, new Object[0]));
        } else if (f15322a) {
            c();
            b(null, new Object[0]);
        }
    }

    public static void e(String str, Map<String, String> map) {
        if (k(4)) {
            f15323b.logd(c(), a(str, map));
        } else if (f15322a) {
            c();
            a(str, map);
        }
    }

    public static void f(String str, Object... objArr) {
        if (k(4)) {
            f15323b.logd(c(), b(str, objArr));
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }

    public static void g() {
        if (k(1)) {
            f15323b.loge(c(), b(null, new Object[0]));
        } else if (f15322a) {
            c();
            b(null, new Object[0]);
        }
    }

    public static void h(String str, Throwable th2, Object... objArr) {
        if (k(1)) {
            f15323b.loge(c(), b(str, objArr), th2);
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }

    public static void i(String str, Object... objArr) {
        if (k(1)) {
            f15323b.loge(c(), b(str, objArr));
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }

    public static void j(String str, Object... objArr) {
        if (k(3)) {
            f15323b.logi(c(), b(str, objArr));
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }

    public static boolean k(int i10) {
        LogAdapter logAdapter = f15323b;
        return logAdapter != null && logAdapter.isValid() && i10 < f15323b.getLogLevel();
    }

    public static void l(String str, Throwable th2, Object... objArr) {
        if (k(2)) {
            f15323b.logw(c(), b(str, objArr), th2);
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }

    public static void m(String str, Object... objArr) {
        if (k(2)) {
            f15323b.logw(c(), b(str, objArr));
        } else if (f15322a) {
            c();
            b(str, objArr);
        }
    }
}
