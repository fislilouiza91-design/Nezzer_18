package com.google.android.gms.fido.fido2.api.common;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum RSAAlgorithm implements a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);

    private final int zzb;

    RSAAlgorithm(int i12) {
        this.zzb = i12;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int getAlgoValue() {
        return this.zzb;
    }
}
