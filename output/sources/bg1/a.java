package bg1;

import android.graphics.RectF;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: bg1.a$a, reason: collision with other inner class name */
    public static class C0065a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5912b;

        public C0065a(int i12, String str) {
            this.f5911a = i12;
            this.f5912b = str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f5912b);
            sb2.append("(");
            return com.alibaba.fastjson.serializer.b.c(this.f5911a, ")", sb2);
        }
    }

    public static class b {
    }

    static {
        HashMap map = new HashMap();
        map.put(0, new C0065a(0, "背景"));
        map.put(1, new C0065a(1, "上衣"));
        map.put(2, new C0065a(2, "裙装"));
        map.put(3, new C0065a(3, "下装"));
        map.put(4, new C0065a(4, "包"));
        map.put(5, new C0065a(5, "鞋子"));
        map.put(6, new C0065a(6, "配饰"));
        map.put(7, new C0065a(7, "零食"));
        map.put(8, new C0065a(8, "美妆"));
        map.put(9, new C0065a(9, "瓶饮"));
        map.put(10, new C0065a(10, "家具"));
        map.put(11, new C0065a(11, "内衣"));
        map.put(12, new C0065a(12, "数码"));
        map.put(13, new C0065a(13, "玩具"));
        map.put(14, new C0065a(14, "其他"));
        map.put(15, new C0065a(15, "未知"));
        map.put(16, new C0065a(16, "未知"));
        map.put(17, new C0065a(17, "未知"));
    }

    public static boolean a(RectF rectF, RectF rectF2) {
        return rectF != null && rectF2 != null && ((double) Math.abs(rectF.left - rectF2.left)) < 0.007d && ((double) Math.abs(rectF.top - rectF2.top)) < 0.007d && ((double) Math.abs(rectF.right - rectF2.right)) < 0.007d && ((double) Math.abs(rectF.bottom - rectF2.bottom)) < 0.007d;
    }

    public final String toString() {
        return "DetectResult{\nMainPart=" + ((Object) null) + "\nLastMainPartnull\n}";
    }
}
