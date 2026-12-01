package com.alibaba.aliexpresshd.push;

import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o {
    public static void a(StringBuilder sb2, String str, String str2, kz1.a aVar) {
        sb2.append(str);
        sb2.append(str2);
        aVar.b(sb2.toString());
    }

    public static boolean b(String str, String str2, String str3) {
        return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig(str, str2, str3));
    }
}
