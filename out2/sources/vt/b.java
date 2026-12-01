package vt;

import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.sticky.StickyHeaderHandler;
import com.aliexpress.module.home.kr.anc.tab.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    int a();

    void b(int i, int i2);

    int c(int i);

    int d();

    void e(@NotNull dt.b bVar);

    void f(@Nullable c0 c0Var);

    void g(int i, int i2);

    @NotNull
    RecyclerView.LayoutManager get();

    void h();

    @Nullable
    RecyclerView.ViewHolder i(@NotNull IAncItemModel iAncItemModel);

    void j(@NotNull a aVar, @NotNull StickyHeaderHandler stickyHeaderHandler);
}
