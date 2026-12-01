package android.taobao.windvane.cache;

import android.text.TextUtils;
import c1.n;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.taobao.orange.OConstant;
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
                    cVar.f725a = Long.parseLong(strArrSplit[0]);
                    try {
                        cVar.f726b = Long.parseLong(strArrSplit[1]);
                        cVar.f727c = strArrSplit[2];
                        cVar.f729e = strArrSplit[3];
                        cVar.f728d = strArrSplit[4];
                        cVar.f730f = strArrSplit[5];
                        cVar.f731g = strArrSplit[6];
                        return cVar;
                    } catch (NumberFormatException e12) {
                        e12.printStackTrace();
                        return null;
                    }
                } catch (NumberFormatException e13) {
                    e13.printStackTrace();
                }
            }
        }
        return null;
    }

    public static void b(c cVar, FileChannel fileChannel) {
        byte[] bytes;
        System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        long j12 = cVar.f725a;
        if (j12 > 0) {
            sb2.append(j12);
        } else {
            sb2.append("0000000000000");
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        long j13 = cVar.f726b;
        if (j13 > 0) {
            sb2.append(j13);
        } else {
            sb2.append("0000000000000");
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str = cVar.f727c;
        if (str == null) {
            sb2.append("");
        } else {
            sb2.append(str);
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str2 = cVar.f729e;
        if (str2 == null) {
            sb2.append("");
        } else {
            sb2.append(str2);
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str3 = cVar.f728d;
        if (str3 == null) {
            sb2.append("");
        } else {
            sb2.append(str3);
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        String str4 = cVar.f730f;
        if (str4 == null) {
            sb2.append("");
        } else {
            sb2.append(str4);
        }
        if (cVar.f733i) {
            sb2.append('~');
        } else {
            sb2.append('_');
        }
        if (TextUtils.isEmpty(cVar.f731g)) {
            sb2.append(OConstant.UTF_8);
        } else {
            sb2.append(cVar.f731g);
        }
        if (n.e()) {
            n.a();
        }
        try {
            bytes = sb2.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e12) {
            e12.printStackTrace();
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
            fileChannel.write(byteBufferAllocate, cVar.f732h);
        } catch (IOException e13) {
            e13.getMessage();
            n.g();
        }
        if (n.e()) {
            System.currentTimeMillis();
            n.a();
        }
    }

    public static void c(nl.a aVar) {
        Object objNewInstance;
        nl.b bVar = nl.b.f63127c;
        bVar.getClass();
        if (nl.b.f63126b) {
            try {
                Object[] objArr = {"80001"};
                try {
                    objNewInstance = Class.forName("com.ut.mini.UTHitBuilders.UTCustomHitBuilder").getConstructor(m.a(objArr)).newInstance(objArr);
                } catch (Throwable th2) {
                    th2.toString();
                    objNewInstance = null;
                }
                m.b(objNewInstance, "setProperties", aVar.f63125a);
                m.b(bVar.f63129a, DataflowMonitorModel.METHOD_NAME_SEND, m.b(objNewInstance, "build", new Object[0]));
            } catch (Throwable unused) {
            }
        }
    }

    public static String d() {
        String str;
        String str2 = nl.d.f63131a;
        synchronized (nl.d.class) {
            try {
                nl.d.f63134d++;
                str = nl.d.f63131a + '-' + nl.d.f63132b.nextInt(Integer.MAX_VALUE) + nl.d.f63133c + '-' + nl.d.f63134d;
            } catch (Throwable unused) {
                return null;
            }
        }
        return str;
    }

    public static void e(int i12, c cVar, FileChannel fileChannel) {
        if (n.e()) {
            n.a();
        }
        if (i12 == 1) {
            b(cVar, fileChannel);
            return;
        }
        if (i12 == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVar.f725a == 0) {
                cVar.f725a = jCurrentTimeMillis + 300000;
            }
            b(cVar, fileChannel);
            return;
        }
        if (i12 == 3) {
            cVar.f733i = false;
            b(cVar, fileChannel);
        } else {
            if (i12 != 4) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (cVar.f725a == 0) {
                cVar.f725a = jCurrentTimeMillis2 + 300000;
            }
            try {
                cVar.f732h = fileChannel.size();
            } catch (IOException e12) {
                e12.getMessage();
                n.g();
            }
            b(cVar, fileChannel);
        }
    }
}
