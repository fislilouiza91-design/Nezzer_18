package com.taobao.monitor.impl.data;

import android.view.View;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.PageVisibleAlgorithm;
import com.taobao.monitor.impl.data.calculator.CalculateResult;
import com.taobao.monitor.impl.data.calculator.Calculator;
import com.taobao.monitor.impl.data.calculator.CalculatorFactory;
import com.taobao.monitor.impl.data.calculator.ICalculator;
import com.taobao.monitor.impl.data.calculator.ICalculatorFactory;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.util.TimeUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageLoadCalculate implements IExecutor, Runnable {
    private static final long INTERVAL = 75;
    private PageVisibleAlgorithm algorithm;
    private final ICalculatorFactory calculatorFactory;
    private Calculator.ICalculatorListener calculatorListener;
    private WeakReference<View> containRef;
    private ICalculator drawCalculator;
    private final String fullPageName;
    private IPageLoadPercent lifecycle;
    private Page page;
    private volatile boolean stopped;

    public interface IPageLoadPercent {
        void pageLoadEndByTag(WeakReference<View> weakReference);

        void pageLoadPercent(float f, long j);

        void pageRootViewChanged(View view);
    }

    public PageLoadCalculate(View view, String str) {
        this.stopped = false;
        this.calculatorFactory = new CalculatorFactory();
        this.containRef = new WeakReference<>(view);
        this.fullPageName = str;
        this.calculatorListener = Calculator.getCalculatorListener(str);
    }

    private void calculateDraw(View view, View view2) {
        CalculateResult calculateResultCalculate;
        if (this.lifecycle == null) {
            return;
        }
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        PageVisibleAlgorithm pageVisibleAlgorithm = this.algorithm;
        if (pageVisibleAlgorithm != null) {
            this.drawCalculator = this.calculatorFactory.createSpecifiedCalculator(this.page, pageVisibleAlgorithm, this.fullPageName, view, view2);
        } else {
            this.drawCalculator = this.calculatorFactory.createCalculator(this.page, this.fullPageName, view, view2);
        }
        ICalculator iCalculator = this.drawCalculator;
        if (iCalculator == null || (calculateResultCalculate = iCalculator.calculate()) == null) {
            return;
        }
        View changedPageRootView = calculateResultCalculate.getChangedPageRootView();
        if (changedPageRootView != null) {
            this.containRef = new WeakReference<>(changedPageRootView);
            this.lifecycle.pageRootViewChanged(changedPageRootView);
            calculateResultCalculate.recycle();
            run();
            return;
        }
        if (calculateResultCalculate.getMasterView() != null) {
            this.lifecycle.pageLoadEndByTag(new WeakReference<>(calculateResultCalculate.getMasterView()));
            calculateResultCalculate.recycle();
            stop();
            return;
        }
        this.lifecycle.pageLoadPercent(calculateResultCalculate.isEditFocus() ? 1.0f : calculateResultCalculate.getPageLoadPercent(), jCurrentTimeMillis);
        Calculator.ICalculatorListener iCalculatorListener = this.calculatorListener;
        if (iCalculatorListener != null) {
            try {
                iCalculatorListener.onCalculator(this.page.getPageSession(), this.fullPageName, calculateResultCalculate);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        calculateResultCalculate.recycle();
    }

    private void check() {
        View view = this.containRef.get();
        if (view == null) {
            stop();
            return;
        }
        try {
            View viewFindViewById = view.findViewById(view.getResources().getIdentifier("content", "id", "android"));
            if (viewFindViewById == null) {
                viewFindViewById = view;
            }
            if (viewFindViewById.getHeight() * viewFindViewById.getWidth() == 0) {
                return;
            }
            calculateDraw(viewFindViewById, view);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.monitor.impl.data.IExecutor
    public void execute() {
        Global.instance().getAsyncUiHandler().postDelayed(this, 50L);
    }

    public String getAlgorithmType() {
        return CalculatorFactory.getAlgorithmType(this.drawCalculator);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.stopped) {
            return;
        }
        check();
        Global.instance().getAsyncUiHandler().postDelayed(this, INTERVAL);
    }

    public PageLoadCalculate setLifecycle(IPageLoadPercent iPageLoadPercent) {
        this.lifecycle = iPageLoadPercent;
        return this;
    }

    @Override // com.taobao.monitor.impl.data.IExecutor
    public void stop() {
        this.stopped = true;
        Global.instance().getAsyncUiHandler().removeCallbacks(this);
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.PageLoadCalculate.1
            @Override // java.lang.Runnable
            public void run() {
                PageLoadCalculate.this.lifecycle = null;
            }
        });
    }

    public PageLoadCalculate(Page page, View view, String str, PageVisibleAlgorithm pageVisibleAlgorithm) {
        this(view, str);
        this.algorithm = pageVisibleAlgorithm;
        this.page = page;
    }
}
