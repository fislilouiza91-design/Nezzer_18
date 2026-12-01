package com.huawei.agconnect.core.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements rl1.f.a {
    @Override // rl1.f.a
    public final String a(rl1.e eVar) {
        String str;
        if (eVar.a().equals(rl1.b.c)) {
            str = "/agcgw_all/CN_back";
        } else if (eVar.a().equals(rl1.b.e)) {
            str = "/agcgw_all/RU_back";
        } else if (eVar.a().equals(rl1.b.d)) {
            str = "/agcgw_all/DE_back";
        } else {
            if (!eVar.a().equals(rl1.b.f)) {
                return null;
            }
            str = "/agcgw_all/SG_back";
        }
        return eVar.getString(str);
    }
}
