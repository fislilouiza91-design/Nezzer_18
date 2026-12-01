package com.taobao.monitor.impl.data.calculator;

import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.processor.custom.Page;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShadowCalculator implements ICalculator {
    private static final float HEIGHT_THRESHOLD = 0.8f;
    private static final String TAG = "DrawCalculator2";
    private static final float WIDTH_THRESHOLD = 0.6f;
    private final View container;
    private final boolean isMinusInvalid;
    private final Page page;
    private final View rootView;
    private final List<Line> validXAxis = new ArrayList();
    private final List<Line> validYAxis = new ArrayList();
    private final List<Line> invalidXAxis = new ArrayList();
    private final List<Line> invalidYAxis = new ArrayList();

    public static class Line implements Comparable<Line> {
        private static final int POOL_SIZE = 100;
        private static Queue<Line> queue = new LinkedList();
        int end;
        int start;

        public static Line obtain(int i, int i2) {
            Line linePoll = queue.poll();
            if (linePoll == null) {
                linePoll = new Line();
            }
            linePoll.start = i;
            linePoll.end = i2;
            return linePoll;
        }

        public void recycle() {
            if (queue.size() < 100) {
                queue.add(this);
            }
            this.start = 0;
            this.end = 0;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Line line) {
            int i = this.start;
            int i2 = line.start;
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 0 : -1;
        }
    }

    public ShadowCalculator(Page page, View view, View view2, boolean z) {
        this.container = view;
        this.rootView = view2;
        this.isMinusInvalid = z;
        this.page = page;
    }

    private int calculateCover(List<Line> list, List<Line> list2, boolean z) {
        int iCalculateNeedMinusLen = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Line line = list.get(i4);
            if (i3 <= line.start) {
                iCalculateNeedMinusLen = (iCalculateNeedMinusLen + i) - calculateNeedMinusLen(i2, i3, list2, z);
                int i5 = line.start;
                int i6 = line.end;
                int i7 = i6 - i5;
                i2 = i5;
                i = i7;
                i3 = i6;
            } else {
                int i8 = line.end;
                if (i3 < i8) {
                    i = i8 - i2;
                    i3 = i8;
                }
            }
        }
        return (iCalculateNeedMinusLen + i) - calculateNeedMinusLen(i2, i3, list2, z);
    }

    private int calculateNeedMinusLen(int i, int i2, List<Line> list, boolean z) {
        int iMin = 0;
        if (z && list != null) {
            for (Line line : list) {
                if (line.end >= i) {
                    int i3 = line.start;
                    if (i2 < i3) {
                        break;
                    }
                    iMin += Math.min(line.end, i2) - Math.max(i3, i);
                }
            }
        }
        return iMin;
    }

    private void doShadow(List<ViewInfo> list, List<Line> list2, List<Line> list3) {
        if (list == null) {
            return;
        }
        for (ViewInfo viewInfo : list) {
            Line lineObtain = Line.obtain(viewInfo.left, viewInfo.right);
            Line lineObtain2 = Line.obtain(viewInfo.top, viewInfo.bottom);
            list2.add(lineObtain);
            list3.add(lineObtain2);
        }
        Collections.sort(list2);
        Collections.sort(list3);
    }

    private List<Line> mergeLine(List<Line> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Line line = list.get(i3);
            if (i2 <= line.start) {
                arrayList.add(Line.obtain(i, i2));
                i = line.start;
                i2 = line.end;
            } else {
                int i4 = line.end;
                if (i2 < i4) {
                    i2 = i4;
                }
            }
        }
        if (i != i2) {
            arrayList.add(Line.obtain(i, i2));
        }
        return arrayList;
    }

    private void recycle(List<ViewInfo> list, List<Line> list2, List<Line> list3) {
        if (list != null) {
            Iterator<ViewInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            list.clear();
        }
        recycle(list2);
        recycle(list3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    @Override // com.taobao.monitor.impl.data.calculator.ICalculator
    public CalculateResult calculate() {
        float viewWidth;
        float viewHeight;
        float fCalculateCover;
        int iCalculateCover;
        Page page;
        ViewInfoCollector viewInfoCollector = new ViewInfoCollector(this.page, this.container, this.rootView);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        viewInfoCollector.collectAssorted(arrayList, arrayList2);
        View rootView = viewInfoCollector.getRootView();
        doShadow(arrayList, this.validXAxis, this.validYAxis);
        doShadow(arrayList2, this.invalidXAxis, this.invalidYAxis);
        List<Line> listMergeLine = mergeLine(this.invalidXAxis);
        List<Line> listMergeLine2 = mergeLine(this.invalidYAxis);
        if (!DynamicConstants.calculateFragmentOpt || (page = this.page) == null || !page.isFragmentPage() || this.page.getFragmentContentView() == null) {
            viewWidth = ViewUtils.screenWidth;
            viewHeight = ViewUtils.screenHeight;
            fCalculateCover = calculateCover(this.validXAxis, listMergeLine, this.isMinusInvalid) / viewWidth;
            iCalculateCover = calculateCover(this.validYAxis, listMergeLine2, this.isMinusInvalid);
        } else {
            View fragmentContentView = this.page.getFragmentContentView();
            View view = this.container;
            if (fragmentContentView == view) {
                viewWidth = ViewUtils.getViewWidth(view);
                viewHeight = ViewUtils.getViewHeight(this.container);
                fCalculateCover = calculateCover(this.validXAxis, listMergeLine, this.isMinusInvalid) / viewWidth;
                iCalculateCover = calculateCover(this.validYAxis, listMergeLine2, this.isMinusInvalid);
            } else {
                viewWidth = ViewUtils.screenWidth;
                viewHeight = ViewUtils.screenHeight;
                fCalculateCover = calculateCover(this.validXAxis, listMergeLine, this.isMinusInvalid) / viewWidth;
                iCalculateCover = calculateCover(this.validYAxis, listMergeLine2, this.isMinusInvalid);
            }
        }
        float f = iCalculateCover / viewHeight;
        recycle(null, this.validXAxis, this.validYAxis);
        recycle(null, this.invalidXAxis, this.invalidYAxis);
        recycle(listMergeLine);
        recycle(listMergeLine2);
        viewInfoCollector.releaseRes();
        CalculateResult calculateResult = new CalculateResult(ShadowCalculator.class, (fCalculateCover > WIDTH_THRESHOLD ? 0.4f : fCalculateCover * 0.5f) + (f <= HEIGHT_THRESHOLD ? f * 0.5f : 0.4f), viewInfoCollector.isEditFocus(), viewInfoCollector.getMasterView(), rootView == this.rootView ? null : rootView);
        calculateResult.setValidViewList(arrayList);
        calculateResult.setInvalidViewList(arrayList2);
        calculateResult.setCoverRate(fCalculateCover, f);
        calculateResult.setSize((int) viewWidth, (int) viewHeight);
        return calculateResult;
    }

    private void recycle(List<Line> list) {
        if (list != null) {
            Iterator<Line> it = list.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            list.clear();
        }
    }
}
