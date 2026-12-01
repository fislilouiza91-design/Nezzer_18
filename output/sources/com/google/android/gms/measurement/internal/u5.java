package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.EnumMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u5 f44546c = new u5(null, null, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f44547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44548b;

    public u5(Boolean bool, Boolean bool2, int i12) {
        EnumMap enumMap = new EnumMap(zzha.class);
        this.f44547a = enumMap;
        enumMap.put(zzha.AD_STORAGE, bool);
        enumMap.put(zzha.ANALYTICS_STORAGE, bool2);
        this.f44548b = i12;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public static u5 a(int i12, Bundle bundle) {
        Boolean bool;
        if (bundle == null) {
            return new u5(null, null, i12);
        }
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            String string = bundle.getString(zzhaVar.zzd);
            if (string == null) {
                bool = null;
            } else if (string.equals("granted")) {
                bool = Boolean.TRUE;
            } else if (string.equals("denied")) {
                bool = Boolean.FALSE;
            } else {
                bool = null;
            }
            enumMap.put(zzhaVar, bool);
        }
        return new u5(enumMap, i12);
    }

    public static u5 b(int i12, String str) {
        EnumMap enumMap = new EnumMap(zzha.class);
        if (str != null) {
            int i13 = 0;
            while (true) {
                zzha[] zzhaVarArr = zzha.zzc;
                int length = zzhaVarArr.length;
                if (i13 >= 2) {
                    break;
                }
                zzha zzhaVar = zzhaVarArr[i13];
                int i14 = i13 + 2;
                if (i14 < str.length()) {
                    char cCharAt = str.charAt(i14);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(zzhaVar, bool);
                }
                i13++;
            }
        }
        return new u5(enumMap, i12);
    }

    public final u5 c(u5 u5Var) {
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            Boolean boolValueOf = (Boolean) this.f44547a.get(zzhaVar);
            Boolean bool = (Boolean) u5Var.f44547a.get(zzhaVar);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(zzhaVar, boolValueOf);
        }
        return new u5(enumMap, 100);
    }

    public final u5 d(u5 u5Var) {
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            Boolean bool = (Boolean) this.f44547a.get(zzhaVar);
            if (bool == null) {
                bool = (Boolean) u5Var.f44547a.get(zzhaVar);
            }
            enumMap.put(zzhaVar, bool);
        }
        return new u5(enumMap, this.f44548b);
    }

    public final String e() {
        StringBuilder sb2 = new StringBuilder("G1");
        zzha[] zzhaVarArr = zzha.zzc;
        int length = zzhaVarArr.length;
        for (int i12 = 0; i12 < 2; i12++) {
            Boolean bool = (Boolean) this.f44547a.get(zzhaVarArr[i12]);
            sb2.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        char c12;
        if (obj instanceof u5) {
            u5 u5Var = (u5) obj;
            zzha[] zzhaVarArrValues = zzha.values();
            int length = zzhaVarArrValues.length;
            int i12 = 0;
            while (true) {
                char c13 = 1;
                if (i12 < length) {
                    zzha zzhaVar = zzhaVarArrValues[i12];
                    Boolean bool = (Boolean) this.f44547a.get(zzhaVar);
                    if (bool == null) {
                        c12 = 0;
                    } else {
                        c12 = bool.booleanValue() ? (char) 1 : (char) 2;
                    }
                    Boolean bool2 = (Boolean) u5Var.f44547a.get(zzhaVar);
                    if (bool2 == null) {
                        c13 = 0;
                    } else if (!bool2.booleanValue()) {
                        c13 = 2;
                    }
                    if (c12 != c13) {
                        break;
                    }
                    i12++;
                } else if (this.f44548b == u5Var.f44548b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f(zzha zzhaVar) {
        Boolean bool = (Boolean) this.f44547a.get(zzhaVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean g(u5 u5Var, zzha... zzhaVarArr) {
        for (zzha zzhaVar : zzhaVarArr) {
            Boolean bool = (Boolean) this.f44547a.get(zzhaVar);
            Boolean bool2 = (Boolean) u5Var.f44547a.get(zzhaVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i12 = this.f44548b * 17;
        for (Boolean bool : this.f44547a.values()) {
            i12 = (i12 * 31) + (bool == null ? 0 : bool.booleanValue() ? 1 : 2);
        }
        return i12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("settings: source=");
        sb2.append(this.f44548b);
        for (zzha zzhaVar : zzha.values()) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(zzhaVar.name());
            sb2.append("=");
            Boolean bool = (Boolean) this.f44547a.get(zzhaVar);
            if (bool == null) {
                sb2.append("uninitialized");
            } else {
                sb2.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb2.toString();
    }

    public u5(EnumMap enumMap, int i12) {
        EnumMap enumMap2 = new EnumMap(zzha.class);
        this.f44547a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f44548b = i12;
    }
}
