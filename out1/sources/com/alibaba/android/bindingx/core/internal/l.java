package com.alibaba.android.bindingx.core.internal;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f9089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, Object> f9092f;

    public l() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            String str = lVar.f9087a;
            String str2 = this.f9087a;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            m mVar = lVar.f9089c;
            m mVar2 = this.f9089c;
            if (mVar2 == null ? mVar != null : !mVar2.equals(mVar)) {
                return false;
            }
            String str3 = lVar.f9090d;
            String str4 = this.f9090d;
            if (str4 == null ? str3 != null : !str4.equals(str3)) {
                return false;
            }
            String str5 = lVar.f9091e;
            String str6 = this.f9091e;
            if (str6 == null ? str5 != null : !str6.equals(str5)) {
                return false;
            }
            Map<String, Object> map = lVar.f9092f;
            Map<String, Object> map2 = this.f9092f;
            if (map2 != null) {
                return map2.equals(map);
            }
            if (map == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f9087a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        m mVar = this.f9089c;
        int iHashCode2 = (iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31;
        String str2 = this.f9090d;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9091e;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Map<String, Object> map = this.f9092f;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }
}
