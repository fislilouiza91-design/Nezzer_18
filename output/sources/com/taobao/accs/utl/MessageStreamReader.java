package com.taobao.accs.utl;

import androidx.emoji2.text.flatbuffer.d;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.orange.OConstant;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageStreamReader extends ByteArrayInputStream {
    public MessageStreamReader(byte[] bArr) {
        super(bArr);
    }

    public byte[] readAll() throws IOException {
        byte[] bArr = new byte[available()];
        read(bArr);
        return bArr;
    }

    public String readAllString() throws IOException {
        return new String(readAll(), OConstant.UTF_8);
    }

    public int readByte() {
        return read() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
    }

    public int readInt() {
        return (readShort() << 16) | readShort();
    }

    public long readLong() {
        return (((long) readInt()) << 32) | ((long) readInt());
    }

    public int readShort() {
        return (readByte() << 8) | readByte();
    }

    public String readString(int i12) throws IOException {
        byte[] bArr = new byte[i12];
        int i13 = read(bArr);
        if (i13 == i12) {
            return new String(bArr, OConstant.UTF_8);
        }
        throw new IOException(d.a(i12, i13, "read len not match. ask for ", " but read for "));
    }
}
