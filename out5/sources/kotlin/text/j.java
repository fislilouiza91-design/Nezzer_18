package kotlin.text;

import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface j {

    public static final class a {

        @NotNull
        public final k a;

        public a(@NotNull k kVar) {
            this.a = kVar;
        }
    }

    @NotNull
    a a();

    @NotNull
    List<String> b();

    @NotNull
    IntRange c();

    @NotNull
    k.b d();

    @NotNull
    String getValue();

    @Nullable
    k next();
}
