package com.aliexpress.module.navigation.dispatchers;

import android.app.Activity;
import android.os.Bundle;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import androidx.credentials.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.j;
import com.aliexpress.module.navigation.ShortCutDispatcherActivity;
import com.aliexpress.module.navigation.annotation.InnerAndOuterSupport;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@InnerAndOuterSupport(path = kg0.a.PREFIX_WISHLIST)
public class AEDispatcherWishList extends com.aliexpress.module.navigation.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129004540")) {
            return ((Integer) iSurgeon.surgeon$dispatch("129004540", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.module.navigation.a
    public final void run(h hVar, Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095234060")) {
            iSurgeon.surgeon$dispatch("-1095234060", new Object[]{this, hVar, activity, str});
            return;
        }
        HashMap<String, String> mapC = j.c(str);
        String str2 = (mapC == null || mapC.get("from") == null) ? "AEDispatcher" : mapC.get("from");
        Bundle bundle = new Bundle();
        bundle.putInt("WISHLIST_ID", a());
        bundle.putBoolean("activity_navigation_no_drawer", false);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("from", str2);
        }
        e.c(activity, com.aliexpress.module.navigation.a.addSpmBundle(mapC, bundle), ShortCutDispatcherActivity.WISH_LIST_URL);
    }
}
