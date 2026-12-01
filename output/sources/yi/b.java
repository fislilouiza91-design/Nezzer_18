package yi;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuItem f74267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f74268b;

    public b(Activity activity, MenuItem menuItem) {
        this.f74267a = menuItem;
        this.f74268b = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f74268b.onMenuItemSelected(0, this.f74267a);
    }
}
