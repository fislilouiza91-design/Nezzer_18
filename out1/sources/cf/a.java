package cf;

import android.content.Context;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import java.io.File;
import qe.e;
import te.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface a {
    void a(f fVar);

    void b(e eVar);

    double c();

    void d(e eVar, RequestParams requestParams);

    void e(boolean z10);

    void f(Context context);

    void g(boolean z10);

    void h(ImageView imageView, RequestParams requestParams);

    void i(NetworkSpeed networkSpeed);

    void j(ImageView imageView);

    void k(boolean z10);

    void l(e eVar, RequestParams requestParams);

    boolean m(File file, String str);

    void n(e eVar, RequestParams requestParams);

    void o();

    void onLowMemory();

    void onPause();

    void onResume();

    void p(Context context);

    void q(int i10);

    boolean r();

    void s();

    void setAutoRelease(boolean z10);
}
