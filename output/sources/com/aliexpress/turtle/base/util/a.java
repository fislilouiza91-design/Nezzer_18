package com.aliexpress.turtle.base.util;

import android.app.Application;
import android.text.TextUtils;
import aq0.a0;
import com.aliexpress.service.utils.u;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import q71.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: com.aliexpress.turtle.base.util.a$a, reason: collision with other inner class name */
    public static class C0355a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.isFile();
        }
    }

    public static class b implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.getName().endsWith("jni.log") && file.canRead();
        }
    }

    public static class c implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.getName().endsWith("java.log") || file.getName().endsWith("native.log") || file.getName().endsWith("anr.log");
        }
    }

    public static class d implements Comparator<File> {
        @Override // java.util.Comparator
        public final int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return -1;
            }
            return file3.lastModified() == file4.lastModified() ? 0 : 1;
        }
    }

    public static class e implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.getName().endsWith("jni.log") && file.canRead();
        }
    }

    public static class f implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.getName().endsWith("java.log") || file.getName().endsWith("native.log") || file.getName().endsWith("anr.log");
        }
    }

    public static void a(int i12) {
        try {
            Application application = g.a().f66308a;
            if (application != null) {
                String strC = u.c(application);
                int i13 = 0;
                String absolutePath = application.getDir("tombstone", 0).getAbsolutePath();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(absolutePath);
                String str = File.separator;
                sb2.append(str);
                sb2.append(strC);
                String string = sb2.toString();
                File file = new File(string);
                File file2 = new File((string + str + "crashsdk") + str + "logs");
                File[] fileArrListFiles = null;
                File[] fileArrListFiles2 = (file2.isDirectory() && file2.exists()) ? file2.listFiles(new b()) : null;
                if (file.isDirectory() && file.exists()) {
                    fileArrListFiles = file.listFiles(new c());
                }
                ArrayList<File> arrayList = new ArrayList();
                if (fileArrListFiles2 != null) {
                    arrayList.addAll(Arrays.asList(fileArrListFiles2));
                }
                if (fileArrListFiles != null) {
                    arrayList.addAll(Arrays.asList(fileArrListFiles));
                }
                Collections.sort(arrayList, new d());
                for (File file3 : arrayList) {
                    i13++;
                    if (i13 > i12) {
                        file3.delete();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b() {
        try {
            Application application = g.a().f66308a;
            if (application != null) {
                String strC = u.c(application);
                String absolutePath = application.getDir("tombstone", 0).getAbsolutePath();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(absolutePath);
                String str = File.separator;
                sb2.append(str);
                sb2.append(strC);
                String string = sb2.toString();
                File file = new File(string);
                File file2 = new File((string + str + "crashsdk") + str + "logs");
                File[] fileArrListFiles = null;
                File[] fileArrListFiles2 = (file2.isDirectory() && file2.exists()) ? file2.listFiles(new e()) : null;
                if (file.isDirectory() && file.exists()) {
                    fileArrListFiles = file.listFiles(new f());
                }
                if (fileArrListFiles2 != null) {
                    int length = fileArrListFiles2.length;
                }
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file3 : fileArrListFiles) {
                    if (file3 != null) {
                        String name = file3.getName();
                        if (!TextUtils.isEmpty(name) && !name.endsWith("java.log") && !name.endsWith("native.log")) {
                            name.endsWith("anr.log");
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        File[] fileArrListFiles;
        Application application = g.a().f66308a;
        if (application != null) {
            String strC = u.c(application);
            StringBuilder sbA = m0.b.a(application.getDir("tombstone", 0).getAbsolutePath());
            String str = File.separator;
            File file = new File(com.aliexpress.framework.base.a.a(com.aliexpress.framework.base.a.a(a0.b(sbA, str, strC), str, "crashsdk"), str, "logs"));
            if (!file.isDirectory() || !file.exists() || (fileArrListFiles = file.listFiles(new C0355a())) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2 != null) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && !name.endsWith("java.log") && !name.endsWith("jni.log") && !name.endsWith("unexp.log")) {
                        name.endsWith("log");
                    }
                }
            }
        }
    }
}
