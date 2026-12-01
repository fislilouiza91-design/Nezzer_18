package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class u implements xi1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ u f43212a = new u();

    @Override // xi1.a
    public final Object a(xi1.g gVar) throws IOException {
        if (gVar.o()) {
            return (Bundle) gVar.k();
        }
        if (Log.isLoggable("Rpc", 3)) {
            new StringBuilder(String.valueOf(gVar.j()).length() + 22);
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", gVar.j());
    }
}
