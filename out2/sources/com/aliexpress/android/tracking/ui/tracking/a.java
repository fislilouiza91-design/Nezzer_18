package com.aliexpress.android.tracking.ui.tracking;

import android.view.View;
import android.widget.TextView;
import com.alibaba.arch.Status;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import l90.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q90.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ANCContainerView a;

    @NotNull
    public final View b;

    @NotNull
    public final View c;

    @NotNull
    public final TextView d;

    @NotNull
    public final View e;

    @NotNull
    public final View f;

    public a(@NotNull View view) {
        Object objFindViewById = view.findViewById(2131362220);
        i.e(objFindViewById, "root.findViewById(R.id.anc_container_view)");
        this.a = (ANCContainerView) objFindViewById;
        View viewFindViewById = view.findViewById(2131363268);
        i.e(viewFindViewById, "root.findViewById(R.id.error_retry_btn)");
        this.b = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362807);
        i.e(viewFindViewById2, "root.findViewById(R.id.close)");
        this.c = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131366812);
        i.e(viewFindViewById3, "root.findViewById(R.id.title)");
        this.d = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363267);
        i.e(viewFindViewById4, "root.findViewById(R.id.error_page)");
        this.e = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131364913);
        i.e(viewFindViewById5, "root.findViewById(R.id.loading_bar)");
        this.f = viewFindViewById5;
        viewFindViewById4.setVisibility(8);
    }

    @NotNull
    public final ANCContainerView a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660098787") ? (ANCContainerView) iSurgeon.surgeon$dispatch("-660098787", new Object[]{this}) : this.a;
    }

    @NotNull
    public final View b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1048246768") ? (View) iSurgeon.surgeon$dispatch("1048246768", new Object[]{this}) : this.c;
    }

    @NotNull
    public final View c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1718660894") ? (View) iSurgeon.surgeon$dispatch("1718660894", new Object[]{this}) : this.b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(@Nullable Status status) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249646343")) {
            iSurgeon.surgeon$dispatch("-1249646343", new Object[]{this, status});
            return;
        }
        d dVarA = f.a.a(status);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1714095154")) {
            iSurgeon2.surgeon$dispatch("1714095154", new Object[]{this, dVarA});
            return;
        }
        Boolean boolA = dVarA.a();
        if (boolA != null) {
            this.e.setVisibility(boolA.booleanValue() ? 0 : 8);
        }
        Boolean boolB = dVarA.b();
        if (boolB != null) {
            this.f.setVisibility(boolB.booleanValue() ? 0 : 8);
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60212219")) {
            iSurgeon.surgeon$dispatch("-60212219", new Object[]{this, str});
        } else {
            if (str == null || str.length() == 0) {
                return;
            }
            this.d.setText(str);
        }
    }
}
