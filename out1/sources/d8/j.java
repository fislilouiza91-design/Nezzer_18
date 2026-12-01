package d8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.activate.nav.suggest.SuggestViewNativeHolder;
import com.alibaba.aliexpress.android.search.activate.nav.suggest.SuggestViewWithListHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends com.aliexpress.anc.adapter.multitype.h<y7.a, SuggestViewNativeHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final a9.a f12885a;

    public j(@NotNull FragmentActivity fragmentActivity, @Nullable a9.a aVar) {
        this.f12885a = aVar;
    }

    public final int getSubViewType(Object obj) {
        y7.a aVar = (y7.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765732807")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1765732807", new Object[]{this, aVar})).intValue();
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        return aVar instanceof y7.b ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        SuggestViewNativeHolder suggestViewNativeHolder = (SuggestViewNativeHolder) viewHolder;
        y7.a aVar = (y7.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550014936")) {
            iSurgeon.surgeon$dispatch("-1550014936", new Object[]{this, suggestViewNativeHolder, aVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(suggestViewNativeHolder, "holder");
        kotlin.jvm.internal.i.f(aVar, "item");
        suggestViewNativeHolder.bind(aVar, i10, null);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464153940")) {
            return (SuggestViewNativeHolder) iSurgeon.surgeon$dispatch("-464153940", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(2131560624, viewGroup, false);
        a9.a aVar = this.f12885a;
        if (i10 == 2) {
            kotlin.jvm.internal.i.e(viewInflate, "view");
            return new SuggestViewWithListHolder(viewInflate, aVar);
        }
        kotlin.jvm.internal.i.e(viewInflate, "view");
        return new SuggestViewNativeHolder(viewInflate, aVar);
    }
}
