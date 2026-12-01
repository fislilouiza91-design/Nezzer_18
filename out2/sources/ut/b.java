package ut;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    @NotNull
    View a(@NotNull ViewGroup viewGroup);

    void b(@NotNull LoadMoreState loadMoreState, @Nullable String str);

    @NotNull
    LoadMoreState c();

    void d(@NotNull com.aliexpress.anc.recyclerview.a aVar);
}
