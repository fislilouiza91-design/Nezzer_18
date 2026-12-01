package com.taobao.monitor.impl.data.calculator;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.PageVisibleAlgorithm;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.launcher.PageList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CalculatorFactory implements ICalculatorFactory {
    public static String getAlgorithmType(ICalculator iCalculator) {
        if (iCalculator instanceof SpecificViewAreaCalculator) {
            return "ViewArea";
        }
        if (iCalculator instanceof ShadowCalculator) {
            return "Shadow";
        }
        return iCalculator instanceof CanvasCalculator ? "Canvas" : "";
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // com.taobao.monitor.impl.data.calculator.ICalculatorFactory
    public ICalculator createCalculator(Page page, String str, View view, View view2) {
        ICalculator canvasCalculator;
        if (TextUtils.isEmpty(str)) {
            canvasCalculator = null;
        } else if (DynamicConstants.needSpecificViewAreaAlgorithm && PageList.inSpecificViewAreaPage(str)) {
            canvasCalculator = new SpecificViewAreaCalculator(page, view, view2);
        } else if (DynamicConstants.needShadowAlgorithm && PageList.inShadowPage(str)) {
            canvasCalculator = new ShadowCalculator(page, view, view2, PageList.isShadowPageMinusInvalid(str));
        } else if (DynamicConstants.needCanvasAlgorithm && PageList.inCanvasPage(str)) {
            canvasCalculator = new CanvasCalculator(page, view, view2);
        } else {
            canvasCalculator = null;
        }
        if (canvasCalculator == null) {
            if (DynamicConstants.needSpecificViewAreaAlgorithm && DynamicConstants.defaultAlgorithm == PageVisibleAlgorithm.SPECIFIC_VIEW_AREA) {
                return new SpecificViewAreaCalculator(page, view, view2);
            }
            if (DynamicConstants.needShadowAlgorithm && DynamicConstants.defaultAlgorithm == PageVisibleAlgorithm.SHADOW) {
                return new ShadowCalculator(page, view, view2, !PageList.inShadowPage(str) || PageList.isShadowPageMinusInvalid(str));
            }
            if (DynamicConstants.needCanvasAlgorithm && DynamicConstants.defaultAlgorithm == PageVisibleAlgorithm.CANVAS) {
                return new CanvasCalculator(page, view, view2);
            }
        }
        return canvasCalculator;
    }

    @Override // com.taobao.monitor.impl.data.calculator.ICalculatorFactory
    public ICalculator createSpecifiedCalculator(Page page, @NonNull PageVisibleAlgorithm pageVisibleAlgorithm, @NonNull String str, View view, View view2) {
        if (DynamicConstants.needSpecificViewAreaAlgorithm && pageVisibleAlgorithm == PageVisibleAlgorithm.SPECIFIC_VIEW_AREA) {
            return new SpecificViewAreaCalculator(page, view, view2);
        }
        if (DynamicConstants.needShadowAlgorithm && pageVisibleAlgorithm == PageVisibleAlgorithm.SHADOW) {
            return new ShadowCalculator(page, view, view2, !PageList.inShadowPage(str) || PageList.isShadowPageMinusInvalid(str));
        }
        if (DynamicConstants.needCanvasAlgorithm && pageVisibleAlgorithm == PageVisibleAlgorithm.CANVAS) {
            return new CanvasCalculator(page, view, view2);
        }
        return null;
    }
}
