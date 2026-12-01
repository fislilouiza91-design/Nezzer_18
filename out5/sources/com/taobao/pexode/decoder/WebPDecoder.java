package com.taobao.pexode.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.common.SoInstallMgrSdk;
import com.taobao.pexode.entity.IncrementalStaging;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.IncrementalDecodeException;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WebPDecoder extends FilledBitmapDecoder {
    private static final int LIBRARY_JNI_VERSION = 2;
    private static final int NATIVE_RET_DECODE_OK = 0;
    private static final int NATIVE_RET_NULL_STRAIGHT = 2;
    private static final int NATIVE_RET_TRY_DEGRADING = 1;
    private static final int VP8_STATUS_OK = 0;
    private static final int VP8_STATUS_REQUEST_CANCELLED = -6;
    private static final int VP8_STATUS_SUSPENDED = 5;
    private static boolean sIsSoInstalled;
    private final IncrementalStaging.NativeDestructor CONFIG_OUT_DESTRUCTOR = new IncrementalStaging.NativeDestructor() { // from class: com.taobao.pexode.decoder.WebPDecoder.1
        @Override // com.taobao.pexode.entity.IncrementalStaging.NativeDestructor
        public void destruct(long j) {
            WebPDecoder.nativeDestructConfigOut(j);
        }
    };

    static {
        String libraryName = getLibraryName();
        try {
            System.loadLibrary(libraryName);
            boolean z = nativeLoadedVersionTest() == 2;
            sIsSoInstalled = z;
            FLog.i(Pexode.TAG, "system load lib%s.so result=%b", libraryName, Boolean.valueOf(z));
        } catch (UnsatisfiedLinkError e) {
            FLog.e(Pexode.TAG, "system load lib%s.so error=%s", libraryName, e);
        }
    }

    private int decodeFirstIncrementally(RewindableStream rewindableStream, PexodeOptions pexodeOptions, Bitmap bitmap, boolean z) throws PexodeException {
        byte[] pixelBufferFromBitmap;
        long pixelAddressFromBitmap;
        int iNativeDecodeBytesWithOutBufferIncrementally;
        if (FilledBitmapDecoder.invalidBitmap(bitmap, pexodeOptions, "decodeFirstIncrementally")) {
            return 1;
        }
        if (z) {
            pixelAddressFromBitmap = FilledBitmapDecoder.getPixelAddressFromBitmap(bitmap);
            pixelBufferFromBitmap = null;
        } else {
            pixelBufferFromBitmap = getPixelBufferFromBitmap(bitmap);
            pixelAddressFromBitmap = 0;
        }
        byte[] bArr = pixelBufferFromBitmap;
        if (bArr == null && pixelAddressFromBitmap == 0) {
            return 1;
        }
        long j = pixelAddressFromBitmap;
        long[] jArr = new long[1];
        int inputType = rewindableStream.getInputType();
        if (inputType != 1) {
            if (inputType != 2) {
                byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(2048);
                iNativeDecodeBytesWithOutBufferIncrementally = z ? nativeDecodeStreamWithOutAddressIncrementally(rewindableStream, bArrOfferBytes, pexodeOptions, j, jArr) : nativeDecodeStreamWithOutBufferIncrementally(rewindableStream, bArrOfferBytes, pexodeOptions, bArr, jArr);
                DecodeHelper.instance().releaseBytes(bArrOfferBytes);
            } else {
                iNativeDecodeBytesWithOutBufferIncrementally = z ? nativeDecodeFdWithOutAddressIncrementally(rewindableStream.getFD(), pexodeOptions, j, jArr) : nativeDecodeFdWithOutBufferIncrementally(rewindableStream.getFD(), pexodeOptions, bArr, jArr);
            }
        } else if (z) {
            iNativeDecodeBytesWithOutBufferIncrementally = nativeDecodeBytesWithOutAddressIncrementally(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, j, jArr);
            jArr = jArr;
        } else {
            iNativeDecodeBytesWithOutBufferIncrementally = nativeDecodeBytesWithOutBufferIncrementally(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, bArr, jArr);
        }
        IncrementalStaging incrementalStaging = new IncrementalStaging(bitmap, jArr[0], this.CONFIG_OUT_DESTRUCTOR);
        if (iNativeDecodeBytesWithOutBufferIncrementally != 5 || DecodeHelper.cancelledInOptions(pexodeOptions)) {
            incrementalStaging.release();
        }
        if (iNativeDecodeBytesWithOutBufferIncrementally == -6) {
            return 2;
        }
        if (iNativeDecodeBytesWithOutBufferIncrementally != 0 && iNativeDecodeBytesWithOutBufferIncrementally != 5) {
            return 1;
        }
        DecodeHelper.setIncrementalStaging(pexodeOptions, incrementalStaging);
        return iNativeDecodeBytesWithOutBufferIncrementally == 5 ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int decodeInBitmapAddress(RewindableStream rewindableStream, PexodeOptions pexodeOptions, Bitmap bitmap) {
        boolean zNativeDecodeBytesWithOutAddress;
        if (FilledBitmapDecoder.invalidBitmap(bitmap, pexodeOptions, "decodeInBitmapAddress")) {
            return 1;
        }
        long pixelAddressFromBitmap = FilledBitmapDecoder.getPixelAddressFromBitmap(bitmap);
        if (pixelAddressFromBitmap == 0) {
            return 1;
        }
        int inputType = rewindableStream.getInputType();
        if (inputType == 1) {
            zNativeDecodeBytesWithOutAddress = nativeDecodeBytesWithOutAddress(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, pixelAddressFromBitmap);
        } else if (inputType != 2) {
            byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(2048);
            boolean zNativeDecodeStreamWithOutAddress = nativeDecodeStreamWithOutAddress(rewindableStream, bArrOfferBytes, pexodeOptions, pixelAddressFromBitmap);
            DecodeHelper.instance().releaseBytes(bArrOfferBytes);
            zNativeDecodeBytesWithOutAddress = zNativeDecodeStreamWithOutAddress;
        } else {
            zNativeDecodeBytesWithOutAddress = nativeDecodeFdWithOutAddress(rewindableStream.getFD(), pexodeOptions, pixelAddressFromBitmap);
        }
        return !zNativeDecodeBytesWithOutAddress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int decodeInBitmapBuffer(RewindableStream rewindableStream, PexodeOptions pexodeOptions, Bitmap bitmap) {
        byte[] pixelBufferFromBitmap;
        boolean zNativeDecodeBytesWithOutBuffer;
        if (FilledBitmapDecoder.invalidBitmap(bitmap, pexodeOptions, "decodeInBitmapBuffer") || (pixelBufferFromBitmap = getPixelBufferFromBitmap(bitmap)) == null) {
            return 1;
        }
        int inputType = rewindableStream.getInputType();
        if (inputType == 1) {
            zNativeDecodeBytesWithOutBuffer = nativeDecodeBytesWithOutBuffer(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, pixelBufferFromBitmap);
        } else if (inputType != 2) {
            byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(2048);
            boolean zNativeDecodeStreamWithOutBuffer = nativeDecodeStreamWithOutBuffer(rewindableStream, bArrOfferBytes, pexodeOptions, pixelBufferFromBitmap);
            DecodeHelper.instance().releaseBytes(bArrOfferBytes);
            zNativeDecodeBytesWithOutBuffer = zNativeDecodeStreamWithOutBuffer;
        } else {
            zNativeDecodeBytesWithOutBuffer = nativeDecodeFdWithOutBuffer(rewindableStream.getFD(), pexodeOptions, pixelBufferFromBitmap);
        }
        return !zNativeDecodeBytesWithOutBuffer;
    }

    private int decodeLaterIncrementally(RewindableStream rewindableStream, PexodeOptions pexodeOptions, @NonNull IncrementalStaging incrementalStaging) throws PexodeException {
        PexodeOptions pexodeOptions2;
        int iNativeDecodeBytesIncrementally;
        int inputType = rewindableStream.getInputType();
        if (inputType != 1) {
            if (inputType != 2) {
                byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(2048);
                iNativeDecodeBytesIncrementally = nativeDecodeStreamIncrementally(rewindableStream, bArrOfferBytes, pexodeOptions, incrementalStaging.getNativeConfigOut());
                DecodeHelper.instance().releaseBytes(bArrOfferBytes);
            } else {
                iNativeDecodeBytesIncrementally = nativeDecodeFdIncrementally(rewindableStream.getFD(), pexodeOptions, incrementalStaging.getNativeConfigOut());
            }
            pexodeOptions2 = pexodeOptions;
        } else {
            pexodeOptions2 = pexodeOptions;
            iNativeDecodeBytesIncrementally = nativeDecodeBytesIncrementally(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions2, incrementalStaging.getNativeConfigOut());
        }
        if (iNativeDecodeBytesIncrementally != 5 || DecodeHelper.cancelledInOptions(pexodeOptions2)) {
            incrementalStaging.release();
        }
        if (iNativeDecodeBytesIncrementally == 5 || iNativeDecodeBytesIncrementally == -6) {
            return 2;
        }
        if (iNativeDecodeBytesIncrementally == 0) {
            return 0;
        }
        throw new IncrementalDecodeException(c.a(iNativeDecodeBytesIncrementally, "native decode bytes with buffer incrementally error, status="));
    }

    private int decodeReturnInBuffer(RewindableStream rewindableStream, PexodeOptions pexodeOptions, Bitmap bitmap, IncrementalStaging incrementalStaging, boolean z, boolean z2) throws PexodeException {
        if (z) {
            return z2 ? decodeFirstIncrementally(rewindableStream, pexodeOptions, bitmap, false) : decodeLaterIncrementally(rewindableStream, pexodeOptions, incrementalStaging);
        }
        return decodeInBitmapBuffer(rewindableStream, pexodeOptions, bitmap);
    }

    private static String getLibraryName() {
        return (NdkCore.isSoInstalled() && NdkCore.isCpuAbiSupported("armeabi-v7a") && NdkCore.isCpuSupportNEON()) ? "pexwebp-v7a" : "pexwebp";
    }

    private static native int nativeDecodeBytesIncrementally(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, long j);

    private static native boolean nativeDecodeBytesWithOutAddress(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, long j);

    private static native int nativeDecodeBytesWithOutAddressIncrementally(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, long j, long[] jArr);

    private static native boolean nativeDecodeBytesWithOutBuffer(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, byte[] bArr2);

    private static native int nativeDecodeBytesWithOutBufferIncrementally(byte[] bArr, int i, int i2, PexodeOptions pexodeOptions, byte[] bArr2, long[] jArr);

    private static native int nativeDecodeFdIncrementally(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, long j);

    private static native boolean nativeDecodeFdWithOutAddress(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, long j);

    private static native int nativeDecodeFdWithOutAddressIncrementally(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, long j, long[] jArr);

    private static native boolean nativeDecodeFdWithOutBuffer(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, byte[] bArr);

    private static native int nativeDecodeFdWithOutBufferIncrementally(FileDescriptor fileDescriptor, PexodeOptions pexodeOptions, byte[] bArr, long[] jArr);

    private static native int nativeDecodeStreamIncrementally(RewindableStream rewindableStream, byte[] bArr, PexodeOptions pexodeOptions, long j);

    private static native boolean nativeDecodeStreamWithOutAddress(RewindableStream rewindableStream, byte[] bArr, PexodeOptions pexodeOptions, long j);

    private static native int nativeDecodeStreamWithOutAddressIncrementally(RewindableStream rewindableStream, byte[] bArr, PexodeOptions pexodeOptions, long j, long[] jArr);

    private static native boolean nativeDecodeStreamWithOutBuffer(RewindableStream rewindableStream, byte[] bArr, PexodeOptions pexodeOptions, byte[] bArr2);

    private static native int nativeDecodeStreamWithOutBufferIncrementally(RewindableStream rewindableStream, byte[] bArr, PexodeOptions pexodeOptions, byte[] bArr2, long[] jArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeDestructConfigOut(long j);

    private static native int nativeLoadedVersionTest();

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean acceptInputType(int i, MimeType mimeType, boolean z) {
        return true;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean canDecodeIncrementally(MimeType mimeType) {
        return isSupported(mimeType);
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public PexodeResult decode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Bitmap bitmapDecodeNormal;
        if (!pexodeOptions.isSizeAvailable()) {
            int inputType = rewindableStream.getInputType();
            if (inputType == 1) {
                nativeDecodeBytesWithOutBuffer(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), pexodeOptions, null);
            } else if (inputType != 2) {
                byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(64);
                nativeDecodeStreamWithOutBuffer(rewindableStream, bArrOfferBytes, pexodeOptions, null);
                DecodeHelper.instance().releaseBytes(bArrOfferBytes);
            } else {
                nativeDecodeFdWithOutBuffer(rewindableStream.getFD(), pexodeOptions, null);
            }
        } else if (pexodeOptions.sampleSize != DecodeHelper.getLastSampleSizeInOptions(pexodeOptions)) {
            int i = pexodeOptions.outWidth;
            int i2 = i / pexodeOptions.sampleSize;
            pexodeOptions.outWidth = i2;
            pexodeOptions.outHeight = (pexodeOptions.outHeight * i2) / i;
        }
        DecodeHelper.setLastSampleSizeInOptions(pexodeOptions, pexodeOptions.sampleSize);
        if (pexodeOptions.justDecodeBounds || DecodeHelper.cancelledInOptions(pexodeOptions)) {
            return null;
        }
        if (!pexodeOptions.isSizeAvailable()) {
            FLog.e(Pexode.TAG, "WebPDecoder size unavailable before bitmap decoding", new Object[0]);
            return null;
        }
        if (!pexodeOptions.enableAshmem || DecodeHelper.instance().forcedDegrade2NoAshmem) {
            bitmapDecodeNormal = (pexodeOptions.inBitmap == null || DecodeHelper.instance().forcedDegrade2NoInBitmap) ? decodeNormal(rewindableStream, pexodeOptions) : decodeInBitmap(rewindableStream, pexodeOptions, degradeEventListener);
        } else {
            bitmapDecodeNormal = decodeAshmem(rewindableStream, pexodeOptions, degradeEventListener);
        }
        return PexodeResult.wrap(bitmapDecodeNormal);
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeAshmem(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        int iDecodeInBitmapAddress;
        boolean z = pexodeOptions.incrementalDecode;
        IncrementalStaging incrementalStaging = DecodeHelper.getIncrementalStaging(pexodeOptions);
        boolean z2 = incrementalStaging == null;
        Bitmap bitmapNewBitmap = (!z || z2) ? FilledBitmapDecoder.newBitmap(pexodeOptions, true) : null;
        if (z) {
            iDecodeInBitmapAddress = z2 ? decodeFirstIncrementally(rewindableStream, pexodeOptions, bitmapNewBitmap, true) : decodeLaterIncrementally(rewindableStream, pexodeOptions, incrementalStaging);
        } else {
            iDecodeInBitmapAddress = decodeInBitmapAddress(rewindableStream, pexodeOptions, bitmapNewBitmap);
        }
        if (iDecodeInBitmapAddress == 0) {
            return z ? DecodeHelper.getIncrementalStaging(pexodeOptions).getInterBitmap() : bitmapNewBitmap;
        }
        if (2 == iDecodeInBitmapAddress || DecodeHelper.cancelledInOptions(pexodeOptions) || !pexodeOptions.allowDegrade2NoAshmem) {
            return null;
        }
        rewindableStream.rewind();
        Bitmap bitmapDecodeNormal = decodeNormal(rewindableStream, pexodeOptions);
        if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
            degradeEventListener.onDegraded2NoAshmem(bitmapDecodeNormal != null || z);
        }
        return bitmapDecodeNormal;
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeInBitmap(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        boolean z = pexodeOptions.incrementalDecode;
        IncrementalStaging incrementalStaging = DecodeHelper.getIncrementalStaging(pexodeOptions);
        int iDecodeReturnInBuffer = decodeReturnInBuffer(rewindableStream, pexodeOptions, pexodeOptions.inBitmap, incrementalStaging, z, incrementalStaging == null);
        if (iDecodeReturnInBuffer == 0) {
            return z ? DecodeHelper.getIncrementalStaging(pexodeOptions).getInterBitmap() : pexodeOptions.inBitmap;
        }
        if (2 == iDecodeReturnInBuffer || DecodeHelper.cancelledInOptions(pexodeOptions) || !pexodeOptions.allowDegrade2NoInBitmap) {
            return null;
        }
        rewindableStream.rewind();
        Bitmap bitmapDecodeNormal = decodeNormal(rewindableStream, pexodeOptions);
        if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
            degradeEventListener.onDegraded2NoInBitmap(bitmapDecodeNormal != null || z);
        }
        return bitmapDecodeNormal;
    }

    @Override // com.taobao.pexode.decoder.FilledBitmapDecoder
    public Bitmap decodeNormal(RewindableStream rewindableStream, PexodeOptions pexodeOptions) throws PexodeException {
        boolean z = pexodeOptions.incrementalDecode;
        IncrementalStaging incrementalStaging = DecodeHelper.getIncrementalStaging(pexodeOptions);
        boolean z2 = incrementalStaging == null;
        Bitmap bitmapNewBitmap = (!z || z2) ? FilledBitmapDecoder.newBitmap(pexodeOptions, false) : null;
        int iDecodeReturnInBuffer = decodeReturnInBuffer(rewindableStream, pexodeOptions, bitmapNewBitmap, incrementalStaging, z, z2);
        Bitmap bitmap = bitmapNewBitmap;
        if (iDecodeReturnInBuffer == 0) {
            return z ? DecodeHelper.getIncrementalStaging(pexodeOptions).getInterBitmap() : bitmap;
        }
        if (1 == iDecodeReturnInBuffer && z) {
            throw new IncrementalDecodeException("incremental decoding error at the first and cannot degrade now");
        }
        return null;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public MimeType detectMimeType(byte[] bArr) {
        if (!sIsSoInstalled) {
            return null;
        }
        MimeType mimeType = DefaultMimeTypes.WEBP;
        if (mimeType.isMyHeader(bArr)) {
            return mimeType;
        }
        MimeType mimeType2 = DefaultMimeTypes.WEBP_A;
        if (mimeType2.isMyHeader(bArr)) {
            return mimeType2;
        }
        return null;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean isSupported(MimeType mimeType) {
        return sIsSoInstalled && mimeType != null && DefaultMimeTypes.WEBP.getMajorName().equals(mimeType.getMajorName());
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public void prepare(Context context) {
        if (sIsSoInstalled) {
            return;
        }
        String libraryName = getLibraryName();
        boolean z = SoInstallMgrSdk.loadBackup(libraryName, 2) && nativeLoadedVersionTest() == 2;
        sIsSoInstalled = z;
        FLog.i(Pexode.TAG, "retry load lib%s.so result=%b", libraryName, Boolean.valueOf(z));
    }

    public String toString() {
        return "WebPDecoder@" + Integer.toHexString(hashCode());
    }
}
