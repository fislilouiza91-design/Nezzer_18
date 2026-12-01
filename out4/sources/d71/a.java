package d71;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.webview.e;
import com.aliexpress.sky.user.util.c0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.uc.webview.export.WebView;
import dm.j;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778724231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1778724231", new Object[]{this, webView, str})).booleanValue();
        }
        HashMap map = new HashMap();
        map.put("url", str);
        c0.e("SkyToOtherApp", "ToOtherAppWebViewClient", map);
        if (str.startsWith("intent://")) {
            c0.e("SkyToOtherApp", "ToOtherAppStartsWithIntent", map);
            try {
                Intent uri = Intent.parseUri(str, 1);
                String str2 = uri.getPackage();
                if (str2 != null) {
                    if (webView.getContext().getPackageManager().getLaunchIntentForPackage(str2) != null) {
                        webView.getContext().startActivity(uri);
                        return true;
                    }
                    Toast.makeText((Context) com.aidc.immortal.a.a, 2131890946, 1).show();
                }
                return true;
            } catch (Exception e) {
                e.getMessage();
                j.a("SkyToOtherAppWebViewClient_shouldOverrideUrlLoading", e);
            }
        } else if (str.startsWith("market://")) {
            c0.e("SkyToOtherApp", "ToOtherAppStartsWithMarket", map);
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(Uri.parse(str));
            webView.getContext().startActivity(intent);
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
