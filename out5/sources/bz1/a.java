package bz1;

import gz1.e0;
import gz1.t;
import gz1.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @JvmField
    @NotNull
    public static final a a = new a();

    public final void a(@NotNull File file) throws IOException {
        i.f(file, "file");
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + file);
    }

    public final void b(@NotNull File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            i.e(file2, "file");
            if (file2.isDirectory()) {
                b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete " + file2);
            }
        }
    }

    public final boolean c(@NotNull File file) {
        i.f(file, "file");
        return file.exists();
    }

    public final void d(@NotNull File from, @NotNull File to) throws IOException {
        i.f(from, "from");
        i.f(to, "to");
        a(to);
        if (from.renameTo(to)) {
            return;
        }
        throw new IOException("failed to rename " + from + " to " + to);
    }

    @NotNull
    public final v e(@NotNull File file) throws FileNotFoundException {
        i.f(file, "file");
        try {
            Logger logger = t.a;
            return new v(new FileOutputStream(file, false), new e0());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = t.a;
            return new v(new FileOutputStream(file, false), new e0());
        }
    }

    @NotNull
    public final String toString() {
        return "FileSystem.SYSTEM";
    }
}
