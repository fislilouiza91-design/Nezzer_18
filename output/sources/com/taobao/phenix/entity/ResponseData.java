package com.taobao.phenix.entity;

import android.util.TypedValue;
import com.taobao.rxm.common.Releasable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResponseData implements Releasable {
    public static final int TYPE_BYTE_ARRAY = 1;
    public static final int TYPE_INPUT_STREAM = 3;
    public final byte[] bytes;
    public final InputStream inputStream;
    public final int length;
    public final int offset;
    public TypedValue resourceValue;
    public final int type;

    public ResponseData(byte[] bArr, int i12, int i13) {
        this(1, bArr, i12, null, i13, null);
    }

    @Override // com.taobao.rxm.common.Releasable
    public void release() {
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public ResponseData(InputStream inputStream, int i12) {
        this(3, null, 0, inputStream, i12, null);
    }

    public ResponseData(InputStream inputStream, int i12, TypedValue typedValue) {
        this(3, null, 0, inputStream, i12, typedValue);
    }

    public ResponseData(int i12, byte[] bArr, int i13, InputStream inputStream, int i14, TypedValue typedValue) {
        this.type = i12;
        this.bytes = bArr;
        this.offset = i13;
        this.inputStream = inputStream;
        this.length = i14;
        this.resourceValue = typedValue;
    }
}
