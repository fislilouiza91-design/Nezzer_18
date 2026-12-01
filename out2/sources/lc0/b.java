package lc0;

import android.widget.AbsListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv3.weight.AlphabetIndexView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements AbsListView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a = null;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ List c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ AlphabetIndexView e;

    public b(ArrayList arrayList, List list, ArrayList arrayList2, AlphabetIndexView alphabetIndexView) {
        this.b = arrayList;
        this.c = list;
        this.d = arrayList2;
        this.e = alphabetIndexView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916730569")) {
            iSurgeon.surgeon$dispatch("-916730569", new Object[]{this, absListView, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty() || i < 0 || i2 <= 0 || (strB = com.aliexpress.component.countrypickerv3.weight.a.b(i, i2, i3, arrayList, this.c, this.d)) == null || strB.isEmpty() || strB.equals(this.a)) {
            return;
        }
        this.a = strB;
        this.e.selectIndexSilently(strB);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961070438")) {
            iSurgeon.surgeon$dispatch("-961070438", new Object[]{this, absListView, Integer.valueOf(i)});
        }
    }
}
