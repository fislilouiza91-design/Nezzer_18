package com.taobao.phenix.loader.file;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.entity.EncodedImage;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageUriInfo;
import com.taobao.phenix.request.SchemeInfo;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.BaseChainProducer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocalImageProducer extends BaseChainProducer<EncodedImage, EncodedImage, ImageRequest> {
    private static final int LOCAL_TYPE = 1;
    private static final int NETWORK_TYPE = 0;
    private static final int SECONDARY_LOCAL_TYPE = 2;
    private final FileLoader mFileLoader;

    public LocalImageProducer(FileLoader fileLoader) {
        super(1, 0);
        this.mFileLoader = fileLoader;
    }

    private EncodedData readLocalData(Consumer<EncodedImage, ImageRequest> consumer, boolean z, SchemeInfo schemeInfo, String str) throws Exception {
        ImageRequest context = consumer.getContext();
        ResponseData responseDataLoad = this.mFileLoader.load(schemeInfo, str, context.getLoaderExtras());
        if (context.isCancelled()) {
            UnitedLog.i("LocalFile", context, "Request is cancelled before reading file", new Object[0]);
            consumer.onCancellation();
            responseDataLoad.release();
            return null;
        }
        StreamResultHandler streamResultHandler = new StreamResultHandler(consumer, responseDataLoad.length, z ? 0 : context.getProgressUpdateStep());
        EncodedData encodedDataTransformFrom = EncodedData.transformFrom(responseDataLoad, streamResultHandler);
        if (streamResultHandler.isCancellationCalled()) {
            return null;
        }
        return encodedDataTransformFrom;
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<EncodedImage, ImageRequest> consumer) {
        char c;
        String str;
        EncodedData encodedData;
        boolean z;
        ImageRequest context = consumer.getContext();
        ImageUriInfo imageUriInfo = context.getImageUriInfo();
        ImageUriInfo secondaryUriInfo = context.getSecondaryUriInfo();
        SchemeInfo schemeInfo = imageUriInfo.getSchemeInfo();
        if (schemeInfo.isLocalUri()) {
            c = 1;
        } else {
            c = (secondaryUriInfo == null || !secondaryUriInfo.getSchemeInfo().isLocalUri()) ? (char) 0 : (char) 2;
        }
        if (c == 0) {
            return false;
        }
        String path = imageUriInfo.getPath();
        onConductStart(consumer);
        EncodedData localData = null;
        if (c != 1) {
            if (c == 2) {
                try {
                    path = secondaryUriInfo.getPath();
                    localData = readLocalData(consumer, true, secondaryUriInfo.getSchemeInfo(), path);
                    consumer.getContext().disableSecondary();
                    UnitedLog.dp("LocalFile", path, "load file(secondary) result=%B", Boolean.valueOf(localData != null && localData.isAvailable()));
                } catch (Exception e) {
                    UnitedLog.ep("LocalFile", path, "load file(secondary) error=%s", e);
                }
            }
            str = path;
            encodedData = localData;
            z = false;
        } else {
            try {
                localData = readLocalData(consumer, false, schemeInfo, path);
                UnitedLog.dp("LocalFile", path, "load file result=%B", Boolean.valueOf(localData != null && localData.isAvailable()));
            } catch (Exception e2) {
                UnitedLog.ep("LocalFile", path, "load file error=%s", e2);
                consumer.onFailure(e2);
            }
            str = path;
            encodedData = localData;
            z = true;
        }
        onConductFinish(consumer, z);
        if (encodedData != null) {
            if (z) {
                context.getStatistics().setSize(encodedData.length);
                context.getStatistics().mRspProcessStart = System.currentTimeMillis();
                context.getStatistics().mRspDeflateSize = encodedData.length;
            }
            EncodedImage encodedImage = new EncodedImage(encodedData, str, 1, true, imageUriInfo.getImageExtension());
            encodedImage.isSecondary = c == 2;
            consumer.onNewResult(encodedImage, z);
        }
        return z;
    }
}
