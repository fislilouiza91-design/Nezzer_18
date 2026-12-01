package kotlinx.coroutines.channels;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public static BufferedChannel a(int i, int i2, BufferOverflow bufferOverflow) {
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if (i == -2) {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                return new j(1, bufferOverflow);
            }
            c.J0.getClass();
            return new BufferedChannel(c.a.b);
        }
        if (i == -1) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new j(1, BufferOverflow.DROP_OLDEST);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == 0) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(0) : new j(1, bufferOverflow);
        }
        if (i != Integer.MAX_VALUE) {
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i) : new j(i, bufferOverflow);
        }
        return new BufferedChannel(Integer.MAX_VALUE);
    }
}
