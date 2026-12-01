package androidx.core.app;

import androidx.annotation.NonNull;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b0 {
    void addOnMultiWindowModeChangedListener(@NonNull Consumer<r> consumer);

    void removeOnMultiWindowModeChangedListener(@NonNull Consumer<r> consumer);
}
