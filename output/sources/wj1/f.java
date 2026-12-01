package wj1;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f72150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f72151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f72152c;

    public f(Context context) throws PackageManager.NameNotFoundException {
        this.f72151b = context;
        this.f72150a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public static void c(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                c(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(android.taobao.windvane.extra.uc.i.b("Failed to delete '", file.getAbsolutePath(), "'"));
        }
    }

    public static File d(File file, String str) throws IOException {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    public static void e(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IllegalArgumentException("File input must be directory when it exists.");
            }
        } else {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
            }
        }
    }

    public final HashSet a() throws IOException {
        File file = new File(g(), "verified-splits");
        e(file);
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().endsWith(".apk") && !file2.canWrite()) {
                    String name = file2.getName();
                    hashSet.add(new c(file2, name.substring(0, name.length() - 4)));
                }
            }
        }
        return hashSet;
    }

    public final void b() throws IOException {
        File fileF = f();
        String[] list = fileF.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.f72150a))) {
                    File file = new File(fileF, str);
                    file.toString();
                    c(file);
                }
            }
        }
    }

    public final File f() throws IOException {
        if (this.f72152c == null) {
            Context context = this.f72151b;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.f72152c = context.getFilesDir();
        }
        File file = new File(this.f72152c, "splitcompat");
        e(file);
        return file;
    }

    public final File g() throws IOException {
        File file = new File(f(), Long.toString(this.f72150a));
        e(file);
        return file;
    }
}
