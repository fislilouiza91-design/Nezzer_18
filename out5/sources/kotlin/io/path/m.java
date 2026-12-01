package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m {
    public static final Path a = Paths.get("", new String[0]);
    public static final Path b = Paths.get("..", new String[0]);

    @NotNull
    public static Path a(@NotNull Path path, @NotNull Path base) {
        kotlin.jvm.internal.i.f(base, "base");
        Path pathNormalize = base.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathB = com.huawei.hms.framework.common.l.b(pathNormalize, pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i = 0; i < iMin; i++) {
            Path name = pathNormalize.getName(i);
            Path path2 = b;
            if (!kotlin.jvm.internal.i.a(name, path2)) {
                break;
            }
            if (!kotlin.jvm.internal.i.a(pathNormalize2.getName(i), path2)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (pathNormalize2.equals(pathNormalize) || !pathNormalize.equals(a)) {
            String string = pathB.toString();
            String separator = pathB.getFileSystem().getSeparator();
            kotlin.jvm.internal.i.e(separator, "getSeparator(...)");
            pathNormalize2 = kotlin.text.t.l(string, separator, false) ? com.huawei.hms.framework.common.k.b(pathB.getFileSystem(), x.b0(pathB.getFileSystem().getSeparator().length(), string), new String[0]) : pathB;
        }
        kotlin.jvm.internal.i.c(pathNormalize2);
        return pathNormalize2;
    }
}
