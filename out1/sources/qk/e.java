package qk;

import com.alibaba.global.resource.patch.PatchResultEnum;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PatchResultEnum f15536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final d f15537b;

    public e(@NotNull PatchResultEnum patchResultEnum, @Nullable d dVar) {
        i.g(patchResultEnum, "result");
        PatchResultEnum patchResultEnum2 = PatchResultEnum.RESULT_FAILURE_LOAD_THROWABLE;
        this.f15536a = patchResultEnum;
        this.f15537b = dVar;
    }

    @NotNull
    public final String toString() {
        return String.valueOf(this.f15536a);
    }
}
