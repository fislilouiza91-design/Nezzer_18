package d90;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.g;
import com.aliexpress.module.addon.anc.biz.components.checkout.ANCCheckoutVH;
import com.aliexpress.module.view.widgets.remindview.MsgRemindViewImpl;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void A(b bVar, e.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421025837")) {
            iSurgeon.surgeon$dispatch("-1421025837", new Object[]{bVar, aVar, view});
            return;
        }
        i.f(bVar, "this$0");
        e.b bVarH = bVar.h();
        if (bVarH != null) {
            bVarH.a(1, aVar);
        }
        bVar.c();
    }

    public static void B(b bVar, e.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2016647149")) {
            iSurgeon.surgeon$dispatch("-2016647149", new Object[]{bVar, aVar, view});
            return;
        }
        i.f(bVar, "this$0");
        e.b bVarH = bVar.h();
        if (bVarH != null) {
            bVarH.a(0, aVar);
        }
        bVar.c();
    }

    @Override // d90.e
    @NotNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final b t(@NotNull List<e.a> list, @Nullable e.b bVar) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007260184")) {
            return (b) iSurgeon.surgeon$dispatch("-1007260184", new Object[]{this, list, bVar});
        }
        i.f(list, "items");
        u(list);
        v(bVar);
        View viewInflate = LayoutInflater.from(d()).inflate(2131559497, f());
        final e.a aVar = (e.a) y.J(0, g());
        if (aVar != null) {
            TextView textView = (TextView) viewInflate.findViewById(2131362594);
            textView.setText(aVar.a());
            if (aVar.c()) {
                textView.setBackground(d().getDrawable(l()));
                D(textView, m());
            } else {
                textView.setBackground(d().getDrawable(j()));
                D(textView, k());
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: d90.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            b.B((b) this, (e.a) aVar, view);
                            break;
                        case 1:
                            ANCCheckoutVH.VH.T((ANCCheckoutVH) this, (ANCCheckoutVH.VH) aVar, view);
                            break;
                        default:
                            MsgRemindViewImpl.b((MsgRemindViewImpl) this, (Context) aVar, view);
                            break;
                    }
                }
            });
        }
        e.a aVar2 = (e.a) y.J(1, g());
        if (aVar2 != null) {
            TextView textView2 = (TextView) viewInflate.findViewById(2131362895);
            textView2.setText(aVar2.a());
            if (aVar2.b()) {
                textView2.setBackground(d().getDrawable(j()));
                D(textView2, k());
            } else {
                textView2.setBackground(d().getDrawable(l()));
                D(textView2, m());
            }
            textView2.setOnClickListener(new g(this, aVar2, 3));
        }
        return this;
    }

    public final void D(TextView textView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388843737")) {
            iSurgeon.surgeon$dispatch("388843737", new Object[]{this, textView, Integer.valueOf(i)});
        } else if (Build.VERSION.SDK_INT >= 23) {
            n.b(textView, i);
        } else {
            textView.setTextAppearance(d(), i);
        }
    }
}
