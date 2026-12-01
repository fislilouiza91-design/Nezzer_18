package org.aomedia.avif.android;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AvifDecoder {
    private static final String TAG = "AvifDecoder";
    public static boolean avifLoaded = true;
    private boolean alphaPresent;
    private long decoder;
    private int depth;
    private int frameCount;
    private double[] frameDurations;
    private int height;
    private int repetitionCount;
    private int width;

    public static class Info {
        public boolean alphaPresent;
        public int depth;
        public int height;
        public int width;
    }

    static {
        try {
            System.loadLibrary("avif_android");
        } catch (UnsatisfiedLinkError unused) {
            avifLoaded = false;
        }
    }

    private AvifDecoder(ByteBuffer byteBuffer, int i12) {
        this.decoder = createDecoder(byteBuffer, byteBuffer.remaining(), i12);
    }

    @Nullable
    public static AvifDecoder create(ByteBuffer byteBuffer) {
        return create(byteBuffer, 1);
    }

    private native long createDecoder(ByteBuffer byteBuffer, int i12, int i13);

    public static boolean decode(ByteBuffer byteBuffer, int i12, Bitmap bitmap) {
        return decode(byteBuffer, i12, bitmap, 0);
    }

    public static native boolean decode(ByteBuffer byteBuffer, int i12, Bitmap bitmap, int i13);

    private native void destroyDecoder(long j12);

    public static native boolean getInfo(ByteBuffer byteBuffer, int i12, Info info);

    public static boolean isAvifImage(ByteBuffer byteBuffer) {
        return isAvifImage(byteBuffer, byteBuffer.remaining());
    }

    private static native boolean isAvifImage(ByteBuffer byteBuffer, int i12);

    private native int nextFrame(long j12, Bitmap bitmap);

    private native int nextFrameIndex(long j12);

    private native int nthFrame(long j12, int i12, Bitmap bitmap);

    public static native String resultToString(int i12);

    public static native String versionString();

    public boolean getAlphaPresent() {
        return this.alphaPresent;
    }

    public int getDepth() {
        return this.depth;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public double[] getFrameDurations() {
        return this.frameDurations;
    }

    public int getHeight() {
        return this.height;
    }

    public int getRepetitionCount() {
        return this.repetitionCount;
    }

    public int getWidth() {
        return this.width;
    }

    public int nextFrame(Bitmap bitmap) {
        return nextFrame(this.decoder, bitmap);
    }

    public int nextFrameIndex() {
        return nextFrameIndex(this.decoder);
    }

    public int nthFrame(int i12, Bitmap bitmap) {
        return nthFrame(this.decoder, i12, bitmap);
    }

    public void release() {
        long j12 = this.decoder;
        if (j12 != 0) {
            destroyDecoder(j12);
        }
        this.decoder = 0L;
    }

    @Nullable
    public static AvifDecoder create(ByteBuffer byteBuffer, int i12) {
        AvifDecoder avifDecoder = new AvifDecoder(byteBuffer, i12);
        if (avifDecoder.decoder == 0) {
            return null;
        }
        return avifDecoder;
    }
}
