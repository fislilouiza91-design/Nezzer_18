package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0026a interfaceC0026a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0026a.a(context, str, true);
        bVar.b = iA;
        if (iA != 0) {
            bVar.c = 1;
            return bVar;
        }
        int iB = interfaceC0026a.b(context, str);
        bVar.a = iB;
        if (iB != 0) {
            bVar.c = -1;
        }
        return bVar;
    }
}
