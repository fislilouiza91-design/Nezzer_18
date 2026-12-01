package qk;

import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    @NotNull
    public static final String a(@StringRes int i10, @NotNull Context context) {
        i.g(context, "$this$getResString");
        return a.a(i10, context.getString(i10));
    }

    @NotNull
    public static final String b(@StringRes int i10, @NotNull View view) {
        i.g(view, "$this$getResString");
        Context context = view.getContext();
        return a.a(i10, context != null ? context.getString(i10) : null);
    }

    @NotNull
    public static final String c(@NotNull RecyclerView.ViewHolder viewHolder, @StringRes int i10) {
        i.g(viewHolder, "$this$getResString");
        View view = viewHolder.itemView;
        i.b(view, "itemView");
        Context context = view.getContext();
        return a.a(i10, context != null ? context.getString(i10) : null);
    }
}
