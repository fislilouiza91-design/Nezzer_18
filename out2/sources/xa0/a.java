package xa0;

import androidx.core.app.q;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;

    static {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        a = "http://d.aliexpress.com/";
        b = "ahePreview=true";
        c = "https://d.aliexpress.com/";
        d = "CN";
        e = "com.alibaba.aliexpresshd.action.smartlock";
        f = "wh_weex";
        g = "_wx_tpl";
        h = "_wx_devtool";
        i = "_displayMode";
        q.e("Amazon", "SlideMe", "GetJar", "Soc", arrayList);
        q.e("Opera", "AppBrain", "Samsung", "HTC", arrayList);
        androidx.recyclerview.widget.a.b(1, 2, "pop", "latest", map);
        map.put("star", 3);
    }
}
