package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0026a interfaceC0026a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0026a.b(context, str);
        bVar.a = iB;
        int i = 1;
        int i2 = 0;
        if (iB != 0) {
            iA = interfaceC0026a.a(context, str, false);
            bVar.b = iA;
        } else {
            iA = interfaceC0026a.a(context, str, true);
            bVar.b = iA;
        }
        int i3 = bVar.a;
        if (i3 == 0) {
            if (iA == 0) {
                i = 0;
            }
            bVar.c = i;
            return bVar;
        }
        i2 = i3;
        if (i2 >= iA) {
            i = -1;
        }
        bVar.c = i;
        return bVar;
    }
}
