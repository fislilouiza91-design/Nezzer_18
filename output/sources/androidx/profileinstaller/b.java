package androidx.profileinstaller;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z12 = true;
        for (File file2 : fileArrListFiles) {
            z12 = a(file2) && z12;
        }
        return z12;
    }
}
