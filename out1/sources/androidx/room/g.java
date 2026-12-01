package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.p002lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    public final Set<LiveData> f3299a = Collections.newSetFromMap(new IdentityHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoomDatabase f3300b;

    public g(RoomDatabase roomDatabase) {
        this.f3300b = roomDatabase;
    }
}
