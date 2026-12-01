package jc0;

import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.pojo.RenderData;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements l {
    public final /* synthetic */ SelectCountryFragmentV2 a;
    public final /* synthetic */ RegionListView b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(SelectCountryFragmentV2 selectCountryFragmentV2, RegionListView regionListView, int i) {
        this.a = selectCountryFragmentV2;
        this.b = regionListView;
        this.c = i;
    }

    public final Object invoke(Object obj) {
        RenderData renderData = (RenderData) obj;
        final SelectCountryFragmentV2 selectCountryFragmentV2 = this.a;
        if (renderData == null || selectCountryFragmentV2.getContext() == null) {
            return kotlin.l.a;
        }
        selectCountryFragmentV2.J2(renderData, this.b);
        final int i = this.c;
        selectCountryFragmentV2.post(new Runnable() { // from class: jc0.c
            @Override // java.lang.Runnable
            public final void run() {
                selectCountryFragmentV2.b.switchToIndex(i);
            }
        });
        return kotlin.l.a;
    }
}
