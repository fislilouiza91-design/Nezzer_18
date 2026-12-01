package androidx.paging;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class i<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.a<T> f3173a;

    public class a {
        public a() {
        }
    }

    public i(@NonNull DiffUtil.ItemCallback<T> itemCallback) {
        a aVar = new a();
        androidx.paging.a<T> aVar2 = new androidx.paging.a<>(this, itemCallback);
        this.f3173a = aVar2;
        aVar2.f3108c = aVar;
    }
}
