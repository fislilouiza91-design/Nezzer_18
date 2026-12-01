package aa0;

import android.app.Activity;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.polymer.suggestion.ScreenshotSuggestionViewContainer;
import com.aliexpress.service.nav.Nav;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j0 implements ScreenshotSuggestionViewContainer.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ScreenshotSuggestionViewContainer a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Activity e;

    public j0(ScreenshotSuggestionViewContainer screenshotSuggestionViewContainer, Uri uri, String str, String str2, Activity activity) {
        this.a = screenshotSuggestionViewContainer;
        this.b = uri;
        this.c = str;
        this.d = str2;
        this.e = activity;
    }

    @Override // com.aliexpress.app.optimize.startup.polymer.suggestion.ScreenshotSuggestionViewContainer.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512027575")) {
            iSurgeon.surgeon$dispatch("1512027575", new Object[]{this});
            return;
        }
        k0 k0Var = k0.a;
        k0.b(this.a);
        k0Var.f(this.b, this.c);
    }

    @Override // com.aliexpress.app.optimize.startup.polymer.suggestion.ScreenshotSuggestionViewContainer.c
    public final void b() {
        String str = "https://m.aliexpress.com/feedback/native.html?autoSubmit=yes&from=screenshot&page=";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709045722")) {
            iSurgeon.surgeon$dispatch("-709045722", new Object[]{this});
            return;
        }
        k0 k0Var = k0.a;
        k0.b(this.a);
        try {
            str = "https://m.aliexpress.com/feedback/native.html?autoSubmit=yes&from=screenshot&page=" + URLEncoder.encode(this.d, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        Nav.d(this.e).z(str);
        ke.i.D("AEScreenshotPage", "ae_detect_user_screenshot_click_suggestion");
        com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotSuggestionPanel", "onClick suggestion, " + str, new Object[0]);
    }
}
