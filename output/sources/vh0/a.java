package vh0;

import android.text.Spannable;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.aliexpress.localprice.api.Template;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface a {
    @NotNull
    a a(@NotNull Template template);

    @NotNull
    a b(boolean z12);

    @NotNull
    Spannable c();

    @NotNull
    a d(float f12);

    void e(@NotNull TextView textView, boolean z12);

    @NotNull
    a f(boolean z12);

    @NotNull
    a g(@ColorInt int i12);

    @NotNull
    a setColor(@ColorInt int i12);
}
