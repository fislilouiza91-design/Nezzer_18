package com.taobao.message.opensdk.media.image;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.ExifInterface;
import androidx.annotation.NonNull;
import c1.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.phenix.bitmap.BitmapProcessor;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.SchemeInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExifBitmapProcessor implements BitmapProcessor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.phenix.bitmap.BitmapProcessor
    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "581558701") ? (String) iSurgeon.surgeon$dispatch("581558701", new Object[]{this}) : "exifUnique";
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.taobao.phenix.bitmap.BitmapProcessor
    public Bitmap process(@NonNull String str, @NonNull BitmapProcessor.BitmapSupplier bitmapSupplier, @NonNull Bitmap bitmap) {
        InputStream inputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-990993414")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-990993414", new Object[]{this, str, bitmapSupplier, bitmap});
        }
        try {
            SchemeInfo schemeInfo = SchemeInfo.parse(str);
            if (schemeInfo.isLocalUri()) {
                Matrix matrix = new Matrix();
                switch (new ExifInterface(schemeInfo.baseName).getAttributeInt("Orientation", 6)) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        if (bitmap != null) {
                            try {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap;
                            } catch (OutOfMemoryError e) {
                                e.printStackTrace();
                                return null;
                            }
                        }
                        return bitmap;
                    case 3:
                        matrix.setRotate(180.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap2;
                        }
                        return bitmap;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap3;
                        }
                        return bitmap;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap4;
                        }
                        return bitmap;
                    case 6:
                        matrix.setRotate(90.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap5;
                        }
                        return bitmap;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap6 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap6;
                        }
                        return bitmap;
                    case 8:
                        matrix.setRotate(-90.0f);
                        if (bitmap != null) {
                            Bitmap bitmapCreateBitmap7 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            bitmap.recycle();
                            return bitmapCreateBitmap7;
                        }
                        return bitmap;
                    default:
                        return bitmap;
                }
            }
            ResponseData responseDataFetchDiskCache = Phenix.instance().fetchDiskCache(null, str, 0, false);
            if (responseDataFetchDiskCache != null && responseDataFetchDiskCache.inputStream != null) {
                Matrix matrix2 = new Matrix();
                try {
                    switch (h.a(responseDataFetchDiskCache.inputStream).getAttributeInt("Orientation", 6)) {
                        case 1:
                            inputStream = responseDataFetchDiskCache.inputStream;
                            inputStream.close();
                            return bitmap;
                        case 2:
                            matrix2.setScale(-1.0f, 1.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                try {
                                    Bitmap bitmapCreateBitmap8 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                    bitmap.recycle();
                                    return bitmapCreateBitmap8;
                                } catch (OutOfMemoryError e2) {
                                    e2.printStackTrace();
                                    return null;
                                }
                            }
                            break;
                        case 3:
                            matrix2.setRotate(180.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap9 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap9;
                            }
                            break;
                        case 4:
                            matrix2.setRotate(180.0f);
                            matrix2.postScale(-1.0f, 1.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap10 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap10;
                            }
                            break;
                        case 5:
                            matrix2.setRotate(90.0f);
                            matrix2.postScale(-1.0f, 1.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap11 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap11;
                            }
                            break;
                        case 6:
                            matrix2.setRotate(90.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap12 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap12;
                            }
                            break;
                        case 7:
                            matrix2.setRotate(-90.0f);
                            matrix2.postScale(-1.0f, 1.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap13 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap13;
                            }
                            break;
                        case 8:
                            matrix2.setRotate(-90.0f);
                            responseDataFetchDiskCache.inputStream.close();
                            if (bitmap != null) {
                                Bitmap bitmapCreateBitmap14 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                bitmap.recycle();
                                return bitmapCreateBitmap14;
                            }
                            break;
                        default:
                            inputStream = responseDataFetchDiskCache.inputStream;
                            inputStream.close();
                            return bitmap;
                    }
                } catch (Throwable th) {
                    responseDataFetchDiskCache.inputStream.close();
                    throw th;
                }
            }
            return bitmap;
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }
}
