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
    public static volatile Context d;
    public static volatile String e;
    public static final AtomicInteger a = new AtomicInteger();
    public static final AtomicInteger b = new AtomicInteger();
    public static final List<String> c = Collections.singletonList("mtop.common.gettimestamp$*");
    public static final char[] f = {Logger.LEVEL_E, 'T', 'A', 'O', Logger.LEVEL_I, 'N', 'S', 'R', 'H', Logger.LEVEL_L, Logger.LEVEL_D, 'C', 'U', 'M', 'F', 'P', 'G', Logger.LEVEL_W, 'Y', 'B', Logger.LEVEL_V, 'K', 'X', 'J', 'Q', 'Z'};
    public static final char[] g = {'e', 't', 'a', 'o', 'i', 'n', 's', 'r', 'h', 'l', 'd', 'c', 'u', 'm', 'f', 'p', 'g', 'w', 'y', 'b', 'v', 'k', 'x', 'j', 'q', 'z'};
    public static final char[] h = {'8', '6', '1', '5', '9', '2', '3', '0', '4', '7'};

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = f[cCharAt - 'A'];
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                cCharAt = g[cCharAt - 'a'];
            } else if (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = h[cCharAt - '0'];
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static Context b() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                        d = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
                    } catch (Exception unused) {
                        TBSdkLog.d("mtopsdk.MtopUtils", null, "getContext through reflection error.");
                    }
                }
            }
        }
        return d;
    }

    @TargetApi(3)
    public static String c(Context context) {
        if (context == null) {
            return e;
        }
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    try {
                        int iMyPid = Process.myPid();
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                if (runningAppProcessInfo.pid == iMyPid) {
                                    e = runningAppProcessInfo.processName;
                                    if (!TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                                        break;
                                    }
                                    TBSdkLog.g("mtopsdk.MtopUtils", null, "get current processName succeed,processName=" + e);
                                    break;
                                }
                            }
                        }
                    } catch (Exception e2) {
                        TBSdkLog.e("mtopsdk.MtopUtils", null, "get current processName failed.", e2);
                    }
                }
            }
        }
        return e;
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
        for (char c2 : str.toCharArray()) {
            try {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c2);
                if (unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.GENERAL_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                    return true;
                }
            } catch (Throwable unused) {
                if (c2 < 19968) {
                    continue;
                } else if (c2 <= 40959) {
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
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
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
                    } catch (Throwable th) {
                        th = th;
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
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th3) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused6) {
                    }
                }
                if (fileInputStream == null) {
                    throw th3;
                }
                try {
                    fileInputStream.close();
                    throw th3;
                } catch (IOException unused7) {
                    throw th3;
                }
            }
        } catch (FileNotFoundException unused8) {
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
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
                    } catch (Throwable th) {
                        th = th;
                        TBSdkLog.j("mtopsdk.MtopUtils", null, String.format("readObject error.fileDir={%s},fileName={%s}", file, str), th);
                        return serializable;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    serializable = null;
                }
                return serializable;
            } catch (Throwable th3) {
                th = th3;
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
        boolean z = false;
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
                    z = true;
                } catch (Throwable th) {
                    file2 = file3;
                    th = th;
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
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                file2 = file3;
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            file2 = null;
            fileOutputStream = null;
        }
        if (z) {
            file3.renameTo(new File(file, str));
        }
    }
}
