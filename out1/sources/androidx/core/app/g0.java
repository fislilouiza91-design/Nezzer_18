package androidx.core.app;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g0 implements Iterable<Intent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Intent> f1725a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatActivity f1726b;

    public interface a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    public g0(AppCompatActivity appCompatActivity) {
        this.f1726b = appCompatActivity;
    }

    @Override // java.lang.Iterable
    @NonNull
    @Deprecated
    public final Iterator<Intent> iterator() {
        return this.f1725a.iterator();
    }
}
