package com.huawei.agconnect.core.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements rl1.f.a {
    @Override // rl1.f.a
    public final String a(rl1.e eVar) {
        String str;
        if (eVar.a().equals(rl1.b.f67529c)) {
            str = "/service/analytics/collector_url_cn";
        } else if (eVar.a().equals(rl1.b.f67531e)) {
            str = "/service/analytics/collector_url_ru";
        } else if (eVar.a().equals(rl1.b.f67530d)) {
            str = "/service/analytics/collector_url_de";
        } else {
            if (!eVar.a().equals(rl1.b.f67532f)) {
                return null;
            }
            str = "/service/analytics/collector_url_sg";
        }
        return eVar.getString(str);
    }
}
