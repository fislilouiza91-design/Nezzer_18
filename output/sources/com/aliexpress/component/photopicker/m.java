package com.aliexpress.component.photopicker;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.report.ExecutionReporter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements g0, ExecutionReporter.Printer {
    public static String a(Exception exc, StringBuilder sb2, StringBuilder sb3) {
        sb2.append(exc.getMessage());
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i12 = windowInsetsCompat.f2439a.f(2).f63597d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i12;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    @Override // com.taobao.android.launcher.report.ExecutionReporter.Printer
    public void onPrint(DAGStage dAGStage, ExecutionSummary executionSummary) {
        t90.h.f(dAGStage, executionSummary);
    }
}
