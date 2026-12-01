package com.lazada.msg.ui.component.messageflow.message.ahe.handler;

import android.text.Editable;
import android.view.View;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.eventhandler.AHESetDataEventHandler;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.component.msgflow.MessageFlowPresenter;
import com.taobao.message.uicommon.model.MessageVO;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import p4.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB%\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u000b2\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0014\u001a\u00020\u00132\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImUpdateLocalDataEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "", "mTargetAccountId", "Ljava/lang/ref/WeakReference;", "Lcom/lazada/msg/ui/fragment/MessageListFragment;", "mMessageListFragment", "<init>", "(Ljava/lang/String;Ljava/lang/ref/WeakReference;)V", "", "localData", "", "cleanRemoveCacheData", "(Ljava/util/Map;)Z", "", "", "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Companion", "a", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAHEImUpdateLocalDataEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHEImUpdateLocalDataEventHandler.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImUpdateLocalDataEventHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n766#2:224\n857#2,2:225\n1#3:227\n*S KotlinDebug\n*F\n+ 1 AHEImUpdateLocalDataEventHandler.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/handler/AHEImUpdateLocalDataEventHandler\n*L\n63#1:224\n63#1:225,2\n*E\n"})
public final class AHEImUpdateLocalDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_IMUPDATELOCALDATA = -4057992633085152593L;

    @NotNull
    private static final String REMOVE_CACHE_DATA_TAG = "Remove___Cache___Data___Tag";

    @NotNull
    private static final String TAG = "ImUpdateLocalData";

    @NotNull
    private static final String VALUE_KEY_TEXT = "{text}";

    @Nullable
    private final WeakReference<MessageListFragment> mMessageListFragment;

    @Nullable
    private final String mTargetAccountId;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AHEImUpdateLocalDataEventHandler(@Nullable String str) {
        WeakReference weakReference = null;
        this(str, weakReference, 2, weakReference);
    }

    private final boolean cleanRemoveCacheData(Map<String, ?> localData) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564030904")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-564030904", new Object[]{this, localData})).booleanValue();
        }
        Object obj = localData.get(REMOVE_CACHE_DATA_TAG);
        String string = obj != null ? obj.toString() : null;
        if (string != null && string.length() != 0) {
            Set<String> setKeySet = localData.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                if (w.u((String) obj2, string, false)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                localData.remove((String) it.next());
                z = true;
            }
        }
        if (!localData.containsKey(REMOVE_CACHE_DATA_TAG)) {
            return z;
        }
        localData.remove(REMOVE_CACHE_DATA_TAG);
        return true;
    }

    public void handleEvent(@NotNull c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        boolean zCleanRemoveCacheData;
        String string;
        MessageListFragment messageListFragment;
        MessageFlowPresenter messageFlowPresenterS2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700170924")) {
            iSurgeon.surgeon$dispatch("700170924", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(runtimeContext, "runtimeContext");
        if (Env.isDebug()) {
            i.e(Arrays.toString(args), "toString(this)");
        }
        if (args == null || args.length == 0) {
            return;
        }
        JSONObject jSONObjectD = nn1.c.d(o.p(0, args));
        Boolean boolCastToBoolean = TypeUtils.castToBoolean(o.p(1, args));
        boolean zBooleanValue = boolCastToBoolean == null ? true : boolCastToBoolean.booleanValue();
        Boolean boolCastToBoolean2 = TypeUtils.castToBoolean(o.p(2, args));
        boolean zBooleanValue2 = boolCastToBoolean2 == null ? true : boolCastToBoolean2.booleanValue();
        if (jSONObjectD == null || jSONObjectD.isEmpty()) {
            return;
        }
        Object parent = runtimeContext.T().getParent();
        JSONObject jSONObject = null;
        View view = parent instanceof View ? (View) parent : null;
        Object tag = view != null ? view.getTag() : null;
        MessageVO messageVO = tag instanceof MessageVO ? (MessageVO) tag : null;
        Object obj = messageVO != null ? messageVO.tag : null;
        MessageDO messageDO = obj instanceof MessageDO ? (MessageDO) obj : null;
        if (messageDO != null) {
            Map concurrentHashMap = messageDO.localData;
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                messageDO.localData = concurrentHashMap;
            }
            Map map = concurrentHashMap;
            zCleanRemoveCacheData = cleanRemoveCacheData(map);
            if (!zBooleanValue && !map.isEmpty()) {
                map.clear();
                zCleanRemoveCacheData = true;
            }
            for (Map.Entry entry : jSONObjectD.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    map.remove(str);
                } else {
                    String string3 = value.toString();
                    if (i.a(string3, VALUE_KEY_TEXT) && (event instanceof n)) {
                        String str2 = (String) map.get(str);
                        if (str2 == null) {
                            str2 = "";
                        }
                        Editable editableF = ((n) event).f();
                        if (editableF == null || (string2 = editableF.toString()) == null) {
                            string2 = "";
                        }
                        if (!str2.equals(string2)) {
                            if (string2.length() == 0) {
                                map.remove(str);
                            } else {
                                map.put(str, string2);
                            }
                        }
                    } else {
                        map.put(str, string3);
                    }
                }
                zCleanRemoveCacheData = true;
            }
            if (zCleanRemoveCacheData) {
                WeakReference<MessageListFragment> weakReference = this.mMessageListFragment;
                if (weakReference != null && (messageListFragment = weakReference.get()) != null && (messageFlowPresenterS2 = messageListFragment.S2()) != null) {
                    messageFlowPresenterS2.updateLocalData(Collections.singletonList(messageDO));
                }
                jSONObject = new JSONObject();
                jSONObject.putAll(map);
            }
        } else {
            JSONObject jSONObjectT = runtimeContext.t();
            Object obj2 = jSONObjectT != null ? jSONObjectT.get("__localData__") : null;
            JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            boolean zCleanRemoveCacheData2 = cleanRemoveCacheData(jSONObject2);
            if (!zBooleanValue && !jSONObject2.isEmpty()) {
                jSONObject2.clear();
                zCleanRemoveCacheData2 = true;
            }
            zCleanRemoveCacheData = zCleanRemoveCacheData2;
            for (Map.Entry entry2 : jSONObjectD.entrySet()) {
                String str3 = (String) entry2.getKey();
                Object value2 = entry2.getValue();
                if (value2 == null) {
                    jSONObject2.remove(str3);
                } else {
                    String string4 = value2.toString();
                    if (i.a(string4, VALUE_KEY_TEXT) && (event instanceof n)) {
                        Object obj3 = jSONObject2.get(str3);
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        Editable editableF2 = ((n) event).f();
                        if (editableF2 == null || (string = editableF2.toString()) == null) {
                            string = "";
                        }
                        if (!obj3.equals(string)) {
                            if (string.length() == 0) {
                                jSONObject2.remove(str3);
                            } else {
                                jSONObject2.put(str3, string);
                            }
                        }
                    } else {
                        jSONObject2.put(str3, string4);
                    }
                }
                zCleanRemoveCacheData = true;
            }
            if (zCleanRemoveCacheData) {
                jSONObject = jSONObject2;
            }
        }
        if (zCleanRemoveCacheData) {
            JSONObject jSONObjectT2 = runtimeContext.t();
            if (zBooleanValue2) {
                JSONObject jSONObject3 = jSONObjectT2 == null ? new JSONObject() : new JSONObject(jSONObjectT2);
                if (jSONObject == null) {
                    jSONObject3.remove("__localData__");
                } else {
                    jSONObject3.put("__localData__", jSONObject);
                }
                AHESetDataEventHandler.setData(jSONObject3, runtimeContext);
                return;
            }
            if (jSONObjectT2 != null) {
                if (jSONObject == null) {
                    jSONObjectT2.remove("__localData__");
                } else {
                    jSONObjectT2.put("__localData__", jSONObject);
                }
            }
        }
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560660522")) {
            iSurgeon.surgeon$dispatch("-560660522", new Object[]{this, args, runtimeContext});
        } else {
            i.f(runtimeContext, "runtimeContext");
            super.prepareBindEventWithArgs(args, runtimeContext);
        }
    }

    public /* synthetic */ AHEImUpdateLocalDataEventHandler(String str, WeakReference weakReference, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : weakReference);
    }

    @JvmOverloads
    public AHEImUpdateLocalDataEventHandler(@Nullable String str, @Nullable WeakReference<MessageListFragment> weakReference) {
        this.mTargetAccountId = str;
        this.mMessageListFragment = weakReference;
    }
}
