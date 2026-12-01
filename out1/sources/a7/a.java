package a7;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.MutablePair;
import d7.e;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AssetManager f54d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.a f55e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutablePair<String> f51a = new MutablePair<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f52b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f53c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f56f = ".ttf";

    public a(Drawable.Callback callback, @Nullable com.airbnb.lottie.a aVar) {
        this.f55e = aVar;
        if (callback instanceof View) {
            this.f54d = ((View) callback).getContext().getAssets();
        } else {
            e.b("LottieDrawable must be inside of a view for images to work.");
            this.f54d = null;
        }
    }
}
