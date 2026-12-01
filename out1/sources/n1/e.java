package n1;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f14781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f14782b;

    public e(@NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        int size = arrayList.size();
        this.f14781a = new int[size];
        this.f14782b = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            this.f14781a[i10] = ((Integer) arrayList.get(i10)).intValue();
            this.f14782b[i10] = ((Float) arrayList2.get(i10)).floatValue();
        }
    }

    public e(@ColorInt int i10, @ColorInt int i11) {
        this.f14781a = new int[]{i10, i11};
        this.f14782b = new float[]{0.0f, 1.0f};
    }

    public e(@ColorInt int i10, @ColorInt int i11, @ColorInt int i12) {
        this.f14781a = new int[]{i10, i11, i12};
        this.f14782b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
