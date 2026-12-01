package com.uc.webview.base.io;

import android.content.Context;
import android.os.Build;
import android.taobao.windvane.extra.uc.m;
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
            } catch (Exception e) {
                e.printStackTrace();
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
                StringBuilder sb = new StringBuilder("!!delete [");
                sb.append(file.getAbsolutePath());
                sb.append("] ");
                sb.append(zExists ? MonitorContants.IpcPhaseFail : "ok");
                Log.d(str, sb.toString());
            }
        } catch (Throwable th) {
            Log.w(str, "delete failed:" + file.getAbsolutePath(), th);
        }
    }

    public static String c(File file) {
        return String.format("%.2f MB", Float.valueOf((file.getFreeSpace() / 1024.0f) / 1024.0f));
    }

    public static File a(File file) {
        int i = 3;
        while (!file.exists() && !file.mkdirs()) {
            i--;
            if (i <= 0) {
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

    public static void a(String str, File file, boolean z, ArrayList arrayList) {
        if (file.exists()) {
            Log.d(str, "recursiveDelete toDelete:" + file + "\n  onlySubFiles:" + z + "\n  notDeleteFiles:" + arrayList);
            ArrayList arrayList2 = new ArrayList(20);
            File[] fileArrListFiles = (z && file.isDirectory()) ? file.listFiles() : new File[]{file};
            int i = -1;
            do {
                for (File file2 : fileArrListFiles) {
                    if (arrayList == null || !a(arrayList, file2)) {
                        if (file2.isDirectory()) {
                            if (!file2.getName().replace(".", "").replace("/", "").replace(" ", "").isEmpty()) {
                                arrayList2.add(file2);
                            }
                        } else {
                            b(file2, str);
                        }
                    }
                }
                i++;
                fileArrListFiles = i < arrayList2.size() ? ((File) arrayList2.get(i)).listFiles() : null;
                if (fileArrListFiles == null) {
                    break;
                }
            } while (i < 256);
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
            } catch (Throwable th) {
                Log.w("IOUtils", "containsFile failed", th);
            }
        }
        return false;
    }

    public static String a(Context context) {
        if (context == null) {
            return "context is null";
        }
        StringBuilder sb = new StringBuilder();
        File dirRoot = PathUtils.getDirRoot(context);
        if (dirRoot == null) {
            sb.append(dirRoot.getAbsolutePath() + " get failed");
        } else {
            sb.append(dirRoot.getAbsolutePath());
            sb.append(" (free:");
            sb.append(c(dirRoot));
            sb.append(")");
            a(sb, dirRoot, "  ", true);
        }
        return sb.toString();
    }

    public static void a(StringBuilder sb, File file, String str, boolean z) {
        try {
            if (!file.exists()) {
                sb.append("\n" + str);
                sb.append(file.getName());
                sb.append(" [Not Exists]");
                return;
            }
            if (file.isDirectory()) {
                sb.append("\n" + str);
                sb.append(file.getName());
                sb.append(" [dir]");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    String str2 = str + "  ";
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            a(sb, file2, str2, z);
                        } else {
                            sb.append("\n" + str2);
                            sb.append(a(file2, z));
                        }
                    }
                    return;
                }
                return;
            }
            sb.append("\n" + str);
            sb.append(a(file, z));
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder("listAllFiles failed:");
            int i = Log.c;
            int i2 = com.uc.webview.base.klog.d.h;
            sb2.append(android.util.Log.getStackTraceString(th));
            sb.append(sb2.toString());
        }
    }

    public static String a(File file, boolean z) {
        String str;
        try {
            long length = file.length();
            StringBuilder sb = new StringBuilder();
            long jLastModified = file.lastModified();
            int i = Log.c;
            int i2 = com.uc.webview.base.klog.d.h;
            try {
                str = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss.SSS").format(new Date(jLastModified));
            } catch (Throwable unused) {
                str = "";
            }
            sb.append(str);
            sb.append(" ");
            sb.append(length);
            sb.append(" ");
            sb.append(file.getName());
            if (z && !file.isDirectory() && length > 0) {
                sb.append(" (");
                com.uc.webview.base.a aVar = new com.uc.webview.base.a("SHA-1", "%040x");
                aVar.d = file;
                sb.append(aVar.a());
                sb.append(")");
            }
            return sb.toString();
        } catch (Throwable th) {
            return file.getName() + ", failed:" + th.getMessage();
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
        } catch (Throwable th) {
            Log.w(str, "createFile failed:" + file.getAbsolutePath(), th);
            return false;
        }
    }
}
