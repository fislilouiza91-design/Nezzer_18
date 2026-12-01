package a9;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule;
import com.aliexpress.module.addon.anc.biz.ui.SearchActivity;
import com.aliexpress.module.coinsdk.service.account.CoinGrantCallback;
import com.aliexpress.module.coinsdk.service.account.CoinGrantResult;
import com.aliexpress.service.nav.Nav;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements CoinGrantCallback, g0, yu1.g {
    public static void a(Context context, Bundle bundle, String str) {
        Nav.d(context).C(bundle).z(str);
    }

    public static boolean b(String str, String str2, String str3, String str4) {
        return kotlin.jvm.internal.i.a(OrangeConfig.getInstance().getConfig(str, str2, str3), str4);
    }

    @Override // yu1.g
    public void accept(Object obj) {
        lq0.a.p1((Throwable) obj);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return SearchActivity.n(view, windowInsetsCompat);
    }

    @Override // com.aliexpress.module.coinsdk.service.account.CoinGrantCallback
    public void onComplete(CoinGrantResult coinGrantResult) {
        SearchBarModule.p(coinGrantResult);
    }
}
