package com.alibaba.felin.core.splash;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12192b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f12191a = i12;
        this.f12192b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12191a) {
            case 0:
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) this.f12192b).openConnection();
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                    inputStream.close();
                    SplashView.access$800(bitmapDecodeStream, SplashView.f12177h);
                    return;
                } catch (MalformedURLException e12) {
                    e12.printStackTrace();
                    return;
                } catch (IOException e13) {
                    e13.printStackTrace();
                    return;
                }
            default:
                synchronized (((th.b) this.f12192b)) {
                    th.b bVar = (th.b) this.f12192b;
                    if (!bVar.f69254d) {
                        bVar.j(false);
                        bVar.f69254d = true;
                        bVar.notifyAll();
                    }
                    break;
                }
                return;
        }
    }
}
