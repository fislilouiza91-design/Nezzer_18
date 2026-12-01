package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f8564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f8565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f8566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f8567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.i<FontCharacter> f8568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.e<Layer> f8569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f8570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f8571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8575n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f8562a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<String> f8563b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8576o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        d7.e.b(str);
        this.f8563b.add(str);
    }

    public final float b() {
        return (long) (((this.f8573l - this.f8572k) / this.f8574m) * 1000.0f);
    }

    @Nullable
    public final Marker c(String str) {
        this.f8567f.size();
        for (int i12 = 0; i12 < this.f8567f.size(); i12++) {
            Marker marker = (Marker) this.f8567f.get(i12);
            if (marker.matchesName(str)) {
                return marker;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f8570i.iterator();
        while (it.hasNext()) {
            sb2.append(((Layer) it.next()).toString("\t"));
        }
        return sb2.toString();
    }
}
