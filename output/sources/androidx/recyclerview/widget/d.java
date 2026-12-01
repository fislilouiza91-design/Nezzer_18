package androidx.recyclerview.widget;

import android.graphics.Color;
import com.aliexpress.module.launcher.biz.task.InitWrappedAdID;
import d61.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f.a {
    public static Integer a(String str, HashMap map, Integer num, String str2) {
        map.put(num, Integer.valueOf(Color.parseColor(str)));
        return Integer.valueOf(Color.parseColor(str2));
    }

    public static Object c(String str, StringBuilder sb2, String str2, Map map, String str3) {
        sb2.append(s3.b.e(str));
        sb2.append(str2);
        return map.get(str3);
    }

    public static String d(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    @Override // d61.f.a
    public Object run(f.b bVar) {
        return InitWrappedAdID.m116onExcute$lambda0((f.e) bVar);
    }
}
