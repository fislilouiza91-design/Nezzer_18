package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.metrickit.model.IDomainStorage;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class t1 {
    public static final long d = System.currentTimeMillis() / 1000;
    public final int a;
    public final int b;
    public final int c;

    public t1(int i, int i2, int i3, String str) {
        this.b = i;
        this.c = i2;
        this.a = i3;
    }

    public void a(int i, x xVar) {
        if (h0.a.contains(Integer.valueOf(i))) {
            StringBuilder sb = new StringBuilder("id~");
            sb.append(this.b);
            sb.append("^sid~");
            sb.append(d);
            sb.append("^ev~");
            sb.append(i);
            sb.append("^et~");
            sb.append(((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400);
            sb.append("^tc~");
            sb.append(this.a);
            sb.append("^us~");
            sb.append(g2.a(this.c));
            if (xVar != null) {
                int i2 = 0;
                while (true) {
                    String[] strArr = xVar.a;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    String str = strArr[i2];
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(IDomainStorage.SEPARATOR);
                        sb.append((char) (i2 + 97));
                        sb.append("~");
                        sb.append(str);
                    }
                    i2++;
                }
            }
            com.uc.webview.stats.t1 t1Var = new com.uc.webview.stats.t1();
            t1Var.b = sb.toString();
            t1Var.a();
        }
    }
}
