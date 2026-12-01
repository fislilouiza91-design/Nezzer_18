package zq0;

import android.content.ContextWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i extends ContextWrapper implements ue.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ue.a
    @NotNull
    public final String getSubareaName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "644416765") ? (String) iSurgeon.surgeon$dispatch("644416765", new Object[]{this}) : "scene_home_page_launch";
    }
}
