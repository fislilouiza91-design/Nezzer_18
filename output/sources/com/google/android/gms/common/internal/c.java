package com.google.android.gms.common.internal;

import android.accounts.Account;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Account f43427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f43428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f43429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f43430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final vi1.a f43433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f43434h;

    @KeepForSdk
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Account f43435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.collection.c f43436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f43437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f43438d;
    }

    public c(@Nullable Account account, @NonNull Set set, @NonNull String str, @NonNull String str2) {
        vi1.a aVar = vi1.a.f71539a;
        this.f43427a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f43428b = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f43430d = map;
        this.f43431e = str;
        this.f43432f = str2;
        this.f43433g = aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((m) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.f43429c = Collections.unmodifiableSet(hashSet);
    }
}
