package androidx.p004work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ForegroundUpdater {
    @NonNull
    a<Void> setForegroundAsync(@NonNull Context context, @NonNull UUID uuid, @NonNull ForegroundInfo foregroundInfo);
}
