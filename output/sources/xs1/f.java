package xs1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.taobao.windvane.extra.uc.u;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.orange.OConstant;
import com.uc.crashsdk.JNIBridge;
import com.uc.webview.export.extension.SettingKeys;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f73364a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f73365b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f73366c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f73367d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f73368e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f73369f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f73370g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f73371h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f73372i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(File file, int i12, boolean z12) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i12];
                int i13 = fileInputStream.read(bArr);
                if (i13 <= 0) {
                    f(fileInputStream);
                    return null;
                }
                String str = new String(bArr, 0, i13);
                f(fileInputStream);
                return str;
            } catch (Throwable th2) {
                th = th2;
                if (z12) {
                    try {
                        h(false, th);
                    } finally {
                        f(fileInputStream);
                    }
                }
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[PHI: r2
      0x0024: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0012, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    public static String b(String str, String str2, boolean z12) throws Throwable {
        String str3 = null;
        if (u.c(str)) {
            String strA = a.a(str);
            if (!l(strA)) {
                if (z12) {
                    strA = strA.trim();
                    if (strA.toLowerCase().startsWith(OConstant.HTTP)) {
                        str3 = strA;
                    }
                } else {
                    str3 = strA;
                }
            }
        }
        return str3 == null ? str2 : str3;
    }

    public static String c(String[] strArr) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream());
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 512);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String strTrim = sb2.toString().trim();
                            f(bufferedReader);
                            f(inputStreamReader);
                            return strTrim;
                        }
                        sb2.append(line);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        h(false, th);
                        return null;
                    } finally {
                        f(bufferedReader);
                        f(inputStreamReader);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            inputStreamReader = null;
        }
    }

    public static ArrayList<String> d(File file, int i12) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, 512);
                int i13 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i13++;
                        if (i12 > 0 && i13 >= i12) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = fileReader2;
                        try {
                            h(false, th);
                            return arrayList;
                        } finally {
                            f(fileReader);
                            f(bufferedReader);
                        }
                    }
                }
                f(fileReader2);
                f(bufferedReader);
                return arrayList;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    public static void e(Context context) {
        if (f73364a != null) {
            l7.a.e("mContext is existed");
        }
        f73364a = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f73365b = applicationInfo.dataDir;
        f73366c = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f73367d = (String) obj;
        } catch (Throwable th2) {
            h(false, th2);
        }
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                h(true, th2);
            }
        }
    }

    public static void g(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i12 = fileInputStream2.read(bArr);
                        if (i12 == -1) {
                            f(fileInputStream2);
                            f(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i12);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        f(fileInputStream);
                        f(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void h(boolean z12, Throwable th2) {
        if (!z12) {
            try {
                if (!ws1.g.a()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th2.printStackTrace();
    }

    public static boolean i(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!i(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean j(File file, String str) {
        FileWriter fileWriter = null;
        try {
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                fileWriter2.write(str, 0, str.length());
                f(fileWriter2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileWriter = fileWriter2;
                try {
                    h(false, th);
                    return false;
                } finally {
                    f(fileWriter);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean k(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                f(fileOutputStream2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    h(false, th);
                    return false;
                } finally {
                    f(fileOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean l(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean m(String str) {
        return !l(str);
    }

    public static long n(String str) {
        if (!l(str)) {
            try {
                long j12 = Long.parseLong(str.trim());
                if (j12 < 0) {
                    return 0L;
                }
                return j12;
            } catch (NumberFormatException unused) {
            }
        }
        return 0L;
    }

    public static String o(File file) {
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[256];
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i12 = fileInputStream2.read(bArr);
                    if (i12 <= 0) {
                        String string = sb2.toString();
                        f(fileInputStream2);
                        return string;
                    }
                    sb2.append(new String(bArr, 0, i12));
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                try {
                    h(false, th);
                    return "";
                } finally {
                    f(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String p(String str) {
        try {
            byte[] bytes = str.getBytes(OConstant.UTF_8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b12 : bArrDigest) {
                char[] cArr = f73372i;
                char c12 = cArr[(b12 & 240) >> 4];
                char c13 = cArr[b12 & 15];
                sb2.append(c12);
                sb2.append(c13);
            }
            return sb2.toString();
        } catch (Exception e12) {
            l7.a.c("getMD5: ", e12);
            return null;
        }
    }

    public static byte[] q(File file) {
        FileInputStream fileInputStream;
        if (file.exists()) {
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    f(fileInputStream);
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        h(false, th);
                        return null;
                    } finally {
                        f(fileInputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return null;
    }

    public static boolean r() {
        int iIndexOf;
        s();
        String str = l(f73369f) ? "" : f73369f;
        if (!l(str) && (iIndexOf = str.indexOf(" root ")) > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.contains("x") || strSubstring.contains("s")) {
                return true;
            }
        }
        return false;
    }

    public static void s() {
        String strTrim;
        int iIndexOf;
        int iIndexOf2;
        if (f73370g) {
            return;
        }
        synchronized (f73371h) {
            try {
                if (f73370g) {
                    return;
                }
                String strC = c(new String[]{"sh", "-c", "type su"});
                if (!l(strC) && (iIndexOf = (strTrim = strC.trim()).indexOf(32)) > 0 && strTrim.contains("/su") && (iIndexOf2 = strTrim.indexOf(47, iIndexOf + 1)) > 0) {
                    String strSubstring = strTrim.substring(iIndexOf2);
                    f73368e = strSubstring;
                    String strC2 = c(new String[]{"ls", "-l", strSubstring});
                    if (!l(strC2)) {
                        f73369f = strC2.trim();
                    }
                }
                f73370g = true;
                if (ws1.b.f72378s && f73370g) {
                    JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, f73368e);
                    JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, f73369f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
