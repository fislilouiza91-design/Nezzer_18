package com.taobao.phenix.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.DecodedImage;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;
import com.taobao.tao.messagekit.base.network.AccsConnection;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BitmapProcessProducer extends BaseChainProducer<DecodedImage, DecodedImage, ImageRequest> {
    public BitmapProcessProducer() {
        super(0, 2);
    }

    private byte[] compressScaledBitmap(ImageRequest imageRequest, Bitmap bitmap, EncodedImage encodedImage) {
        MimeType mimeType = encodedImage.getMimeType();
        byte[] byteArray = null;
        if (mimeType != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(AccsConnection.DATA_PACKAGE_MAX);
            if (DefaultMimeTypes.PNG.isSame(mimeType) || DefaultMimeTypes.PNG_A.isSame(mimeType)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            } else if (DefaultMimeTypes.JPEG.isSame(mimeType)) {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            } else if ((DefaultMimeTypes.WEBP.isSame(mimeType) || DefaultMimeTypes.WEBP_A.isSame(mimeType)) && Pexode.canSystemSupport(mimeType)) {
                bitmap.compress(Bitmap.CompressFormat.WEBP, 100, byteArrayOutputStream);
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                UnitedLog.dp("BitmapProcess", encodedImage.path, "compress target bitmap into webp byte array", new Object[0]);
                MimeType mimeType2 = DefaultMimeTypes.WEBP_A;
                if (!mimeType2.isSame(mimeType) || mimeType2.isMyHeader(byteArray2)) {
                    byteArray = byteArray2;
                } else {
                    UnitedLog.wp("BitmapProcess", encodedImage.path, "lost alpha-channel when compress bitmap[ARGB8888 WebP], API-LEVEL=%d", Integer.valueOf(Build.VERSION.SDK_INT));
                }
            }
        }
        UnitedLog.d("BitmapProcess", imageRequest, "compress image with bitmap, result=%B, format=%s", Boolean.valueOf(byteArray != null), mimeType);
        return byteArray;
    }

    private Bitmap scaleLargeBitmap(Bitmap bitmap, EncodedImage encodedImage) {
        int i;
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            i2 = encodedImage.targetWidth;
            i = (height * i2) / width;
        } else {
            i = encodedImage.targetHeight;
            i2 = (width * i) / height;
        }
        if (width <= i2 && height <= i) {
            UnitedLog.ip("BitmapProcess", encodedImage.path, "skip to scale from large bitmap, target(%d) >= actual(%d)", Integer.valueOf(i2), Integer.valueOf(width));
            return null;
        }
        try {
            UnitedLog.dp("BitmapProcess", encodedImage.path, "scale down from large bitmap, target(%d) < actual(%d)", Integer.valueOf(i2), Integer.valueOf(width));
            return Bitmap.createScaledBitmap(bitmap, i2, i, true);
        } catch (Throwable th) {
            UnitedLog.wp("BitmapProcess", encodedImage.path, "error happen when scaling bitmap, throwable=%s", th);
            return null;
        }
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<DecodedImage, ImageRequest> consumer) {
        return false;
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Releasable releasable) {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (DecodedImage) releasable);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    public void resultImage(Consumer<DecodedImage, ImageRequest> consumer, DecodedImage decodedImage, boolean z) {
        DecodedImage decodedImage2;
        Bitmap bitmapProcess;
        ImageRequest context = consumer.getContext();
        onConsumeStart(consumer, z);
        if (z && decodedImage.isStaticBitmap()) {
            Bitmap bitmap = decodedImage.getBitmap();
            BitmapProcessor[] bitmapProcessors = context.getBitmapProcessors();
            if (bitmapProcessors == null || bitmapProcessors.length <= 0) {
                bitmapProcess = bitmap;
            } else {
                bitmapProcess = bitmap;
                for (BitmapProcessor bitmapProcessor : bitmapProcessors) {
                    bitmapProcess = bitmapProcessor.process(context.getPath(), BitmapSupplier.getInstance(), bitmapProcess);
                    if (bitmapProcess == null) {
                        decodedImage.release();
                        consumer.onFailure(new Throwable("processed result bitmap cannot be null!"));
                        return;
                    }
                }
                UnitedLog.d("BitmapProcess", context, "bitmap processors call, length=%d", Integer.valueOf(bitmapProcessors.length));
            }
            if (bitmap != bitmapProcess) {
                decodedImage2 = new DecodedImage(decodedImage.getEncodedImage(), bitmapProcess);
            } else {
                decodedImage2 = decodedImage;
            }
        } else {
            decodedImage2 = decodedImage;
        }
        onConsumeFinish(consumer, decodedImage2 != decodedImage, z);
        consumer.onNewResult(decodedImage2, z);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer, com.taobao.rxm.consume.ChainConsumer
    public /* bridge */ /* synthetic */ void consumeNewResult(Consumer consumer, boolean z, Object obj) {
        consumeNewResult((Consumer<DecodedImage, ImageRequest>) consumer, z, (DecodedImage) obj);
    }

    public void consumeNewResult(Consumer<DecodedImage, ImageRequest> consumer, boolean z, DecodedImage decodedImage) {
        EncodedImage encodedImage = decodedImage.getEncodedImage();
        if (decodedImage.isStaticBitmap() && encodedImage.sizeLevel == 4) {
            ImageRequest context = consumer.getContext();
            if (z) {
                onConductStart(consumer);
            }
            Bitmap bitmap = decodedImage.getBitmap();
            Bitmap bitmapScaleLargeBitmap = scaleLargeBitmap(bitmap, encodedImage);
            if (bitmapScaleLargeBitmap != null) {
                UnitedLog.d("BitmapProcess", context, "scale bitmap, new size=%d, old size=%d", Integer.valueOf(SizeUtil.getBitmapSize(bitmapScaleLargeBitmap)), Integer.valueOf(SizeUtil.getBitmapSize(bitmap)));
                if (bitmapScaleLargeBitmap != bitmap) {
                    bitmap.recycle();
                }
                byte[] bArrCompressScaledBitmap = compressScaledBitmap(context, bitmapScaleLargeBitmap, encodedImage);
                if (bArrCompressScaledBitmap != null && bArrCompressScaledBitmap.length > 0) {
                    encodedImage.release();
                    encodedImage = encodedImage.cloneExcept(new EncodedData(bArrCompressScaledBitmap, 0, bArrCompressScaledBitmap.length), 1, true);
                }
                decodedImage = new DecodedImage(encodedImage, bitmapScaleLargeBitmap);
            }
            if (z) {
                onConductFinish(consumer, bitmapScaleLargeBitmap != null);
            }
            resultImage(consumer, decodedImage, z);
            return;
        }
        resultImage(consumer, decodedImage, z);
    }
}
