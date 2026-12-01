package gv1;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public interface b {
    @Nullable
    b getCallerFrame();

    @Nullable
    StackTraceElement getStackTraceElement();
}
