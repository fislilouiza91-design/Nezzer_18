package androidx.recyclerview.widget;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface ListUpdateCallback {
    void onChanged(int i12, int i13, @Nullable Object obj);

    void onInserted(int i12, int i13);

    void onMoved(int i12, int i13);

    void onRemoved(int i12, int i13);
}
