package k5;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // k5.a
    public final void a(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663241953")) {
            iSurgeon.surgeon$dispatch("-1663241953", new Object[]{this, aHEWidgetNode, aHEWidgetNode2});
            return;
        }
        if (aHEWidgetNode == aHEWidgetNode2 || aHEWidgetNode2 == null) {
            return;
        }
        if (aHEWidgetNode == null) {
            c(aHEWidgetNode2.getWRView());
            return;
        }
        int childrenCount = aHEWidgetNode2.getChildrenCount();
        int childrenCount2 = aHEWidgetNode.getChildrenCount();
        if (childrenCount == 0 && childrenCount2 == 0) {
            return;
        }
        if (childrenCount != 0 || childrenCount2 <= 0) {
            if (childrenCount > 0 && childrenCount2 == 0) {
                b(aHEWidgetNode2.getWRView());
                return;
            }
            HashMap map = new HashMap(childrenCount2);
            for (int i10 = 0; i10 < aHEWidgetNode.getChildrenCount(); i10++) {
                map.put(Integer.valueOf(aHEWidgetNode.getChildAt(i10).getAutoId()), Integer.valueOf(i10));
            }
            ArrayList arrayList = new ArrayList(childrenCount2);
            for (int i11 = 0; i11 < childrenCount2; i11++) {
                arrayList.add(-1);
            }
            int i12 = 0;
            for (int i13 = 0; i13 < aHEWidgetNode2.getChildrenCount(); i13++) {
                AHEWidgetNode childAt = aHEWidgetNode2.getChildAt(i13);
                int autoId = childAt.getAutoId();
                if (map.containsKey(Integer.valueOf(autoId))) {
                    arrayList.set(((Integer) map.get(Integer.valueOf(autoId))).intValue(), Integer.valueOf(i12));
                } else {
                    c(childAt.getWRView());
                }
                i12++;
            }
            for (int i14 = 0; i14 < childrenCount2; i14++) {
                int iIntValue = ((Integer) arrayList.get(i14)).intValue();
                AHEWidgetNode childAt2 = aHEWidgetNode.getChildAt(i14);
                if (iIntValue != -1) {
                    AHEWidgetNode childAt3 = aHEWidgetNode2.getChildAt(iIntValue);
                    if (childAt2 == null || childAt3.getClass() == childAt2.getClass()) {
                        childAt2.setWRView(childAt3.getWRView());
                        if (childAt2.getWRView() != null && childAt2.getWRView().get() != null) {
                            childAt2.getWRView().get().setTag(AHEWidgetNode.TAG_WIDGET_NODE, childAt2);
                        }
                        if (childAt2.getChildrenCount() > 0 || childAt3.getChildrenCount() > 0) {
                            a(childAt2, childAt3);
                        }
                    } else {
                        c(childAt3.getWRView());
                    }
                }
            }
        }
    }
}
