package android.taobao.windvane.extra.uc;

import android.os.Build;
import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String[] f958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f959e;

    public static void a(Closeable closeable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179744520")) {
            iSurgeon.surgeon$dispatch("-179744520", new Object[]{closeable});
        } else if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public static String b(String str) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141258339")) {
            return (String) iSurgeon.surgeon$dispatch("-2141258339", new Object[]{str});
        }
        try {
            fileInputStream = new FileInputStream(new File("/system/build.prop"));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                a(bufferedReader);
                                a(inputStreamReader);
                                a(fileInputStream);
                                return null;
                            }
                            if (line.contains(str)) {
                                String[] strArrSplit = line.split("=");
                                if (strArrSplit.length == 2 && strArrSplit[0].trim().equals(str)) {
                                    String strTrim = strArrSplit[1].trim();
                                    a(bufferedReader);
                                    a(inputStreamReader);
                                    a(fileInputStream);
                                    return strTrim;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                return null;
                            } finally {
                                a(bufferedReader);
                                a(inputStreamReader);
                                a(fileInputStream);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183269270")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1183269270", new Object[0])).booleanValue();
        }
        if (Build.VERSION.SDK_INT >= 23) {
            boolean zIs64Bit = Process.is64Bit();
            c1.n.f();
            return zIs64Bit;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2129400408")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("2129400408", new Object[0])).booleanValue();
        }
        try {
            Object objInvoke = ClassLoader.class.getDeclaredMethod("findLibrary", String.class).invoke(y.a.f73553n.getClassLoader(), "art");
            if (objInvoke != null) {
                return ((String) objInvoke).contains("lib64");
            }
            return false;
        } catch (Exception unused) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1121670272")) {
                return ((Boolean) iSurgeon3.surgeon$dispatch("1121670272", new Object[0])).booleanValue();
            }
            String[] strArr = Build.SUPPORTED_ABIS;
            String str = strArr.length > 0 ? strArr[0] : null;
            return str != null && str.contains("arm64");
        }
    }

    public static boolean d() {
        String str;
        String strB;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950386606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1950386606", new Object[]{"x86"})).booleanValue();
        }
        if (f959e == null) {
            f959e = System.getProperty("os.arch");
        }
        String str3 = f959e;
        if (str3 == null || !str3.toLowerCase().contains("x86")) {
            if (f955a == null) {
                try {
                    f955a = Build.CPU_ABI;
                    String str4 = Build.CPU_ABI2;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            String str5 = f955a;
            if (str5 == null || !str5.toLowerCase().contains("x86")) {
                if (f956b == null) {
                    try {
                        f956b = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                String[] strArr = f956b;
                if (strArr == null || strArr.length <= 0 || (str2 = strArr[0]) == null || !str2.toLowerCase().contains("x86")) {
                    if (f957c == null) {
                        f957c = b("ro.product.cpu.abi");
                    }
                    String str6 = f957c;
                    if (str6 == null || !str6.toLowerCase().contains("x86")) {
                        if (f958d == null && (strB = b("ro.product.cpu.abilist")) != null && strB.length() != 0) {
                            f958d = strB.split(",");
                        }
                        String[] strArr2 = f958d;
                        if (strArr2 == null || strArr2.length <= 0 || (str = strArr2[0]) == null || !str.toLowerCase().contains("x86")) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
