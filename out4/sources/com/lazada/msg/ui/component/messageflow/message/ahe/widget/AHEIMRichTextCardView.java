package com.lazada.msg.ui.component.messageflow.message.ahe.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/AHEIMRichTextCardView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "downgrade", "Lkotlin/l;", "setDowngrade", "(Z)V", "", AKPopConfig.TAK_ABILITY_SHOW_POP_MAX_HEIGHT, "setContentMaxHeight", "(I)V", "measureAll", "setMeasureAllChildren", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/RichTextMoreLayout;", "getRichTextMoreLayout", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/RichTextMoreLayout;", "richTextMoreLayout", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/RichImageMoreLayout;", "getRichImageMoreLayout", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/RichImageMoreLayout;", "richImageMoreLayout", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AHEIMRichTextCardView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RichTextMoreLayout a;

    @NotNull
    public final RichImageMoreLayout b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AHEIMRichTextCardView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        int i = 14;
        DefaultConstructorMarker defaultConstructorMarker = null;
        AttributeSet attributeSet = null;
        int i2 = 0;
        int i3 = 0;
        RichTextMoreLayout richTextMoreLayout = new RichTextMoreLayout(context, attributeSet, i2, i3, i, defaultConstructorMarker);
        this.a = richTextMoreLayout;
        RichImageMoreLayout richImageMoreLayout = new RichImageMoreLayout(context, attributeSet, i2, i3, i, defaultConstructorMarker);
        this.b = richImageMoreLayout;
        addView(richTextMoreLayout, new FrameLayout.LayoutParams(-1, -2));
        richImageMoreLayout.setVisibility(8);
        addView(richImageMoreLayout, new FrameLayout.LayoutParams(-1, -2));
        super.setMeasureAllChildren(false);
    }

    @NotNull
    public final RichImageMoreLayout getRichImageMoreLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504490328") ? (RichImageMoreLayout) iSurgeon.surgeon$dispatch("-504490328", new Object[]{this}) : this.b;
    }

    @NotNull
    public final RichTextMoreLayout getRichTextMoreLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1346390548") ? (RichTextMoreLayout) iSurgeon.surgeon$dispatch("-1346390548", new Object[]{this}) : this.a;
    }

    public final void setContentMaxHeight(int maxHeight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598589237")) {
            iSurgeon.surgeon$dispatch("1598589237", new Object[]{this, Integer.valueOf(maxHeight)});
        } else {
            this.a.setContentMaxHeight(maxHeight);
            this.b.setContentMaxHeight(maxHeight);
        }
    }

    public final void setDowngrade(boolean downgrade) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091530049")) {
            iSurgeon.surgeon$dispatch("-2091530049", new Object[]{this, Boolean.valueOf(downgrade)});
            return;
        }
        if (this.c == downgrade) {
            return;
        }
        this.c = downgrade;
        RichImageMoreLayout richImageMoreLayout = this.b;
        RichTextMoreLayout richTextMoreLayout = this.a;
        if (downgrade) {
            richTextMoreLayout.setVisibility(8);
            richTextMoreLayout.getHtmlTextView().setHtmlText(null);
            richImageMoreLayout.setVisibility(0);
        } else {
            richTextMoreLayout.setVisibility(0);
            richImageMoreLayout.setVisibility(8);
            richImageMoreLayout.getHtmlImageView().setImageDrawable((Drawable) null);
        }
    }

    @Override // android.widget.FrameLayout
    public void setMeasureAllChildren(boolean measureAll) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683487510")) {
            iSurgeon.surgeon$dispatch("1683487510", new Object[]{this, Boolean.valueOf(measureAll)});
        } else {
            super.setMeasureAllChildren(false);
        }
    }
}
