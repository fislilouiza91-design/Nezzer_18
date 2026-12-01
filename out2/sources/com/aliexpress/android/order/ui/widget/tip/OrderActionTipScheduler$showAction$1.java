package com.aliexpress.android.order.ui.widget.tip;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "anchor", "Landroid/view/View;", "xoff", InitSecurityBridge.BLANK_STRING, "yoff", "invoke", "(Landroid/view/View;II)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class OrderActionTipScheduler$showAction$1 extends Lambda implements q<View, Integer, Integer, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final OrderActionTipScheduler$showAction$1 INSTANCE = new OrderActionTipScheduler$showAction$1();

    public OrderActionTipScheduler$showAction$1() {
        super(3);
    }

    @NotNull
    public final Boolean invoke(@NotNull View view, int i, int i2) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048975820")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1048975820", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        i.f(view, "anchor");
        try {
            PopupWindow popupWindow = OrderActionTipScheduler.d;
            if (popupWindow != null) {
                popupWindow.showAsDropDown(view, i, i2, 51);
                lVar = l.a;
            } else {
                lVar = null;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return Boolean.valueOf(Result.isSuccess-impl(obj));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((View) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }
}
