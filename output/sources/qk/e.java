package qk;

import com.alibaba.global.resource.patch.PatchResultEnum;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PatchResultEnum f66567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final d f66568b;

    public e(@NotNull PatchResultEnum result, @Nullable d dVar) {
        i.g(result, "result");
        PatchResultEnum patchResultEnum = PatchResultEnum.RESULT_FAILURE_LOAD_THROWABLE;
        this.f66567a = result;
        this.f66568b = dVar;
    }

    @NotNull
    public final String toString() {
        return String.valueOf(this.f66567a);
    }
}
