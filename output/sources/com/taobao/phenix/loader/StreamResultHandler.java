package com.taobao.phenix.loader;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.consume.Consumer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StreamResultHandler {
    public final int contentLength;
    private byte[] data;
    private boolean mCancelled;
    private final Consumer<?, ImageRequest> mConsumer;
    private final int mProgressStep;
    private int mProgressStepCount;
    private int readLength;

    public StreamResultHandler(Consumer<?, ImageRequest> consumer, int i12, int i13) {
        this.mConsumer = consumer;
        this.contentLength = i12;
        this.mProgressStep = i13;
    }

    public EncodedData getEncodeData() {
        return new EncodedData(!isDataIncomplete(), this.data, 0, this.readLength);
    }

    public int getReadLength() {
        return this.readLength;
    }

    public boolean inLimit(int i12) {
        int i13 = this.contentLength;
        return i13 <= 0 || this.readLength + i12 <= i13;
    }

    public boolean isCancellationCalled() {
        return this.mCancelled;
    }

    public boolean isDataIncomplete() {
        if (this.data == null) {
            return true;
        }
        int i12 = this.contentLength;
        return i12 > 0 && this.readLength != i12;
    }

    public synchronized boolean onProgressUpdate(int i12) {
        int i13;
        try {
            int i14 = this.readLength + i12;
            this.readLength = i14;
            Consumer<?, ImageRequest> consumer = this.mConsumer;
            if (consumer == null) {
                return true;
            }
            int i15 = this.contentLength;
            if (i15 > 0 && (i13 = this.mProgressStep) > 0) {
                float f12 = i14 / i15;
                int i16 = (int) ((100.0f * f12) / i13);
                if (i16 > this.mProgressStepCount || i14 == i15) {
                    this.mProgressStepCount = i16;
                    consumer.onProgressUpdate(f12);
                }
            }
            if (!this.mConsumer.getContext().isCancelled()) {
                return true;
            }
            UnitedLog.i("Stream", this.mConsumer.getContext(), "Request is cancelled while reading stream", new Object[0]);
            this.mConsumer.onCancellation();
            this.mCancelled = true;
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setupData(byte[] bArr) {
        this.data = bArr;
    }
}
