package cj;

import android.taobao.windvane.extra.uc.i;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f4737c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4735a = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cj.a f4738d = new cj.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f4739e = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4736b = new ArrayList();

    public class a implements b {
        @Override // cj.c.b
        public final String a(int i10, ArrayList arrayList) {
            return null;
        }
    }

    public interface b {
        String a(int i10, ArrayList arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f4736b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        d dVar = this.f4735a;
        if (dVar == null) {
            throw new NullPointerException("manager is null, you should set MultiViewManager firstly");
        }
        Object obj = this.f4736b.get(i10);
        String strA = this.f4739e.a(i10, this.f4736b);
        this.f4738d.getClass();
        String strA2 = cj.a.a(obj, strA);
        int iIndexOf = dVar.f4740a.indexOf(strA2);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        throw new RuntimeException(i.b("you don't register this class:", strA2, " and contractor relatively"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (this.f4737c == null) {
            this.f4737c = LayoutInflater.from(recyclerView.getContext());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        cj.b bVar = this.f4735a.f4741b.get(getItemViewType(i10));
        Object obj = this.f4736b.get(i10);
        this.f4738d.getClass();
        bVar.a(viewHolder, obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return this.f4735a.f4741b.get(i10).b(this.f4737c, viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        this.f4735a.f4741b.get(viewHolder.getItemViewType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        this.f4735a.f4741b.get(viewHolder.getItemViewType());
    }

    public final void p(@NonNull Class<?> cls, @Nullable String str, @NonNull cj.b bVar) {
        d dVar = this.f4735a;
        this.f4738d.getClass();
        String strA = cj.a.a(cls, str);
        ArrayList<String> arrayList = dVar.f4740a;
        int iIndexOf = arrayList.indexOf(strA);
        ArrayList<cj.b> arrayList2 = dVar.f4741b;
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, bVar);
        } else {
            arrayList.add(strA);
            arrayList2.add(bVar);
        }
    }
}
