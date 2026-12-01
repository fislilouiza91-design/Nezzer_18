package xj1;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements FileFilter {
    public static final /* synthetic */ h a = new h();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        int i = a.p;
        return file.getName().endsWith(".apk");
    }
}
