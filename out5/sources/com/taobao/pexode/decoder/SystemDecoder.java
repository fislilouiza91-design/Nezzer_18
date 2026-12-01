package com.taobao.pexode.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.taobao.pexode.DecodeHelper;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.tcommon.log.FLog;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SystemDecoder implements Decoder {
    private Context mContext;
    private static final boolean sIsWebPSupported = true;
    private static final boolean sIsWebPASupported = true;

    private static void checkInputSafety(RewindableStream rewindableStream, PexodeOptions pexodeOptions) throws PexodeException {
        rewindableStream.getInputType();
        if (rewindableStream.getInputType() == 3) {
            if (pexodeOptions.enableAshmem) {
                FLog.w(Pexode.TAG, "cannot use ashmem when system decoding with input stream(justBounds=%b), disabled already!", Boolean.valueOf(pexodeOptions.justDecodeBounds));
                pexodeOptions.enableAshmem = false;
            }
            if (!DefaultMimeTypes.WEBP.isSame(pexodeOptions.outMimeType) || sIsWebPASupported) {
                return;
            }
            FLog.e(Pexode.TAG, "maybe error black image when system decoding webp with input stream(justBounds=%b)!", Boolean.valueOf(pexodeOptions.justDecodeBounds));
        }
    }

    public static int max(int... iArr) {
        int i = iArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 > i) {
                i = i3;
            }
        }
        return i;
    }

    private static BitmapFactory.Options newSystemOptions(PexodeOptions pexodeOptions) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = pexodeOptions.justDecodeBounds;
        if (!DecodeHelper.instance().forcedDegrade2NoInBitmap) {
            options.inBitmap = pexodeOptions.inBitmap;
        }
        if (pexodeOptions.isSizeAvailable()) {
            options.outWidth = pexodeOptions.outWidth;
            options.outHeight = pexodeOptions.outHeight;
        }
        MimeType mimeType = pexodeOptions.outMimeType;
        if (mimeType != null) {
            options.outMimeType = mimeType.toString();
        }
        options.inSampleSize = pexodeOptions.sampleSize;
        options.inDither = true;
        options.inPreferredConfig = PexodeOptions.CONFIG;
        setupAshmemOptions(options, !DecodeHelper.instance().forcedDegrade2NoAshmem && pexodeOptions.enableAshmem);
        DecodeHelper.setUponSysOptions(pexodeOptions, options);
        return options;
    }

    public static void setupAshmemOptions(BitmapFactory.Options options, boolean z) {
        options.inMutable = true;
        if (options.inJustDecodeBounds) {
            return;
        }
        options.inPurgeable = z;
        options.inInputShareable = z;
    }

    private static void updateFromSysOptions(PexodeOptions pexodeOptions, BitmapFactory.Options options) {
        pexodeOptions.outWidth = options.outWidth;
        pexodeOptions.outHeight = options.outHeight;
        DecodeHelper.setUponSysOptions(pexodeOptions, null);
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean acceptInputType(int i, MimeType mimeType, boolean z) {
        if (i != 3) {
            return true;
        }
        if (z) {
            return false;
        }
        return !DefaultMimeTypes.WEBP.isSame(mimeType) || sIsWebPASupported;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean canDecodeIncrementally(MimeType mimeType) {
        return false;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public PexodeResult decode(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException {
        Bitmap bitmapDecodeByteArray;
        checkInputSafety(rewindableStream, pexodeOptions);
        BitmapFactory.Options optionsNewSystemOptions = newSystemOptions(pexodeOptions);
        boolean z = optionsNewSystemOptions.inPurgeable && optionsNewSystemOptions.inInputShareable;
        boolean z2 = optionsNewSystemOptions.inBitmap != null;
        try {
            int inputType = rewindableStream.getInputType();
            if (inputType == 1) {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(rewindableStream.getBuffer(), rewindableStream.getBufferOffset(), rewindableStream.getBufferLength(), optionsNewSystemOptions);
            } else if (inputType == 2) {
                bitmapDecodeByteArray = BitmapFactory.decodeFileDescriptor(rewindableStream.getFD(), pexodeOptions.outPadding, optionsNewSystemOptions);
            } else if (pexodeOptions.resourceValue != null) {
                Context context = this.mContext;
                bitmapDecodeByteArray = BitmapFactory.decodeResourceStream(context != null ? context.getResources() : null, pexodeOptions.resourceValue, rewindableStream, pexodeOptions.outPadding, optionsNewSystemOptions);
            } else {
                bitmapDecodeByteArray = BitmapFactory.decodeStream(rewindableStream, pexodeOptions.outPadding, optionsNewSystemOptions);
            }
            try {
                updateFromSysOptions(pexodeOptions, optionsNewSystemOptions);
            } catch (Exception e) {
                e = e;
                FLog.e(Pexode.TAG, "SystemDecoder type=%d, error=%s", Integer.valueOf(rewindableStream.getInputType()), e);
            }
        } catch (Exception e2) {
            e = e2;
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray != null && z) {
            try {
                NdkCore.nativePinBitmap(bitmapDecodeByteArray);
            } catch (Throwable th) {
                FLog.e(Pexode.TAG, "NdkCore nativePinBitmap error=%s", th);
                bitmapDecodeByteArray = null;
            }
        }
        PexodeResult pexodeResultWrap = PexodeResult.wrap(bitmapDecodeByteArray);
        if (!DecodeHelper.resultEnd(pexodeResultWrap, pexodeOptions)) {
            if (z && pexodeOptions.allowDegrade2NoAshmem) {
                rewindableStream.rewind();
                pexodeOptions.enableAshmem = false;
                pexodeResultWrap = decode(rewindableStream, pexodeOptions, degradeEventListener);
                if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
                    degradeEventListener.onDegraded2NoAshmem(DecodeHelper.resultOK(pexodeResultWrap, pexodeOptions));
                }
            } else if (z2 && pexodeOptions.allowDegrade2NoInBitmap) {
                rewindableStream.rewind();
                pexodeOptions.inBitmap = null;
                pexodeResultWrap = decode(rewindableStream, pexodeOptions, degradeEventListener);
                if (!DecodeHelper.cancelledInOptions(pexodeOptions)) {
                    degradeEventListener.onDegraded2NoInBitmap(DecodeHelper.resultOK(pexodeResultWrap, pexodeOptions));
                }
            }
        }
        return pexodeResultWrap;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public MimeType detectMimeType(byte[] bArr) {
        if (sIsWebPSupported) {
            MimeType mimeType = DefaultMimeTypes.WEBP;
            if (mimeType.isMyHeader(bArr)) {
                return mimeType;
            }
        }
        MimeType mimeType2 = DefaultMimeTypes.JPEG;
        if (mimeType2.isMyHeader(bArr)) {
            return mimeType2;
        }
        MimeType mimeType3 = DefaultMimeTypes.PNG;
        if (mimeType3.isMyHeader(bArr)) {
            return mimeType3;
        }
        MimeType mimeType4 = DefaultMimeTypes.PNG_A;
        if (mimeType4.isMyHeader(bArr)) {
            return mimeType4;
        }
        if (sIsWebPASupported) {
            MimeType mimeType5 = DefaultMimeTypes.WEBP_A;
            if (mimeType5.isMyHeader(bArr)) {
                return mimeType5;
            }
        }
        MimeType mimeType6 = DefaultMimeTypes.BMP;
        if (mimeType6.isMyHeader(bArr)) {
            return mimeType6;
        }
        return null;
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public boolean isSupported(MimeType mimeType) {
        if (mimeType == null) {
            return false;
        }
        if ((sIsWebPSupported && mimeType.isSame(DefaultMimeTypes.WEBP)) || mimeType.isSame(DefaultMimeTypes.JPEG) || mimeType.isSame(DefaultMimeTypes.PNG) || mimeType.isSame(DefaultMimeTypes.PNG_A)) {
            return true;
        }
        return (sIsWebPASupported && mimeType.isSame(DefaultMimeTypes.WEBP_A)) || mimeType.isSame(DefaultMimeTypes.BMP);
    }

    @Override // com.taobao.pexode.decoder.Decoder
    public void prepare(Context context) {
        this.mContext = context;
    }

    public String toString() {
        return "SystemDecoder@" + Integer.toHexString(hashCode());
    }
}
