package com.taobao.accs.utl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageStreamBuilder extends ByteArrayOutputStream {
    public MessageStreamBuilder(int i12) {
        super(i12);
    }

    public MessageStreamBuilder writeByte(byte b12) throws IOException {
        write(b12);
        return this;
    }

    public MessageStreamBuilder writeInt(int i12) throws IOException {
        write(i12 >> 24);
        write(i12 >> 16);
        write(i12 >> 8);
        write(i12);
        return this;
    }

    public MessageStreamBuilder writeLong(long j12) throws IOException {
        writeInt((int) (j12 >> 32));
        writeInt((int) j12);
        return this;
    }

    public MessageStreamBuilder writeShort(short s12) throws IOException {
        write(s12 >> 8);
        write(s12);
        return this;
    }

    public MessageStreamBuilder() {
    }
}
