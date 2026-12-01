package zf1;

import am1.d;
import com.etao.feimagesearch.config.bean.ImageRule;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final HashMap a;
    public static final String b;

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    static {
        String str;
        LinkedList linkedList = wf1.a.a;
        int iC = d.b.c();
        if (iC == 0) {
            str = "http://h5.m.taobao.com";
        } else if (iC == 1) {
            str = "http://wapp.wapa.taobao.com";
        } else if (iC == 2) {
            str = "http://wapp.waptest.taobao.com";
        } else {
            str = "http://h5.m.taobao.com";
        }
        str.concat("/app/imagesearch/www/dajia/index.html");
        HashMap map = new HashMap(8);
        a = map;
        map.put(ImageRule.NET_TYPE_WIFI, new ImageRule(ImageRule.NET_TYPE_WIFI));
        map.put(ImageRule.NET_TYPE_4G, new ImageRule(ImageRule.NET_TYPE_4G));
        map.put(ImageRule.NET_TYPE_3G, new ImageRule(ImageRule.NET_TYPE_3G));
        map.put(ImageRule.NET_TYPE_2G, new ImageRule(ImageRule.NET_TYPE_2G));
        map.put(ImageRule.NET_TYPE_OTHER, new ImageRule(ImageRule.NET_TYPE_OTHER));
        b = "image_search";
        new ConcurrentHashMap();
    }

    public static String a(String str, String str2) {
        return OrangeConfig.getInstance().getConfig(b, str, str2);
    }

    public static ImageRule b(String str) {
        ImageRule imageRule = (ImageRule) a.get(str);
        return imageRule == null ? new ImageRule(str) : imageRule;
    }
}
