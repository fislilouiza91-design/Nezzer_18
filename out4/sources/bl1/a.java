package bl1;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static a a;

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gj.a(2131234431, 2131234430, 0));
        arrayList.add(new gj.a(2131234433, 2131234432, 1));
        return arrayList;
    }

    public static double b(double d, double d2, double d3, double d4, double d5) {
        return ((d5 - d4) * ((d - d2) / (d3 - d2))) + d4;
    }

    public static Drawable c(Context context, Drawable drawable, int i, int i2) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        return new BitmapDrawable(context.getResources(), com.alibaba.felin.core.utils.a.a(context, ((BitmapDrawable) drawable).getBitmap(), i, i2, true));
    }
}
