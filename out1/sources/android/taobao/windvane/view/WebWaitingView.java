package android.taobao.windvane.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c1.e;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WebWaitingView extends RelativeLayout {
    public WebWaitingView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context);
    }

    @TargetApi(16)
    public final void a(Context context) {
        float f10 = context.getResources().getDisplayMetrics().density;
        float f11 = 20.0f * f10;
        View view = new View(context);
        view.setId(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f11);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setAlpha(150);
        view.setBackground(gradientDrawable);
        int i10 = (int) (f10 * 120.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams.addRule(13);
        addView(view, layoutParams);
        View progressBar = new ProgressBar(context);
        progressBar.setId(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_CONFLICT);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(6, AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE);
        layoutParams2.topMargin = ((int) f11) + 10;
        addView(progressBar, layoutParams2);
        TextView textView = new TextView(context);
        textView.setText(e.b() ? "正在加载" : "Loading");
        textView.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, AgooPushMessageRecallInfo.STATUS_DISMISS_BY_CONFLICT);
        addView(textView, layoutParams3);
    }

    public WebWaitingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public WebWaitingView(Context context) {
        super(context);
        a(context);
    }
}
