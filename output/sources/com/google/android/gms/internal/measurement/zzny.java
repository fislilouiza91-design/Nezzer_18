package com.google.android.gms.internal.measurement;

import androidx.emoji2.text.flatbuffer.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzny extends IllegalArgumentException {
    public zzny(int i12, int i13) {
        super(d.a(i12, i13, "Unpaired surrogate at index ", " of "));
    }
}
