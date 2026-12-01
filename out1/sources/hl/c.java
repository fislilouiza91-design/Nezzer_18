package hl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.fastjson.parser.JSONToken;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f13832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f13833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f13834c = {"Unknown", "Unknown"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f13835d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f13836e = null;

    public static byte[] a(int i10) {
        return new byte[]{(byte) ((i10 >> 24) % 256), (byte) ((i10 >> 16) % 256), (byte) ((i10 >> 8) % 256), (byte) (i10 % 256)};
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #4 {Exception -> 0x0058, blocks: (B:28:0x0050, B:30:0x0055), top: B:40:0x0050 }] */
    public static String b() throws Throwable {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        String line;
        String str = f13832a;
        if (str != null) {
            return str;
        }
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                fileReader.close();
                            }
                        } catch (IOException unused) {
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            if (bufferedReader != null) {
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (Exception unused2) {
                                    throw th2;
                                }
                            } else if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th2;
                        }
                        bufferedReader.close();
                        return null;
                    } while (!line.contains("Hardware"));
                    String str2 = line.split(":")[1];
                    f13832a = str2;
                    try {
                        fileReader.close();
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    return str2;
                } catch (IOException unused4) {
                    bufferedReader = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    bufferedReader = null;
                }
            } catch (Exception unused5) {
            }
        } catch (IOException unused6) {
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    @SuppressLint({"WrongConstant"})
    public static String[] c(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        String str;
        String[] strArr = f13834c;
        if (context == null) {
            return strArr;
        }
        try {
            if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    strArr[0] = "Wi-Fi";
                    return strArr;
                }
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            str = "2G";
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case JSONToken.LBRACKET /* 14 */:
                        case 15:
                            str = "3G";
                            break;
                        case JSONToken.RBRACE /* 13 */:
                            str = "4G";
                            break;
                        default:
                            str = "Unknown";
                            break;
                    }
                    strArr[0] = str;
                    strArr[1] = activeNetworkInfo.getSubtypeName();
                }
            }
        } catch (Throwable unused) {
        }
        return strArr;
    }

    public static final String d() {
        try {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int iNanoTime = (int) System.nanoTime();
            int iNextInt = new Random().nextInt();
            int iNextInt2 = new Random().nextInt();
            byte[] bArrA = a(iCurrentTimeMillis);
            byte[] bArrA2 = a(iNanoTime);
            byte[] bArrA3 = a(iNextInt);
            byte[] bArrA4 = a(iNextInt2);
            byte[] bArr = new byte[16];
            System.arraycopy(bArrA, 0, bArr, 0, 4);
            System.arraycopy(bArrA2, 0, bArr, 4, 4);
            System.arraycopy(bArrA3, 0, bArr, 8, 4);
            System.arraycopy(bArrA4, 0, bArr, 12, 4);
            return b.b(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
