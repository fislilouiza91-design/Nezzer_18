package com.google.firebase.encoders.proto;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements pk1.c {
    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        Map.Entry entry = (Map.Entry) obj;
        pk1.d dVar2 = dVar;
        dVar2.b(d.f46466g, entry.getKey());
        dVar2.b(d.f46467h, entry.getValue());
    }
}
