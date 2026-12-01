package com.alibaba.aliexpress.featuremanager;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f7688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f7689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final h f7690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final y f7693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7694g = -1;

    public static final class a implements h {
        @Override // com.alibaba.aliexpress.featuremanager.h
        public final void a(@NotNull s sVar, @Nullable com.google.android.play.core.splitinstall.d dVar, @Nullable Object obj) {
            kotlin.jvm.internal.i.f(sVar, "request");
        }

        @Override // com.alibaba.aliexpress.featuremanager.h
        public final void b(@NotNull s sVar, @NotNull xi1.g<?> gVar) {
            kotlin.jvm.internal.i.f(sVar, "request");
            kotlin.jvm.internal.i.f(gVar, "task");
        }

        @Override // com.alibaba.aliexpress.featuremanager.h
        public final void c(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        }

        @Override // com.alibaba.aliexpress.featuremanager.h
        public final void d(@NotNull s sVar, @NotNull Exception exc) {
            kotlin.jvm.internal.i.f(sVar, "request");
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ArrayList f7695a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f7696b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public h f7697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f7698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f7699e;

        @NotNull
        public final void a(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "feature");
            this.f7695a.add(str);
        }
    }

    public s(b bVar) {
        boolean zIsEmpty = bVar.f7695a.isEmpty();
        ArrayList arrayList = bVar.f7696b;
        if (!zIsEmpty && !arrayList.isEmpty()) {
            throw new IllegalArgumentException("Installation of features and languages in one session is not supported yet! ");
        }
        ArrayList arrayList2 = bVar.f7695a;
        this.f7688a = arrayList2;
        this.f7689b = arrayList;
        h hVar = bVar.f7697c;
        if (hVar != null) {
            this.f7690c = hVar;
        } else {
            this.f7690c = new a();
        }
        String str = bVar.f7698d;
        this.f7691d = bVar.f7699e;
        arrayList = arrayList2.isEmpty() ? arrayList : arrayList2;
        this.f7693f = new y(arrayList.size() == 1 ? (String) arrayList.get(0) : arrayList.toString(), str);
    }
}
