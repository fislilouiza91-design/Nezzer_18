package com.taobao.monitor.impl.data.calculator;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.monitor.impl.common.PageVisibleAlgorithm;
import com.taobao.monitor.impl.processor.custom.Page;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ICalculatorFactory {
    ICalculator createCalculator(Page page, @Nullable String str, View view, View view2);

    ICalculator createSpecifiedCalculator(Page page, @NonNull PageVisibleAlgorithm pageVisibleAlgorithm, @NonNull String str, View view, View view2);
}
