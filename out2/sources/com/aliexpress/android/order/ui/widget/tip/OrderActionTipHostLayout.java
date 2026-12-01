package com.aliexpress.android.order.ui.widget.tip;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipHostLayout;", "Landroid/widget/LinearLayout;", "Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipScheduler$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipScheduler$a;", "tip", "Lkotlin/l;", "setPendingTip", "(Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipScheduler$a;)V", "pendingTip", "()Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipScheduler$a;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderActionTipHostLayout extends LinearLayout implements OrderActionTipScheduler.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public OrderActionTipScheduler.a a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderActionTipHostLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    @Override // com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler.b
    @Nullable
    public OrderActionTipScheduler.a pendingTip() {
        String text;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-991379745")) {
            return (OrderActionTipScheduler.a) iSurgeon.surgeon$dispatch("-991379745", new Object[]{this});
        }
        OrderActionTipScheduler.a aVar = this.a;
        if (aVar == null || (text = aVar.c().getText()) == null || text.length() == 0) {
            return null;
        }
        return aVar;
    }

    public final void setPendingTip(@Nullable OrderActionTipScheduler.a tip) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042596625")) {
            iSurgeon.surgeon$dispatch("-1042596625", new Object[]{this, tip});
        } else {
            this.a = tip;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderActionTipHostLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ OrderActionTipHostLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrderActionTipHostLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
    }
}
