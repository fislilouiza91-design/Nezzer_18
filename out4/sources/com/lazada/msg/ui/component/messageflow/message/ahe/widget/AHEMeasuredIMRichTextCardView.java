package com.lazada.msg.ui.component.messageflow.message.ahe.widget;

import android.content.Context;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/AHEMeasuredIMRichTextCardView;", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/AHEIMRichTextCardView;", "Landroid/content/Context;", "context", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "widgetNode", "<init>", "(Landroid/content/Context;Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", "", "suppress", "suppressLayout", "(Z)V", "requestLayout", "()V", "isLayoutRequested", "()Z", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AHEMeasuredIMRichTextCardView extends AHEIMRichTextCardView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean d;

    @NotNull
    public final AHEWidgetNode e;
    public final boolean f;
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEMeasuredIMRichTextCardView(@NotNull Context context, @NotNull AHEWidgetNode aHEWidgetNode) {
        super(context);
        i.f(context, "context");
        i.f(aHEWidgetNode, "widgetNode");
        this.e = aHEWidgetNode;
        this.f = true;
        getRichTextMoreLayout().setForMeasure(true);
        getRichImageMoreLayout().setForMeasure(true);
    }

    @Override // android.view.View, android.view.ViewParent
    public boolean isLayoutRequested() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169185582")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-169185582", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023723991")) {
            iSurgeon.surgeon$dispatch("-2023723991", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        this.g = true;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.g = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513540561")) {
            iSurgeon.surgeon$dispatch("-513540561", new Object[]{this});
            return;
        }
        if (!this.f || this.d) {
            return;
        }
        super.requestLayout();
        if (this.g) {
            return;
        }
        this.e.requestLayout();
    }

    @Override // android.view.ViewGroup
    public void suppressLayout(boolean suppress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070176241")) {
            iSurgeon.surgeon$dispatch("1070176241", new Object[]{this, Boolean.valueOf(suppress)});
        } else {
            super.suppressLayout(suppress);
            this.d = suppress;
        }
    }
}
