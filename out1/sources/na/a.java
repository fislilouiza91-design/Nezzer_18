package na;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.aliexpress.android.search.core.plugin.AESearchBarPlugin;
import com.alibaba.aliexpress.android.search.core.plugin.AEWVSearchFeedback;
import com.alibaba.aliexpress.android.search.core.refine.FilterPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14878a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f14879b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065797263")) {
            iSurgeon.surgeon$dispatch("-1065797263", new Object[]{this});
        } else {
            if (f14879b) {
                return;
            }
            f14879b = true;
            WVPluginManager.registerPlugin("AEWVSearchFeedback", (Class<? extends WVApiPlugin>) AEWVSearchFeedback.class, true);
            WVPluginManager.registerPlugin("AESearchFilter", (Class<? extends WVApiPlugin>) FilterPlugin.class);
            WVPluginManager.registerPlugin("AEWVSearchBar", (Class<? extends WVApiPlugin>) AESearchBarPlugin.class);
        }
    }
}
