package e;

import android.content.Context;
import android.net.Uri;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import d.d;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static String a(Context context) {
        String strS;
        String strA = p.a.a(context, "alipay_login_clientkey_random", "login_clientkey_random");
        if (d.y(strA)) {
            strA = CodeInputView.EMPTY_TEXT;
        }
        if (!d.y(strA)) {
            return strA;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(48);
        byteBufferAllocate.putShort((short) 3);
        byteBufferAllocate.put(UUID.randomUUID().toString().getBytes());
        byteBufferAllocate.putLong(System.currentTimeMillis());
        byteBufferAllocate.flip();
        byteBufferAllocate.array();
        try {
            strS = d.s("EQopzyui)H)ipQW9", byteBufferAllocate.toString());
        } catch (Exception e10) {
            o.b.e("SEC_SDK-apdid", e10);
            strS = CodeInputView.EMPTY_TEXT;
        }
        if (d.y(strS)) {
            return CodeInputView.EMPTY_TEXT;
        }
        p.a.b(context, "alipay_login_clientkey_random", "login_clientkey_random", strS);
        return strS;
    }

    public static boolean b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static ThreadPoolExecutor c() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingQueue(), (ThreadFactory) new fi1.a("firebase-iid-executor"));
    }
}
