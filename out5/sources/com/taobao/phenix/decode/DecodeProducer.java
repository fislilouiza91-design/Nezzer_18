package com.taobao.phenix.decode;

import android.graphics.Rect;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.PexodeResult;
import com.taobao.pexode.entity.RewindableByteArrayStream;
import com.taobao.pexode.entity.RewindableFileInputStream;
import com.taobao.pexode.entity.RewindableInputStream;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.phenix.bitmap.BitmapPool;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.StreamUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.network.IncompleteResponseException;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.tcommon.core.Preconditions;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DecodeProducer extends BaseChainProducer<DecodedImage, EncodedImage, ImageRequest> implements RequestCancelListener<ImageRequest> {
    public DecodeProducer() {
        super(0, 1);
    }

    private void dispatchError(Consumer<DecodedImage, ImageRequest> consumer, boolean z, EncodedImage encodedImage, DecodeException decodeException) {
        Throwable incompleteResponseException;
        if (!z) {
            UnitedLog.e("Decoder", consumer.getContext(), "intermediate result decode error=%s, request not failed yet", decodeException);
            return;
        }
        decodeException.setLocalUri(consumer.getContext().getImageUriInfo().isLocalUri());
        if (encodedImage != null) {
            decodeException.dataFromDisk(encodedImage.fromDisk);
            if (!encodedImage.fromDisk && !encodedImage.completed && encodedImage.isAvailable()) {
                incompleteResponseException = decodeException;
                incompleteResponseException = decodeException;
                incompleteResponseException = decodeException;
                incompleteResponseException = decodeException;
                UnitedLog.w("Decoder", consumer.getContext(), "actual decode error=%s, convert to error=IncompleteContentError", decodeException);
                incompleteResponseException = new IncompleteResponseException();
            }
        }
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        incompleteResponseException = decodeException;
        consumer.onFailure(incompleteResponseException);
    }

    private EncodedImage inspectEncodedImage(EncodedImage encodedImage) {
        EncodedDataInspector encodedDataInspector = Phenix.instance().getEncodedDataInspector();
        if (encodedDataInspector == null) {
            return encodedImage;
        }
        EncodedData encodedDataInspectEncodedData = encodedDataInspector.inspectEncodedData(encodedImage.path, encodedImage);
        Preconditions.checkArgument(encodedDataInspectEncodedData != null && encodedDataInspectEncodedData.isAvailable(), "inspected data cannot be null or not available!");
        return encodedDataInspectEncodedData == encodedImage ? encodedImage : encodedImage.cloneExcept(encodedDataInspectEncodedData, encodedImage.sizeLevel).forceNoCache(true);
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<DecodedImage, ImageRequest> consumer) {
        return false;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) throws Throwable {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (EncodedImage) releasable);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer, com.taobao.rxm.consume.ChainConsumer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Object obj) throws Throwable {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (EncodedImage) obj);
    }

    @Override // com.taobao.rxm.request.RequestCancelListener
    public void onCancel(ImageRequest imageRequest) {
        UnitedLog.d("Decoder", imageRequest, "received cancellation", new Object[0]);
        PexodeOptions pexodeOptions = imageRequest.getPexodeOptions();
        if (pexodeOptions != null) {
            imageRequest.setPexodeOptions(null);
            UnitedLog.d("Decoder", imageRequest, "cancelled image decoding, result=%b", Boolean.valueOf(pexodeOptions.requestCancel()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x0301 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x0303 A[PHI: r7 r12
      0x0303: PHI (r7v18 boolean) = (r7v14 boolean), (r7v15 boolean), (r7v19 boolean) binds: [B:167:0x0301, B:178:0x031f, B:189:0x033b] A[DONT_GENERATE, DONT_INLINE]
      0x0303: PHI (r12v34 com.taobao.phenix.entity.EncodedImage) = 
      (r12v27 com.taobao.phenix.entity.EncodedImage)
      (r12v30 com.taobao.phenix.entity.EncodedImage)
      (r12v35 com.taobao.phenix.entity.EncodedImage)
     binds: [B:167:0x0301, B:178:0x031f, B:189:0x033b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x031f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0334 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x033b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176 A[Catch: UnsatisfiedLinkError -> 0x003d, OutOfMemoryError -> 0x0044, all -> 0x015b, TRY_ENTER, TryCatch #24 {all -> 0x015b, blocks: (B:92:0x01cd, B:57:0x0126, B:72:0x0176, B:74:0x017f, B:77:0x0188, B:79:0x018e, B:81:0x019c, B:83:0x01a1, B:84:0x01a7, B:88:0x01c1), top: B:208:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x017f A[Catch: UnsatisfiedLinkError -> 0x003d, OutOfMemoryError -> 0x0044, all -> 0x015b, TRY_LEAVE, TryCatch #24 {all -> 0x015b, blocks: (B:92:0x01cd, B:57:0x0126, B:72:0x0176, B:74:0x017f, B:77:0x0188, B:79:0x018e, B:81:0x019c, B:83:0x01a1, B:84:0x01a7, B:88:0x01c1), top: B:208:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1 A[Catch: UnsatisfiedLinkError -> 0x003d, OutOfMemoryError -> 0x0044, all -> 0x015b, TryCatch #24 {all -> 0x015b, blocks: (B:92:0x01cd, B:57:0x0126, B:72:0x0176, B:74:0x017f, B:77:0x0188, B:79:0x018e, B:81:0x019c, B:83:0x01a1, B:84:0x01a7, B:88:0x01c1), top: B:208:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v37 */
    public void consumeNewResult(Consumer<DecodedImage, ImageRequest> consumer, boolean z, EncodedImage encodedImage) throws Throwable {
        EncodedImage encodedImage2;
        DecodeProducer decodeProducer;
        EncodedImage encodedImage3;
        boolean z2;
        char c;
        char c2;
        RewindableStream rewindableInputStream;
        RewindableStream rewindableByteArrayStream;
        char c3;
        int i;
        BitmapPool bitmapPoolBuild;
        boolean z3;
        DecodedImage decodedImage;
        boolean zIsAvailable;
        boolean z4 = true;
        ImageRequest context = consumer.getContext();
        try {
            if (encodedImage == null) {
                decodeProducer = this;
                encodedImage3 = null;
                decodeProducer.dispatchError(consumer, z, encodedImage, new DecodeException(DecodeException.DecodedError.UNAVAILABLE_INPUT_ERROR));
                if (encodedImage != null) {
                    encodedImage.release();
                }
            }
            try {
                if (encodedImage.isAvailable()) {
                    onConsumeStart(consumer, z);
                    EncodedImage encodedImageInspectEncodedImage = inspectEncodedImage(encodedImage);
                    try {
                        if (encodedImageInspectEncodedImage.fromDisk) {
                            try {
                                try {
                                    context.getStatistics().mRspProcessStart = System.currentTimeMillis();
                                } catch (Throwable th) {
                                    th = th;
                                    decodeProducer = this;
                                    encodedImage2 = encodedImageInspectEncodedImage;
                                    z2 = true;
                                    UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                    decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                    if (z4 && encodedImage2 != null) {
                                        encodedImage2.release();
                                    }
                                    if (encodedImage != null || encodedImage == encodedImage2) {
                                    }
                                    encodedImage.release();
                                }
                            } catch (OutOfMemoryError e) {
                                e = e;
                                z2 = true;
                                decodeProducer = this;
                                encodedImage2 = encodedImageInspectEncodedImage;
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.OOM_ERROR, e));
                                if (z2) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                    encodedImage.release();
                                }
                            } catch (UnsatisfiedLinkError e2) {
                                e = e2;
                                z2 = true;
                                decodeProducer = this;
                                encodedImage2 = encodedImageInspectEncodedImage;
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                                if (z2 && encodedImage2 != null) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null && encodedImage != encodedImage2) {
                                    encodedImage.release();
                                }
                            }
                        }
                        try {
                            boolean zIsAshmemSupported = Pexode.isAshmemSupported();
                            PexodeOptions pexodeOptions = new PexodeOptions();
                            pexodeOptions.justDecodeBounds = true;
                            pexodeOptions.allowDegrade2System = true;
                            pexodeOptions.resourceValue = encodedImageInspectEncodedImage.resourceValue;
                            pexodeOptions.forceStaticIfAnimation = context.isForcedAnimationStatic();
                            if (encodedImageInspectEncodedImage.type == 1) {
                                c = 4;
                                c2 = 2;
                                rewindableByteArrayStream = new RewindableByteArrayStream(encodedImageInspectEncodedImage.bytes, encodedImageInspectEncodedImage.offset, encodedImageInspectEncodedImage.length);
                            } else {
                                c = 4;
                                c2 = 2;
                                InputStream inputStream = encodedImageInspectEncodedImage.inputStream;
                                if (inputStream instanceof FileInputStream) {
                                    rewindableInputStream = new RewindableFileInputStream((FileInputStream) inputStream, 1048576);
                                } else {
                                    rewindableInputStream = new RewindableInputStream(inputStream, 1048576);
                                }
                                rewindableByteArrayStream = rewindableInputStream;
                            }
                            Pexode.decode(rewindableByteArrayStream, pexodeOptions);
                            rewindableByteArrayStream.rewind();
                            encodedImageInspectEncodedImage.setMimeType(pexodeOptions.outMimeType);
                            if (z) {
                                context.getStatistics().setCompressFormat(encodedImageInspectEncodedImage.getMimeType());
                            }
                            int iPreferInputType = Pexode.preferInputType(rewindableByteArrayStream, pexodeOptions.outMimeType, zIsAshmemSupported);
                            if (iPreferInputType != rewindableByteArrayStream.getInputType()) {
                                if (iPreferInputType == 3) {
                                    rewindableByteArrayStream.back2StreamType();
                                }
                                if (iPreferInputType == 1) {
                                    EncodedData bytes = StreamUtil.readBytes(rewindableByteArrayStream, Phenix.instance().bytesPoolBuilder().build(), new int[]{encodedImageInspectEncodedImage.length});
                                    rewindableByteArrayStream = new RewindableByteArrayStream(bytes.bytes, bytes.offset, bytes.length);
                                }
                            }
                            MimeType mimeType = pexodeOptions.outMimeType;
                            if (mimeType == null || !mimeType.isAnimation()) {
                                int maxViewWidth = context.getMaxViewWidth();
                                int maxViewHeight = context.getMaxViewHeight();
                                if (pexodeOptions.resourceValue == null) {
                                    try {
                                        try {
                                            if (!pexodeOptions.isSizeAvailable() || (maxViewWidth == 0 && maxViewHeight == 0)) {
                                                c3 = 3;
                                            } else {
                                                c3 = 3;
                                                try {
                                                    try {
                                                        int iFindBestSampleSize = SizeUtil.findBestSampleSize(pexodeOptions.outWidth, pexodeOptions.outHeight, SizeUtil.getResizedDimension(maxViewWidth, maxViewHeight, pexodeOptions.outWidth, pexodeOptions.outHeight), SizeUtil.getResizedDimension(maxViewHeight, maxViewWidth, pexodeOptions.outHeight, pexodeOptions.outWidth));
                                                        pexodeOptions.sampleSize = iFindBestSampleSize;
                                                        Integer numValueOf = Integer.valueOf(iFindBestSampleSize);
                                                        Integer numValueOf2 = Integer.valueOf(maxViewWidth);
                                                        Integer numValueOf3 = Integer.valueOf(maxViewHeight);
                                                        Integer numValueOf4 = Integer.valueOf(pexodeOptions.outWidth);
                                                        Integer numValueOf5 = Integer.valueOf(pexodeOptions.outHeight);
                                                        Object[] objArr = new Object[5];
                                                        objArr[0] = numValueOf;
                                                        objArr[1] = numValueOf2;
                                                        objArr[c2] = numValueOf3;
                                                        objArr[3] = numValueOf4;
                                                        objArr[c] = numValueOf5;
                                                        UnitedLog.d("Decoder", context, "limit with maxSize, sampleSize=%d, maxSize=%dx%d, actualSize=%dx%d", objArr);
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z4 = true;
                                                        decodeProducer = this;
                                                        encodedImage2 = encodedImageInspectEncodedImage;
                                                        z2 = true;
                                                        UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                                        decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                                        if (z4) {
                                                            encodedImage2.release();
                                                        }
                                                        if (encodedImage != null) {
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z4 = true;
                                                    decodeProducer = this;
                                                    encodedImage2 = encodedImageInspectEncodedImage;
                                                    z2 = true;
                                                    UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                                    decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                                    if (z4) {
                                                        encodedImage2.release();
                                                    }
                                                    if (encodedImage != null) {
                                                    }
                                                }
                                            }
                                            if (encodedImageInspectEncodedImage.type != 1) {
                                                pexodeOptions.outPadding = new Rect();
                                            }
                                            if (zIsAshmemSupported) {
                                                pexodeOptions.enableAshmem = true;
                                                pexodeOptions.allowDegrade2NoAshmem = true;
                                            }
                                            if (pexodeOptions.resourceValue == null && Pexode.isInBitmapSupported() && (bitmapPoolBuild = Phenix.instance().bitmapPoolBuilder().build()) != null) {
                                                if (pexodeOptions.sampleSize > 1) {
                                                    Pexode.decode(rewindableByteArrayStream, pexodeOptions);
                                                    rewindableByteArrayStream.rewind();
                                                }
                                                pexodeOptions.inBitmap = bitmapPoolBuild.getFromPool(pexodeOptions.outWidth, pexodeOptions.outHeight, PexodeOptions.CONFIG);
                                                pexodeOptions.allowDegrade2NoInBitmap = true;
                                                ImageStatistics statistics = context.getStatistics();
                                                if (pexodeOptions.inBitmap != null) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                statistics.onBitmapPoolLookedUp(z3);
                                            }
                                            i = 0;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (OutOfMemoryError e3) {
                                        e = e3;
                                        z2 = true;
                                        decodeProducer = this;
                                        encodedImage2 = encodedImageInspectEncodedImage;
                                    } catch (UnsatisfiedLinkError e4) {
                                        e = e4;
                                        z2 = true;
                                        decodeProducer = this;
                                        encodedImage2 = encodedImageInspectEncodedImage;
                                        decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                                        if (z2) {
                                            encodedImage2.release();
                                        }
                                        if (encodedImage != null) {
                                            encodedImage.release();
                                        }
                                    }
                                } else {
                                    c3 = 3;
                                    if (encodedImageInspectEncodedImage.type != 1) {
                                        pexodeOptions.outPadding = new Rect();
                                    }
                                    if (zIsAshmemSupported) {
                                        pexodeOptions.enableAshmem = true;
                                        pexodeOptions.allowDegrade2NoAshmem = true;
                                    }
                                    if (pexodeOptions.resourceValue == null) {
                                        if (pexodeOptions.sampleSize > 1) {
                                            Pexode.decode(rewindableByteArrayStream, pexodeOptions);
                                            rewindableByteArrayStream.rewind();
                                        }
                                        pexodeOptions.inBitmap = bitmapPoolBuild.getFromPool(pexodeOptions.outWidth, pexodeOptions.outHeight, PexodeOptions.CONFIG);
                                        pexodeOptions.allowDegrade2NoInBitmap = true;
                                        ImageStatistics statistics2 = context.getStatistics();
                                        if (pexodeOptions.inBitmap != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        statistics2.onBitmapPoolLookedUp(z3);
                                    }
                                    i = 0;
                                }
                            } else {
                                i = 0;
                                c3 = 3;
                            }
                            pexodeOptions.justDecodeBounds = i;
                            if (context.isCancelled()) {
                                UnitedLog.i("Decoder", context, "request is cancelled before image decoding", new Object[i]);
                                consumer.onCancellation();
                                encodedImageInspectEncodedImage.release();
                                if (encodedImage != encodedImageInspectEncodedImage) {
                                    encodedImage.release();
                                    return;
                                }
                                return;
                            }
                            context.setPexodeOptions(pexodeOptions);
                            decodeProducer = this;
                            try {
                                context.registerCancelListener(decodeProducer);
                                PexodeResult pexodeResultDecode = Pexode.decode(rewindableByteArrayStream, pexodeOptions);
                                context.unregisterCancelListener(decodeProducer);
                                context.setPexodeOptions(null);
                                if (pexodeResultDecode != null) {
                                    decodedImage = new DecodedImage(encodedImageInspectEncodedImage, pexodeResultDecode.bitmap, pexodeResultDecode.animated, pexodeOptions.outPadding);
                                    zIsAvailable = decodedImage.isAvailable();
                                } else {
                                    decodedImage = null;
                                    zIsAvailable = false;
                                }
                                decodeProducer.onConsumeFinish(consumer, zIsAvailable, z);
                                if (!zIsAvailable) {
                                    UnitedLog.e("Decoder", context, "decoded image not available, cancelled=%b, mimeType=%s", Boolean.valueOf(context.isCancelled()), pexodeOptions.outMimeType);
                                    decodeProducer.dispatchError(consumer, z, encodedImageInspectEncodedImage, new DecodeException(DecodeException.DecodedError.UNAVAILABLE_OUTPUT_ERROR, "result image null, WxH=" + pexodeOptions.outWidth + "x" + pexodeOptions.outHeight));
                                    encodedImageInspectEncodedImage.release();
                                    if (encodedImage != encodedImageInspectEncodedImage) {
                                        encodedImage.release();
                                        return;
                                    }
                                    return;
                                }
                                try {
                                    consumer.onNewResult(decodedImage, z);
                                    Integer numValueOf6 = Integer.valueOf(pexodeOptions.outWidth);
                                    Integer numValueOf7 = Integer.valueOf(pexodeOptions.outHeight);
                                    MimeType mimeType2 = pexodeOptions.outMimeType;
                                    Object[] objArr2 = new Object[4];
                                    objArr2[0] = decodedImage;
                                    objArr2[1] = numValueOf6;
                                    objArr2[2] = numValueOf7;
                                    objArr2[c3] = mimeType2;
                                    UnitedLog.d("Decoder", context, "decode complete, result=%s, WxH=%dx%d, mimeType=%s", objArr2);
                                    if (encodedImage != encodedImageInspectEncodedImage) {
                                        encodedImage.release();
                                        return;
                                    }
                                    return;
                                } catch (OutOfMemoryError e5) {
                                    e = e5;
                                    encodedImage2 = encodedImageInspectEncodedImage;
                                    z2 = false;
                                } catch (UnsatisfiedLinkError e6) {
                                    e = e6;
                                    encodedImage2 = encodedImageInspectEncodedImage;
                                    z2 = false;
                                    decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                                    if (z2) {
                                        encodedImage2.release();
                                    }
                                    if (encodedImage != null) {
                                        encodedImage.release();
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    encodedImage2 = encodedImageInspectEncodedImage;
                                    z4 = false;
                                    z2 = true;
                                    UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                    decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                    if (z4) {
                                        encodedImage2.release();
                                    }
                                    if (encodedImage != null) {
                                    }
                                }
                            } catch (OutOfMemoryError e7) {
                                e = e7;
                                encodedImage2 = encodedImageInspectEncodedImage;
                                z2 = true;
                            } catch (UnsatisfiedLinkError e8) {
                                e = e8;
                                encodedImage2 = encodedImageInspectEncodedImage;
                                z2 = true;
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                                if (z2) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                    encodedImage.release();
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                encodedImage2 = encodedImageInspectEncodedImage;
                                z4 = true;
                                z2 = true;
                                UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                if (z4) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                }
                            }
                        } catch (OutOfMemoryError e9) {
                            e = e9;
                            decodeProducer = this;
                        } catch (UnsatisfiedLinkError e10) {
                            e = e10;
                            decodeProducer = this;
                        } catch (Throwable th7) {
                            th = th7;
                            decodeProducer = this;
                        }
                    } catch (OutOfMemoryError e11) {
                        e = e11;
                        decodeProducer = this;
                    } catch (UnsatisfiedLinkError e12) {
                        e = e12;
                        decodeProducer = this;
                    } catch (Throwable th8) {
                        th = th8;
                        decodeProducer = this;
                    }
                    encodedImage2 = encodedImageInspectEncodedImage;
                    z2 = true;
                    decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.OOM_ERROR, e));
                    if (z2 && encodedImage2 != null) {
                        encodedImage2.release();
                    }
                    if (encodedImage != null && encodedImage != encodedImage2) {
                        encodedImage.release();
                    }
                } else {
                    decodeProducer = this;
                    encodedImage3 = null;
                    try {
                        try {
                            try {
                                decodeProducer.dispatchError(consumer, z, encodedImage, new DecodeException(DecodeException.DecodedError.UNAVAILABLE_INPUT_ERROR));
                                if (encodedImage != null) {
                                    encodedImage.release();
                                }
                            } catch (OutOfMemoryError e13) {
                                e = e13;
                                encodedImage2 = encodedImage3;
                                z2 = true;
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.OOM_ERROR, e));
                                if (z2) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                    encodedImage.release();
                                }
                            } catch (UnsatisfiedLinkError e14) {
                                e = e14;
                                encodedImage2 = encodedImage3;
                                z2 = true;
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                                if (z2) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                    encodedImage.release();
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            encodedImage2 = encodedImage3;
                            z4 = true;
                            try {
                                z2 = true;
                                UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                                if (z4) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null) {
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                if (z4 && encodedImage2 != null) {
                                    encodedImage2.release();
                                }
                                if (encodedImage != null && encodedImage != encodedImage2) {
                                    encodedImage.release();
                                }
                                throw th;
                            }
                        }
                    } catch (OutOfMemoryError e15) {
                        e = e15;
                        z2 = true;
                        encodedImage2 = null;
                    } catch (UnsatisfiedLinkError e16) {
                        e = e16;
                        z2 = true;
                        encodedImage2 = null;
                        decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                        if (z2) {
                            encodedImage2.release();
                        }
                        if (encodedImage != null) {
                            encodedImage.release();
                        }
                    }
                }
            } catch (OutOfMemoryError e17) {
                e = e17;
                decodeProducer = this;
                encodedImage3 = null;
                encodedImage2 = encodedImage3;
                z2 = true;
                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.OOM_ERROR, e));
                if (z2) {
                    encodedImage2.release();
                }
                if (encodedImage != null) {
                    encodedImage.release();
                }
            } catch (UnsatisfiedLinkError e18) {
                e = e18;
                decodeProducer = this;
                encodedImage3 = null;
                encodedImage2 = encodedImage3;
                z2 = true;
                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNLINK_SO_ERROR, e));
                if (z2) {
                    encodedImage2.release();
                }
                if (encodedImage != null) {
                    encodedImage.release();
                }
            } catch (Throwable th11) {
                th = th11;
                decodeProducer = this;
                encodedImage3 = null;
                encodedImage2 = encodedImage3;
                z4 = true;
                z2 = true;
                UnitedLog.e("Decoder", context, "unknown error, throwable=%s", th);
                decodeProducer.dispatchError(consumer, z, encodedImage2, new DecodeException(DecodeException.DecodedError.UNKNOWN_ERROR, th));
                if (z4) {
                    encodedImage2.release();
                }
                if (encodedImage != null) {
                }
            }
        } catch (Throwable th12) {
            th = th12;
            z4 = z2;
        }
    }
}
