package yw0;

import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f74956a = new c();

    public final void a(@NotNull TextView view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891135590")) {
            iSurgeon.surgeon$dispatch("1891135590", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        if (com.aliexpress.service.utils.a.p(view.getContext())) {
            view.setText(view.getContext().getString(2131888415));
        } else {
            view.setText(view.getContext().getString(2131888419));
        }
    }
}
