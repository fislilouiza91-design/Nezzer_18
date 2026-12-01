package t1;

import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f68705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f68708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68709e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public m(@NonNull Uri uri, @IntRange(from = 0) int i12, @IntRange(from = 1, to = 1000) int i13, boolean z12, int i14) {
        uri.getClass();
        this.f68705a = uri;
        this.f68706b = i12;
        this.f68707c = i13;
        this.f68708d = z12;
        this.f68709e = i14;
    }
}
