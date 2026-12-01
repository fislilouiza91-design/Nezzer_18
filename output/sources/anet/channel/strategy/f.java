package anet.channel.strategy;

import android.content.Context;
import anet.channel.SessionCenter;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface f {
    String a(String str);

    String b(String str);

    void c(SessionCenter.e eVar);

    void d(Set<String> set);

    List<d> e(String str, e eVar);

    void f(String str);

    @Deprecated
    String g(String str);

    List<d> h(String str);

    String i(String str, String str2);

    void initialize(Context context);

    void j(g gVar);

    void k();

    List<d> l(String str, e eVar);

    String m();

    void n(String str, d dVar, b bVar);

    List o(int i12, String str, boolean z12);

    List<d> p(String str, boolean z12, e eVar);

    void q();

    List<d> r(String str);

    List s(String str, k3.a.C0671a c0671a);
}
