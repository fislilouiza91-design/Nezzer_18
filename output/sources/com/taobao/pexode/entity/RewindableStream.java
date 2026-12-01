package com.taobao.pexode.entity;

import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class RewindableStream extends InputStream {
    private int mInputType;

    public RewindableStream(int i12) {
        this.mInputType = i12;
    }

    public void back2StreamType() {
        this.mInputType = 3;
    }

    public abstract byte[] getBuffer();

    public abstract int getBufferLength();

    public abstract int getBufferOffset();

    public abstract FileDescriptor getFD();

    public final int getInputType() {
        return this.mInputType;
    }

    public void resetInputType(int i12) {
        this.mInputType = i12;
    }

    public abstract void rewind() throws IOException;

    public abstract void rewindAndSetBufferSize(int i12) throws IOException;
}
