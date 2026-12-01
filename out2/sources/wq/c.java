package wq;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.embedview.search.AEAdcSearchbarProxy;
import com.aliexpress.adc.module.embedview.videoview.AEAdcMediaPlayer;
import com.aliexpress.adc.module.embedview.videoview.AEVideoPlayerView;
import com.aliexpress.component.astudio.AEAStudioBannerView;
import com.aliexpress.component.astudio.AStudioBannerPlugin;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596416202")) {
            iSurgeon.surgeon$dispatch("-596416202", new Object[]{this});
            return;
        }
        try {
            a.b();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286331946")) {
            iSurgeon.surgeon$dispatch("-1286331946", new Object[]{this});
            return;
        }
        android.taobao.windvane.embed.b.a(AEAdcSearchbarProxy.class, "AESearchBar");
        if (!UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled()) {
            System.err.println("ugc_aab, adc module didn't register video and a_studio embed component");
            return;
        }
        gp.a.a.c();
        android.taobao.windvane.embed.b.a(AEVideoPlayerView.class, "AEPhaMediaPlayer");
        android.taobao.windvane.embed.b.a(AEAdcMediaPlayer.class, "AEAdcMediaPlayer");
        android.taobao.windvane.embed.b.a(AEAStudioBannerView.class, "AEAStudioBannerView");
        WVPluginManager.registerPlugin("AStudioBannerPlugin", AStudioBannerPlugin.class);
    }
}
