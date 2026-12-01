package com.aliexpress.module.imagesearch.biz.realtimesearh.pojo;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 62\u00020\u0001:\u00016B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103¨\u00067"}, d2 = {"Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/RealtimeObject;", "", "Landroid/graphics/Rect;", "bbox", "", "canRequest", "number", "", "objectCategory", "Landroid/graphics/Bitmap;", "objectBitmap", "", "timestamp", "", FirebaseAnalytics.Param.SCORE, Constants.ScionAnalytics.PARAM_LABEL, "<init>", "(Landroid/graphics/Rect;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;)V", "Lkotlin/l;", "releaseObjectBitmap", "()V", "Landroid/graphics/Rect;", "getBbox", "()Landroid/graphics/Rect;", "Ljava/lang/Integer;", "getCanRequest", "()Ljava/lang/Integer;", "getNumber", "Ljava/lang/String;", "getObjectCategory", "()Ljava/lang/String;", "Landroid/graphics/Bitmap;", "getObjectBitmap", "()Landroid/graphics/Bitmap;", "setObjectBitmap", "(Landroid/graphics/Bitmap;)V", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Double;", "getScore", "()Ljava/lang/Double;", "setScore", "(Ljava/lang/Double;)V", "getLabel", "setLabel", "(Ljava/lang/String;)V", "", "centerX", "F", "getCenterX", "()F", "centerY", "getCenterY", "Companion", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RealtimeObject {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CAN_REQUEST = 1;
    public static final int SHOW_CARD = 1;

    @NotNull
    private final Rect bbox;

    @Nullable
    private final Integer canRequest;
    private final float centerX;
    private final float centerY;

    @Nullable
    private String label;

    @Nullable
    private final Integer number;

    @Nullable
    private Bitmap objectBitmap;

    @Nullable
    private final String objectCategory;

    @Nullable
    private Double score;

    @Nullable
    private final Long timestamp;

    public RealtimeObject(@NotNull Rect bbox, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Bitmap bitmap, @Nullable Long l12, @Nullable Double d12, @Nullable String str2) {
        i.f(bbox, "bbox");
        this.bbox = bbox;
        this.canRequest = num;
        this.number = num2;
        this.objectCategory = str;
        this.objectBitmap = bitmap;
        this.timestamp = l12;
        this.score = d12;
        this.label = str2;
        this.centerX = (bbox.left + bbox.right) / 2;
        this.centerY = (bbox.top + bbox.bottom) / 2;
    }

    @NotNull
    public final Rect getBbox() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1759008201") ? (Rect) iSurgeon.surgeon$dispatch("-1759008201", new Object[]{this}) : this.bbox;
    }

    @Nullable
    public final Integer getCanRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-871164705") ? (Integer) iSurgeon.surgeon$dispatch("-871164705", new Object[]{this}) : this.canRequest;
    }

    public final float getCenterX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901208608") ? ((Float) iSurgeon.surgeon$dispatch("-1901208608", new Object[]{this})).floatValue() : this.centerX;
    }

    public final float getCenterY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901178817") ? ((Float) iSurgeon.surgeon$dispatch("-1901178817", new Object[]{this})).floatValue() : this.centerY;
    }

    @Nullable
    public final String getLabel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-954307327") ? (String) iSurgeon.surgeon$dispatch("-954307327", new Object[]{this}) : this.label;
    }

    @Nullable
    public final Integer getNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412253323") ? (Integer) iSurgeon.surgeon$dispatch("-1412253323", new Object[]{this}) : this.number;
    }

    @Nullable
    public final Bitmap getObjectBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "557262855") ? (Bitmap) iSurgeon.surgeon$dispatch("557262855", new Object[]{this}) : this.objectBitmap;
    }

    @Nullable
    public final String getObjectCategory() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1558045350") ? (String) iSurgeon.surgeon$dispatch("1558045350", new Object[]{this}) : this.objectCategory;
    }

    @Nullable
    public final Double getScore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2075495903") ? (Double) iSurgeon.surgeon$dispatch("2075495903", new Object[]{this}) : this.score;
    }

    @Nullable
    public final Long getTimestamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1318188456") ? (Long) iSurgeon.surgeon$dispatch("-1318188456", new Object[]{this}) : this.timestamp;
    }

    public final void releaseObjectBitmap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1316886360")) {
            iSurgeon.surgeon$dispatch("1316886360", new Object[]{this});
            return;
        }
        Bitmap bitmap = this.objectBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.objectBitmap = null;
    }

    public final void setLabel(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322355819")) {
            iSurgeon.surgeon$dispatch("-1322355819", new Object[]{this, str});
        } else {
            this.label = str;
        }
    }

    public final void setObjectBitmap(@Nullable Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619814607")) {
            iSurgeon.surgeon$dispatch("-1619814607", new Object[]{this, bitmap});
        } else {
            this.objectBitmap = bitmap;
        }
    }

    public final void setScore(@Nullable Double d12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069065993")) {
            iSurgeon.surgeon$dispatch("-2069065993", new Object[]{this, d12});
        } else {
            this.score = d12;
        }
    }

    public /* synthetic */ RealtimeObject(Rect rect, Integer num, Integer num2, String str, Bitmap bitmap, Long l12, Double d12, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(rect, (i12 & 2) != 0 ? 0 : num, (i12 & 4) != 0 ? 0 : num2, (i12 & 8) != 0 ? null : str, (i12 & 16) != 0 ? null : bitmap, (i12 & 32) != 0 ? 0L : l12, d12, str2);
    }
}
