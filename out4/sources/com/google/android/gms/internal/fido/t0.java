package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 {
    public static final s0 a(v0 v0Var) throws zzdl {
        try {
            u0 u0VarK = v0Var.k();
            if (u0VarK == null) {
                throw new zzdl("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = u0VarK.a;
                byte b2 = u0VarK.b;
                int i = 0;
                if (b == -128) {
                    long jF = v0Var.f();
                    if (jF > 1000) {
                        throw new zzdl("Parser being asked to read a large CBOR array");
                    }
                    b(b2, jF);
                    s0[] s0VarArr = new s0[(int) jF];
                    while (i < jF) {
                        s0VarArr[i] = a(v0Var);
                        i++;
                    }
                    return new l0(zzaz.zzi(s0VarArr));
                }
                if (b != -96) {
                    if (b == -64) {
                        throw new zzdl("Tags are currently unsupported");
                    }
                    if (b == -32) {
                        return new m0(v0Var.n());
                    }
                    if (b == 0 || b == 32) {
                        long jH = v0Var.h();
                        b(b2, jH > 0 ? jH : ~jH);
                        return new o0(jH);
                    }
                    if (b == 64) {
                        v0Var.y((byte) 64);
                        byte[] bArrA = v0Var.A();
                        int length = bArrA.length;
                        b(b2, length);
                        return new n0(zzcz.zzl(bArrA, 0, length));
                    }
                    if (b == 96) {
                        v0Var.y((byte) 96);
                        String str = new String(v0Var.A(), StandardCharsets.UTF_8);
                        b(b2, str.length());
                        return new r0(str);
                    }
                    throw new zzdl("Unidentifiable major type: " + ((b >> 5) & 7));
                }
                long jI = v0Var.i();
                if (jI > 1000) {
                    throw new zzdl("Parser being asked to read a large CBOR map");
                }
                b(b2, jI);
                int i2 = (int) jI;
                p0[] p0VarArr = new p0[i2];
                s0 s0Var = null;
                int i3 = 0;
                while (i3 < jI) {
                    s0 s0VarA = a(v0Var);
                    if (s0Var != null && s0VarA.compareTo(s0Var) <= 0) {
                        throw new zzdh("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + s0Var.toString() + "\nCurrent key: " + s0VarA.toString());
                    }
                    p0VarArr[i3] = new p0(s0VarA, a(v0Var));
                    i3++;
                    s0Var = s0VarA;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    p0 p0Var = p0VarArr[i];
                    if (treeMap.containsKey(p0Var.a)) {
                        throw new zzdh("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put(p0Var.a, p0Var.b);
                    i++;
                }
                return new q0(zzbg.zzf(treeMap));
            } catch (IOException e) {
                e = e;
                throw new zzdl("Error in decoding CborValue from bytes", e);
            } catch (RuntimeException e2) {
                e = e2;
                throw new zzdl("Error in decoding CborValue from bytes", e);
            }
        } catch (IOException e3) {
            throw new zzdl("Error in decoding CborValue from bytes", e3);
        }
    }

    public static final void b(byte b, long j) throws IOException {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new zzdh("Integer value " + j + " after add info could have been represented in 0 additional bytes, but used 1");
            case 25:
                if (j >= 256) {
                    return;
                }
                throw new zzdh("Integer value " + j + " after add info could have been represented in 0-1 additional bytes, but used 2");
            case 26:
                if (j >= 65536) {
                    return;
                }
                throw new zzdh("Integer value " + j + " after add info could have been represented in 0-2 additional bytes, but used 4");
            case 27:
                if (j >= 4294967296L) {
                    return;
                }
                throw new zzdh("Integer value " + j + " after add info could have been represented in 0-4 additional bytes, but used 8");
            default:
                return;
        }
    }
}
