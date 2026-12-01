package ou;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.o;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void q(c cVar, f.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285285707")) {
            iSurgeon.surgeon$dispatch("-285285707", new Object[]{cVar, aVar, view});
            return;
        }
        i.f(cVar, "this$0");
        f.b bVarF = cVar.f();
        if (bVarF != null) {
            bVarF.a(1, aVar);
        }
        cVar.c();
    }

    public static void r(c cVar, f.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862887923")) {
            iSurgeon.surgeon$dispatch("1862887923", new Object[]{cVar, aVar, view});
            return;
        }
        i.f(cVar, "this$0");
        f.b bVarF = cVar.f();
        if (bVarF != null) {
            bVarF.a(0, aVar);
        }
        cVar.c();
    }

    @Override // ou.f
    public final f l(List list, f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1653170504")) {
            return (c) iSurgeon.surgeon$dispatch("1653170504", new Object[]{this, list, bVar});
        }
        i.f(list, "items");
        m(list);
        n(bVar);
        LayoutInflater.from(d()).inflate(2131559455, (ViewGroup) g().findViewById(2131364063));
        f.a aVar = (f.a) y.J(0, e());
        if (aVar != null) {
            TextView textView = (TextView) g().findViewById(2131362594);
            textView.setText(aVar.b());
            textView.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.a(this, aVar, 1));
        }
        f.a aVar2 = (f.a) y.J(1, e());
        if (aVar2 != null) {
            TextView textView2 = (TextView) g().findViewById(2131362895);
            textView2.setText(aVar2.b());
            textView2.setOnClickListener(new o(this, aVar2, 4));
        }
        return this;
    }

    @Override // ou.f
    @NotNull
    public final f o(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046167936")) {
            return (f) iSurgeon.surgeon$dispatch("-2046167936", new Object[]{this, str});
        }
        TextView textView = (TextView) g().findViewById(2131368062);
        if (textView != null) {
            textView.setGravity(17);
        }
        return super.o(str);
    }
}
