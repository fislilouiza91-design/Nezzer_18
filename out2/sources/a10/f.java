package a10;

import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.loading.PageLoadingDialogFragment;
import com.aliexpress.android.aesearch.srp.module.loading.PageLoadingModule$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FragmentManager c;

    @NotNull
    public final kv1.a<PageLoadingDialogFragment> d;

    @NotNull
    public final String e;

    public f() {
        throw null;
    }

    public f(FragmentManager fragmentManager) {
        PageLoadingModule$1 pageLoadingModule$1 = new kv1.a<PageLoadingDialogFragment>() { // from class: com.aliexpress.android.aesearch.srp.module.loading.PageLoadingModule$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final PageLoadingDialogFragment m535invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "70153979") ? (PageLoadingDialogFragment) iSurgeon.surgeon$dispatch("70153979", new Object[]{this}) : PageLoadingDialogFragment.g.a();
            }
        };
        i.f(pageLoadingModule$1, "dialogFactory");
        this.c = fragmentManager;
        this.d = pageLoadingModule$1;
        this.e = "__page_loading__";
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-980521644") ? (String) iSurgeon.surgeon$dispatch("-980521644", new Object[]{this}) : this.e;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556739122")) {
            iSurgeon.surgeon$dispatch("556739122", new Object[]{this});
            return;
        }
        PageLoadingDialogFragment pageLoadingDialogFragmentB = this.c.B("page_loading_dialog");
        if (pageLoadingDialogFragmentB instanceof PageLoadingDialogFragment) {
            pageLoadingDialogFragmentB.dismissAllowingStateLoss();
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968372943")) {
            iSurgeon.surgeon$dispatch("-1968372943", new Object[]{this});
            return;
        }
        FragmentManager fragmentManager = this.c;
        if (fragmentManager.I) {
            return;
        }
        PageLoadingDialogFragment pageLoadingDialogFragmentB = fragmentManager.B("page_loading_dialog");
        if (pageLoadingDialogFragmentB instanceof PageLoadingDialogFragment) {
            pageLoadingDialogFragmentB.dismissAllowingStateLoss();
        }
        ((PageLoadingDialogFragment) this.d.invoke()).show(fragmentManager, "page_loading_dialog");
    }
}
