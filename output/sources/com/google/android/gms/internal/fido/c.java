package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static final void a(StringBuilder sb2, Iterator it, d dVar) throws IOException {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb2.append(d.a(entry.getKey()));
            sb2.append(" : ");
            sb2.append(d.a(entry.getValue()));
            while (it.hasNext()) {
                sb2.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb2.append(d.a(entry2.getKey()));
                sb2.append(" : ");
                sb2.append(d.a(entry2.getValue()));
            }
        }
    }
}
