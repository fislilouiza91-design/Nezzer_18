package org.android.spdy;

import android.util.LruCache;
import com.taobao.orange.OConstant;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final b b = new b();
    public final LruCache<ByteBuffer, String> a = new LruCache<>(128);

    public final String a(ByteBuffer byteBuffer) {
        LruCache<ByteBuffer, String> lruCache = this.a;
        String str = lruCache.get(byteBuffer);
        if (str != null) {
            return str;
        }
        try {
            str = new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), OConstant.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
        }
        lruCache.put(byteBuffer, str);
        return str;
    }
}
