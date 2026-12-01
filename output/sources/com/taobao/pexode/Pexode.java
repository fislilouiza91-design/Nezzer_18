package com.taobao.pexode;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.common.SoInstallMgrSdk;
import com.taobao.pexode.decoder.Decoder;
import com.taobao.pexode.decoder.GifDecoder;
import com.taobao.pexode.decoder.SystemDecoder;
import com.taobao.pexode.decoder.WebPDecoder;
import com.taobao.pexode.entity.RewindableByteArrayStream;
import com.taobao.pexode.entity.RewindableFileInputStream;
import com.taobao.pexode.entity.RewindableInputStream;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.DegradeNotAllowedException;
import com.taobao.pexode.exception.IncrementalDecodeException;
import com.taobao.pexode.exception.NotSupportedException;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Pexode {
    public static final int APPEND_DECODE_CHUNK_SIZE = 2048;
    public static final int MB = 1048576;
    public static final int MINIMUM_HEADER_BUFFER_SIZE = 64;
    public static final String TAG = "Pexode";
    private boolean forcedDegrade2System;
    private final List<Decoder> installedDecoders;
    private ForcedDegradationListener mForcedDegradationListener;
    private Context preparedContext;
    private final Decoder systemDecoder;

    public interface ForcedDegradationListener {
        void onForcedDegrade2NoAshmem();

        void onForcedDegrade2NoInBitmap();

        void onForcedDegrade2System();
    }

    public static class Singleton {
        private static final Pexode INSTANCE = new Pexode();

        private Singleton() {
        }
    }

    public static boolean canSupport(MimeType mimeType) {
        if (mimeType == null) {
            return false;
        }
        Iterator<Decoder> it = Singleton.INSTANCE.installedDecoders.iterator();
        while (it.hasNext()) {
            if (it.next().isSupported(mimeType)) {
                return true;
            }
        }
        return false;
    }

    public static boolean canSystemSupport(MimeType mimeType) {
        return Singleton.INSTANCE.systemDecoder.isSupported(mimeType);
    }

    private static void checkOptions(PexodeOptions pexodeOptions) {
        if (pexodeOptions.enableAshmem && !isAshmemSupported()) {
            FLog.w(TAG, "cannot use ashmem in the runtime, disabled ashmem already!", new Object[0]);
            pexodeOptions.enableAshmem = false;
        }
        if (pexodeOptions.inBitmap == null || isInBitmapSupported()) {
            return;
        }
        FLog.w(TAG, "cannot reuse bitmap in the runtime, disabled inBitmap already!", new Object[0]);
        pexodeOptions.inBitmap = null;
    }

    public static PexodeResult decode(@NonNull File file, @NonNull PexodeOptions pexodeOptions) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                PexodeResult pexodeResultDecode = decode(fileInputStream, pexodeOptions);
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                return pexodeResultDecode;
            } catch (IOException unused2) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static PexodeResult doDecode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        checkOptions(pexodeOptions);
        MimeType mimeType = pexodeOptions.outMimeType;
        Decoder decoderResolveDecoderWithHeader = mimeType == null ? resolveDecoderWithHeader(rewindableStream, pexodeOptions, 64) : resolveDecoderWithMimeType(mimeType);
        MimeType mimeType2 = pexodeOptions.outMimeType;
        pexodeOptions.outAlpha = mimeType2 != null && mimeType2.hasAlpha();
        boolean z12 = pexodeOptions.enableAshmem;
        Bitmap bitmap = pexodeOptions.inBitmap;
        if (pexodeOptions.incrementalDecode && !decoderResolveDecoderWithHeader.canDecodeIncrementally(mimeType2)) {
            throw new IncrementalDecodeException("incremental decoding not supported for type[" + mimeType2 + "] in " + decoderResolveDecoderWithHeader);
        }
        PexodeResult pexodeResultDecode = decoderResolveDecoderWithHeader.decode(rewindableStream, pexodeOptions, degradeEventListener);
        FLog.d(TAG, "decoder=%s, type=%d, justBounds=%b, sizeAvailable=%b, ashmem=%b, inBitmap=%b, increment=%b, result=%s", decoderResolveDecoderWithHeader, Integer.valueOf(rewindableStream.getInputType()), Boolean.valueOf(pexodeOptions.justDecodeBounds), Boolean.valueOf(pexodeOptions.isSizeAvailable()), Boolean.valueOf(pexodeOptions.enableAshmem), Boolean.valueOf(pexodeOptions.inBitmap != null), Boolean.valueOf(pexodeOptions.incrementalDecode), pexodeResultDecode);
        if (DecodeHelper.resultEnd(pexodeResultDecode, pexodeOptions) || decoderResolveDecoderWithHeader == Singleton.INSTANCE.systemDecoder) {
            return pexodeResultDecode;
        }
        Decoder decoder = Singleton.INSTANCE.systemDecoder;
        if (mimeType2 == null || !decoder.isSupported(mimeType2) || (pexodeOptions.incrementalDecode && !decoder.canDecodeIncrementally(mimeType2))) {
            if (pexodeOptions.incrementalDecode) {
                throw new IncrementalDecodeException("incremental decoding not supported for type[" + mimeType2 + "] when degraded to system");
            }
            throw new NotSupportedException("type[" + mimeType2 + "] not supported when degraded to system");
        }
        if (!pexodeOptions.allowDegrade2System) {
            throw new DegradeNotAllowedException("unfortunately, system supported type[" + mimeType2 + "] but not allow degrading to system");
        }
        rewindableStream.rewind();
        pexodeOptions.enableAshmem = z12;
        pexodeOptions.inBitmap = bitmap;
        PexodeResult pexodeResultDecode2 = decoder.decode(rewindableStream, pexodeOptions, degradeEventListener);
        if (!pexodeOptions.cancelled) {
            degradeEventListener.onDegraded2System(DecodeHelper.resultOK(pexodeResultDecode2, pexodeOptions));
        }
        return pexodeResultDecode2;
    }

    public static void enableCancellability(boolean z12) {
        PexodeOptions.sEnabledCancellability = z12;
    }

    public static void forceDegrade2NoAshmem(boolean z12) {
        DecodeHelper.instance().forcedDegrade2NoAshmem = z12;
        FLog.w(TAG, "force degrading to no ashmem, result=%b", Boolean.valueOf(z12));
    }

    public static void forceDegrade2NoInBitmap(boolean z12) {
        DecodeHelper.instance().forcedDegrade2NoInBitmap = z12;
        FLog.w(TAG, "force degrading to no inBitmap, result=%b", Boolean.valueOf(z12));
    }

    public static void forceDegrade2System(boolean z12) {
        synchronized (Singleton.INSTANCE) {
            try {
                if (z12 == Singleton.INSTANCE.forcedDegrade2System) {
                    return;
                }
                FLog.w(TAG, "force degrading to system decoder, result=%b", Boolean.valueOf(z12));
                Singleton.INSTANCE.installedDecoders.remove(Singleton.INSTANCE.systemDecoder);
                if (z12) {
                    Singleton.INSTANCE.installedDecoders.add(0, Singleton.INSTANCE.systemDecoder);
                } else {
                    Singleton.INSTANCE.installedDecoders.add(Singleton.INSTANCE.systemDecoder);
                }
                Singleton.INSTANCE.forcedDegrade2System = z12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static List<Decoder> getAllSupportDecoders(MimeType mimeType) {
        ArrayList arrayList = new ArrayList();
        for (Decoder decoder : Singleton.INSTANCE.installedDecoders) {
            if (decoder.isSupported(mimeType)) {
                arrayList.add(decoder);
            }
        }
        return arrayList;
    }

    public static ForcedDegradationListener getForcedDegradationListener() {
        return Singleton.INSTANCE.mForcedDegradationListener;
    }

    public static void installDecoder(Decoder decoder) {
        synchronized (Singleton.INSTANCE) {
            try {
                if (Singleton.INSTANCE.forcedDegrade2System) {
                    Singleton.INSTANCE.installedDecoders.add(1, decoder);
                } else {
                    Singleton.INSTANCE.installedDecoders.add(0, decoder);
                }
                if (Singleton.INSTANCE.preparedContext != null) {
                    decoder.prepare(Singleton.INSTANCE.preparedContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean isAshmemSupported() {
        NdkCore.isSoInstalled();
        return false;
    }

    public static boolean isForcedDegrade2System() {
        return Singleton.INSTANCE.forcedDegrade2System;
    }

    public static boolean isInBitmapSupported() {
        return true;
    }

    public static int preferInputType(RewindableStream rewindableStream, MimeType mimeType, boolean z12) {
        int inputType = rewindableStream.getInputType();
        if (inputType != 1) {
            Decoder decoderResolveDecoderWithMimeType = resolveDecoderWithMimeType(mimeType);
            if (!decoderResolveDecoderWithMimeType.acceptInputType(inputType, mimeType, z12)) {
                return (inputType == 2 && decoderResolveDecoderWithMimeType.acceptInputType(3, mimeType, z12)) ? 3 : 1;
            }
        }
        return inputType;
    }

    public static void prepare(Context context) {
        synchronized (Singleton.INSTANCE) {
            try {
                Singleton.INSTANCE.preparedContext = context;
                SoInstallMgrSdk.init(context);
                NdkCore.prepare(context);
                Iterator<Decoder> it = Singleton.INSTANCE.installedDecoders.iterator();
                while (it.hasNext()) {
                    it.next().prepare(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static Decoder resolveDecoderWithHeader(RewindableStream rewindableStream, PexodeOptions pexodeOptions, int i12) throws IOException {
        byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(i12);
        pexodeOptions.tempHeaderBuffer = bArrOfferBytes;
        int i13 = 0;
        try {
            i13 = rewindableStream.read(bArrOfferBytes, 0, i12);
        } catch (IOException unused) {
        }
        rewindableStream.rewind();
        if (i13 > 0) {
            for (Decoder decoder : Singleton.INSTANCE.installedDecoders) {
                MimeType mimeTypeDetectMimeType = decoder.detectMimeType(pexodeOptions.tempHeaderBuffer);
                pexodeOptions.outMimeType = mimeTypeDetectMimeType;
                if (mimeTypeDetectMimeType != null) {
                    return decoder;
                }
            }
        }
        return Singleton.INSTANCE.systemDecoder;
    }

    private static Decoder resolveDecoderWithMimeType(MimeType mimeType) {
        if (mimeType != null) {
            for (Decoder decoder : Singleton.INSTANCE.installedDecoders) {
                if (decoder.isSupported(mimeType)) {
                    return decoder;
                }
            }
        }
        return Singleton.INSTANCE.systemDecoder;
    }

    public static void setBytesPool(BytesPool bytesPool) {
        DecodeHelper.instance().setBytesPool(bytesPool);
    }

    public static void setForcedDegradationListener(ForcedDegradationListener forcedDegradationListener) {
        Singleton.INSTANCE.mForcedDegradationListener = forcedDegradationListener;
    }

    public static void uninstallDecoder(Decoder decoder) {
        Singleton.INSTANCE.installedDecoders.remove(decoder);
    }

    private Pexode() {
        SystemDecoder systemDecoder = new SystemDecoder();
        this.systemDecoder = systemDecoder;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.installedDecoders = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new WebPDecoder());
        copyOnWriteArrayList.add(new GifDecoder());
        copyOnWriteArrayList.add(systemDecoder);
    }

    public static PexodeResult decode(@NonNull String str, @NonNull PexodeOptions pexodeOptions) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                PexodeResult pexodeResultDecode = decode(fileInputStream, pexodeOptions);
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                return pexodeResultDecode;
            } catch (IOException unused2) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static PexodeResult decode(@NonNull FileDescriptor fileDescriptor, @NonNull PexodeOptions pexodeOptions) throws PexodeException, IOException {
        return doDecode(new RewindableFileInputStream(new FileInputStream(fileDescriptor), 1048576), pexodeOptions, DecodeHelper.instance());
    }

    public static PexodeResult decode(@NonNull byte[] bArr, int i12, int i13, @NonNull PexodeOptions pexodeOptions) throws PexodeException, IOException {
        return doDecode(new RewindableByteArrayStream(bArr, i12, i13), pexodeOptions, DecodeHelper.instance());
    }

    public static PexodeResult decode(@NonNull InputStream inputStream, @NonNull PexodeOptions pexodeOptions) throws PexodeException, IOException {
        RewindableStream rewindableInputStream;
        RewindableStream rewindableStream;
        if (inputStream instanceof RewindableStream) {
            rewindableStream = (RewindableStream) inputStream;
        } else {
            if (inputStream instanceof FileInputStream) {
                rewindableInputStream = new RewindableFileInputStream((FileInputStream) inputStream, 1048576);
            } else {
                rewindableInputStream = new RewindableInputStream(inputStream, 1048576);
            }
            rewindableStream = rewindableInputStream;
        }
        return doDecode(rewindableStream, pexodeOptions, DecodeHelper.instance());
    }
}
