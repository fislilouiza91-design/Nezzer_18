package sf1;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements f<Drawable> {
    public final int a;

    public d(int i) {
        this.a = i;
    }

    @Override // sf1.f
    public final boolean a(Object obj, rf1.g gVar) {
        Drawable drawable = (Drawable) obj;
        ImageView imageView = gVar.b;
        Drawable drawable2 = imageView.getDrawable();
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        transitionDrawable.setCrossFadeEnabled(false);
        transitionDrawable.startTransition(this.a);
        imageView.setImageDrawable(transitionDrawable);
        return true;
    }
}
