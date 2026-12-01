package pe;

import android.graphics.Bitmap;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.bitmap.h;
import com.bumptech.glide.load.resource.bitmap.u;
import ef1.f;
import ef1.g;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.aomedia.avif.android.AvifDecoder;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements g<ByteBuffer, Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f15299a;

    public a(d dVar) {
        l.c(dVar, "Argument must not be null");
        this.f15299a = dVar;
    }

    public final boolean a(Object obj, f fVar) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187466054")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-187466054", new Object[]{this, byteBuffer, fVar})).booleanValue();
        }
        try {
            return AvifDecoder.isAvifImage(d(byteBuffer));
        } catch (Throwable unused) {
            AvifDecoder.avifLoaded = false;
            return false;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final s<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692333805")) {
            return (s) iSurgeon.surgeon$dispatch("-1692333805", new Object[]{this, byteBuffer, Integer.valueOf(i10), Integer.valueOf(i11), fVar});
        }
        ByteBuffer byteBufferD = d(byteBuffer);
        AvifDecoder.Info info = new AvifDecoder.Info();
        if (!AvifDecoder.getInfo(byteBufferD, byteBufferD.remaining(), info)) {
            return null;
        }
        Bitmap.Config configB = (Build.VERSION.SDK_INT < 26 || info.depth == 8) ? Bitmap.Config.ARGB_8888 : com.huawei.hms.framework.common.d.b();
        Bitmap.Config config = fVar.b(u.f) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : configB;
        if (!info.alphaPresent) {
            configB = config;
        }
        int i12 = info.width;
        int i13 = info.height;
        d dVar = this.f15299a;
        Bitmap bitmap = dVar.get(i12, i13, configB);
        bitmap.setHasAlpha(info.alphaPresent);
        if (AvifDecoder.decode(byteBufferD, byteBufferD.remaining(), bitmap, ph0.c.d ? 0 : -1)) {
            return h.a(bitmap, dVar);
        }
        dVar.c(bitmap);
        return null;
    }

    public final ByteBuffer d(ByteBuffer byteBuffer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1469139050")) {
            return (ByteBuffer) iSurgeon.surgeon$dispatch("1469139050", new Object[]{this, byteBuffer});
        }
        if (byteBuffer.isDirect()) {
            return byteBuffer;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
        byteBufferAllocateDirect.put(byteBuffer);
        byteBufferAllocateDirect.flip();
        return byteBufferAllocateDirect;
    }
}
