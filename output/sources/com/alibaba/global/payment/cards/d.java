package com.alibaba.global.payment.cards;

import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;
import com.taobao.orange.OrangeConfig;
import d61.f;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f.a {
    public static Map a(String str, String str2) {
        return h0.b(new Pair(str, str2));
    }

    public static boolean c(String str, String str2, String str3) {
        return str3.equalsIgnoreCase(OrangeConfig.getInstance().getConfig(str, str2, str3));
    }

    @Override // d61.f.a
    public Object run(f.b bVar) {
        return InitUserGrowthLifeCycleListener.b.b((f.e) bVar);
    }
}
