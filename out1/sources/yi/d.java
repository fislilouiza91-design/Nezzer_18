package yi;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static a a() {
        return new a(2131559955, Color.parseColor("#FF9800"), Color.parseColor("#FF9800"), -1);
    }

    public static void b(Activity activity, MenuItem menuItem, Drawable drawable, a aVar, int i10) {
        if (i10 == Integer.MIN_VALUE) {
            c(activity, menuItem, drawable, aVar, null);
        } else {
            c(activity, menuItem, drawable, aVar, String.valueOf(e.a(i10)));
        }
    }

    public static void c(Activity activity, MenuItem menuItem, Drawable drawable, a aVar, String str) {
        if (menuItem == null) {
            return;
        }
        FrameLayout frameLayout = aVar == null ? (FrameLayout) menuItem.getActionView() : (FrameLayout) menuItem.setActionView(aVar.f17340a).getActionView();
        TextView textView = (TextView) frameLayout.findViewById(2131365023);
        ImageView imageView = (ImageView) frameLayout.findViewById(2131365024);
        if (imageView != null && drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (activity != null) {
            frameLayout.setOnClickListener(new b(activity, menuItem));
            frameLayout.setOnLongClickListener(new c(activity, menuItem));
        }
        if (aVar != null) {
            int i10 = aVar.f17341b;
            Drawable drawableD = p1.a.d(ContextCompat.c.b(activity, 2131233008).mutate());
            p1.a.b.i(drawableD, PorterDuff.Mode.MULTIPLY);
            p1.a.b.g(drawableD, i10);
            textView.setBackground(drawableD);
            textView.setTextColor(aVar.f17342c);
        }
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
        menuItem.setVisible(true);
    }
}
