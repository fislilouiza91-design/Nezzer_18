package ej;

import android.R;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import mi.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(int i10, @NonNull View view, @NonNull String str) {
        Snackbar snackbarG;
        try {
            snackbarG = Snackbar.g(view, str, i10);
        } catch (Exception unused) {
            snackbarG = null;
        }
        if (snackbarG == null) {
            if (view == null || view.getContext() == null) {
                return;
            }
            Toast.makeText(view.getContext(), str, i10).show();
            return;
        }
        TextView textView = (TextView) ((BaseTransientBottomBar) snackbarG).c.findViewById(2131366459);
        if (textView != null) {
            textView.setMaxLines(3);
        }
        snackbarG.i();
    }

    public static void b(@NonNull Activity activity, @NonNull String str) {
        if (activity == null) {
            activity = b.f14758c.a();
        }
        if (activity != null) {
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activity.getWindow().getDecorView();
            }
            a(0, viewFindViewById, str);
        }
    }

    public static void c(@NonNull Activity activity, @NonNull String str, int i10, @NonNull String str2, View.OnClickListener onClickListener) {
        if (activity == null) {
            activity = b.f14758c.a();
        }
        if (activity != null) {
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activity.getWindow().getDecorView();
            }
            d(viewFindViewById, str, i10, str2, onClickListener);
        }
    }

    public static void d(@NonNull View view, @NonNull String str, int i10, @NonNull String str2, View.OnClickListener onClickListener) {
        Snackbar snackbarG;
        try {
            snackbarG = Snackbar.g(view, str, i10);
        } catch (Exception unused) {
            snackbarG = null;
        }
        if (snackbarG == null) {
            if (view == null || view.getContext() == null) {
                return;
            }
            Toast.makeText(view.getContext(), str, i10).show();
            return;
        }
        snackbarG.h(str2, onClickListener);
        TextView textView = (TextView) ((BaseTransientBottomBar) snackbarG).c.findViewById(2131366459);
        if (textView != null) {
            textView.setMaxLines(3);
        }
        snackbarG.i();
    }
}
