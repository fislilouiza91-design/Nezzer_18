package n1;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f62613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f62614b;

    public e(@NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        int size = arrayList.size();
        this.f62613a = new int[size];
        this.f62614b = new float[size];
        for (int i12 = 0; i12 < size; i12++) {
            this.f62613a[i12] = ((Integer) arrayList.get(i12)).intValue();
            this.f62614b[i12] = ((Float) arrayList2.get(i12)).floatValue();
        }
    }

    public e(@ColorInt int i12, @ColorInt int i13) {
        this.f62613a = new int[]{i12, i13};
        this.f62614b = new float[]{0.0f, 1.0f};
    }

    public e(@ColorInt int i12, @ColorInt int i13, @ColorInt int i14) {
        this.f62613a = new int[]{i12, i13, i14};
        this.f62614b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
