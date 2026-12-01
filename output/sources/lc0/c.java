package lc0;

import android.view.View;
import android.widget.BaseAdapter;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.module.placeorder.engine.data.FlipperItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseAdapter f60658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60659c;

    public /* synthetic */ c(BaseAdapter baseAdapter, Object obj, int i12) {
        this.f60657a = i12;
        this.f60658b = baseAdapter;
        this.f60659c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f60657a) {
            case 0:
                RegionListView.b bVar = (RegionListView.b) this.f60658b;
                RegionListView.c cVar = (RegionListView.c) this.f60659c;
                String c12 = cVar.getC();
                RegionListView regionListView = RegionListView.this;
                regionListView.f26168j = c12;
                bVar.notifyDataSetChanged();
                if (regionListView.f26175q != null) {
                    regionListView.f26175q.a(cVar, regionListView.f26169k);
                }
                break;
            default:
                xw0.a.a((xw0.a) this.f60658b, (FlipperItem) this.f60659c, view);
                break;
        }
    }
}
