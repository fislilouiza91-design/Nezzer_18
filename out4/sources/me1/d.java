package me1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$1;
import hd1.m;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final m a;

    public d(@NotNull m mVar) {
        super(mVar.a());
        this.a = mVar;
    }

    public static void S(OpenSetAddressFragment$adapter$1 openSetAddressFragment$adapter$1, a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136509231")) {
            iSurgeon.surgeon$dispatch("-1136509231", new Object[]{openSetAddressFragment$adapter$1, aVar, view});
        } else {
            i.f(openSetAddressFragment$adapter$1, "$onAddressSelect");
            openSetAddressFragment$adapter$1.invoke(aVar);
        }
    }

    public final void T(@NotNull e eVar, @NotNull OpenSetAddressFragment$adapter$1 openSetAddressFragment$adapter$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799984802")) {
            iSurgeon.surgeon$dispatch("-1799984802", new Object[]{this, eVar, openSetAddressFragment$adapter$1});
            return;
        }
        i.f(eVar, "data");
        i.f(openSetAddressFragment$adapter$1, "onAddressSelect");
        a aVar = eVar instanceof a ? (a) eVar : null;
        if (aVar == null) {
            return;
        }
        m mVar = this.a;
        mVar.d.setText(aVar.d());
        mVar.c.setText(aVar.c());
        mVar.b.select(aVar.f() ? 2 : 1);
        mVar.a().setOnClickListener(new com.aliexpress.android.aesearch.srp.module.appbar.smartnav.a(openSetAddressFragment$adapter$1, aVar, 2));
    }
}
