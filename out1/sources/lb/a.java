package lb;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.loadmore.b;
import com.alibaba.aliexpress.android.search.recommend.RcmdController$refreshData$2;
import com.alibaba.aliexpress.android.search.recommend.h;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vm.n;
import nt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    int a();

    void b(@NotNull RcmdController$refreshData$2.AnonymousClass1.a.C0067a c0067a);

    @Nullable
    RecyclerView.ViewHolder c(@NotNull n nVar);

    void d(@Nullable b bVar);

    void e(int i10);

    int f();

    @Nullable
    c g();

    void h(int i10);

    void i(@NotNull RcmdController$refreshData$2.AnonymousClass1.a aVar);

    void j(int i10, int i11);

    @Nullable
    RecyclerView k();

    @Nullable
    ANCContainerView l();

    void m(@NotNull h hVar);

    @Nullable
    Integer n(@NotNull n nVar);

    void o();
}
