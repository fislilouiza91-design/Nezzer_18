package com.lazada.msg.ui.util;

import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.permission.UTUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ HashMap c;

    public b0(String str, HashMap map, boolean z) {
        this.a = z;
        this.b = str;
        this.c = map;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    public final void onResult(int i, Map<String, Object> map) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771364282")) {
            iSurgeon.surgeon$dispatch("-1771364282", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        HashMap map2 = this.c;
        if (200 == i) {
            if (this.a) {
                Toast.makeText(Env.getApplication(), this.b, 1).show();
            }
            str2 = "Page_IM_ChatDetail_Collect_Coupon_Success";
        } else {
            if (map != null) {
                str = (String) map.get("retMsg");
                if (TextUtils.isEmpty(str)) {
                    str = "";
                } else if (!TextUtils.isEmpty(str)) {
                    Toast.makeText(Env.getApplication(), str, 1).show();
                }
            } else {
                str = "";
            }
            if (map2 != null) {
                map2.put("errorInfo", str);
            }
            str2 = "Page_IM_ChatDetail_Collect_Coupon_Fail";
        }
        if (map2 != null) {
            UTUtils.customEventTrack("Page_IM_detail", str2, map2);
        }
    }
}
