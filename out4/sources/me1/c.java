package me1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.ui.widgets.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$2;
import com.aliexpress.w.library.widget.CountrySelectView;
import hd1.n;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final n a;

    public c(@NotNull n nVar) {
        super(nVar.a());
        this.a = nVar;
    }

    public static void S(OpenSetAddressFragment$adapter$2 openSetAddressFragment$adapter$2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683020149")) {
            iSurgeon.surgeon$dispatch("1683020149", new Object[]{openSetAddressFragment$adapter$2, view});
        } else {
            i.f(openSetAddressFragment$adapter$2, "$onAddAddressClick");
            openSetAddressFragment$adapter$2.invoke();
        }
    }

    public final void T(@NotNull e eVar, @NotNull OpenSetAddressFragment$adapter$2 openSetAddressFragment$adapter$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158729186")) {
            iSurgeon.surgeon$dispatch("-158729186", new Object[]{this, eVar, openSetAddressFragment$adapter$2});
            return;
        }
        i.f(eVar, "data");
        i.f(openSetAddressFragment$adapter$2, "onAddAddressClick");
        f fVar = eVar instanceof f ? (f) eVar : null;
        if (fVar == null) {
            return;
        }
        n nVar = this.a;
        nVar.d.setText(fVar.f());
        nVar.e.setText(fVar.e());
        CountrySelectView countrySelectView = nVar.b;
        countrySelectView.setData(fVar.d(), ((f) eVar).c());
        countrySelectView.setEnable(false, true);
        nVar.c.setOnClickListener(new q(openSetAddressFragment$adapter$2, 7));
    }
}
