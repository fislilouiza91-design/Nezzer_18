package com.google.android.gms.internal.auth;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzef implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzef zzb = new zzec(w1.f43747b);
    private static final f1 zzd;
    private int zzc = 0;

    static {
        int i12 = z0.f43765a;
        zzd = new f1();
        zza = new e1();
    }

    public static int zzi(int i12, int i13, int i14) {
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

    public static zzef zzk(byte[] bArr, int i12, int i13) {
        zzi(i12, i12 + i13, bArr.length);
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i12, bArr2, 0, i13);
        return new zzec(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZze = this.zzc;
        if (iZze == 0) {
            int iZzd = zzd();
            iZze = zze(iZzd, 0, iZzd);
            if (iZze == 0) {
                iZze = 1;
            }
            this.zzc = iZze;
        }
        return iZze;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new d1(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return aq0.a0.b(com.aliexpress.framework.pojo.b.d(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? h3.a(this) : h3.a(zzf(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i12);

    public abstract byte zzb(int i12);

    public abstract int zzd();

    public abstract int zze(int i12, int i13, int i14);

    public abstract zzef zzf(int i12, int i13);

    public abstract String zzg(Charset charset);

    public abstract boolean zzh();

    public final int zzj() {
        return this.zzc;
    }

    public final String zzl(Charset charset) {
        return zzd() == 0 ? "" : zzg(charset);
    }
}
