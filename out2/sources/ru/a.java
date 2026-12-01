package ru;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.global.payment.ui.widgets.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnGridAdapter;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final FelinFooterView a;

    public a(@NotNull View view) {
        super(view);
        this.a = view.findViewById(2131364921);
    }

    public static void S(AddOnGridAdapter.AnonymousClass1 anonymousClass1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927003740")) {
            iSurgeon.surgeon$dispatch("-927003740", new Object[]{anonymousClass1, view});
        } else {
            anonymousClass1.invoke();
        }
    }

    public final void T(@NotNull AddOnGridAdapter.a aVar, @NotNull AddOnGridAdapter.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200310199")) {
            iSurgeon.surgeon$dispatch("200310199", new Object[]{this, aVar, anonymousClass1});
            return;
        }
        i.f(aVar, INoCaptchaComponent.status);
        boolean z = aVar instanceof AddOnGridAdapter.a.c;
        FelinFooterView felinFooterView = this.a;
        if (z) {
            felinFooterView.setVisibility(0);
            felinFooterView.setStatus(3);
        } else if (aVar instanceof AddOnGridAdapter.a.C0032a) {
            felinFooterView.setVisibility(0);
            felinFooterView.setStatus(4);
            felinFooterView.setRefreshClickListener(new n(anonymousClass1, 2));
        } else if (aVar instanceof AddOnGridAdapter.a.b) {
            felinFooterView.setVisibility(4);
            felinFooterView.setStatus(0);
        }
    }
}
