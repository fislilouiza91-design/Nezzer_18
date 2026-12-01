package com.lazada.msg.ui.component.messageflow.message.ahe.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.a;
import com.google.android.material.button.MaterialButton;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/RichTextMoreLayout;", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "forMeasure", "Lkotlin/l;", "setForMeasure", "(Z)V", "isLayoutRequested", "()Z", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView;", "getHtmlTextView", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/html/HtmlTextView;", "htmlTextView", "Lcom/google/android/material/button/MaterialButton;", "getMoreButton", "()Lcom/google/android/material/button/MaterialButton;", "moreButton", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RichTextMoreLayout extends MoreLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HtmlTextView f;

    @NotNull
    public final MaterialButton g;
    public boolean h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextMoreLayout(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        i.f(context, "context");
    }

    @NotNull
    public final HtmlTextView getHtmlTextView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733201242") ? (HtmlTextView) iSurgeon.surgeon$dispatch("-733201242", new Object[]{this}) : this.f;
    }

    @NotNull
    public final MaterialButton getMoreButton() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1140404912") ? (MaterialButton) iSurgeon.surgeon$dispatch("-1140404912", new Object[]{this}) : this.g;
    }

    @Override // android.view.View, android.view.ViewParent
    public boolean isLayoutRequested() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795981156")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-795981156", new Object[]{this})).booleanValue();
        }
        if (this.h) {
            return false;
        }
        return super.isLayoutRequested();
    }

    public final void setForMeasure(boolean forMeasure) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098173511")) {
            iSurgeon.surgeon$dispatch("-1098173511", new Object[]{this, Boolean.valueOf(forMeasure)});
        } else {
            this.h = forMeasure;
            this.f.setForMeasure(forMeasure);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextMoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextMoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        i.f(context, "context");
    }

    public /* synthetic */ RichTextMoreLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextMoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560136, (ViewGroup) this, true);
        setStackChild(true);
        setResizeContentToMaxHeight(true);
        setFadingEdgeGravity(80);
        setFadingEdgeLength(a.a(context, 105.0f));
        setFadingAlphas(new int[]{255, 0}, new float[]{0.6f, 1.0f});
        Object childAt = getChildAt(0);
        i.d(childAt, "null cannot be cast to non-null type com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView");
        this.f = (HtmlTextView) childAt;
        Object childAt2 = getChildAt(1);
        i.d(childAt2, "null cannot be cast to non-null type com.google.android.material.button.MaterialButton");
        this.g = (MaterialButton) childAt2;
    }
}
