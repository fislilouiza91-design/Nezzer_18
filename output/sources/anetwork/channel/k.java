package anetwork.channel;

import anet.channel.request.BodyEntry;
import anet.channel.request.ByteArrayEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface k {
    int a();

    void addHeader(String str, String str2);

    void b();

    void c(String str, String str2);

    void d(ArrayList arrayList);

    boolean e();

    int f();

    @Deprecated
    void g(b bVar);

    String getBizId();

    List<a> getHeaders();

    String getMethod();

    List<j> getParams();

    int getReadTimeout();

    void h(ByteArrayEntry byteArrayEntry);

    void i();

    String j();

    String k();

    HashMap l();

    String m();

    BodyEntry n();

    String o();

    void setMethod(String str);
}
