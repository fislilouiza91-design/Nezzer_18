package su;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.CartPageFragment$showSimpleCartView$view$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements RecyclerView.OnChildAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CartPageFragment$showSimpleCartView$view$1 a;
    public final /* synthetic */ RecyclerView b;

    public c(CartPageFragment$showSimpleCartView$view$1 cartPageFragment$showSimpleCartView$view$1, RecyclerView recyclerView) {
        this.a = cartPageFragment$showSimpleCartView$view$1;
        this.b = recyclerView;
    }

    public final void onChildViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378828612")) {
            iSurgeon.surgeon$dispatch("-378828612", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        invoke();
        this.b.removeOnChildAttachStateChangeListener(this);
    }

    public final void onChildViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141427769")) {
            iSurgeon.surgeon$dispatch("1141427769", new Object[]{this, view});
        } else {
            i.f(view, "view");
        }
    }
}
