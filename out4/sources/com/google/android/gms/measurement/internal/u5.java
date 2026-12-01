package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.EnumMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u5 {
    public static final u5 c = new u5(null, null, 100);
    public final EnumMap a;
    public final int b;

    public u5(Boolean bool, Boolean bool2, int i) {
        EnumMap enumMap = new EnumMap(zzha.class);
        this.a = enumMap;
        enumMap.put(zzha.AD_STORAGE, bool);
        enumMap.put(zzha.ANALYTICS_STORAGE, bool2);
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public static u5 a(int i, Bundle bundle) {
        Boolean bool;
        if (bundle == null) {
            return new u5(null, null, i);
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
        return new u5(enumMap, i);
    }

    public static u5 b(int i, String str) {
        EnumMap enumMap = new EnumMap(zzha.class);
        if (str != null) {
            int i2 = 0;
            while (true) {
                zzha[] zzhaVarArr = zzha.zzc;
                int length = zzhaVarArr.length;
                if (i2 >= 2) {
                    break;
                }
                zzha zzhaVar = zzhaVarArr[i2];
                int i3 = i2 + 2;
                if (i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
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
                i2++;
            }
        }
        return new u5(enumMap, i);
    }

    public final u5 c(u5 u5Var) {
        EnumMap enumMap = new EnumMap(zzha.class);
        for (zzha zzhaVar : zzha.values()) {
            Boolean boolValueOf = (Boolean) this.a.get(zzhaVar);
            Boolean bool = (Boolean) u5Var.a.get(zzhaVar);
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
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            if (bool == null) {
                bool = (Boolean) u5Var.a.get(zzhaVar);
            }
            enumMap.put(zzhaVar, bool);
        }
        return new u5(enumMap, this.b);
    }

    public final String e() {
        StringBuilder sb = new StringBuilder("G1");
        zzha[] zzhaVarArr = zzha.zzc;
        int length = zzhaVarArr.length;
        for (int i = 0; i < 2; i++) {
            Boolean bool = (Boolean) this.a.get(zzhaVarArr[i]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        char c2;
        if (obj instanceof u5) {
            u5 u5Var = (u5) obj;
            zzha[] zzhaVarArrValues = zzha.values();
            int length = zzhaVarArrValues.length;
            int i = 0;
            while (true) {
                char c3 = 1;
                if (i < length) {
                    zzha zzhaVar = zzhaVarArrValues[i];
                    Boolean bool = (Boolean) this.a.get(zzhaVar);
                    if (bool == null) {
                        c2 = 0;
                    } else {
                        c2 = bool.booleanValue() ? (char) 1 : (char) 2;
                    }
                    Boolean bool2 = (Boolean) u5Var.a.get(zzhaVar);
                    if (bool2 == null) {
                        c3 = 0;
                    } else if (!bool2.booleanValue()) {
                        c3 = 2;
                    }
                    if (c2 != c3) {
                        break;
                    }
                    i++;
                } else if (this.b == u5Var.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f(zzha zzhaVar) {
        Boolean bool = (Boolean) this.a.get(zzhaVar);
        return bool == null || bool.booleanValue();
    }

    public final boolean g(u5 u5Var, zzha... zzhaVarArr) {
        for (zzha zzhaVar : zzhaVarArr) {
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            Boolean bool2 = (Boolean) u5Var.a.get(zzhaVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 17;
        for (Boolean bool : this.a.values()) {
            i = (i * 31) + (bool == null ? 0 : bool.booleanValue() ? 1 : 2);
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: source=");
        sb.append(this.b);
        for (zzha zzhaVar : zzha.values()) {
            sb.append(AVFSCacheConstants.COMMA_SEP);
            sb.append(zzhaVar.name());
            sb.append("=");
            Boolean bool = (Boolean) this.a.get(zzhaVar);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public u5(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(zzha.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
