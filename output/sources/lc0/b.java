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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f60652a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f60653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f60654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f60655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlphabetIndexView f60656e;

    public b(ArrayList arrayList, List list, ArrayList arrayList2, AlphabetIndexView alphabetIndexView) {
        this.f60653b = arrayList;
        this.f60654c = list;
        this.f60655d = arrayList2;
        this.f60656e = alphabetIndexView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916730569")) {
            iSurgeon.surgeon$dispatch("-916730569", new Object[]{this, absListView, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        ArrayList arrayList = this.f60653b;
        if (arrayList == null || arrayList.isEmpty() || i12 < 0 || i13 <= 0 || (strB = com.aliexpress.component.countrypickerv3.weight.a.b(i12, i13, i14, arrayList, this.f60654c, this.f60655d)) == null || strB.isEmpty() || strB.equals(this.f60652a)) {
            return;
        }
        this.f60652a = strB;
        this.f60656e.selectIndexSilently(strB);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961070438")) {
            iSurgeon.surgeon$dispatch("-961070438", new Object[]{this, absListView, Integer.valueOf(i12)});
        }
    }
}
