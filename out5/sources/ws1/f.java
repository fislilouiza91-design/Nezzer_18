package ws1;

import android.taobao.windvane.extra.uc.u;
import android.taobao.windvane.extra.uc.v;
import android.util.SparseArray;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public static final Object a = new Object();
    public static final SparseArray<String> b = new SparseArray<>();
    public static final Object c = new Object();
    public static boolean d = false;

    public static int a(StringBuffer stringBuffer, String str) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            return 0;
        }
        int iIndexOf2 = stringBuffer.indexOf("=", str.length() + iIndexOf);
        if (iIndexOf2 < 0) {
            l7.a.e(str.concat(" line not contain '='!"));
            return 0;
        }
        int i = iIndexOf2 + 1;
        int iIndexOf3 = stringBuffer.indexOf("\n", i);
        if (iIndexOf3 < 0) {
            iIndexOf3 = stringBuffer.length();
        }
        try {
            int i2 = Integer.parseInt(stringBuffer.substring(i, iIndexOf3));
            if (i2 < 0) {
                return 0;
            }
            return i2;
        } catch (NumberFormatException e) {
            xs1.f.h(false, e);
            return 0;
        }
    }

    public static int b(boolean z) {
        if (z) {
            if (b.g == null) {
                b.g = b.w("stcb");
            }
            if (k(b.g)) {
                return 1;
            }
        } else {
            File[] fileArrX = b.x(".stcb");
            if (fileArrX != null) {
                int i = 0;
                for (File file : fileArrX) {
                    if (k(file.getAbsolutePath())) {
                        i++;
                    }
                }
                return i;
            }
        }
        return 0;
    }

    public static String c(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        int iIndexOf = stringBuffer.indexOf("[");
        if (iIndexOf < 0) {
            l7.a.c("getProcessName: Can not found process name start!", (Exception) null);
            return null;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = stringBuffer.indexOf("]", i);
        if (iIndexOf2 < 0) {
            l7.a.c("getProcessName: Can not found process name end!", (Exception) null);
            return null;
        }
        String strSubstring = stringBuffer.substring(i, iIndexOf2);
        if (strSubstring.length() > 0) {
            return strSubstring;
        }
        l7.a.c("getProcessName: process name is empty", (Exception) null);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:19:0x0031 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_LEAVE, TryCatch #5 {Exception -> 0x0038, all -> 0x0035, blocks: (B:17:0x002b, B:19:0x0031), top: B:39:0x002b }] */
    public static StringBuffer d(File file) throws Throwable {
        StringBuffer stringBuffer;
        FileReader fileReader;
        int i;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        int i2 = 1024;
        char[] cArr = null;
        while (cArr == null && i2 > 0) {
            try {
                cArr = new char[i2];
            } catch (Throwable unused) {
                i2 /= 2;
                if (i2 < 512) {
                    if (cArr == null) {
                        l7.a.c("readCrashStatData alloc buffer failed!", (Exception) null);
                        return null;
                    }
                    stringBuffer = new StringBuffer();
                    try {
                        try {
                            fileReader = new FileReader(file);
                            try {
                                i = fileReader.read(cArr);
                                if (i > 0) {
                                    stringBuffer.append(cArr, 0, i);
                                }
                                xs1.f.f(fileReader);
                            } catch (Exception e) {
                                e = e;
                                fileReader2 = fileReader;
                                xs1.f.h(false, e);
                                xs1.f.f(fileReader2);
                            } catch (Throwable th) {
                                th = th;
                                fileReader2 = fileReader;
                                xs1.f.f(fileReader2);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                        return stringBuffer;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        if (cArr == null) {
            l7.a.c("readCrashStatData alloc buffer failed!", (Exception) null);
            return null;
        }
        stringBuffer = new StringBuffer();
        fileReader = new FileReader(file);
        i = fileReader.read(cArr);
        if (i > 0) {
            stringBuffer.append(cArr, 0, i);
        }
        xs1.f.f(fileReader);
        return stringBuffer;
    }

    public static void e(int i, int i2) {
        if (i2 != 0) {
            f(b.v(), new xs1.d(751, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
            return;
        }
        l7.a.e("Add stat for type " + i + " with count 0!");
    }

    public static void f(String str, xs1.d dVar) {
        b.o(a, str, dVar);
    }

    public static void g(StringBuffer stringBuffer, String str, int i) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            if (i > 0) {
                stringBuffer.append(str);
                stringBuffer.append("=");
                stringBuffer.append(i);
                stringBuffer.append("\n");
                return;
            }
            return;
        }
        int iIndexOf2 = stringBuffer.indexOf("\n", iIndexOf);
        if (iIndexOf2 < 0) {
            iIndexOf2 = stringBuffer.length();
        }
        StringBuilder sbB = v.b(str, "=");
        sbB.append(String.valueOf(i));
        stringBuffer.replace(iIndexOf, iIndexOf2, sbB.toString());
    }

    public static boolean h(File file, StringBuffer stringBuffer) throws Throwable {
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    String string = stringBuffer.toString();
                    fileWriter2.write(string, 0, string.length());
                    xs1.f.f(fileWriter2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    xs1.f.h(false, e);
                    xs1.f.f(fileWriter);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    xs1.f.f(fileWriter);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean i(String str, boolean z) {
        if (xs1.g.k("crash detail report", z)) {
            return false;
        }
        return b.o(a, str, new xs1.d(752, new Object[]{str}));
    }

    public static void j(boolean z) {
        if (g.a.mEnableStatReport && !b.e()) {
            e.j0();
            if (!xs1.g.i) {
                xs1.g.f(1, z);
            }
            l(z);
            if (b.b() && g.a.mEnableStatSyncReport) {
                i(b.v(), z);
                xs1.g.o(z);
            }
        }
    }

    public static boolean k(String str) {
        if (!xs1.f.l(str) && u.c(str)) {
            return b.o(a, str, new xs1.d(755, new Object[]{str}));
        }
        return false;
    }

    public static void l(boolean z) {
        if (d) {
            return;
        }
        synchronized (c) {
            try {
                if (d) {
                    return;
                }
                if (xs1.g.k("crash detail", z)) {
                    return;
                }
                b.i();
                if (!b.A) {
                    b.i();
                    if (b.B) {
                        e(101, 1);
                        if (b.z()) {
                            e(43, 1);
                        }
                    }
                    e(100, 1);
                    d = true;
                }
                e(2, 1);
                if (b.z()) {
                    e(42, 1);
                }
                e(1, 1);
                e(100, 1);
                d = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static SparseArray<String> m() {
        SparseArray<String> sparseArrayClone;
        o();
        SparseArray<String> sparseArray = b;
        synchronized (sparseArray) {
            sparseArrayClone = sparseArray.clone();
        }
        return sparseArrayClone;
    }

    public static boolean n(String str) {
        if (!xs1.f.l(str) && u.c(str)) {
            return b.o(a, str, new xs1.d(756, new Object[]{str}));
        }
        return false;
    }

    public static void o() {
        SparseArray<String> sparseArray = b;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() != 0) {
                    return;
                }
                sparseArray.put(100, "start_pv");
                sparseArray.put(102, "start_hpv");
                sparseArray.put(1, "all_all");
                sparseArray.put(2, "all_fg");
                sparseArray.put(101, "all_bg");
                sparseArray.put(3, "java_fg");
                sparseArray.put(4, "java_bg");
                sparseArray.put(7, "native_fg");
                sparseArray.put(8, "native_bg");
                sparseArray.put(27, "native_anr_fg");
                sparseArray.put(28, "native_anr_bg");
                sparseArray.put(9, "native_ok");
                sparseArray.put(10, "unexp_anr");
                sparseArray.put(29, "unexp_lowmem");
                sparseArray.put(30, "unexp_killed");
                sparseArray.put(31, "unexp_exit");
                sparseArray.put(32, "unexp_restart");
                sparseArray.put(46, "unexp_crash_java");
                sparseArray.put(47, "unexp_crash_native");
                sparseArray.put(48, "unexp_dependency_died");
                sparseArray.put(49, "unexp_excessive_resource_usage");
                sparseArray.put(50, "unexp_freezer");
                sparseArray.put(51, "unexp_init_failure");
                sparseArray.put(52, "unexp_other_killed_by_sys");
                sparseArray.put(53, "unexp_pkg_state_change");
                sparseArray.put(54, "unexp_pkg_updated");
                sparseArray.put(55, "unexp_permission_change");
                sparseArray.put(56, "unexp_user_requested");
                sparseArray.put(57, "unexp_user_stopped");
                sparseArray.put(11, "unexp_fg");
                sparseArray.put(12, "unexp_bg");
                sparseArray.put(40, "anr_fg");
                sparseArray.put(41, "anr_bg");
                sparseArray.put(42, "anr_cr_fg");
                sparseArray.put(43, "anr_cr_bg");
                sparseArray.put(44, "anr_ffg");
                sparseArray.put(45, "anr_fbg");
                sparseArray.put(13, "log_up_succ");
                sparseArray.put(14, "log_up_fail");
                sparseArray.put(15, "log_empty");
                sparseArray.put(200, "log_tmp");
                sparseArray.put(16, "log_abd_all");
                sparseArray.put(22, "log_abd_builtin");
                sparseArray.put(23, "log_abd_custom");
                sparseArray.put(17, "log_large");
                sparseArray.put(18, "log_up_all");
                sparseArray.put(19, "log_up_bytes");
                sparseArray.put(20, "log_up_crash");
                sparseArray.put(21, "log_up_custom");
                sparseArray.put(24, "log_zipped");
                sparseArray.put(201, "log_enced");
                sparseArray.put(25, "log_renamed");
                sparseArray.put(26, "log_safe_skip");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
