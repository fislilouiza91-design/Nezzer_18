package com.huawei.agconnect.core.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements rl1.f.a {
    @Override // rl1.f.a
    public final String a(rl1.e eVar) {
        String str;
        if (eVar.a().equals(rl1.b.f67529c)) {
            str = "/agcgw_all/CN";
        } else if (eVar.a().equals(rl1.b.f67531e)) {
            str = "/agcgw_all/RU";
        } else if (eVar.a().equals(rl1.b.f67530d)) {
            str = "/agcgw_all/DE";
        } else {
            if (!eVar.a().equals(rl1.b.f67532f)) {
                return null;
            }
            str = "/agcgw_all/SG";
        }
        return eVar.getString(str);
    }
}
