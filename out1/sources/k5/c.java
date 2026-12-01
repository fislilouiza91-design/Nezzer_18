package k5;

import android.util.SparseArray;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // k5.a
    public final void a(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159355187")) {
            iSurgeon.surgeon$dispatch("-159355187", new Object[]{this, aHEWidgetNode, aHEWidgetNode2});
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
            SparseArray sparseArray = new SparseArray();
            for (int i10 = 0; i10 < aHEWidgetNode.getChildrenCount(); i10++) {
                AHEWidgetNode sourceWidget = aHEWidgetNode.getChildAt(i10).getSourceWidget();
                if (sourceWidget != null) {
                    int autoId = sourceWidget.getAutoId();
                    List list = (List) sparseArray.get(autoId);
                    if (list == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Integer.valueOf(i10));
                        sparseArray.put(autoId, arrayList);
                    } else {
                        list.add(Integer.valueOf(i10));
                    }
                }
            }
            int[] iArr = new int[childrenCount2];
            for (int i11 = 0; i11 < childrenCount2; i11++) {
                iArr[i11] = -1;
            }
            for (int i12 = 0; i12 < aHEWidgetNode2.getChildrenCount(); i12++) {
                AHEWidgetNode childAt = aHEWidgetNode2.getChildAt(i12);
                if (childAt.getSourceWidget() == null || sparseArray.size() == 0) {
                    c(childAt.getWRView());
                } else {
                    List list2 = (List) sparseArray.get(childAt.getSourceWidget().getAutoId());
                    if (list2 == null || list2.isEmpty()) {
                        c(childAt.getWRView());
                    } else {
                        iArr[((Integer) list2.get(0)).intValue()] = i12;
                        list2.remove(0);
                    }
                }
            }
            for (int i13 = 0; i13 < childrenCount2; i13++) {
                int i14 = iArr[i13];
                AHEWidgetNode childAt2 = aHEWidgetNode.getChildAt(i13);
                if (i14 != -1) {
                    AHEWidgetNode childAt3 = aHEWidgetNode2.getChildAt(i14);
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
