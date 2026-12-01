package com.aliexpress.adc.module.embedview.videoview;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/adc/module/embedview/videoview/AEAdcMediaPlayer;", "Lcom/aliexpress/adc/module/embedview/videoview/AEVideoPlayerView;", "()V", "getViewType", InitSecurityBridge.BLANK_STRING, "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEAdcMediaPlayer extends AEVideoPlayerView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.adc.module.embedview.videoview.AEVideoPlayerView
    @NotNull
    public String getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1168270691") ? (String) iSurgeon.surgeon$dispatch("1168270691", new Object[]{this}) : "AEAdcMediaPlayer";
    }
}
