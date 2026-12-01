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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f48193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f48194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f48195c;

    public b0(String str, HashMap map, boolean z12) {
        this.f48193a = z12;
        this.f48194b = str;
        this.f48195c = map;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    @Override // com.taobao.message.kit.network.IResultListener
    public final void onResult(int i12, Map<String, Object> map) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771364282")) {
            iSurgeon.surgeon$dispatch("-1771364282", new Object[]{this, Integer.valueOf(i12), map});
            return;
        }
        HashMap map2 = this.f48195c;
        if (200 == i12) {
            if (this.f48193a) {
                Toast.makeText(Env.getApplication(), this.f48194b, 1).show();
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
