package yi;

import android.app.Activity;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.Display;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f17345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItem f17346b;

    public c(Activity activity, MenuItem menuItem) {
        this.f17345a = activity;
        this.f17346b = menuItem;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Activity activity = this.f17345a;
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i10 = point.x;
        Toast toastMakeText = Toast.makeText(activity, this.f17346b.getTitle(), 0);
        toastMakeText.setGravity(48, i10 / 5, (int) TypedValue.applyDimension(1, 48.0f, activity.getResources().getDisplayMetrics()));
        toastMakeText.show();
        return true;
    }
}
