package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.z0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/DescSummaryPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lkotlin/l;", "onViewMoreClick", "<init>", "(Landroid/content/Context;Lkv1/a;)V", "La60/c$b;", "item", "bindData", "(La60/c$b;)V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DescSummaryPageView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final kv1.a<kotlin.l> a;

    @NotNull
    public final TextView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final LinearLayout d;

    @NotNull
    public final TextView e;

    @NotNull
    public final LinearLayout f;

    @NotNull
    public final TextView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescSummaryPageView(@NotNull Context context, @Nullable kv1.a<kotlin.l> aVar) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = aVar;
        LayoutInflater.from(context).inflate(2131560913, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131366812);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.title)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131366575);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.subTitle)");
        this.c = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131364635);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.ll_container)");
        this.d = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131366591);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.summary_content)");
        this.e = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131364901);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.ll_view_more_detail)");
        this.f = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(2131368394);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.view_more_detail)");
        this.g = (TextView) viewFindViewById6;
    }

    public static void a(DescSummaryPageView descSummaryPageView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394958782")) {
            iSurgeon.surgeon$dispatch("-394958782", new Object[]{descSummaryPageView, view});
            return;
        }
        kv1.a<kotlin.l> aVar = descSummaryPageView.a;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void bindData(@NotNull a60.c.b item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099603269")) {
            iSurgeon.surgeon$dispatch("-1099603269", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        int length = item.c().length();
        TextView textView = this.b;
        if (length > 0) {
            textView.setText(item.c());
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        int length2 = item.a().length();
        TextView textView2 = this.c;
        if (length2 > 0) {
            textView2.setText(item.a());
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        int length3 = item.b().length();
        LinearLayout linearLayout = this.d;
        if (length3 > 0) {
            this.e.setText(z0.a.a(item.b()));
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        this.g.setText(item.d());
        this.f.setOnClickListener(new com.aliexpress.android.aesearch.recommend.module.tabbar.b(this, 2));
    }
}
