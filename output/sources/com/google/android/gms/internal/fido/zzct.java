package com.google.android.gms.internal.fido;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzct extends zzcw {
    private final int zzc;
    private final int zzd;

    public zzct(byte[] bArr, int i12, int i13) {
        super(bArr);
        zzcz.zzj(i12, i12 + i13, bArr.length);
        this.zzc = i12;
        this.zzd = i13;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zza(int i12) {
        int i13 = this.zzd;
        if (((i13 - (i12 + 1)) | i12) >= 0) {
            return this.zza[this.zzc + i12];
        }
        if (i12 < 0) {
            throw new ArrayIndexOutOfBoundsException(androidx.appcompat.view.menu.c.a(i12, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(androidx.emoji2.text.flatbuffer.d.a(i12, i13, "Index > length: ", AVFSCacheConstants.COMMA_SEP));
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zzb(int i12) {
        return this.zza[this.zzc + i12];
    }

    @Override // com.google.android.gms.internal.fido.zzcw
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final void zze(byte[] bArr, int i12, int i13, int i14) {
        System.arraycopy(this.zza, this.zzc, bArr, 0, i14);
    }
}
