package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.metrickit.model.IDomainStorage;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f49603d = System.currentTimeMillis() / 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49606c;

    public t1(int i12, int i13, int i14, String str) {
        this.f49605b = i12;
        this.f49606c = i13;
        this.f49604a = i14;
    }

    public void a(int i12, x xVar) {
        if (h0.f49506a.contains(Integer.valueOf(i12))) {
            StringBuilder sb2 = new StringBuilder("id~");
            sb2.append(this.f49605b);
            sb2.append("^sid~");
            sb2.append(f49603d);
            sb2.append("^ev~");
            sb2.append(i12);
            sb2.append("^et~");
            sb2.append(((System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) % 86400);
            sb2.append("^tc~");
            sb2.append(this.f49604a);
            sb2.append("^us~");
            sb2.append(g2.a(this.f49606c));
            if (xVar != null) {
                int i13 = 0;
                while (true) {
                    String[] strArr = xVar.f49630a;
                    if (i13 >= strArr.length) {
                        break;
                    }
                    String str = strArr[i13];
                    if (!TextUtils.isEmpty(str)) {
                        sb2.append(IDomainStorage.SEPARATOR);
                        sb2.append((char) (i13 + 97));
                        sb2.append("~");
                        sb2.append(str);
                    }
                    i13++;
                }
            }
            com.uc.webview.stats.t1 t1Var = new com.uc.webview.stats.t1();
            t1Var.f50262b = sb2.toString();
            t1Var.a();
        }
    }
}
