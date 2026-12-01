package com.facebook.internal;

import java.util.EnumSet;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    public final boolean a;

    @NotNull
    public final String b;
    public final boolean c;
    public final int d;

    @NotNull
    public final EnumSet<SmartLoginOption> e;

    @NotNull
    public final HashMap f;
    public final boolean g;

    @NotNull
    public final k h;
    public final boolean i;
    public final boolean j;

    @Nullable
    public final JSONArray k;

    @NotNull
    public final String l;

    @Nullable
    public final String m;

    @Nullable
    public final String n;

    @Nullable
    public final String o;

    @Nullable
    public final JSONArray p;

    @Nullable
    public final JSONArray q;

    @Nullable
    public final JSONArray r;

    @Nullable
    public final JSONArray s;

    @Nullable
    public final JSONArray t;

    public static final class a {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @Nullable
        public final int[] c;

        public a(String str, String str2, int[] iArr) {
            this.a = str;
            this.b = str2;
            this.c = iArr;
        }
    }

    public o(boolean z, @NotNull String str, boolean z2, int i, @NotNull EnumSet enumSet, @NotNull HashMap map, boolean z3, @NotNull k kVar, @NotNull String str2, @NotNull String str3, boolean z4, boolean z5, @Nullable JSONArray jSONArray, @NotNull String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable JSONArray jSONArray2, @Nullable JSONArray jSONArray3, @Nullable HashMap map2, @Nullable JSONArray jSONArray4, @Nullable JSONArray jSONArray5, @Nullable JSONArray jSONArray6) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = i;
        this.e = enumSet;
        this.f = map;
        this.g = z3;
        this.h = kVar;
        this.i = z4;
        this.j = z5;
        this.k = jSONArray;
        this.l = str4;
        this.m = str5;
        this.n = str6;
        this.o = str7;
        this.p = jSONArray2;
        this.q = jSONArray3;
        this.r = jSONArray4;
        this.s = jSONArray5;
        this.t = jSONArray6;
    }
}
