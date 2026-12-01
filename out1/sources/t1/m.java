package t1;

import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f15964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15968e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public m(@NonNull Uri uri, @IntRange(from = 0) int i10, @IntRange(from = 1, to = 1000) int i11, boolean z10, int i12) {
        uri.getClass();
        this.f15964a = uri;
        this.f15965b = i10;
        this.f15966c = i11;
        this.f15967d = z10;
        this.f15968e = i12;
    }
}
