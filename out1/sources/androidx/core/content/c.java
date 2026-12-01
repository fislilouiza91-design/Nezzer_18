package androidx.core.content;

import android.content.Intent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(33)
public final class c {
    @DoNotInline
    public static <T> T[] a(@NonNull Intent intent, @Nullable String str, @NonNull Class<T> cls) {
        return (T[]) intent.getParcelableArrayExtra(str, cls);
    }

    @DoNotInline
    public static <T> ArrayList<T> b(@NonNull Intent intent, @Nullable String str, @NonNull Class<? extends T> cls) {
        return intent.getParcelableArrayListExtra(str, cls);
    }

    @DoNotInline
    public static <T> T c(@NonNull Intent intent, @Nullable String str, @NonNull Class<T> cls) {
        return (T) intent.getParcelableExtra(str, cls);
    }
}
