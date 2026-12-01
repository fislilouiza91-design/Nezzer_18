package androidx.core.app;

import androidx.annotation.NonNull;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c0 {
    void addOnPictureInPictureModeChangedListener(@NonNull Consumer<e0> consumer);

    void removeOnPictureInPictureModeChangedListener(@NonNull Consumer<e0> consumer);
}
