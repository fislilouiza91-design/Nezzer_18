package com.alibaba.aliexpress.painter.util;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        try {
            System.loadLibrary("webp");
        } catch (Exception | UnsatisfiedLinkError | Error unused) {
        }
    }

    public static final Bitmap a(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342465753")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("1342465753", new Object[]{inputStream});
        }
        ByteArrayOutputStream byteArrayOutputStreamB = null;
        try {
            byteArrayOutputStreamB = kf.b.c().b();
            byte[] bArrA = kf.b.c().a(4096);
            while (true) {
                int i10 = inputStream.read(bArrA);
                if (-1 == i10) {
                    break;
                }
                byteArrayOutputStreamB.write(bArrA, 0, i10);
            }
            kf.b.c().d(bArrA);
            byte[] byteArray = byteArrayOutputStreamB.toByteArray();
            try {
                byteArrayOutputStreamB.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            try {
                inputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "33329469")) {
                return (Bitmap) iSurgeon2.surgeon$dispatch("33329469", new Object[]{byteArray});
            }
            try {
                return b.a(byteArray);
            } catch (LibWebpDecodeException unused) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                try {
                    Bitmap bitmapG = i.g(byteArrayInputStream);
                    com.aliexpress.service.utils.l.j("WebpFactory", "not webp", new Object[0]);
                    return bitmapG;
                } finally {
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            if (byteArrayOutputStreamB != null) {
                try {
                    byteArrayOutputStreamB.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            try {
                inputStream.close();
                throw th2;
            } catch (IOException e14) {
                e14.printStackTrace();
                throw th2;
            }
        }
    }
}
