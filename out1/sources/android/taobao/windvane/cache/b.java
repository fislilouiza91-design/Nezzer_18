package android.taobao.windvane.cache;

import android.app.Application;
import android.content.res.Resources;
import android.os.Environment;
import android.os.Process;
import android.taobao.windvane.cache.WVFileCache.FixedSizeLinkedHashMap;
import android.text.TextUtils;
import aq0.a0;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f204a;

    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0194 A[Catch: all -> 0x016f, Exception -> 0x019b, TryCatch #0 {Exception -> 0x019b, blocks: (B:76:0x0182, B:78:0x0194, B:81:0x019d, B:83:0x01a3), top: B:104:0x0182, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a3 A[Catch: all -> 0x016f, Exception -> 0x019b, TRY_LEAVE, TryCatch #0 {Exception -> 0x019b, blocks: (B:76:0x0182, B:78:0x0194, B:81:0x019d, B:83:0x01a3), top: B:104:0x0182, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b4 A[Catch: all -> 0x016f, TRY_ENTER, TryCatch #5 {all -> 0x016f, blocks: (B:62:0x0151, B:64:0x0155, B:66:0x0163, B:67:0x016b, B:72:0x0172, B:75:0x017a, B:76:0x0182, B:78:0x0194, B:81:0x019d, B:83:0x01a3, B:84:0x01a9, B:88:0x01b4, B:90:0x01ba, B:91:0x01c0, B:93:0x01cb, B:94:0x01cf), top: B:114:0x0151, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ba A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:62:0x0151, B:64:0x0155, B:66:0x0163, B:67:0x016b, B:72:0x0172, B:75:0x017a, B:76:0x0182, B:78:0x0194, B:81:0x019d, B:83:0x01a3, B:84:0x01a9, B:88:0x01b4, B:90:0x01ba, B:91:0x01c0, B:93:0x01cb, B:94:0x01cf), top: B:114:0x0151, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01cb A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:62:0x0151, B:64:0x0155, B:66:0x0163, B:67:0x016b, B:72:0x0172, B:75:0x017a, B:76:0x0182, B:78:0x0194, B:81:0x019d, B:83:0x01a3, B:84:0x01a9, B:88:0x01b4, B:90:0x01ba, B:91:0x01c0, B:93:0x01cb, B:94:0x01cf), top: B:114:0x0151, inners: #0, #3 }] */
    public static WVFileCache a(int i10, String str, String str2) {
        boolean z10;
        String string;
        String string2;
        RandomAccessFile randomAccessFile;
        File externalCacheDir;
        StringBuilder sb2;
        if (n.e()) {
            n.a();
        }
        if (i10 >= 10) {
            try {
                String externalStorageState = Environment.getExternalStorageState();
                z10 = externalStorageState != null && externalStorageState.equals("mounted");
            } catch (Exception unused) {
            }
            Application application = y.a.f16949n;
            if (z10) {
                File externalCacheDir2 = application.getExternalCacheDir();
                if (externalCacheDir2 != null) {
                    sb2 = new StringBuilder();
                    sb2.append(externalCacheDir2.getAbsolutePath());
                    sb2.append(File.separator);
                } else {
                    try {
                        externalCacheDir = application.getExternalCacheDir();
                        if (externalCacheDir == null) {
                            File file = new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + application.getPackageName() + "/cache/"));
                            try {
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                            externalCacheDir = file;
                        } else if (!externalCacheDir.exists()) {
                            externalCacheDir.mkdirs();
                        }
                    } catch (Exception unused2) {
                    }
                    sb2 = new StringBuilder();
                    sb2.append(externalCacheDir.getAbsolutePath());
                    sb2.append(File.separator);
                }
                if (TextUtils.isEmpty(str)) {
                    string = null;
                } else {
                    sb2.append(str);
                    string = a0.b(sb2, File.separator, str2);
                }
            } else {
                string = null;
            }
            if (string == null) {
                if (application.getFilesDir() != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(application.getCacheDir().getAbsolutePath());
                    if (!TextUtils.isEmpty(str)) {
                        sb3.append(File.separator);
                        sb3.append(str);
                    }
                    sb3.append(File.separator);
                    sb3.append(str2);
                    string = sb3.toString();
                    n.a();
                } else {
                    string = CodeInputView.EMPTY_TEXT;
                }
            }
            n.a();
            Application application2 = y.a.f16949n;
            if (application2.getFilesDir() != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(application2.getFilesDir().getAbsolutePath());
                if (!TextUtils.isEmpty(str)) {
                    sb4.append(File.separator);
                    sb4.append(str);
                }
                sb4.append(File.separator);
                sb4.append(str2);
                string2 = sb4.toString();
                n.a();
            } else {
                string2 = CodeInputView.EMPTY_TEXT;
            }
            if (n.e()) {
                n.a();
            }
            WVFileCache wVFileCache = new WVFileCache();
            Map<String, c> mapSynchronizedMap = Collections.synchronizedMap(wVFileCache.new FixedSizeLinkedHashMap());
            wVFileCache.f196c = mapSynchronizedMap;
            wVFileCache.f199f = true;
            wVFileCache.f194a = string;
            wVFileCache.f200g = i10;
            wVFileCache.f195b = false;
            synchronized (wVFileCache) {
                try {
                    if (!wVFileCache.f195b) {
                        File file2 = new File(string2, "wv_web_info.dat");
                        if (file2.exists()) {
                            new File(string).mkdirs();
                            randomAccessFile = new RandomAccessFile(file2.getAbsolutePath(), "rw");
                            wVFileCache.f197d = randomAccessFile;
                            if (wVFileCache.f198e == null) {
                                wVFileCache.f198e = randomAccessFile.getChannel();
                            }
                            if (n.e()) {
                                Process.myPid();
                                n.a();
                            }
                            System.currentTimeMillis();
                            if (wVFileCache.b()) {
                                if (n.e()) {
                                    System.currentTimeMillis();
                                    n.a();
                                }
                                wVFileCache.f195b = true;
                                wVFileCache.d(i10);
                                if (mapSynchronizedMap.size() == 0) {
                                    wVFileCache.a();
                                }
                            } else {
                                n.h();
                            }
                        } else {
                            new File(string2).mkdirs();
                            try {
                                file2.createNewFile();
                                new File(string).mkdirs();
                                try {
                                    randomAccessFile = new RandomAccessFile(file2.getAbsolutePath(), "rw");
                                    wVFileCache.f197d = randomAccessFile;
                                    if (wVFileCache.f198e == null) {
                                        wVFileCache.f198e = randomAccessFile.getChannel();
                                    }
                                    if (n.e()) {
                                        Process.myPid();
                                        n.a();
                                    }
                                    System.currentTimeMillis();
                                    if (wVFileCache.b()) {
                                        n.h();
                                    } else {
                                        if (n.e()) {
                                            System.currentTimeMillis();
                                            n.a();
                                        }
                                        wVFileCache.f195b = true;
                                        wVFileCache.d(i10);
                                        if (mapSynchronizedMap.size() == 0) {
                                            wVFileCache.a();
                                        }
                                    }
                                } catch (Exception e11) {
                                    e11.getMessage();
                                    n.g();
                                }
                            } catch (IOException e12) {
                                e12.getMessage();
                                n.g();
                            }
                        }
                    }
                    return wVFileCache;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (n.e()) {
            n.a();
            return null;
        }
        return null;
    }

    public static final float b(int i10) {
        Resources system = Resources.getSystem();
        i.e(system, "Resources.getSystem()");
        return i10 * system.getDisplayMetrics().density;
    }

    public static final int c(float f10) {
        Resources system = Resources.getSystem();
        i.e(system, "Resources.getSystem()");
        return (int) (f10 * system.getDisplayMetrics().density);
    }

    public static final int d(int i10) {
        Resources system = Resources.getSystem();
        i.e(system, "Resources.getSystem()");
        return (int) (i10 * system.getDisplayMetrics().density);
    }

    public static String e(Object... objArr) {
        if (objArr.length == 0) {
            return CodeInputView.EMPTY_TEXT;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                String string = obj instanceof Map ? new JSONObject((Map) obj).toString() : obj.toString();
                sb2.append("->");
                sb2.append(string);
            }
        }
        return sb2.toString();
    }

    public static synchronized b f() {
        try {
            if (f204a == null) {
                f204a = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f204a;
    }

    public static byte g(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue() ? (byte) 1 : (byte) 0;
        }
        return (byte) -1;
    }

    public static Boolean h(byte b10) {
        if (b10 == 0) {
            return Boolean.FALSE;
        }
        if (b10 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }
}
