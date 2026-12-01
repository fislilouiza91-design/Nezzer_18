package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.internal.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.3")
public interface f extends h.a {

    public static final class a implements h.b<f> {
        public static final /* synthetic */ a a = new a();
    }

    @NotNull
    j C(@NotNull ContinuationImpl continuationImpl);

    void h(@NotNull e<?> eVar);
}
