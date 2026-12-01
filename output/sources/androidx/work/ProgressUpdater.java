package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ProgressUpdater {
    @NonNull
    yj1.a<Void> updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
