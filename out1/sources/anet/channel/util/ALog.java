package anet.channel.util;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ALog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4166a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f4167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f4168c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f4169d = true;

    public interface a {
        void a(String str, String str2, Throwable th2);

        void d(String str, String str2);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th2);

        void i(String str, String str2);

        void w(String str, String str2);
    }

    public static class b implements a {
        @Override // anet.channel.util.ALog.a
        public final void a(String str, String str2, Throwable th2) {
            ALog.a(AHESnapshotModel.KEY_W, str, str2);
        }

        @Override // anet.channel.util.ALog.a
        public final void d(String str, String str2) {
            ALog.a("d", str, str2);
        }

        @Override // anet.channel.util.ALog.a
        public final void e(String str, String str2) {
            ALog.a("e", str, str2);
        }

        @Override // anet.channel.util.ALog.a
        public final void i(String str, String str2) {
            ALog.a("i", str, str2);
        }

        @Override // anet.channel.util.ALog.a
        public final void w(String str, String str2) {
            ALog.a(AHESnapshotModel.KEY_W, str, str2);
        }

        @Override // anet.channel.util.ALog.a
        public final void e(String str, String str2, Throwable th2) {
            ALog.a("e", str, str2);
        }
    }

    static {
        b bVar = new b();
        f4167b = bVar;
        f4168c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public static void a(String str, String str2, String str3) {
        byte b10;
        if (f4166a) {
            return;
        }
        try {
            if (anet.channel.b.s1()) {
                int iHashCode = str.hashCode();
                if (iHashCode != 100) {
                    if (iHashCode != 101) {
                        if (iHashCode != 105) {
                            if (iHashCode == 119 && str.equals(AHESnapshotModel.KEY_W)) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (str.equals("i")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals("e")) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("d")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    System.out.println("[D] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 1) {
                    System.out.println("[I] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 2) {
                    System.out.println("[W] " + str2 + " " + str3);
                    return;
                }
                if (b10 != 3) {
                    return;
                }
                System.out.println("[E] " + str2 + " " + str3);
            }
        } catch (Throwable unused) {
            f4166a = true;
        }
    }

    public static String b(String str, String str2, Object... objArr) {
        if (str == null && str2 == null && objArr == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder(64);
        if (!TextUtils.isEmpty(str2)) {
            ah0.a.a("|[seq:", str2, "]", sb2);
        }
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        if (objArr != null) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i11 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                Object obj = objArr[i10];
                if (obj == null) {
                    obj = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(obj);
                sb2.append(":");
                Object obj2 = objArr[i11];
                if (obj2 == null) {
                    obj2 = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(obj2);
                i10 += 2;
            }
            if (i10 < objArr.length) {
                sb2.append(" ");
                sb2.append(objArr[i10]);
            }
        }
        return sb2.toString();
    }

    public static void c(String str, String str2, String str3, Object... objArr) {
        f4168c.d(str, b(str2, str3, objArr));
    }

    public static void d(String str, String str2, String str3, Throwable th2, Object... objArr) {
        f4168c.e(str, b(str2, str3, objArr), th2);
    }

    public static void e(String str, String str2, String str3, Object... objArr) {
        f4168c.e(str, b(str2, str3, objArr));
    }

    public static void f(String str, String str2, String str3, Object... objArr) {
        f4168c.i(str, b(str2, str3, objArr));
    }

    public static void g(String str, String str2, String str3, Throwable th2, Object... objArr) {
        f4168c.a(str, b(str2, str3, objArr), th2);
    }

    public static void h(String str, String str2, String str3, Object... objArr) {
        f4168c.w(str, b(str2, str3, objArr));
    }

    @Deprecated
    public static void setUseTlog(boolean z10) {
        if (z10) {
            f4169d = true;
            return;
        }
        Context contextA = s.a();
        if (contextA != null) {
            try {
                if ((contextA.getApplicationInfo().flags & 2) == 0) {
                }
            } catch (Throwable unused) {
            }
            f4169d = false;
            f4168c = f4167b;
        }
        e("awcn.Utils", "[isApkDebug] context is null!", null, new Object[0]);
        if (s.a() != null) {
            return;
        }
        f4169d = false;
        f4168c = f4167b;
    }
}
