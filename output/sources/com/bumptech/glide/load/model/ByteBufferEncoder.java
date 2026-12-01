package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import ef1.b;
import ef1.f;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import uf1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ByteBufferEncoder implements b<ByteBuffer> {
    private static final String TAG = "ByteBufferEncoder";

    @Override // ef1.b
    public boolean encode(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull f fVar) throws Throwable {
        try {
            a.e(file, byteBuffer);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
