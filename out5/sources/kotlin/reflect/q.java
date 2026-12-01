package kotlin.reflect;

import java.util.List;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public interface q extends f {
    @NotNull
    String getName();

    @NotNull
    List<p> getUpperBounds();

    @NotNull
    KVariance i();
}
