package k41;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.redpackage.ImRedPackageEntryView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements DialogInterface.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImRedPackageEntryView f57533a;

    public b(ImRedPackageEntryView imRedPackageEntryView) {
        this.f57533a = imRedPackageEntryView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520025951")) {
            iSurgeon.surgeon$dispatch("-520025951", new Object[]{this, dialogInterface});
        } else {
            this.f57533a.setVisibility(0);
        }
    }
}
