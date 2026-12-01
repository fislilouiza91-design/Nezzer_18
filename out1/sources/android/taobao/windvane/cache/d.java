package android.taobao.windvane.cache;

import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import ol.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static c a(String str) {
        if (str.length() > 60 && str.charAt(13) == '~' && str.charAt(27) == '~' && str.charAt(60) == '~') {
            c cVar = new c();
            String[] strArrSplit = str.split("~");
            if (7 == strArrSplit.length) {
                try {
                    cVar.f205a = Long.parseLong(strArrSplit[0]);
                    try {
                        cVar.f206b = Long.parseLong(strArrSplit[1]);
                        cVar.f207c = strArrSplit[2];
                        cVar.f209e = strArrSplit[3];
                        cVar.f208d = strArrSplit[4];
                        cVar.f210f = strArrSplit[5];
                        cVar.f211g = strArrSplit[6];
                        return cVar;
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                        return null;
                    }
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    public static void b(c cVar, FileChannel fileChannel) {
        byte[] bytes;
        System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        long j10 = cVar.f205a;
        if (j10 > 0) {
            sb2.append(j10);
        } else {
            sb2.append("0000000000000");
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        long j11 = cVar.f206b;
        if (j11 > 0) {
            sb2.append(j11);
        } else {
            sb2.append("0000000000000");
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str = cVar.f207c;
        if (str == null) {
            sb2.append(CodeInputView.EMPTY_TEXT);
        } else {
            sb2.append(str);
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str2 = cVar.f209e;
        if (str2 == null) {
            sb2.append(CodeInputView.EMPTY_TEXT);
        } else {
            sb2.append(str2);
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str3 = cVar.f208d;
        if (str3 == null) {
            sb2.append(CodeInputView.EMPTY_TEXT);
        } else {
            sb2.append(str3);
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str4 = cVar.f210f;
        if (str4 == null) {
            sb2.append(CodeInputView.EMPTY_TEXT);
        } else {
            sb2.append(str4);
        }
        if (cVar.f213i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        if (TextUtils.isEmpty(cVar.f211g)) {
            sb2.append("utf-8");
        } else {
            sb2.append(cVar.f211g);
        }
        if (n.e()) {
            n.a();
        }
        try {
            bytes = sb2.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            bytes = null;
        }
        if (bytes == null) {
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 1);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put((byte) 10);
        byteBufferAllocate.position(0);
        try {
            fileChannel.write(byteBufferAllocate, cVar.f212h);
        } catch (IOException e11) {
            e11.getMessage();
            n.g();
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
    }

    public static void c(nl.a aVar) {
        Object objNewInstance;
        nl.b bVar = nl.b.c;
        bVar.getClass();
        if (nl.b.b) {
            try {
                Object[] objArr = {"80001"};
                try {
                    objNewInstance = Class.forName("com.ut.mini.UTHitBuilders.UTCustomHitBuilder").getConstructor(m.a(objArr)).newInstance(objArr);
                } catch (Throwable th2) {
                    th2.toString();
                    objNewInstance = null;
                }
                m.b(objNewInstance, "setProperties", new Object[]{aVar.a});
                m.b(bVar.a, "send", new Object[]{m.b(objNewInstance, "build", new Object[0])});
            } catch (Throwable unused) {
            }
        }
    }

    public static String d() {
        String str;
        String str2 = nl.d.a;
        synchronized (nl.d.class) {
            try {
                nl.d.d++;
                str = nl.d.a + '-' + nl.d.b.nextInt(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED) + nl.d.c + '-' + nl.d.d;
            } catch (Throwable unused) {
                return null;
            }
        }
        return str;
    }

    public static void e(int i10, c cVar, FileChannel fileChannel) {
        if (n.e()) {
            n.a();
        }
        if (i10 == 1) {
            b(cVar, fileChannel);
            return;
        }
        if (i10 == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVar.f205a == 0) {
                cVar.f205a = jCurrentTimeMillis + 300000;
            }
            b(cVar, fileChannel);
            return;
        }
        if (i10 == 3) {
            cVar.f213i = false;
            b(cVar, fileChannel);
        } else {
            if (i10 != 4) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (cVar.f205a == 0) {
                cVar.f205a = jCurrentTimeMillis2 + 300000;
            }
            try {
                cVar.f212h = fileChannel.size();
            } catch (IOException e10) {
                e10.getMessage();
                n.g();
            }
            b(cVar, fileChannel);
        }
    }
}
