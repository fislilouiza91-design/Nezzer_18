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
    public static String a(Exception exc, StringBuilder sb, StringBuilder sb2) {
        sb.append(exc.getMessage());
        sb2.append(sb.toString());
        return sb2.toString();
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i = windowInsetsCompat.a.f(2).d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }

    public void onPrint(DAGStage dAGStage, ExecutionSummary executionSummary) {
        t90.h.f(dAGStage, executionSummary);
    }
}
