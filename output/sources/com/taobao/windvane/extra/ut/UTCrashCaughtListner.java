package com.taobao.windvane.extra.ut;

import android.text.TextUtils;
import c1.n;
import c1.p;
import com.alibaba.motu.crashreporter.IUTCrashCaughtListener;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import z0.a;
import z0.b;
import z0.c;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTCrashCaughtListner implements IUTCrashCaughtListener {
    public static String wv_currentStatus = "0";
    private LinkedList mUrlList = null;
    private String wv_currentUrl = "";

    public class PageStartWVEventListener implements b {
        public PageStartWVEventListener() {
        }

        @Override // z0.b
        public c onEvent(int i12, a aVar, Object... objArr) {
            String str;
            if (i12 != 1001) {
                switch (i12) {
                    case 3001:
                    case CartEventConstants.ShopCart.CART_DATA_REFRESH_EVENT_ID /* 3003 */:
                        UTCrashCaughtListner.wv_currentStatus = "1";
                        break;
                    case 3002:
                        UTCrashCaughtListner.wv_currentStatus = "0";
                        break;
                }
                return null;
            }
            if (aVar != null && (str = aVar.f75007b) != null) {
                if (UTCrashCaughtListner.this.mUrlList != null) {
                    if (UTCrashCaughtListner.this.mUrlList.size() > 9) {
                        UTCrashCaughtListner.this.mUrlList.removeFirst();
                    }
                    UTCrashCaughtListner.this.mUrlList.addLast(str);
                }
                UTCrashCaughtListner.this.wv_currentUrl = str;
                n.i();
            }
            UTCrashCaughtListner.wv_currentStatus = "2";
            return null;
        }
    }

    public UTCrashCaughtListner() {
        init();
    }

    private void init() {
        this.mUrlList = new LinkedList();
        d.c().a(new PageStartWVEventListener());
    }

    @Override // com.alibaba.motu.crashreporter.IUTCrashCaughtListener
    public Map<String, Object> onCrashCaught(Thread thread, Throwable th2) {
        int size = this.mUrlList.size();
        if (this.mUrlList == null || size < 1) {
            return null;
        }
        for (int i12 = 3; i12 < size; i12++) {
            String str = (String) this.mUrlList.get(i12);
            if (!TextUtils.isEmpty(str)) {
                this.mUrlList.set(i12, p.c(str));
            }
        }
        HashMap map = new HashMap();
        map.put("crash_url_list", this.mUrlList.toString());
        map.put("wv_currentUrl", this.wv_currentUrl);
        map.put("wv_currentStatus", wv_currentStatus);
        return map;
    }
}
