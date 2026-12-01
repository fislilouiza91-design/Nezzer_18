package com.google.android.gms.internal.measurement;

import androidx.core.os.l;
import androidx.emoji2.text.flatbuffer.d;
import aq0.a0;
import com.aliexpress.framework.pojo.b;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class zzka implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzka zzb = new zzjx(zzlj.zzd);
    private static final zzjz zzd;
    private int zzc = 0;

    static {
        int i12 = zzjm.zza;
        zzd = new zzjz(null);
        zza = new zzjs();
    }

    public static int zzj(int i12, int i13, int i14) {
        int i15 = i13 - i12;
        if ((i12 | i13 | i15 | (i14 - i13)) >= 0) {
            return i15;
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(l.c(i12, "Beginning index: ", " < 0"));
        }
        if (i13 < i12) {
            throw new IndexOutOfBoundsException(d.a(i12, i13, "Beginning index larger than ending index: ", AVFSCacheConstants.COMMA_SEP));
        }
        throw new IndexOutOfBoundsException(d.a(i13, i14, "End index: ", " >= "));
    }

    public static zzka zzl(byte[] bArr, int i12, int i13) {
        zzj(i12, i12 + i13, bArr.length);
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i12, bArr2, 0, i13);
        return new zzjx(bArr2);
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
        return new zzjr(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return a0.b(b.d(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzni.zza(this) : zzni.zza(zzf(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i12);

    public abstract byte zzb(int i12);

    public abstract int zzd();

    public abstract int zze(int i12, int i13, int i14);

    public abstract zzka zzf(int i12, int i13);

    public abstract String zzg(Charset charset);

    public abstract void zzh(zzjq zzjqVar) throws IOException;

    public abstract boolean zzi();

    public final int zzk() {
        return this.zzc;
    }

    public final String zzm(Charset charset) {
        return zzd() == 0 ? "" : zzg(charset);
    }
}
