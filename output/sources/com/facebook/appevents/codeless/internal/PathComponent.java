package com.facebook.appevents.codeless.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class PathComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f42326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f42329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f42330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f42331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f42332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42333h;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/appevents/codeless/internal/PathComponent$MatchBitmaskType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ID", "TEXT", "TAG", "DESCRIPTION", "HINT", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MatchBitmaskType {
        ID(1),
        TEXT(2),
        TAG(4),
        DESCRIPTION(8),
        HINT(16);

        private final int value;

        MatchBitmaskType(int i12) {
            this.value = i12;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MatchBitmaskType[] valuesCustom() {
            MatchBitmaskType[] matchBitmaskTypeArrValuesCustom = values();
            return (MatchBitmaskType[]) Arrays.copyOf(matchBitmaskTypeArrValuesCustom, matchBitmaskTypeArrValuesCustom.length);
        }

        public final int getValue() {
            return this.value;
        }
    }

    public PathComponent(@NotNull JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("class_name");
        i.e(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f42326a = string;
        this.f42327b = jSONObject.optInt("index", -1);
        this.f42328c = jSONObject.optInt("id");
        String strOptString = jSONObject.optString("text");
        i.e(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f42329d = strOptString;
        String strOptString2 = jSONObject.optString("tag");
        i.e(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f42330e = strOptString2;
        String strOptString3 = jSONObject.optString("description");
        i.e(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f42331f = strOptString3;
        String strOptString4 = jSONObject.optString("hint");
        i.e(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f42332g = strOptString4;
        this.f42333h = jSONObject.optInt("match_bitmask");
    }
}
