package androidx.core.os;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface n {
    String a();

    Object b();

    @Nullable
    Locale c(@NonNull String[] strArr);

    Locale get(int i10);

    boolean isEmpty();

    @IntRange(from = 0)
    int size();
}
