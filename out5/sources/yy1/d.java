package yy1;

import gz1.b0;
import gz1.d0;
import java.io.IOException;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface d {
    void a() throws IOException;

    @NotNull
    d0 b(@NotNull okhttp3.d0 d0Var) throws IOException;

    @NotNull
    okhttp3.internal.connection.h c();

    void cancel();

    long d(@NotNull okhttp3.d0 d0Var) throws IOException;

    @NotNull
    b0 e(@NotNull y yVar, long j) throws IOException;

    void f(@NotNull y yVar) throws IOException;

    @Nullable
    okhttp3.d0.a g(boolean z) throws IOException;

    void h() throws IOException;
}
