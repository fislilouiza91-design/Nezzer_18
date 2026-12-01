package hl;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static String b(Context context) {
        Integer numValueOf;
        String str;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                numValueOf = Integer.valueOf((int) (memoryInfo.threshold >> 10));
            } else {
                numValueOf = null;
            }
            StringBuilder sb2 = new StringBuilder("JavaTotal:");
            sb2.append(Runtime.getRuntime().totalMemory());
            sb2.append(" JavaFree:");
            sb2.append(Runtime.getRuntime().freeMemory());
            sb2.append(" NativeHeap:");
            sb2.append(Debug.getNativeHeapSize());
            sb2.append(" NativeAllocated:");
            sb2.append(Debug.getNativeHeapAllocatedSize());
            sb2.append(" NativeFree:");
            sb2.append(Debug.getNativeHeapFreeSize());
            sb2.append(" threshold:");
            if (numValueOf != null) {
                str = numValueOf + " KB";
            } else {
                str = "not valid";
            }
            sb2.append(str);
            return sb2.toString();
        } catch (Exception unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String c(Context context) {
        boolean zEquals;
        boolean z10;
        char c10;
        char c11;
        String str;
        char c12;
        StringBuilder sb2 = new StringBuilder();
        try {
            zEquals = "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            zEquals = false;
        }
        try {
            z10 = (context.getApplicationInfo().flags & 262144) != 0;
        } catch (Exception unused2) {
        }
        sb2.append("hasSDCard: " + zEquals + "\n");
        sb2.append("installSDCard: " + z10 + "\n");
        try {
            File rootDirectory = Environment.getRootDirectory();
            if (rootDirectory != null) {
                long[] jArrF = f(rootDirectory.getAbsolutePath());
                sb2.append("RootDirectory: " + rootDirectory.getAbsolutePath() + " ");
                c10 = 2;
                c11 = 0;
                try {
                    sb2 = sb2;
                    sb2.append("TotalSize: " + jArrF[0] + " FreeSize: " + jArrF[1] + " AvailableSize: " + jArrF[2] + " \n");
                } catch (Exception unused3) {
                    sb2 = sb2;
                }
            } else {
                c10 = 2;
                c11 = 0;
            }
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory != null) {
                long[] jArrF2 = f(dataDirectory.getAbsolutePath());
                sb2.append("DataDirectory: " + dataDirectory.getAbsolutePath() + " ");
                str = " \n";
                c12 = 1;
                sb2.append("TotalSize: " + jArrF2[c11] + " FreeSize: " + jArrF2[1] + " AvailableSize: " + jArrF2[c10] + str);
            } else {
                str = " \n";
                c12 = 1;
            }
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (dataDirectory != null) {
                sb2.append("ExternalStorageDirectory: " + externalStorageDirectory.getAbsolutePath() + r12);
                long[] jArrF3 = f(externalStorageDirectory.getAbsolutePath());
                sb2.append("TotalSize: " + jArrF3[c11] + " FreeSize: " + jArrF3[c12] + " AvailableSize: " + jArrF3[c10] + str);
            }
            File downloadCacheDirectory = Environment.getDownloadCacheDirectory();
            if (downloadCacheDirectory != null) {
                sb2.append("DownloadCacheDirectory: " + downloadCacheDirectory.getAbsolutePath() + r12);
                long[] jArrF4 = f(downloadCacheDirectory.getAbsolutePath());
                sb2.append("TotalSize: " + jArrF4[c11] + " FreeSize: " + jArrF4[c12] + " AvailableSize: " + jArrF4[c10] + str);
            }
        } catch (Exception unused4) {
        }
        return sb2.toString();
    }

    public static String d(long j10) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            return simpleDateFormat.format(new Date(j10));
        } catch (Exception unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String e(Context context) {
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static long[] f(String str) {
        long[] jArr = {-1, -1, -1};
        try {
            StatFs statFs = new StatFs(str);
            long blockSizeLong = statFs.getBlockSizeLong();
            long blockCountLong = statFs.getBlockCountLong();
            long freeBlocksLong = statFs.getFreeBlocksLong();
            long availableBlocksLong = statFs.getAvailableBlocksLong();
            jArr[0] = blockCountLong * blockSizeLong;
            jArr[1] = freeBlocksLong * blockSizeLong;
            jArr[2] = blockSizeLong * availableBlocksLong;
        } catch (Exception unused) {
        }
        return jArr;
    }

    public static String g(File file) throws Throwable {
        FileInputStream fileInputStream;
        StringBuilder sb2 = new StringBuilder();
        InputStreamReader inputStreamReader = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(fileInputStream);
                try {
                    char[] cArr = new char[4096];
                    while (true) {
                        int i10 = inputStreamReader2.read(cArr);
                        if (-1 == i10) {
                            break;
                        }
                        sb2.append(cArr, 0, i10);
                    }
                    a(inputStreamReader2);
                } catch (Exception unused) {
                    inputStreamReader = inputStreamReader2;
                    a(inputStreamReader);
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamReader = inputStreamReader2;
                    a(inputStreamReader);
                    a(fileInputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
        a(fileInputStream);
        return sb2.toString();
    }

    public static String h() throws Throwable {
        File file = new File("/proc/self/cmdline");
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                String line = bufferedReader2.readLine();
                if (line != null) {
                    arrayList.add(line);
                }
                a(bufferedReader2);
            } catch (IOException unused) {
                bufferedReader = bufferedReader2;
                a(bufferedReader);
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                a(bufferedReader);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
        return !arrayList.isEmpty() ? (String) arrayList.get(0) : CodeInputView.EMPTY_TEXT;
    }
}
