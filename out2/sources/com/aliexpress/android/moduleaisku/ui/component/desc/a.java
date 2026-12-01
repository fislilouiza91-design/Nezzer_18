package com.aliexpress.android.moduleaisku.ui.component.desc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements wc0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuDescMediaCreator.AISkuAncDescMediaV2ViewHolder a;

    public a(AEVideoPlayerView aEVideoPlayerView, AISkuDescMediaCreator.AISkuAncDescMediaV2ViewHolder aISkuAncDescMediaV2ViewHolder) {
        this.a = aISkuAncDescMediaV2ViewHolder;
    }

    @Override // wc0.a
    public final void a(@NotNull String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906058633")) {
            iSurgeon.surgeon$dispatch("-906058633", new Object[]{this, str, map});
            return;
        }
        i.f(map, "params");
        map.put("container", "descMedia");
        this.a.d.b(str, map);
    }
}
