package hd1;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f54717a;

    public g(@NonNull LinearLayout linearLayout) {
        this.f54717a = linearLayout;
    }

    @NonNull
    public static g a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911780967")) {
            return (g) iSurgeon.surgeon$dispatch("-911780967", new Object[]{view});
        }
        if (view != null) {
            return new g((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }
}
