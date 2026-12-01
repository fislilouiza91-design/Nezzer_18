package com.ahe.android.hybridengine.feature.snapshot.model;

import android.graphics.Rect;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel;", "Ljava/io/Serializable;", "()V", "eventList", CodeInputView.EMPTY_TEXT, "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel$EventModel;", "getEventList", "()Ljava/util/List;", "setEventList", "(Ljava/util/List;)V", "rect", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "contains", CodeInputView.EMPTY_TEXT, "x", CodeInputView.EMPTY_TEXT, "y", "toJSON", "Lcom/alibaba/fastjson/JSONObject;", "Companion", "EventModel", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHESnapshotActionModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<EventModel> eventList;

    @Nullable
    private Rect rect;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel$Companion;", CodeInputView.EMPTY_TEXT, "()V", "fromJSON", "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel;", "jsonObject", "Lcom/alibaba/fastjson/JSONObject;", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final AHESnapshotActionModel fromJSON(@NotNull JSONObject jsonObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1744050132")) {
                return (AHESnapshotActionModel) iSurgeon.surgeon$dispatch("1744050132", new Object[]{this, jsonObject});
            }
            i.f(jsonObject, "jsonObject");
            AHESnapshotActionModel aHESnapshotActionModel = new AHESnapshotActionModel();
            String string = jsonObject.getString("rect");
            if (string != null) {
                aHESnapshotActionModel.setRect(Rect.unflattenFromString(string));
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jsonObject.getJSONArray("eventList");
            if (jSONArray != null) {
                for (Object obj : jSONArray) {
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject != null) {
                        arrayList.add(EventModel.INSTANCE.fromJSON(jSONObject));
                    }
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            aHESnapshotActionModel.setEventList(arrayList);
            return aHESnapshotActionModel;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel$EventModel;", "Ljava/io/Serializable;", "()V", "eventId", CodeInputView.EMPTY_TEXT, "getEventId", "()J", "setEventId", "(J)V", "params", "Lcom/alibaba/fastjson/JSONObject;", "getParams", "()Lcom/alibaba/fastjson/JSONObject;", "setParams", "(Lcom/alibaba/fastjson/JSONObject;)V", "toJSON", "Companion", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EventModel implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private long eventId;

        @Nullable
        private JSONObject params;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel$EventModel$Companion;", CodeInputView.EMPTY_TEXT, "()V", "fromJSON", "Lcom/ahe/android/hybridengine/feature/snapshot/model/AHESnapshotActionModel$EventModel;", "jsonObject", "Lcom/alibaba/fastjson/JSONObject;", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final EventModel fromJSON(@NotNull JSONObject jsonObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-671330758")) {
                    return (EventModel) iSurgeon.surgeon$dispatch("-671330758", new Object[]{this, jsonObject});
                }
                i.f(jsonObject, "jsonObject");
                EventModel eventModel = new EventModel();
                JSONObject jSONObject = jsonObject.getJSONObject("params");
                if (jSONObject != null) {
                    eventModel.setParams(jSONObject);
                }
                eventModel.setEventId(jsonObject.getLongValue("eventId"));
                return eventModel;
            }

            private Companion() {
            }
        }

        public final long getEventId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1752538566") ? ((Long) iSurgeon.surgeon$dispatch("-1752538566", new Object[]{this})).longValue() : this.eventId;
        }

        @Nullable
        public final JSONObject getParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-667741623") ? (JSONObject) iSurgeon.surgeon$dispatch("-667741623", new Object[]{this}) : this.params;
        }

        public final void setEventId(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-265826126")) {
                iSurgeon.surgeon$dispatch("-265826126", new Object[]{this, Long.valueOf(j10)});
            } else {
                this.eventId = j10;
            }
        }

        public final void setParams(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-858794253")) {
                iSurgeon.surgeon$dispatch("-858794253", new Object[]{this, jSONObject});
            } else {
                this.params = jSONObject;
            }
        }

        @NotNull
        public final JSONObject toJSON() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2049966626")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("2049966626", new Object[]{this});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventId", Long.valueOf(this.eventId));
            jSONObject.put("params", this.params);
            return jSONObject;
        }
    }

    public final boolean contains(float x10, float y10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "701269813")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("701269813", new Object[]{this, Float.valueOf(x10), Float.valueOf(y10)})).booleanValue();
        }
        Rect rect = this.rect;
        if (rect != null) {
            i.c(rect);
            if (x10 >= rect.left) {
                Rect rect2 = this.rect;
                i.c(rect2);
                if (x10 < rect2.right) {
                    Rect rect3 = this.rect;
                    i.c(rect3);
                    if (y10 >= rect3.top) {
                        Rect rect4 = this.rect;
                        i.c(rect4);
                        if (y10 < rect4.bottom) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public final List<EventModel> getEventList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-682353927") ? (List) iSurgeon.surgeon$dispatch("-682353927", new Object[]{this}) : this.eventList;
    }

    @Nullable
    public final Rect getRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1070444105") ? (Rect) iSurgeon.surgeon$dispatch("1070444105", new Object[]{this}) : this.rect;
    }

    public final void setEventList(@Nullable List<EventModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388842101")) {
            iSurgeon.surgeon$dispatch("-388842101", new Object[]{this, list});
        } else {
            this.eventList = list;
        }
    }

    public final void setRect(@Nullable Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404093861")) {
            iSurgeon.surgeon$dispatch("1404093861", new Object[]{this, rect});
        } else {
            this.rect = rect;
        }
    }

    @NotNull
    public final JSONObject toJSON() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060340467")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2060340467", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        Rect rect = this.rect;
        jSONObject.put("rect", rect == null ? null : rect.flattenToString());
        List<EventModel> list = this.eventList;
        if (list == null) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (EventModel eventModel : list) {
            if (eventModel != null) {
                jSONArray.add(eventModel.toJSON());
            }
        }
        jSONObject.put("eventList", jSONArray);
        return jSONObject;
    }
}
