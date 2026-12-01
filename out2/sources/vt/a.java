package vt;

import androidx.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    boolean a(int i);

    void b(@NotNull RecyclerView.ViewHolder viewHolder);

    int getItemCount();

    void i(@NotNull RecyclerView.ViewHolder viewHolder);

    @Nullable
    dt.a k(int i);

    int n();
}
