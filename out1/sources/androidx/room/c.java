package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final o2.c.InterfaceC0169c f3286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Context f3287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f3288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RoomDatabase.c f3289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ArrayList f3290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final List<Object> f3291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final List<m2.a> f3292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RoomDatabase.JournalMode f3294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final Executor f3295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Executor f3296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f3298m;

    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public c(@NonNull Context context, @Nullable String str, @NonNull o2.c.InterfaceC0169c interfaceC0169c, @NonNull RoomDatabase.c cVar, @Nullable ArrayList arrayList, boolean z10, @NonNull RoomDatabase.JournalMode journalMode, @NonNull Executor executor, @NonNull Executor executor2, boolean z11, boolean z12) {
        this.f3286a = interfaceC0169c;
        this.f3287b = context;
        this.f3288c = str;
        this.f3289d = cVar;
        this.f3290e = arrayList;
        this.f3293h = z10;
        this.f3294i = journalMode;
        this.f3295j = executor;
        this.f3296k = executor2;
        this.f3297l = z11;
        this.f3298m = z12;
        List<m2.a> list = Collections.EMPTY_LIST;
        this.f3291f = list;
        this.f3292g = list;
    }
}
