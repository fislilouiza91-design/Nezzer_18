package com.uc.webview.base.io;

import android.content.Context;
import android.os.Build;
import android.taobao.windvane.extra.uc.m;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.process.interaction.utils.MonitorContants;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import java.io.Closeable;
import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public static void b(File file, String str) {
        if (file == null) {
            return;
        }
        try {
            if (file.exists() || (Build.VERSION.SDK_INT >= 26 && Files.isSymbolicLink(file.toPath()))) {
                file.delete();
                boolean zExists = file.exists();
                StringBuilder sb2 = new StringBuilder("!!delete [");
                sb2.append(file.getAbsolutePath());
                sb2.append("] ");
                sb2.append(zExists ? MonitorContants.IpcPhaseFail : "ok");
                Log.d(str, sb2.toString());
            }
        } catch (Throwable th2) {
            Log.w(str, "delete failed:" + file.getAbsolutePath(), th2);
        }
    }

    public static String c(File file) {
        return String.format("%.2f MB", Float.valueOf((file.getFreeSpace() / 1024.0f) / 1024.0f));
    }

    public static File a(File file) {
        int i12 = 3;
        while (!file.exists() && !file.mkdirs()) {
            i12--;
            if (i12 <= 0) {
                Log.rInfo("IOUtils", m.a("Directory [", file.getAbsolutePath(), "] mkdir failed. (free: ", c(file), ")"));
                ErrorCode.MKDIR_FAILED.report();
                break;
            }
        }
        return file;
    }

    public static long b(File file) {
        long length = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    length += file2.isFile() ? file2.length() : b(file2);
                }
            }
        } catch (Throwable unused) {
        }
        return length;
    }

    public static void a(String str, File file, boolean z12, ArrayList arrayList) {
        if (file.exists()) {
            Log.d(str, "recursiveDelete toDelete:" + file + "\n  onlySubFiles:" + z12 + "\n  notDeleteFiles:" + arrayList);
            ArrayList arrayList2 = new ArrayList(20);
            File[] fileArrListFiles = (z12 && file.isDirectory()) ? file.listFiles() : new File[]{file};
            int i12 = -1;
            do {
                for (File file2 : fileArrListFiles) {
                    if (arrayList == null || !a(arrayList, file2)) {
                        if (file2.isDirectory()) {
                            if (!file2.getName().replace(TrackImpl.PARAM_INTERNAL_SPM_SPLIT, "").replace(MMYYInputEditText.Separator, "").replace(" ", "").isEmpty()) {
                                arrayList2.add(file2);
                            }
                        } else {
                            b(file2, str);
                        }
                    }
                }
                i12++;
                fileArrListFiles = i12 < arrayList2.size() ? ((File) arrayList2.get(i12)).listFiles() : null;
                if (fileArrListFiles == null) {
                    break;
                }
            } while (i12 < 256);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                b((File) arrayList2.get(size), str);
            }
        }
    }

    public static boolean a(ArrayList arrayList, File file) {
        if (file != null && arrayList != null && arrayList.size() != 0) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    if (file2 != null && file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                        return true;
                    }
                }
            } catch (Throwable th2) {
                Log.w("IOUtils", "containsFile failed", th2);
            }
        }
        return false;
    }

    public static String a(Context context) {
        if (context == null) {
            return "context is null";
        }
        StringBuilder sb2 = new StringBuilder();
        File dirRoot = PathUtils.getDirRoot(context);
        if (dirRoot == null) {
            sb2.append(dirRoot.getAbsolutePath() + " get failed");
        } else {
            sb2.append(dirRoot.getAbsolutePath());
            sb2.append(" (free:");
            sb2.append(c(dirRoot));
            sb2.append(")");
            a(sb2, dirRoot, "  ", true);
        }
        return sb2.toString();
    }

    public static void a(StringBuilder sb2, File file, String str, boolean z12) {
        try {
            if (!file.exists()) {
                sb2.append("\n" + str);
                sb2.append(file.getName());
                sb2.append(" [Not Exists]");
                return;
            }
            if (file.isDirectory()) {
                sb2.append("\n" + str);
                sb2.append(file.getName());
                sb2.append(" [dir]");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    String str2 = str + "  ";
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            a(sb2, file2, str2, z12);
                        } else {
                            sb2.append("\n" + str2);
                            sb2.append(a(file2, z12));
                        }
                    }
                    return;
                }
                return;
            }
            sb2.append("\n" + str);
            sb2.append(a(file, z12));
        } catch (Throwable th2) {
            StringBuilder sb3 = new StringBuilder("listAllFiles failed:");
            int i12 = Log.f49150c;
            int i13 = com.uc.webview.base.klog.d.f49202h;
            sb3.append(android.util.Log.getStackTraceString(th2));
            sb2.append(sb3.toString());
        }
    }

    public static String a(File file, boolean z12) {
        String str;
        try {
            long length = file.length();
            StringBuilder sb2 = new StringBuilder();
            long jLastModified = file.lastModified();
            int i12 = Log.f49150c;
            int i13 = com.uc.webview.base.klog.d.f49202h;
            try {
                str = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss.SSS").format(new Date(jLastModified));
            } catch (Throwable unused) {
                str = "";
            }
            sb2.append(str);
            sb2.append(" ");
            sb2.append(length);
            sb2.append(" ");
            sb2.append(file.getName());
            if (z12 && !file.isDirectory() && length > 0) {
                sb2.append(" (");
                com.uc.webview.base.a aVar = new com.uc.webview.base.a("SHA-1", "%040x");
                aVar.f49154d = file;
                sb2.append(aVar.a());
                sb2.append(")");
            }
            return sb2.toString();
        } catch (Throwable th2) {
            return file.getName() + ", failed:" + th2.getMessage();
        }
    }

    public static boolean a(File file, String str) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists()) {
                return true;
            }
            file.createNewFile();
            Log.d(str, "!!createFile [" + file.getAbsolutePath() + "]");
            return true;
        } catch (Throwable th2) {
            Log.w(str, "createFile failed:" + file.getAbsolutePath(), th2);
            return false;
        }
    }
}
