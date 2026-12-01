package xi;

import android.view.View;
import android.widget.AdapterView;
import com.alibaba.felin.core.headerlistview.HeaderListView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeaderListView f16928a;

    public a(HeaderListView headerListView) {
        this.f16928a = headerListView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        HeaderListView.access$100(this.f16928a);
    }
}
