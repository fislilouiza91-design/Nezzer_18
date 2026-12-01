package jg;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    boolean needShowErrorToast();

    void onFailed(int i12, String str, @Nullable Object obj);

    void onSuccess(@Nullable Object obj);
}
