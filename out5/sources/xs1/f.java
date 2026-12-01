package xs1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.taobao.windvane.extra.uc.u;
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
    public static Context a = null;
    public static String b = null;
    public static String c = null;
    public static String d = null;
    public static String e = null;
    public static String f = null;
    public static boolean g = false;
    public static final Object h = new Object();
    public static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(File file, int i2, boolean z) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i2];
                int i3 = fileInputStream.read(bArr);
                if (i3 <= 0) {
                    f(fileInputStream);
                    return null;
                }
                String str = new String(bArr, 0, i3);
                f(fileInputStream);
                return str;
            } catch (Throwable th) {
                th = th;
                if (z) {
                    try {
                        h(false, th);
                    } finally {
                        f(fileInputStream);
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[PHI: r2
      0x0024: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0012, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    public static String b(String str, String str2, boolean z) throws Throwable {
        String str3 = null;
        if (u.c(str)) {
            String strA = a.a(str);
            if (!l(strA)) {
                if (z) {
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
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String strTrim = sb.toString().trim();
                            f(bufferedReader);
                            f(inputStreamReader);
                            return strTrim;
                        }
                        sb.append(line);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        h(false, th);
                        return null;
                    } finally {
                        f(bufferedReader);
                        f(inputStreamReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            inputStreamReader = null;
        }
    }

    public static ArrayList<String> d(File file, int i2) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, 512);
                int i3 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i3++;
                        if (i2 > 0 && i3 >= i2) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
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
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    public static void e(Context context) {
        if (a != null) {
            l7.a.e("mContext is existed");
        }
        a = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        b = applicationInfo.dataDir;
        c = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            d = (String) obj;
        } catch (Throwable th) {
            h(false, th);
        }
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                h(true, th);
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
                        int i2 = fileInputStream2.read(bArr);
                        if (i2 == -1) {
                            f(fileInputStream2);
                            f(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        f(fileInputStream);
                        f(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static void h(boolean z, Throwable th) {
        if (!z) {
            try {
                if (!ws1.g.a()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th.printStackTrace();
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
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter2;
                try {
                    h(false, th);
                    return false;
                } finally {
                    f(fileWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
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
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    h(false, th);
                    return false;
                } finally {
                    f(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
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
                long j = Long.parseLong(str.trim());
                if (j < 0) {
                    return 0L;
                }
                return j;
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
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i2 = fileInputStream2.read(bArr);
                    if (i2 <= 0) {
                        String string = sb.toString();
                        f(fileInputStream2);
                        return string;
                    }
                    sb.append(new String(bArr, 0, i2));
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                try {
                    h(false, th);
                    return "";
                } finally {
                    f(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String p(String str) {
        try {
            byte[] bytes = str.getBytes(OConstant.UTF_8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                char[] cArr = i;
                char c2 = cArr[(b2 & 240) >> 4];
                char c3 = cArr[b2 & 15];
                sb.append(c2);
                sb.append(c3);
            }
            return sb.toString();
        } catch (Exception e2) {
            l7.a.c("getMD5: ", e2);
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
                } catch (Throwable th) {
                    th = th;
                    try {
                        h(false, th);
                        return null;
                    } finally {
                        f(fileInputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        }
        return null;
    }

    public static boolean r() {
        int iIndexOf;
        s();
        String str = l(f) ? "" : f;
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
        if (g) {
            return;
        }
        synchronized (h) {
            try {
                if (g) {
                    return;
                }
                String strC = c(new String[]{"sh", "-c", "type su"});
                if (!l(strC) && (iIndexOf = (strTrim = strC.trim()).indexOf(32)) > 0 && strTrim.contains("/su") && (iIndexOf2 = strTrim.indexOf(47, iIndexOf + 1)) > 0) {
                    String strSubstring = strTrim.substring(iIndexOf2);
                    e = strSubstring;
                    String strC2 = c(new String[]{"ls", "-l", strSubstring});
                    if (!l(strC2)) {
                        f = strC2.trim();
                    }
                }
                g = true;
                if (ws1.b.s && g) {
                    JNIBridge.set(123, e);
                    JNIBridge.set(124, f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
