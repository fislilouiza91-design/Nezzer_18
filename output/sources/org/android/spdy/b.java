package org.android.spdy;

import android.util.LruCache;
import com.taobao.orange.OConstant;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f65041b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<ByteBuffer, String> f65042a = new LruCache<>(128);

    public final String a(ByteBuffer byteBuffer) {
        LruCache<ByteBuffer, String> lruCache = this.f65042a;
        String str = lruCache.get(byteBuffer);
        if (str != null) {
            return str;
        }
        try {
            str = new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), OConstant.UTF_8);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        lruCache.put(byteBuffer, str);
        return str;
    }
}
