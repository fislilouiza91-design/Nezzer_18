package androidx.core.util;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f2400c;

    public a(@NonNull File file) {
        this.f2398a = file;
        this.f2399b = new File(file.getPath() + ".new");
        this.f2400c = new File(file.getPath() + ".bak");
    }

    @NonNull
    public final FileOutputStream a() throws IOException {
        File file = this.f2399b;
        File file2 = this.f2400c;
        if (file2.exists()) {
            File file3 = this.f2398a;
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
            } catch (FileNotFoundException e12) {
                throw new IOException("Failed to create new file " + file, e12);
            }
        }
    }
}
