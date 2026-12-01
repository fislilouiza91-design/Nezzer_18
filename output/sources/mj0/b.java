package mj0;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f61916a;

    public b(RelativeLayout relativeLayout) {
        this.f61916a = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040105189")) {
            iSurgeon.surgeon$dispatch("-2040105189", new Object[]{this});
            return;
        }
        RelativeLayout relativeLayout = this.f61916a;
        Context context = relativeLayout.getContext();
        if (context != null) {
            int iC = o6.d.c(context, 4.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(11);
            layoutParams.rightMargin = o6.d.c(context, 30.0f);
            TextView textView = new TextView(relativeLayout.getContext());
            textView.setBackgroundColor(-12303292);
            textView.setText("ANC");
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(-1);
            textView.setTextSize(11.0f);
            textView.setPadding(iC, iC, iC, iC);
            textView.setElevation(100.0f);
            relativeLayout.addView(textView, layoutParams);
        }
    }
}
