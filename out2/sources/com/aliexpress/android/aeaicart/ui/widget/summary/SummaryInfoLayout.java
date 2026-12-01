package com.aliexpress.android.aeaicart.ui.widget.summary;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/summary/SummaryInfoLayout;", "Lcom/aliexpress/android/aeaicart/ui/widget/summary/BaseSummaryInfoLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "title", "Lkotlin/l;", "onTitleChange", "(Ljava/lang/String;)V", "Lcom/aliexpress/android/aeaicart/ui/widget/summary/SummaryInfoLayout$a;", "listener", "setOnCloseClickListener", "(Lcom/aliexpress/android/aeaicart/ui/widget/summary/SummaryInfoLayout$a;)V", "getLayoutId", "()I", "layoutId", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SummaryInfoLayout extends BaseSummaryInfoLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView f;

    @Nullable
    public a g;

    public interface a {
        void onCloseClicked();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryInfoLayout(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        View viewFindViewById = findViewById(2131368062);
        i.e(viewFindViewById, "findViewById(R.id.tv_title)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131364161);
        i.e(viewFindViewById2, "findViewById(R.id.iv_close)");
        ((ImageView) viewFindViewById2).setOnClickListener(new com.alibaba.global.verifysdk.password.a(this, 3));
        textView.setOnClickListener(null);
    }

    public static void a(SummaryInfoLayout summaryInfoLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501082116")) {
            iSurgeon.surgeon$dispatch("-1501082116", new Object[]{summaryInfoLayout, view});
            return;
        }
        a aVar = summaryInfoLayout.g;
        if (aVar != null) {
            aVar.onCloseClicked();
        }
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout
    public int getLayoutId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435272976")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1435272976", new Object[]{this})).intValue();
        }
        return 2131559469;
    }

    @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout
    public void onTitleChange(@Nullable String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143047655")) {
            iSurgeon.surgeon$dispatch("-2143047655", new Object[]{this, title});
        } else {
            super.onTitleChange(title);
            this.f.setText(title);
        }
    }

    public final void setOnCloseClickListener(@NotNull a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213867284")) {
            iSurgeon.surgeon$dispatch("-213867284", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.g = listener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryInfoLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        View viewFindViewById = findViewById(2131368062);
        i.e(viewFindViewById, "findViewById(R.id.tv_title)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131364161);
        i.e(viewFindViewById2, "findViewById(R.id.iv_close)");
        ((ImageView) viewFindViewById2).setOnClickListener(new com.alibaba.global.verifysdk.password.a(this, 3));
        textView.setOnClickListener(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryInfoLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        View viewFindViewById = findViewById(2131368062);
        i.e(viewFindViewById, "findViewById(R.id.tv_title)");
        TextView textView = (TextView) viewFindViewById;
        this.f = textView;
        View viewFindViewById2 = findViewById(2131364161);
        i.e(viewFindViewById2, "findViewById(R.id.iv_close)");
        ((ImageView) viewFindViewById2).setOnClickListener(new com.alibaba.global.verifysdk.password.a(this, 3));
        textView.setOnClickListener(null);
    }
}
