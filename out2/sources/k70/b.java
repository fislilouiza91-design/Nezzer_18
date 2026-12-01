package k70;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ LinearLayoutManager b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ AHEScrollerLayout e;
    public final /* synthetic */ c f;

    public b(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, int i, boolean z, AHEScrollerLayout aHEScrollerLayout, c cVar) {
        this.a = recyclerView;
        this.b = linearLayoutManager;
        this.c = i;
        this.d = z;
        this.e = aHEScrollerLayout;
        this.f = cVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int bottom;
        int height;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638638222")) {
            iSurgeon.surgeon$dispatch("-638638222", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.a;
        recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        View viewFindViewByPosition = this.b.findViewByPosition(this.c);
        boolean z = this.d;
        if (viewFindViewByPosition != null) {
            if (z) {
                bottom = (viewFindViewByPosition.getRight() + viewFindViewByPosition.getLeft()) / 2;
                height = recyclerView.getWidth() / 2;
            } else {
                bottom = (viewFindViewByPosition.getBottom() + viewFindViewByPosition.getTop()) / 2;
                height = recyclerView.getHeight() / 2;
            }
            int i = bottom - height;
            if (i != 0) {
                recyclerView.scrollBy(z ? i : 0, z ? 0 : i);
            }
        }
        this.e.setContentOffset(this.f.b(recyclerView, z));
    }
}
