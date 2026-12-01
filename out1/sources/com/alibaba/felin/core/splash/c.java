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
    public final /* synthetic */ int f10082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10083b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f10082a = i10;
        this.f10083b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10082a) {
            case 0:
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) this.f10083b).openConnection();
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                    inputStream.close();
                    SplashView.access$800(bitmapDecodeStream, SplashView.f10068h);
                    return;
                } catch (MalformedURLException e10) {
                    e10.printStackTrace();
                    return;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return;
                }
            default:
                synchronized (((th.b) this.f10083b)) {
                    th.b bVar = (th.b) this.f10083b;
                    if (!bVar.f16153d) {
                        bVar.j(false);
                        bVar.f16153d = true;
                        bVar.notifyAll();
                    }
                    break;
                }
                return;
        }
    }
}
