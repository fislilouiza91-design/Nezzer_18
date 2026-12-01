package s2;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(29)
public final class p extends o {
    @Override // s2.m
    public final float a(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    @Override // s2.n, s2.m
    public final void b(@NonNull View view, int i10, int i11, int i12, int i13) {
        com.huawei.hms.framework.common.g.b(view, i10, i11, i12, i13);
    }

    @Override // s2.m
    public final void c(@NonNull View view, float f10) {
        com.huawei.hms.framework.common.c.b(view, f10);
    }

    @Override // s2.o, s2.m
    public final void d(int i10, @NonNull View view) {
        com.huawei.hms.framework.common.h.b(i10, view);
    }

    @Override // s2.m
    public final void e(@NonNull Matrix matrix, @NonNull View view) {
        com.huawei.hms.framework.common.e.b(matrix, view);
    }

    @Override // s2.m
    public final void f(@NonNull Matrix matrix, @NonNull View view) {
        com.huawei.hms.framework.common.f.c(matrix, view);
    }
}
