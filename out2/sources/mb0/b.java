package mb0;

import android.app.Activity;
import com.aliexpress.framework.auth.ui.BaseAuthFragment;
import com.aliexpress.service.eventcenter.EventBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b extends za0.c {

    public interface a {
        void d1();

        void e0();
    }

    void A(BaseAuthFragment baseAuthFragment, BaseAuthFragment baseAuthFragment2);

    void F(BaseAuthFragment baseAuthFragment);

    boolean b();

    void d(BaseAuthFragment baseAuthFragment, EventBean eventBean, BaseAuthFragment baseAuthFragment2);

    void k(Activity activity, a aVar);

    void l(BaseAuthFragment baseAuthFragment);
}
