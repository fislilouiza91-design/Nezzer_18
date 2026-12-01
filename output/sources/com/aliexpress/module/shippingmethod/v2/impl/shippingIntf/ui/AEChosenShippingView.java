package com.aliexpress.module.shippingmethod.v2.impl.shippingIntf.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.p004lifecycle.w;
import com.alibaba.felin.core.progress.CircularProgressBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u0017\u0010&\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0016R\u0017\u0010)\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b(\u0010\u0010R\u0017\u0010,\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001fR\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/aliexpress/module/shippingmethod/v2/impl/shippingIntf/ui/AEChosenShippingView;", "Landroid/widget/LinearLayout;", "Landroidx/lifecycle/w;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Landroid/widget/LinearLayout;", "getView_shipping_info_container", "()Landroid/widget/LinearLayout;", "view_shipping_info_container", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getTv_shipping_title", "()Landroid/widget/TextView;", "tv_shipping_title", "c", "getView_shipping_items_container", "view_shipping_items_container", "Landroid/widget/FrameLayout;", "d", "Landroid/widget/FrameLayout;", "getView_loading", "()Landroid/widget/FrameLayout;", "view_loading", "e", "getView_retry_action", "view_retry_action", "f", "getIfv_right_arrow", "ifv_right_arrow", "g", "getView_delivery_header_container", "view_delivery_header_container", "h", "getFl_view_loading", "fl_view_loading", "Lcom/alibaba/felin/core/progress/CircularProgressBar;", "i", "Lcom/alibaba/felin/core/progress/CircularProgressBar;", "getPb_loading", "()Lcom/alibaba/felin/core/progress/CircularProgressBar;", "pb_loading", "module-shipping-method_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEChosenShippingView extends LinearLayout implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final LinearLayout view_shipping_info_container;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView tv_shipping_title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final LinearLayout view_shipping_items_container;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final FrameLayout view_loading;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView view_retry_action;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView ifv_right_arrow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final LinearLayout view_delivery_header_container;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final FrameLayout fl_view_loading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final CircularProgressBar pb_loading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEChosenShippingView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        View viewInflate = View.inflate(getContext(), 2131560972, this);
        View viewFindViewById = viewInflate.findViewById(2131368463);
        i.e(viewFindViewById, "rootView.findViewById(R.…_shipping_info_container)");
        this.view_shipping_info_container = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367916);
        i.e(viewFindViewById2, "rootView.findViewById(R.id.tv_shipping_title)");
        this.tv_shipping_title = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131368464);
        i.e(viewFindViewById3, "rootView.findViewById(R.…shipping_items_container)");
        this.view_shipping_items_container = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById4, "rootView.findViewById(R.id.fl_view_loading)");
        this.view_loading = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131368448);
        i.e(viewFindViewById5, "rootView.findViewById(R.id.view_retry_action)");
        this.view_retry_action = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131363895);
        i.e(viewFindViewById6, "rootView.findViewById(R.id.ifv_right_arrow)");
        this.ifv_right_arrow = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(2131368344);
        i.e(viewFindViewById7, "rootView.findViewById(R.…elivery_header_container)");
        this.view_delivery_header_container = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById8, "rootView.findViewById(R.id.fl_view_loading)");
        this.fl_view_loading = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(2131365352);
        i.e(viewFindViewById9, "rootView.findViewById(R.id.pb_loading)");
        this.pb_loading = (CircularProgressBar) viewFindViewById9;
    }

    @NotNull
    public final FrameLayout getFl_view_loading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-331754404") ? (FrameLayout) iSurgeon.surgeon$dispatch("-331754404", new Object[]{this}) : this.fl_view_loading;
    }

    @NotNull
    public final TextView getIfv_right_arrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-233697972") ? (TextView) iSurgeon.surgeon$dispatch("-233697972", new Object[]{this}) : this.ifv_right_arrow;
    }

    @NotNull
    public final CircularProgressBar getPb_loading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1356247101") ? (CircularProgressBar) iSurgeon.surgeon$dispatch("1356247101", new Object[]{this}) : this.pb_loading;
    }

    @NotNull
    public final TextView getTv_shipping_title() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "3984904") ? (TextView) iSurgeon.surgeon$dispatch("3984904", new Object[]{this}) : this.tv_shipping_title;
    }

    @NotNull
    public final LinearLayout getView_delivery_header_container() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1866864375") ? (LinearLayout) iSurgeon.surgeon$dispatch("-1866864375", new Object[]{this}) : this.view_delivery_header_container;
    }

    @NotNull
    public final FrameLayout getView_loading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-654372183") ? (FrameLayout) iSurgeon.surgeon$dispatch("-654372183", new Object[]{this}) : this.view_loading;
    }

    @NotNull
    public final TextView getView_retry_action() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1131072251") ? (TextView) iSurgeon.surgeon$dispatch("-1131072251", new Object[]{this}) : this.view_retry_action;
    }

    @NotNull
    public final LinearLayout getView_shipping_info_container() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1764726594") ? (LinearLayout) iSurgeon.surgeon$dispatch("1764726594", new Object[]{this}) : this.view_shipping_info_container;
    }

    @NotNull
    public final LinearLayout getView_shipping_items_container() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2131926244") ? (LinearLayout) iSurgeon.surgeon$dispatch("2131926244", new Object[]{this}) : this.view_shipping_items_container;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEChosenShippingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        View viewInflate = View.inflate(getContext(), 2131560972, this);
        View viewFindViewById = viewInflate.findViewById(2131368463);
        i.e(viewFindViewById, "rootView.findViewById(R.…_shipping_info_container)");
        this.view_shipping_info_container = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367916);
        i.e(viewFindViewById2, "rootView.findViewById(R.id.tv_shipping_title)");
        this.tv_shipping_title = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131368464);
        i.e(viewFindViewById3, "rootView.findViewById(R.…shipping_items_container)");
        this.view_shipping_items_container = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById4, "rootView.findViewById(R.id.fl_view_loading)");
        this.view_loading = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131368448);
        i.e(viewFindViewById5, "rootView.findViewById(R.id.view_retry_action)");
        this.view_retry_action = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131363895);
        i.e(viewFindViewById6, "rootView.findViewById(R.id.ifv_right_arrow)");
        this.ifv_right_arrow = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(2131368344);
        i.e(viewFindViewById7, "rootView.findViewById(R.…elivery_header_container)");
        this.view_delivery_header_container = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById8, "rootView.findViewById(R.id.fl_view_loading)");
        this.fl_view_loading = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(2131365352);
        i.e(viewFindViewById9, "rootView.findViewById(R.id.pb_loading)");
        this.pb_loading = (CircularProgressBar) viewFindViewById9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AEChosenShippingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        View viewInflate = View.inflate(getContext(), 2131560972, this);
        View viewFindViewById = viewInflate.findViewById(2131368463);
        i.e(viewFindViewById, "rootView.findViewById(R.…_shipping_info_container)");
        this.view_shipping_info_container = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367916);
        i.e(viewFindViewById2, "rootView.findViewById(R.id.tv_shipping_title)");
        this.tv_shipping_title = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131368464);
        i.e(viewFindViewById3, "rootView.findViewById(R.…shipping_items_container)");
        this.view_shipping_items_container = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById4, "rootView.findViewById(R.id.fl_view_loading)");
        this.view_loading = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131368448);
        i.e(viewFindViewById5, "rootView.findViewById(R.id.view_retry_action)");
        this.view_retry_action = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(2131363895);
        i.e(viewFindViewById6, "rootView.findViewById(R.id.ifv_right_arrow)");
        this.ifv_right_arrow = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(2131368344);
        i.e(viewFindViewById7, "rootView.findViewById(R.…elivery_header_container)");
        this.view_delivery_header_container = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(2131363567);
        i.e(viewFindViewById8, "rootView.findViewById(R.id.fl_view_loading)");
        this.fl_view_loading = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(2131365352);
        i.e(viewFindViewById9, "rootView.findViewById(R.id.pb_loading)");
        this.pb_loading = (CircularProgressBar) viewFindViewById9;
    }
}
