package com.alibaba.android.bindingx.core.internal;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f11196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, Object> f11199f;

    public l() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            String str = lVar.f11194a;
            String str2 = this.f11194a;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            m mVar = lVar.f11196c;
            m mVar2 = this.f11196c;
            if (mVar2 == null ? mVar != null : !mVar2.equals(mVar)) {
                return false;
            }
            String str3 = lVar.f11197d;
            String str4 = this.f11197d;
            if (str4 == null ? str3 != null : !str4.equals(str3)) {
                return false;
            }
            String str5 = lVar.f11198e;
            String str6 = this.f11198e;
            if (str6 == null ? str5 != null : !str6.equals(str5)) {
                return false;
            }
            Map<String, Object> map = lVar.f11199f;
            Map<String, Object> map2 = this.f11199f;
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
        String str = this.f11194a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        m mVar = this.f11196c;
        int iHashCode2 = (iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31;
        String str2 = this.f11197d;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f11198e;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Map<String, Object> map = this.f11199f;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }
}
