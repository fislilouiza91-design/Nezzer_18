package pp1;

import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.huawei.hms.framework.common.NetworkUtil;
import com.lazada.msg.ui.model.TypeData;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b<T> extends RecyclerView.Adapter<e<T>> implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final List<T> a;
    public boolean b;

    @Nullable
    public Handler c;

    @Nullable
    public b<T>.a d;

    public class a extends d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // pp1.d
        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007690948")) {
                iSurgeon.surgeon$dispatch("1007690948", new Object[]{this});
                return;
            }
            b bVar = b.this;
            if (bVar.s()) {
                return;
            }
            int itemCount = bVar.getItemCount();
            bVar.b = true;
            bVar.notifyItemInserted(itemCount);
            bVar.t();
        }
    }

    public b() {
        this(new ArrayList());
    }

    @Override // pp1.i
    public final int g(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618708048")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1618708048", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-33186018") ? ((Boolean) iSurgeon2.surgeon$dispatch("-33186018", new Object[]{this, Integer.valueOf(i)})).booleanValue() : q(i, getItemViewType(i))) {
            return i2;
        }
        return 1;
    }

    @Nullable
    public final T getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165045820")) {
            return (T) iSurgeon.surgeon$dispatch("-1165045820", new Object[]{this, Integer.valueOf(i)});
        }
        if (i < 0) {
            return null;
        }
        List<T> list = this.a;
        if (i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137223399")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-137223399", new Object[]{this})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon2, "1471295093") ? ((Integer) iSurgeon2.surgeon$dispatch("1471295093", new Object[]{this})).intValue() : this.a.size();
        return this.b ? iIntValue + 1 : iIntValue;
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276436672")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-276436672", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        if (this.b && i == getItemCount() - 1) {
            return 2147483646;
        }
        return p(i);
    }

    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304496941")) {
            iSurgeon.surgeon$dispatch("304496941", new Object[]{this, recyclerView});
            return;
        }
        super.onAttachedToRecyclerView(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "-1579159271") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1579159271", new Object[]{this})).booleanValue() : false) && (layoutManager instanceof GridLayoutManager)) {
            GridLayoutManager gridLayoutManager = layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            if (spanSizeLookup instanceof GridLayoutManager.DefaultSpanSizeLookup) {
                gridLayoutManager.setSpanSizeLookup(new pp1.a(this, gridLayoutManager));
            } else if (spanSizeLookup instanceof pp1.a) {
                ((pp1.a) spanSizeLookup).b(this);
            }
        }
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws Exception {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705841123")) {
            iSurgeon.surgeon$dispatch("-705841123", new Object[]{this, eVar, Integer.valueOf(i)});
            return;
        }
        try {
            eVar.S(this, getItem(i), i);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
            MessageLog.e("BaseAdapter", new Object[]{"onBindViewHolder error", e});
        }
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152766215")) {
            return (e) iSurgeon.surgeon$dispatch("-152766215", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        if (i != 2147483646) {
            return u(viewGroup, i);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "502031634")) {
            return (e) iSurgeon2.surgeon$dispatch("502031634", new Object[]{this, viewGroup});
        }
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        CircularProgressIndicator circularProgressIndicator = new CircularProgressIndicator(linearLayout.getContext());
        circularProgressIndicator.setIndicatorSize((int) TypedValue.applyDimension(1, 24.0f, viewGroup.getContext().getResources().getDisplayMetrics()));
        circularProgressIndicator.setIndeterminate(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        linearLayout.addView(circularProgressIndicator, layoutParams);
        return new g(linearLayout);
    }

    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120871958")) {
            iSurgeon.surgeon$dispatch("-2120871958", new Object[]{this, recyclerView});
            return;
        }
        super.onDetachedFromRecyclerView(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager.SpanSizeLookup spanSizeLookup = layoutManager.getSpanSizeLookup();
            if (spanSizeLookup instanceof pp1.a) {
                ((pp1.a) spanSizeLookup).a();
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1518439475")) {
            iSurgeon2.surgeon$dispatch("-1518439475", new Object[]{this});
            return;
        }
        b<T>.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        if (aVar.b()) {
            v().removeCallbacks(this.d);
        }
        this.d.a();
    }

    public final boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1317552024") ? ((Boolean) iSurgeon.surgeon$dispatch("-1317552024", new Object[]{this, eVar})).booleanValue() : eVar.Y();
    }

    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1758135584")) {
            iSurgeon.surgeon$dispatch("-1758135584", new Object[]{this, eVar});
            return;
        }
        eVar.z();
        if (q(eVar.getBindingAdapterPosition(), eVar.getItemViewType())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1058906457")) {
                iSurgeon2.surgeon$dispatch("-1058906457", new Object[]{this, eVar});
            } else if (((RecyclerView.ViewHolder) eVar).itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((RecyclerView.ViewHolder) eVar).itemView.getLayoutParams().setFullSpan(true);
            }
        }
        int itemCount = getItemCount();
        if (eVar.getItemViewType() != 2147483646) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1431476456") ? ((Boolean) iSurgeon3.surgeon$dispatch("1431476456", new Object[]{this})).booleanValue() : false) {
                b<T>.a aVar = this.d;
                if ((aVar == null || !aVar.b()) && !s() && eVar.getBindingAdapterPosition() == itemCount - 1) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-153408527")) {
                        iSurgeon4.surgeon$dispatch("-153408527", new Object[]{this});
                        return;
                    }
                    if (this.d == null) {
                        this.d = new a();
                    }
                    this.d.c();
                    v().post(this.d);
                }
            }
        }
    }

    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136300611")) {
            iSurgeon.surgeon$dispatch("2136300611", new Object[]{this, eVar});
        } else {
            eVar.J();
        }
    }

    public final void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898548094")) {
            iSurgeon.surgeon$dispatch("1898548094", new Object[]{this, eVar});
        } else {
            eVar.Z();
        }
    }

    public int p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8853860")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-8853860", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        T item = getItem(i);
        return item instanceof TypeData ? ((TypeData) item).getDataType() : NetworkUtil.UNAVAILABLE;
    }

    public final boolean q(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028737235")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1028737235", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "-1579159271") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1579159271", new Object[]{this})).booleanValue() : false) && i2 >= 2147483643;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "978836827") ? ((Boolean) iSurgeon.surgeon$dispatch("978836827", new Object[]{this})).booleanValue() : this.b;
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035117007")) {
            iSurgeon.surgeon$dispatch("-2035117007", new Object[]{this});
        }
    }

    public abstract e<T> u(@NonNull ViewGroup viewGroup, int i);

    @NonNull
    public final Handler v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762724715")) {
            return (Handler) iSurgeon.surgeon$dispatch("-1762724715", new Object[]{this});
        }
        if (this.c == null) {
            this.c = new Handler(Looper.getMainLooper());
        }
        return this.c;
    }

    public b(@NonNull List<T> list) {
        this.b = false;
        this.a = list;
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List list) throws Exception {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101687566")) {
            iSurgeon.surgeon$dispatch("1101687566", new Object[]{this, eVar, Integer.valueOf(i), list});
            return;
        }
        try {
            eVar.T(this, getItem(i), i, list);
        } catch (Exception e) {
            if (!Env.isDebug()) {
                MessageLog.e("BaseAdapter", new Object[]{"onBindViewHolder error", e});
                return;
            }
            throw e;
        }
    }
}
