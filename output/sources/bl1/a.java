package bl1;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f5974a;

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gj.a(2131234431, 2131234430, 0));
        arrayList.add(new gj.a(2131234433, 2131234432, 1));
        return arrayList;
    }

    public static double b(double d12, double d13, double d14, double d15, double d16) {
        return ((d16 - d15) * ((d12 - d13) / (d14 - d13))) + d15;
    }

    public static Drawable c(Context context, Drawable drawable, int i12, int i13) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        return new BitmapDrawable(context.getResources(), com.alibaba.felin.core.utils.a.a(context, ((BitmapDrawable) drawable).getBitmap(), i12, i13, true));
    }
}
