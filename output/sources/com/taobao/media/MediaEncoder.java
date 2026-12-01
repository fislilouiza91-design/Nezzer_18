package com.taobao.media;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MediaEncoder {
    private static final String TAG = "MediaEncoder";
    private static OnReEncodeFinishListener mOnReEncodeFinishListener;
    private long nativeHandle = createNativeHandle();

    public interface OnReEncodeFinishListener {
        void notifyReEncodeFinish();
    }

    static {
        try {
            System.loadLibrary("ijkffmpeg");
        } catch (UnsatisfiedLinkError unused) {
        }
        try {
            System.loadLibrary("MediaEncode");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private native long createNativeHandle();

    public static void notifyReEncodeFinish() {
        OnReEncodeFinishListener onReEncodeFinishListener = mOnReEncodeFinishListener;
        if (onReEncodeFinishListener != null) {
            onReEncodeFinishListener.notifyReEncodeFinish();
        }
    }

    public static void registerNativeListener(OnReEncodeFinishListener onReEncodeFinishListener) {
        mOnReEncodeFinishListener = onReEncodeFinishListener;
    }

    private native void releaseNativeHanle(long j12);

    public native int EncodeAudioFrame(byte[] bArr, long j12, long j13);

    public native int EncodeVideoFrame(byte[] bArr, long j12);

    public native int Finish();

    public native int Init(String str, long j12, long j13, long j14, int i12, int i13, int i14, int i15);

    public native int InitWithClip(String str, long j12, long j13, long j14, int i12, int i13, int i14, int i15, int i16, boolean z12);

    public native int InitWithClipAndDegree(String str, long j12, long j13, long j14, int i12, int i13, int i14, int i15, int i16, boolean z12, int i17);

    public native int InitWithQuality(String str, long j12, long j13, long j14, int i12, int i13, int i14, int i15, int i16);

    public native long InputSamples();

    public native int MaxOutBytes();

    public void finalize() {
        releaseNativeHanle(this.nativeHandle);
    }

    public native int mergeMp4Files(String[] strArr, String str);

    public native int reEncodeMp4FilesCancel(long j12);

    public native long reEncodeMp4FilesCreateHandle(String[] strArr, String[] strArr2, double d12, int i12);

    public native int reEncodeMp4FilesFinish(long j12);

    public native int reEncodeMp4FilesStart(long j12);

    public native int setFirstAudioFrameTimeStamp(long j12);
}
