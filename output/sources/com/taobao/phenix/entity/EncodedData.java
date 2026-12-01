package com.taobao.phenix.entity;

import android.content.res.AssetManager;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.taobao.phenix.common.StreamUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.tcommon.core.BytesPool;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EncodedData extends ResponseData {
    public final boolean completed;
    protected boolean mReleased;

    private EncodedData(int i12, boolean z12, byte[] bArr, int i13, InputStream inputStream, int i14, TypedValue typedValue) {
        super(i12, bArr, i13, inputStream, i14, typedValue);
        if (i12 == 1) {
            this.completed = z12 && bArr != null && bArr.length - i13 >= i14;
        } else {
            this.completed = z12;
        }
    }

    public static EncodedData transformFrom(@NonNull ResponseData responseData, StreamResultHandler streamResultHandler) throws Exception {
        int i12 = responseData.type;
        if (i12 != 3) {
            if (i12 == 1) {
                return new EncodedData(responseData.bytes, responseData.offset, responseData.length);
            }
            throw new RuntimeException("unrecognized response type: " + responseData.type);
        }
        InputStream inputStream = responseData.inputStream;
        if ((inputStream instanceof FileInputStream) || (inputStream instanceof AssetManager.AssetInputStream)) {
            return new EncodedData(inputStream, responseData.length, responseData.resourceValue);
        }
        BytesPool bytesPoolBuild = Phenix.instance().bytesPoolBuilder().build();
        if (streamResultHandler == null) {
            return StreamUtil.readBytes(inputStream, bytesPoolBuild, new int[]{responseData.length});
        }
        StreamUtil.readBytes(inputStream, bytesPoolBuild, streamResultHandler);
        return streamResultHandler.getEncodeData();
    }

    public boolean isAvailable() {
        int i12;
        int i13;
        if (!this.mReleased && (i12 = this.length) > 0) {
            if (this.type == 1) {
                return this.bytes != null && (i13 = this.offset) >= 0 && i13 < i12;
            }
            if (this.inputStream != null) {
                return true;
            }
        }
        return false;
    }

    public synchronized void release(boolean z12) {
        InputStream inputStream;
        if (this.mReleased) {
            if (z12) {
                UnitedLog.w("EncodedData", "has been released when trying to release it[type: %d]", Integer.valueOf(this.type));
            }
            return;
        }
        if (!z12) {
            UnitedLog.w("EncodedData", "final release called from finalize[type: %d]", Integer.valueOf(this.type));
        }
        int i12 = this.type;
        if (i12 == 1) {
            BytesPool bytesPoolBuild = Phenix.instance().bytesPoolBuilder().build();
            if (bytesPoolBuild != null) {
                bytesPoolBuild.release(this.bytes);
            }
        } else if (i12 == 3 && (inputStream = this.inputStream) != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        this.mReleased = true;
    }

    public EncodedData(EncodedData encodedData) {
        this(encodedData.type, encodedData.completed, encodedData.bytes, encodedData.offset, encodedData.inputStream, encodedData.length, encodedData.resourceValue);
    }

    public EncodedData(InputStream inputStream, int i12, TypedValue typedValue) {
        this(3, true, null, 0, inputStream, i12, typedValue);
    }

    public EncodedData(boolean z12, byte[] bArr, int i12, int i13) {
        this(1, z12, bArr, i12, null, i13, null);
    }

    public EncodedData(byte[] bArr, int i12, int i13) {
        this(1, true, bArr, i12, null, i13, null);
    }

    @Override // com.taobao.phenix.entity.ResponseData, com.taobao.rxm.common.Releasable
    public synchronized void release() {
        release(true);
    }
}
