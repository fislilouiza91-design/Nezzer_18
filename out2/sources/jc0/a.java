package jc0;

import android.widget.TextView;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import java.util.ArrayList;
import java.util.List;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements l {
    public final /* synthetic */ SelectCountryFragmentV2 a;

    public /* synthetic */ a(SelectCountryFragmentV2 selectCountryFragmentV2) {
        this.a = selectCountryFragmentV2;
    }

    public final Object invoke(Object obj) {
        List arrayList = (List) obj;
        SelectCountryFragmentV2 selectCountryFragmentV2 = this.a;
        boolean zEquals = "RegionSelectWithSearch".equals(selectCountryFragmentV2.m.h);
        boolean z = arrayList == null || arrayList.isEmpty();
        if (zEquals && z) {
            RegionListView regionListView = selectCountryFragmentV2.a;
            if (regionListView != null) {
                regionListView.setVisibility(8);
            }
            TextView textView = selectCountryFragmentV2.h;
            if (textView != null) {
                textView.setText(selectCountryFragmentV2.getString(2131890771));
                selectCountryFragmentV2.h.setVisibility(0);
            }
        } else {
            TextView textView2 = selectCountryFragmentV2.h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            RegionListView regionListView2 = selectCountryFragmentV2.a;
            if (regionListView2 != null) {
                regionListView2.setVisibility(0);
                RegionListView regionListView3 = selectCountryFragmentV2.a;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                regionListView3.setRegionData(null, new ArrayList(arrayList), true);
            }
        }
        return null;
    }
}
