package androidx.core.util;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f1870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f1871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f1872c;

    public a(@NonNull File file) {
        this.f1870a = file;
        this.f1871b = new File(file.getPath() + ".new");
        this.f1872c = new File(file.getPath() + ".bak");
    }

    @NonNull
    public final FileOutputStream a() throws IOException {
        File file = this.f1871b;
        File file2 = this.f1872c;
        if (file2.exists()) {
            File file3 = this.f1870a;
            if (file3.isDirectory() && !file3.delete()) {
                file3.toString();
            }
            if (!file2.renameTo(file3)) {
                file2.toString();
                file3.toString();
            }
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + file);
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e10) {
                throw new IOException("Failed to create new file " + file, e10);
            }
        }
    }
}
