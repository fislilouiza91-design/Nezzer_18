package qe;

import com.alibaba.aliexpress.painter.util.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h.a f15448c;

    public a(String str) {
        this.f15446a = str;
        this.f15448c = h.a(str);
    }

    public static a a(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806698958")) {
            return (a) iSurgeon.surgeon$dispatch("1806698958", new Object[]{inputStream});
        }
        int iC = b.c(inputStream);
        if (iC != 538051844 && iC != 538051845) {
            throw new IOException();
        }
        String strE = b.e(inputStream);
        a aVar = new a(strE);
        if (iC == 538051845) {
            aVar.f15447b = b.d(inputStream);
        }
        aVar.f15448c = h.a(strE);
        return aVar;
    }

    public final void b(BufferedOutputStream bufferedOutputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485248783")) {
            iSurgeon.surgeon$dispatch("485248783", new Object[]{this, bufferedOutputStream});
            return;
        }
        b.f(bufferedOutputStream);
        b.h(bufferedOutputStream, this.f15446a);
        b.g(bufferedOutputStream, this.f15447b);
    }
}
