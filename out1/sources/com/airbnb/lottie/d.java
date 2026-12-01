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
    public HashMap f6460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f6461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f6462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f6463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.i<FontCharacter> f6464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.collection.e<Layer> f6465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f6466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f6467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6471n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f6458a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<String> f6459b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6472o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        d7.e.b(str);
        this.f6459b.add(str);
    }

    public final float b() {
        return (long) (((this.f6469l - this.f6468k) / this.f6470m) * 1000.0f);
    }

    @Nullable
    public final Marker c(String str) {
        this.f6463f.size();
        for (int i10 = 0; i10 < this.f6463f.size(); i10++) {
            Marker marker = (Marker) this.f6463f.get(i10);
            if (marker.matchesName(str)) {
                return marker;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f6466i.iterator();
        while (it.hasNext()) {
            sb2.append(((Layer) it.next()).toString("\t"));
        }
        return sb2.toString();
    }
}
