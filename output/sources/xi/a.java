package xi;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.felin.core.headerlistview.HeaderListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeaderListView f73056a;

    public a(HeaderListView headerListView) {
        this.f73056a = headerListView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i12, long j12) {
        HeaderListView.access$100(this.f73056a);
    }
}
