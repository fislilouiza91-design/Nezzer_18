package androidx.p004work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ProgressUpdater {
    @NonNull
    a<Void> updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
