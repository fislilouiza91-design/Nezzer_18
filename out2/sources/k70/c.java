package k70;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    @NotNull
    public final Lambda b;
    public boolean c;

    @Nullable
    public Integer d;

    public c(@NotNull kv1.a<Integer> aVar, @NotNull l<? super Integer, kotlin.l> lVar) {
        this.a = (Lambda) aVar;
        this.b = (Lambda) lVar;
    }

    public static void a(c cVar, RecyclerView recyclerView, int i, AHEScrollerLayout aHEScrollerLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814430252")) {
            iSurgeon.surgeon$dispatch("1814430252", new Object[]{cVar, recyclerView, Integer.valueOf(i), aHEScrollerLayout});
            return;
        }
        i.f(cVar, "this$0");
        if (cVar.c) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (i >= (adapter != null ? adapter.getItemCount() : 0)) {
            return;
        }
        boolean z = aHEScrollerLayout.getOrientation() == 0;
        Integer num = (Integer) cVar.a.invoke();
        Integer num2 = cVar.d;
        if (num2 != null && num2.intValue() == i && num != null) {
            int iIntValue = num.intValue();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "235358767")) {
                iSurgeon2.surgeon$dispatch("235358767", new Object[]{cVar, recyclerView, aHEScrollerLayout, Boolean.valueOf(z), num});
            } else {
                int iB = iIntValue - cVar.b(recyclerView, z);
                if (iB != 0) {
                    recyclerView.scrollBy(z ? iB : 0, z ? 0 : iB);
                }
                aHEScrollerLayout.setContentOffset(cVar.b(recyclerView, z));
            }
            cVar.c = true;
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "714792551")) {
            iSurgeon3.surgeon$dispatch("714792551", new Object[]{cVar, recyclerView, aHEScrollerLayout, Boolean.valueOf(z), Integer.valueOf(i)});
        } else {
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.scrollToPosition(i);
                recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new b(recyclerView, linearLayoutManager, i, z, aHEScrollerLayout, cVar));
            }
        }
        cVar.c = true;
        cVar.d = Integer.valueOf(i);
    }

    public final int b(RecyclerView recyclerView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720408816")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1720408816", new Object[]{this, recyclerView, Boolean.valueOf(z)})).intValue();
        }
        AHENativeRecyclerView aHENativeRecyclerView = recyclerView instanceof AHENativeRecyclerView ? (AHENativeRecyclerView) recyclerView : null;
        if (z) {
            return aHENativeRecyclerView != null ? aHENativeRecyclerView.getScrolledX() : recyclerView.computeHorizontalScrollOffset();
        }
        return aHENativeRecyclerView != null ? aHENativeRecyclerView.getScrolledY() : recyclerView.computeVerticalScrollOffset();
    }

    public final void c(@Nullable AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444659402")) {
            iSurgeon.surgeon$dispatch("444659402", new Object[]{this, aHERuntimeContext});
            return;
        }
        AHEWidgetNode aHEWidgetNodeB0 = aHERuntimeContext != null ? aHERuntimeContext.b0() : null;
        AHEScrollerLayout aHEScrollerLayout = aHEWidgetNodeB0 instanceof AHEScrollerLayout ? (AHEScrollerLayout) aHEWidgetNodeB0 : null;
        if (aHEScrollerLayout != null && aHEScrollerLayout.getContentOffset() > -1) {
            this.b.invoke(Integer.valueOf(aHEScrollerLayout.getContentOffset()));
        }
    }

    public final void d(final int i, @Nullable AHERuntimeContext aHERuntimeContext) {
        final AHEScrollerLayout aHEScrollerLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569625165")) {
            iSurgeon.surgeon$dispatch("1569625165", new Object[]{this, Integer.valueOf(i), aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        AHEScrollerLayout aHEScrollerLayoutB0 = aHERuntimeContext.b0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-512404602")) {
            aHEScrollerLayout = (AHEScrollerLayout) iSurgeon2.surgeon$dispatch("-512404602", new Object[]{this, aHEScrollerLayoutB0});
        } else {
            while (aHEScrollerLayoutB0 != null && !(aHEScrollerLayoutB0 instanceof AHEScrollerLayout)) {
                aHEScrollerLayoutB0 = aHEScrollerLayoutB0.getParentWidget();
            }
            aHEScrollerLayout = aHEScrollerLayoutB0 instanceof AHEScrollerLayout ? aHEScrollerLayoutB0 : null;
        }
        if (aHEScrollerLayout == null) {
            return;
        }
        RecyclerView recyclerViewK = aHERuntimeContext.K();
        final RecyclerView recyclerView = recyclerViewK instanceof RecyclerView ? recyclerViewK : null;
        if (recyclerView == null) {
            RecyclerView nativeView = aHEScrollerLayout.getNativeView();
            RecyclerView recyclerView2 = nativeView instanceof RecyclerView ? nativeView : null;
            if (recyclerView2 == null) {
                return;
            } else {
                recyclerView = recyclerView2;
            }
        }
        recyclerView.post(new Runnable() { // from class: k70.a
            @Override // java.lang.Runnable
            public final void run() {
                AHEScrollerLayout aHEScrollerLayout2 = aHEScrollerLayout;
                c.a(this.a, recyclerView, i, aHEScrollerLayout2);
            }
        });
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517695907")) {
            iSurgeon.surgeon$dispatch("1517695907", new Object[]{this});
        } else {
            this.c = false;
        }
    }
}
