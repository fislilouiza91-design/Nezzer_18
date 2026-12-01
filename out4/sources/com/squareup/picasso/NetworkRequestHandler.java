package com.squareup.picasso;

import android.net.NetworkInfo;
import java.io.IOException;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class NetworkRequestHandler extends q {

    public static class ContentLengthException extends IOException {
        public ContentLengthException(String str) {
            super(str);
        }
    }

    public static final class ResponseException extends IOException {
        final int code;
        final int networkPolicy;

        public ResponseException(int i, int i2) {
            super(androidx.appcompat.view.menu.c.a(i, "HTTP "));
            this.code = i;
            this.networkPolicy = i2;
        }
    }

    @Override // com.squareup.picasso.q
    public final boolean b(o oVar) {
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final int d() {
        return 2;
    }

    @Override // com.squareup.picasso.q
    public final q.a e(o oVar, int i) throws IOException {
        if (i != 0) {
            if (NetworkPolicy.isOfflineOnly(i)) {
                okhttp3.e.b bVar = okhttp3.e.n;
            } else {
                okhttp3.e.a aVar = new okhttp3.e.a();
                if (!NetworkPolicy.shouldReadFromDiskCache(i)) {
                    aVar.a = true;
                }
                if (!NetworkPolicy.shouldWriteToDiskCache(i)) {
                    aVar.b = true;
                }
                aVar.a();
            }
        }
        new y.a();
        oVar.getClass();
        throw null;
    }

    @Override // com.squareup.picasso.q
    public final boolean f(NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }
}
