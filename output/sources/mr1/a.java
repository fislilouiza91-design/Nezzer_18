package mr1;

import android.util.Pair;
import androidx.appcompat.view.menu.c;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a {
    public static Pair<ByteBuffer, Long> a(RandomAccessFile randomAccessFile, int i12) throws IOException {
        int i13;
        if (i12 < 0 || i12 > 65535) {
            throw new IllegalArgumentException(c.a(i12, "maxCommentSize: "));
        }
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i12, length - 22)) + 22);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        if (byteBufferAllocate.order() != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i14 = iCapacity - 22;
            int iMin = Math.min(i14, 65535);
            int i15 = 0;
            while (true) {
                if (i15 > iMin) {
                    i13 = -1;
                    break;
                }
                i13 = i14 - i15;
                if (byteBufferAllocate.getInt(i13) == 101010256 && (byteBufferAllocate.getShort(i13 + 20) & 65535) == i15) {
                    break;
                }
                i15++;
            }
        } else {
            i13 = -1;
            break;
        }
        if (i13 == -1) {
            return null;
        }
        byteBufferAllocate.position(i13);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i13)));
    }
}
