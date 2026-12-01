package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzki extends zzjq {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = Logger.getLogger(zzki.class.getName());
    private static final boolean zzd = zznu.zzx();
    zzkj zza;

    private zzki() {
    }

    @Deprecated
    public static int zzt(int i12, zzmi zzmiVar, zzmt zzmtVar) {
        int iZzbu = ((zzjk) zzmiVar).zzbu(zzmtVar);
        int iZzx = zzx(i12 << 3);
        return iZzx + iZzx + iZzbu;
    }

    public static int zzu(int i12) {
        if (i12 >= 0) {
            return zzx(i12);
        }
        return 10;
    }

    public static int zzv(zzmi zzmiVar, zzmt zzmtVar) {
        int iZzbu = ((zzjk) zzmiVar).zzbu(zzmtVar);
        return zzx(iZzbu) + iZzbu;
    }

    public static int zzw(String str) {
        int length;
        try {
            length = zznz.zzc(str);
        } catch (zzny unused) {
            length = str.getBytes(zzlj.zzb).length;
        }
        return zzx(length) + length;
    }

    public static int zzx(int i12) {
        if ((i12 & (-128)) == 0) {
            return 1;
        }
        if ((i12 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i12) == 0) {
            return 3;
        }
        return (i12 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzy(long j12) {
        int i12;
        if (((-128) & j12) == 0) {
            return 1;
        }
        if (j12 < 0) {
            return 10;
        }
        if (((-34359738368L) & j12) != 0) {
            j12 >>>= 28;
            i12 = 6;
        } else {
            i12 = 2;
        }
        if (((-2097152) & j12) != 0) {
            j12 >>>= 14;
            i12 += 2;
        }
        return (j12 & (-16384)) != 0 ? i12 + 1 : i12;
    }

    public static zzki zzz(byte[] bArr, int i12, int i13) {
        return new zzkf(bArr, 0, i13);
    }

    public final void zzA() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzB(String str, zzny zznyVar) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zznyVar);
        byte[] bytes = str.getBytes(zzlj.zzb);
        try {
            int length = bytes.length;
            zzq(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e12) {
            throw new zzkg(e12);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b12) throws IOException;

    public abstract void zzd(int i12, boolean z12) throws IOException;

    public abstract void zze(int i12, zzka zzkaVar) throws IOException;

    public abstract void zzf(int i12, int i13) throws IOException;

    public abstract void zzg(int i12) throws IOException;

    public abstract void zzh(int i12, long j12) throws IOException;

    public abstract void zzi(long j12) throws IOException;

    public abstract void zzj(int i12, int i13) throws IOException;

    public abstract void zzk(int i12) throws IOException;

    public abstract void zzl(byte[] bArr, int i12, int i13) throws IOException;

    public abstract void zzm(int i12, String str) throws IOException;

    public abstract void zzo(int i12, int i13) throws IOException;

    public abstract void zzp(int i12, int i13) throws IOException;

    public abstract void zzq(int i12) throws IOException;

    public abstract void zzr(int i12, long j12) throws IOException;

    public abstract void zzs(long j12) throws IOException;

    public /* synthetic */ zzki(zzkh zzkhVar) {
    }
}
