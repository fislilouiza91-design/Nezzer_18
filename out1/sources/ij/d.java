package ij;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h<String, Typeface> f14058a = new h<>();

    public static Typeface a(Context context, String str) {
        h<String, Typeface> hVar = f14058a;
        synchronized (hVar) {
            try {
                if (hVar.containsKey(str)) {
                    return hVar.get(str);
                }
                try {
                    Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/" + str + ".ttf");
                    hVar.put(str, typefaceCreateFromAsset);
                    return typefaceCreateFromAsset;
                } catch (RuntimeException unused) {
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
