package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import lh1.b;
import oh1.c;
import oh1.g;
import oh1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class CctBackendFactory implements c {
    @Override // oh1.c
    public k create(g gVar) {
        return new b(gVar.a(), gVar.d(), gVar.c());
    }
}
