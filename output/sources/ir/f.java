package ir;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import com.aliexpress.adc.manifest.model.PageModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface f {
    void a();

    @NotNull
    as.g b(@NotNull Context context, @Nullable String str, @NotNull PageModel pageModel);

    void c(@NotNull MutableContextWrapper mutableContextWrapper, @NotNull Uri uri);

    void d();
}
