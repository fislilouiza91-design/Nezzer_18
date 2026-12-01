package zq0;

import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j extends ContextThemeWrapper implements ue.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull ContextWrapper context) {
        super(context, 2131951706);
        kotlin.jvm.internal.i.f(context, "context");
    }

    @Override // ue.a
    @NotNull
    public final String getSubareaName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1373599705") ? (String) iSurgeon.surgeon$dispatch("-1373599705", new Object[]{this}) : "scene_home_page_launch";
    }
}
