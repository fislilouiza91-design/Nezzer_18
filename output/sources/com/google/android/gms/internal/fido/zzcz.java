package com.google.android.gms.internal.fido;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzcz implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzcz zzb = new zzcw(j0.f43797a);
    private static final i0 zzd;
    private int zzc = 0;

    static {
        int i12 = f0.f43790a;
        zzd = new i0();
        zza = new h0();
    }

    public static int zzj(int i12, int i13, int i14) {
        int i15 = i13 - i12;
        if ((i12 | i13 | i15 | (i14 - i13)) >= 0) {
            return i15;
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(androidx.core.os.l.c(i12, "Beginning index: ", " < 0"));
        }
        if (i13 < i12) {
            throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, i13, "Beginning index larger than ending index: ", AVFSCacheConstants.COMMA_SEP));
        }
        throw new IndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i13, i14, "End index: ", " >= "));
    }

    public static zzcz zzl(byte[] bArr, int i12, int i13) {
        zzj(0, i13, bArr.length);
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, 0, bArr2, 0, i13);
        return new zzcw(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzf = this.zzc;
        if (iZzf == 0) {
            int iZzd = zzd();
            iZzf = zzf(iZzd, 0, iZzd);
            if (iZzf == 0) {
                iZzf = 1;
            }
            this.zzc = iZzf;
        }
        return iZzf;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new g0(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return aq0.a0.b(com.aliexpress.framework.pojo.b.d(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? k0.b(this) : k0.b(zzg(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i12);

    public abstract byte zzb(int i12);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i12, int i13, int i14);

    public abstract int zzf(int i12, int i13, int i14);

    public abstract zzcz zzg(int i12, int i13);

    public abstract InputStream zzh();

    public abstract ByteBuffer zzi();

    public final int zzk() {
        return this.zzc;
    }

    public final byte[] zzm() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return j0.f43797a;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }
}
