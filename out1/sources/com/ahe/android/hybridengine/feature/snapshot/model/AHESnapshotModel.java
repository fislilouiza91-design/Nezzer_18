package com.ahe.android.hybridengine.feature.snapshot.model;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010!\u001a\u00020\"R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\tR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006$"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;", CodeInputView.EMPTY_TEXT, AHESnapshotModel.KEY_BIZ_TYPE, CodeInputView.EMPTY_TEXT, "cacheKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getBizType", "()Ljava/lang/String;", "setBizType", "(Ljava/lang/String;)V", "getCacheKey", "setCacheKey", AHESnapshotModel.KEY_ERROR_MSG, "getErrorMsg", "setErrorMsg", AHESnapshotModel.KEY_FILE_PATH, "getFilePath", "setFilePath", "genBitmapCost", CodeInputView.EMPTY_TEXT, "getGenBitmapCost", "()J", "setGenBitmapCost", "(J)V", "height", CodeInputView.EMPTY_TEXT, "getHeight", "()I", "setHeight", "(I)V", "width", "getWidth", "setWidth", "toJSONObject", "Lcom/alibaba/fastjson/JSONObject;", "Companion", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHESnapshotModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEY_BIZ_TYPE = "bizType";

    @NotNull
    public static final String KEY_CACHE_KEY = "itemName";

    @NotNull
    public static final String KEY_ERROR_MSG = "errorMsg";

    @NotNull
    public static final String KEY_FILE_PATH = "filePath";

    @NotNull
    public static final String KEY_H = "h";

    @NotNull
    public static final String KEY_W = "w";

    @NotNull
    private String bizType;

    @NotNull
    private String cacheKey;

    @NotNull
    private String errorMsg;

    @Nullable
    private String filePath;
    private long genBitmapCost;
    private int height;
    private int width;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel$Companion;", CodeInputView.EMPTY_TEXT, "()V", "KEY_BIZ_TYPE", CodeInputView.EMPTY_TEXT, "KEY_CACHE_KEY", "KEY_ERROR_MSG", "KEY_FILE_PATH", "KEY_H", "KEY_W", "fromJSON", "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotModel;", "jsonObject", "Lcom/alibaba/fastjson/JSONObject;", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final AHESnapshotModel fromJSON(@NotNull JSONObject jsonObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-691102360")) {
                return (AHESnapshotModel) iSurgeon.surgeon$dispatch("-691102360", new Object[]{this, jsonObject});
            }
            i.f(jsonObject, "jsonObject");
            String string = jsonObject.getString(AHESnapshotModel.KEY_FILE_PATH);
            String string2 = jsonObject.getString(AHESnapshotModel.KEY_CACHE_KEY);
            String string3 = jsonObject.getString(AHESnapshotModel.KEY_BIZ_TYPE);
            if (string == null || string2 == null || string3 == null) {
                return null;
            }
            AHESnapshotModel aHESnapshotModel = new AHESnapshotModel(string3, string2);
            aHESnapshotModel.setFilePath(string);
            aHESnapshotModel.setHeight(jsonObject.getIntValue(AHESnapshotModel.KEY_H));
            aHESnapshotModel.setWidth(jsonObject.getIntValue(AHESnapshotModel.KEY_W));
            return aHESnapshotModel;
        }

        private Companion() {
        }
    }

    public AHESnapshotModel(@NotNull String str, @NotNull String str2) {
        i.f(str, KEY_BIZ_TYPE);
        i.f(str2, "cacheKey");
        this.bizType = str;
        this.cacheKey = str2;
        this.height = -1;
        this.width = -1;
        this.errorMsg = CodeInputView.EMPTY_TEXT;
    }

    @NotNull
    public final String getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-707202563") ? (String) iSurgeon.surgeon$dispatch("-707202563", new Object[]{this}) : this.bizType;
    }

    @NotNull
    public final String getCacheKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "764084131") ? (String) iSurgeon.surgeon$dispatch("764084131", new Object[]{this}) : this.cacheKey;
    }

    @NotNull
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1872988799") ? (String) iSurgeon.surgeon$dispatch("1872988799", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public final String getFilePath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241808871") ? (String) iSurgeon.surgeon$dispatch("241808871", new Object[]{this}) : this.filePath;
    }

    public final long getGenBitmapCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2103120440") ? ((Long) iSurgeon.surgeon$dispatch("2103120440", new Object[]{this})).longValue() : this.genBitmapCost;
    }

    public final int getHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1208309222") ? ((Integer) iSurgeon.surgeon$dispatch("1208309222", new Object[]{this})).intValue() : this.height;
    }

    public final int getWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "89352765") ? ((Integer) iSurgeon.surgeon$dispatch("89352765", new Object[]{this})).intValue() : this.width;
    }

    public final void setBizType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064696551")) {
            iSurgeon.surgeon$dispatch("-2064696551", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.bizType = str;
        }
    }

    public final void setCacheKey(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965523557")) {
            iSurgeon.surgeon$dispatch("-1965523557", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.cacheKey = str;
        }
    }

    public final void setErrorMsg(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949217217")) {
            iSurgeon.surgeon$dispatch("-1949217217", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.errorMsg = str;
        }
    }

    public final void setFilePath(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976187433")) {
            iSurgeon.surgeon$dispatch("-976187433", new Object[]{this, str});
        } else {
            this.filePath = str;
        }
    }

    public final void setGenBitmapCost(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161331572")) {
            iSurgeon.surgeon$dispatch("161331572", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.genBitmapCost = j10;
        }
    }

    public final void setHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422958724")) {
            iSurgeon.surgeon$dispatch("-422958724", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.height = i10;
        }
    }

    public final void setWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23990893")) {
            iSurgeon.surgeon$dispatch("23990893", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.width = i10;
        }
    }

    @NotNull
    public final JSONObject toJSONObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788118200")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("788118200", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_CACHE_KEY, this.cacheKey);
        jSONObject.put(KEY_FILE_PATH, this.filePath);
        jSONObject.put(KEY_BIZ_TYPE, this.bizType);
        jSONObject.put(KEY_H, Integer.valueOf(this.height));
        jSONObject.put(KEY_W, Integer.valueOf(this.width));
        jSONObject.put(KEY_ERROR_MSG, this.errorMsg);
        return jSONObject;
    }
}
