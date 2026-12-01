package com.taobao.monitor.impl.data.calculator;

import android.view.View;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpecificViewAreaCalculator implements ICalculator {
    private static final String TAG = "DrawCalculator2";
    private final View container;
    private final Page page;
    private final View rootView;

    public SpecificViewAreaCalculator(Page page, View view, View view2) {
        this.container = view;
        this.rootView = view2;
        this.page = page;
    }

    @Override // com.taobao.monitor.impl.data.calculator.ICalculator
    public CalculateResult calculate() {
        ViewInfoCollector viewInfoCollector = new ViewInfoCollector(this.page, this.container, this.rootView);
        List<ViewInfo> listCollectValid = viewInfoCollector.collectValid();
        View rootView = viewInfoCollector.getRootView();
        float fCalculate = new LineTreeCalculatorWithPadding().calculate(this.container, listCollectValid, this.rootView);
        DataLoggerUtils.log(TAG, "SpecificViewAreaCalculator calculate percent = " + fCalculate);
        Iterator<ViewInfo> it = listCollectValid.iterator();
        while (it.hasNext()) {
            it.next().recycle();
        }
        viewInfoCollector.releaseRes();
        boolean zIsEditFocus = viewInfoCollector.isEditFocus();
        View masterView = viewInfoCollector.getMasterView();
        if (rootView == this.rootView) {
            rootView = null;
        }
        return new CalculateResult(SpecificViewAreaCalculator.class, fCalculate, zIsEditFocus, masterView, rootView);
    }
}
