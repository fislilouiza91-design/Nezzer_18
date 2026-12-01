package pp1;

import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImOfficialMessageFragment;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.huawei.hms.framework.common.NetworkUtil;
import com.lazada.msg.ui.model.LoadingItem;
import com.lazada.msg.ui.model.TypeData;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<T> extends ListAdapter<T, e<T>> implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    @Nullable
    public ImOfficialMessageFragment e;

    @Nullable
    public ImOfficialMessageFragment f;
    public Handler g;
    public c<T>.b h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1331816211")) {
                iSurgeon.surgeon$dispatch("-1331816211", new Object[]{this});
                return;
            }
            c.this.d = false;
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class b extends d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // pp1.d
        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "462983170")) {
                iSurgeon.surgeon$dispatch("462983170", new Object[]{this});
                return;
            }
            c cVar = c.this;
            ImOfficialMessageFragment imOfficialMessageFragment = cVar.f;
            if ((imOfficialMessageFragment == null || imOfficialMessageFragment.M2()) && !cVar.u()) {
                cVar.D();
                cVar.v();
            }
        }
    }

    /* JADX INFO: renamed from: pp1.c$c, reason: collision with other inner class name */
    public class RunnableC0112c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Runnable a;

        public RunnableC0112c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            T t;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-513738978")) {
                iSurgeon.surgeon$dispatch("-513738978", new Object[]{this});
                return;
            }
            c cVar = c.this;
            cVar.d = false;
            List<T> listQ = cVar.q();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1019397314")) {
                iSurgeon2.surgeon$dispatch("-1019397314", new Object[]{this, listQ});
            } else {
                int size = listQ == null ? 0 : listQ.size();
                if (size > 0 && ((t = listQ.get(size - 1)) == null || (t instanceof LoadingItem))) {
                    z = true;
                }
                cVar.b = z;
                if (!z) {
                    cVar.c = true;
                }
            }
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public c() {
        super(new f());
        this.a = false;
        this.b = false;
        this.c = true;
        this.d = false;
    }

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446311015")) {
            iSurgeon.surgeon$dispatch("-1446311015", new Object[]{this, Boolean.FALSE});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1885922725")) {
            iSurgeon2.surgeon$dispatch("-1885922725", new Object[]{this, Boolean.FALSE, Boolean.TRUE});
            return;
        }
        if (this.b) {
            x();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2139247245")) {
                iSurgeon3.surgeon$dispatch("2139247245", new Object[]{this});
                return;
            }
            if (this.d) {
                return;
            }
            this.b = false;
            List<T> listQ = q();
            if (!listQ.isEmpty() && s() == androidx.appcompat.view.menu.a.a(1, listQ)) {
                ArrayList arrayList = new ArrayList(listQ.size());
                arrayList.addAll(listQ);
                arrayList.remove(listQ.size() - 1);
                this.c = true;
                submitList(arrayList);
            }
        }
    }

    public final void B(@Nullable ImOfficialMessageFragment imOfficialMessageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896172792")) {
            iSurgeon.surgeon$dispatch("1896172792", new Object[]{this, imOfficialMessageFragment});
        } else {
            this.f = imOfficialMessageFragment;
        }
    }

    public final void C(@Nullable ImOfficialMessageFragment imOfficialMessageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696692058")) {
            iSurgeon.surgeon$dispatch("1696692058", new Object[]{this, imOfficialMessageFragment});
        } else {
            this.e = imOfficialMessageFragment;
        }
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245916829")) {
            iSurgeon.surgeon$dispatch("-1245916829", new Object[]{this});
            return;
        }
        if (this.d) {
            return;
        }
        this.b = true;
        List<T> listQ = q();
        ArrayList arrayList = new ArrayList(listQ.size() + 1);
        arrayList.addAll(listQ);
        T tS = s();
        if (tS != null && !(tS instanceof LoadingItem)) {
            throw new IllegalArgumentException("loadingItem must be LoadingItem");
        }
        arrayList.add(tS);
        this.c = true;
        submitList(arrayList);
        this.c = false;
    }

    @Override // pp1.i
    public final int g(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122075698")) {
            return ((Integer) iSurgeon.surgeon$dispatch("122075698", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1291708384") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1291708384", new Object[]{this, Integer.valueOf(i)})).booleanValue() : t(i, getItemViewType(i))) {
            return i2;
        }
        return 1;
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1977008510") ? ((Integer) iSurgeon.surgeon$dispatch("1977008510", new Object[]{this, Integer.valueOf(i)})).intValue() : p(getItem(i));
    }

    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427045841")) {
            iSurgeon.surgeon$dispatch("-427045841", new Object[]{this, recyclerView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "1457285659") ? ((Boolean) iSurgeon2.surgeon$dispatch("1457285659", new Object[]{this})).booleanValue() : false) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            GridLayoutManager layoutManager = recyclerView.getLayoutManager();
            GridLayoutManager.SpanSizeLookup spanSizeLookup = layoutManager.getSpanSizeLookup();
            if (spanSizeLookup instanceof GridLayoutManager.DefaultSpanSizeLookup) {
                layoutManager.setSpanSizeLookup(new pp1.a(this, layoutManager));
            } else if (spanSizeLookup instanceof pp1.a) {
                ((pp1.a) spanSizeLookup).b(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws Exception {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656181919")) {
            iSurgeon.surgeon$dispatch("656181919", new Object[]{this, eVar, Integer.valueOf(i)});
            return;
        }
        try {
            eVar.S(this, getItem(i), i);
        } catch (Exception e) {
            if (Env.isDebug()) {
                throw e;
            }
            MessageLog.e("BaseListAdapter", new Object[]{"onBindViewHolder error", e});
        }
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335373129")) {
            return (e) iSurgeon.surgeon$dispatch("-335373129", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        if (i != 2147483646) {
            return w(viewGroup, i);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-471612848")) {
            return (e) iSurgeon2.surgeon$dispatch("-471612848", new Object[]{this, viewGroup});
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
        if (InstrumentAPI.support(iSurgeon, "-758848916")) {
            iSurgeon.surgeon$dispatch("-758848916", new Object[]{this, recyclerView});
            return;
        }
        super/*androidx.recyclerview.widget.RecyclerView.Adapter*/.onDetachedFromRecyclerView(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager.SpanSizeLookup spanSizeLookup = layoutManager.getSpanSizeLookup();
            if (spanSizeLookup instanceof pp1.a) {
                ((pp1.a) spanSizeLookup).a();
            }
        }
        x();
    }

    public final boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1377141226") ? ((Boolean) iSurgeon.surgeon$dispatch("1377141226", new Object[]{this, eVar})).booleanValue() : eVar.Y();
    }

    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172976542")) {
            iSurgeon.surgeon$dispatch("172976542", new Object[]{this, eVar});
            return;
        }
        eVar.z();
        if (t(eVar.getBindingAdapterPosition(), eVar.getItemViewType())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1882013143")) {
                iSurgeon2.surgeon$dispatch("-1882013143", new Object[]{this, eVar});
            } else if (((RecyclerView.ViewHolder) eVar).itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((RecyclerView.ViewHolder) eVar).itemView.getLayoutParams().setFullSpan(true);
            }
        }
        int itemCount = getItemCount();
        if (eVar.getItemViewType() != 2147483646) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-610045658") ? ((Boolean) iSurgeon3.surgeon$dispatch("-610045658", new Object[]{this})).booleanValue() : this.a) {
                c<T>.b bVar = this.h;
                if ((bVar == null || !bVar.b()) && !u() && eVar.getAbsoluteAdapterPosition() == itemCount - 1) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-512896209")) {
                        iSurgeon4.surgeon$dispatch("-512896209", new Object[]{this});
                        return;
                    }
                    if (this.h == null) {
                        this.h = new b();
                    }
                    this.h.c();
                    y().post(this.h);
                }
            }
        }
    }

    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785785471")) {
            iSurgeon.surgeon$dispatch("-1785785471", new Object[]{this, eVar});
        } else {
            eVar.J();
        }
    }

    public final void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142922692")) {
            iSurgeon.surgeon$dispatch("-2142922692", new Object[]{this, eVar});
        } else {
            eVar.Z();
        }
    }

    public int p(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184072263")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1184072263", new Object[]{this, t})).intValue();
        }
        if (t instanceof TypeData) {
            return ((TypeData) t).getDataType();
        }
        if (t == s()) {
            return 2147483646;
        }
        return NetworkUtil.UNAVAILABLE;
    }

    @NonNull
    public final List<T> q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "237505255") ? (List) iSurgeon.surgeon$dispatch("237505255", new Object[]{this}) : getCurrentList();
    }

    @Nullable
    public final T s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-658831039")) {
            return (T) iSurgeon.surgeon$dispatch("-658831039", new Object[]{this});
        }
        return null;
    }

    public final void submitList(@Nullable List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619034821")) {
            iSurgeon.surgeon$dispatch("619034821", new Object[]{this, list});
            return;
        }
        this.d = true;
        x();
        if (this.c) {
            super.submitList(list, new a(null));
        } else {
            super.submitList(list, new RunnableC0112c(null));
        }
    }

    public final boolean t(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388224917")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1388224917", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "1457285659") ? ((Boolean) iSurgeon2.surgeon$dispatch("1457285659", new Object[]{this})).booleanValue() : false) && i2 >= 2147483643;
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1575346723") ? ((Boolean) iSurgeon.surgeon$dispatch("-1575346723", new Object[]{this})).booleanValue() : this.b;
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "616991343")) {
            iSurgeon.surgeon$dispatch("616991343", new Object[]{this});
            return;
        }
        ImOfficialMessageFragment imOfficialMessageFragment = this.e;
        if (imOfficialMessageFragment != null) {
            imOfficialMessageFragment.O2();
        }
    }

    @NonNull
    public abstract e<T> w(@NonNull ViewGroup viewGroup, int i);

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906249099")) {
            iSurgeon.surgeon$dispatch("906249099", new Object[]{this});
            return;
        }
        c<T>.b bVar = this.h;
        if (bVar == null) {
            return;
        }
        if (bVar.b()) {
            y().removeCallbacks(this.h);
        }
        this.h.a();
    }

    @NonNull
    public final Handler y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750641175")) {
            return (Handler) iSurgeon.surgeon$dispatch("750641175", new Object[]{this});
        }
        if (this.g == null) {
            this.g = new Handler(Looper.getMainLooper());
        }
        return this.g;
    }

    public final void z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587146316")) {
            iSurgeon.surgeon$dispatch("-1587146316", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    public final void submitList(@Nullable List<T> list, @Nullable Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459777853")) {
            iSurgeon.surgeon$dispatch("-1459777853", new Object[]{this, list, runnable});
            return;
        }
        this.d = true;
        x();
        if (this.c) {
            super.submitList(list, new a(runnable));
        } else {
            super.submitList(list, new RunnableC0112c(runnable));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List list) throws Exception {
        e eVar = (e) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986187376")) {
            iSurgeon.surgeon$dispatch("-986187376", new Object[]{this, eVar, Integer.valueOf(i), list});
            return;
        }
        try {
            eVar.T(this, getItem(i), i, list);
        } catch (Exception e) {
            if (!Env.isDebug()) {
                MessageLog.e("BaseListAdapter", new Object[]{"onBindViewHolder error", e});
                return;
            }
            throw e;
        }
    }
}
