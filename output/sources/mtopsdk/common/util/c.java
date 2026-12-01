package mtopsdk.common.util;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import com.taobao.tao.image.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Context f62177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f62178e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f62174a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f62175b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<String> f62176c = Collections.singletonList("mtop.common.gettimestamp$*");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final char[] f62179f = {Logger.LEVEL_E, 'T', 'A', 'O', Logger.LEVEL_I, 'N', 'S', 'R', 'H', Logger.LEVEL_L, Logger.LEVEL_D, 'C', 'U', 'M', 'F', 'P', 'G', Logger.LEVEL_W, 'Y', 'B', Logger.LEVEL_V, 'K', 'X', 'J', 'Q', 'Z'};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final char[] f62180g = {'e', 't', 'a', 'o', 'i', 'n', 's', 'r', 'h', 'l', 'd', 'c', 'u', 'm', 'f', 'p', 'g', 'w', 'y', 'b', 'v', 'k', 'x', 'j', 'q', 'z'};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final char[] f62181h = {'8', '6', '1', '5', '9', '2', '3', '0', '4', '7'};

    public static String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < str.length(); i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = f62179f[cCharAt - 'A'];
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                cCharAt = f62180g[cCharAt - 'a'];
            } else if (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = f62181h[cCharAt - '0'];
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static Context b() {
        if (f62177d == null) {
            synchronized (c.class) {
                if (f62177d == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                        f62177d = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
                    } catch (Exception unused) {
                        TBSdkLog.d("mtopsdk.MtopUtils", null, "getContext through reflection error.");
                    }
                }
            }
        }
        return f62177d;
    }

    @TargetApi(3)
    public static String c(Context context) {
        if (context == null) {
            return f62178e;
        }
        if (f62178e == null) {
            synchronized (c.class) {
                if (f62178e == null) {
                    try {
                        int iMyPid = Process.myPid();
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                if (runningAppProcessInfo.pid == iMyPid) {
                                    f62178e = runningAppProcessInfo.processName;
                                    if (!TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                        break;
                                    }
                                    TBSdkLog.g("mtopsdk.MtopUtils", null, "get current processName succeed,processName=" + f62178e);
                                    break;
                                }
                            }
                        }
                    } catch (Exception e12) {
                        TBSdkLog.e("mtopsdk.MtopUtils", null, "get current processName failed.", e12);
                    }
                }
            }
        }
        return f62178e;
    }

    @TargetApi(4)
    public static boolean d(Context context) {
        if (context == null) {
            context = b();
        }
        if (context == null) {
            TBSdkLog.d("mtopsdk.MtopUtils", null, "[isApkDebug] context is null!");
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
        }
    }

    public static final boolean e(String str) {
        for (char c12 : str.toCharArray()) {
            try {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c12);
                if (unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.GENERAL_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                    return true;
                }
            } catch (Throwable unused) {
                if (c12 < 19968) {
                    continue;
                } else if (c12 <= 40959) {
                    return true;
                }
            }
        }
        return false;
    }

    @TargetApi(3)
    public static boolean f() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static byte[] g(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        byte[] byteArray = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(str));
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i12 = fileInputStream.read(bArr);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused) {
                        }
                    } catch (FileNotFoundException unused2) {
                        TBSdkLog.i("mtopsdk.MtopUtils", null, "readFile error.filePath={" + str + "} is not found.");
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        th = th2;
                        TBSdkLog.j("mtopsdk.MtopUtils", null, "readFile error.filePath={" + str + "}", th);
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        return byteArray;
                    }
                } catch (FileNotFoundException unused5) {
                    byteArrayOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th4) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused6) {
                    }
                }
                if (fileInputStream == null) {
                    throw th4;
                }
                try {
                    fileInputStream.close();
                    throw th4;
                } catch (IOException unused7) {
                    throw th4;
                }
            }
        } catch (FileNotFoundException unused8) {
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        try {
            fileInputStream.close();
        } catch (IOException unused9) {
        }
        return byteArray;
    }

    public static Serializable h(File file, String str) {
        FileInputStream fileInputStream;
        Serializable serializable;
        try {
            try {
                File file2 = new File(file, str);
                if (!file2.exists()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file2);
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                    serializable = (Serializable) objectInputStream.readObject();
                    try {
                        objectInputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        TBSdkLog.j("mtopsdk.MtopUtils", null, String.format("readObject error.fileDir={%s},fileName={%s}", file, str), th);
                        return serializable;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    serializable = null;
                }
                return serializable;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                serializable = null;
            }
            TBSdkLog.j("mtopsdk.MtopUtils", null, String.format("readObject error.fileDir={%s},fileName={%s}", file, str), th);
            return serializable;
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    public static void i(Serializable serializable, File file, String str) {
        File file2;
        FileOutputStream fileOutputStream;
        File file3;
        boolean z12 = false;
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            file3 = new File(file, str + new Random().nextInt(10));
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream2));
                    objectOutputStream.writeObject(serializable);
                    objectOutputStream.flush();
                    objectOutputStream.close();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    z12 = true;
                } catch (Throwable th2) {
                    file2 = file3;
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        TBSdkLog.j("mtopsdk.MtopUtils", null, String.format("writeObject error.fileDir={%s},fileName={%s},object={%s}", file, str, serializable), th);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        file3 = file2;
                    } catch (Throwable th3) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                file2 = file3;
                th = th4;
                fileOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            file2 = null;
            fileOutputStream = null;
        }
        if (z12) {
            file3.renameTo(new File(file, str));
        }
    }
}
