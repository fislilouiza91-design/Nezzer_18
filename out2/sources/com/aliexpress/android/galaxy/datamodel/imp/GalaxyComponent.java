package com.aliexpress.android.galaxy.datamodel.imp;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.AsyncType;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyEvent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.message.MessageChannel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GalaxyComponent implements IGalaxyComponent, Cloneable, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mCompName;
    private String mComponentKey;
    private JSONObject mData;
    private final JSONObject mEngineInfo;
    private final String mEngineType;
    private Map<String, List<IGalaxyEvent>> mEventMap;
    private JSONObject mEvents;
    private JSONObject mFields;
    private boolean mHasMore;
    private int mModifiedCount;
    private boolean mNeedSubmit;
    private GalaxyComponent mParent;
    private JSONObject mStashData;
    private boolean mSupportDynamic;
    private String mTriggerEvent;
    private AsyncType mAsyncType = AsyncType.NOTHING;
    private final List<IDMComponent> mChildren = new ArrayList();
    private final androidx.collection.a<String, Object> mExtMap = new androidx.collection.a<>();

    public GalaxyComponent(JSONObject jSONObject, String str, JSONObject jSONObject2, Map<String, List<IGalaxyEvent>> map) {
        this.mEngineType = str;
        this.mEngineInfo = jSONObject2;
        this.mEventMap = map;
        loadData(jSONObject);
    }

    private void loadData(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387360904")) {
            iSurgeon.surgeon$dispatch("1387360904", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException();
        }
        this.mData = jSONObject;
        this.mCompName = jSONObject.getString("compName");
        JSONObject jSONObject2 = this.mData.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
            jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject2);
        }
        this.mFields = jSONObject2;
        if (this.mCompName == null) {
            this.mCompName = InitSecurityBridge.BLANK_STRING;
            jSONObject.put("compName", InitSecurityBridge.BLANK_STRING);
        }
        this.mEvents = this.mData.getJSONObject("events");
        this.mSupportDynamic = this.mData.containsKey("supportDynamic") ? this.mData.getBoolean("supportDynamic").booleanValue() : false;
        this.mHasMore = this.mData.containsKey("hasMore") ? this.mData.getBoolean("hasMore").booleanValue() : false;
        if (this.mData.containsKey("needSubmit")) {
            if (this.mData.get("needSubmit") instanceof Boolean) {
                this.mNeedSubmit = this.mData.getBoolean("needSubmit").booleanValue();
            } else {
                String string = this.mData.getString("needSubmit");
                this.mNeedSubmit = string != null && string.equalsIgnoreCase("true");
            }
        }
        w20.a.a(jSONObject, this.mComponentKey);
    }

    public void addChild(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301469734")) {
            iSurgeon.surgeon$dispatch("1301469734", new Object[]{this, iGalaxyComponent});
        } else {
            this.mChildren.add(iGalaxyComponent);
        }
    }

    public void addChildren(List<IGalaxyComponent> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75709987")) {
            iSurgeon.surgeon$dispatch("75709987", new Object[]{this, list});
        } else {
            this.mChildren.addAll(list);
        }
    }

    public JSONObject adjustData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907518209") ? (JSONObject) iSurgeon.surgeon$dispatch("-1907518209", new Object[]{this}) : this.mData;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public AsyncType getAsyncType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1931242769") ? (AsyncType) iSurgeon.surgeon$dispatch("1931242769", new Object[]{this}) : this.mAsyncType;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ String getCardGroup() {
        return p20.a.a(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public List<IDMComponent> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1885429430") ? (List) iSurgeon.surgeon$dispatch("-1885429430", new Object[]{this}) : this.mChildren;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public String getCompName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "202949534") ? (String) iSurgeon.surgeon$dispatch("202949534", new Object[]{this}) : this.mCompName;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ JSONObject getContainerInfo() {
        return p20.a.b(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ String getContainerType() {
        return p20.a.c(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "921441394") ? (JSONObject) iSurgeon.surgeon$dispatch("921441394", new Object[]{this}) : this.mData;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getEngineInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "313108236") ? (JSONObject) iSurgeon.surgeon$dispatch("313108236", new Object[]{this}) : this.mEngineInfo;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public String getEngineType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "283019968") ? (String) iSurgeon.surgeon$dispatch("283019968", new Object[]{this}) : this.mEngineType;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public Map<String, List<IDMEvent>> getEventMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "418573007") ? (Map) iSurgeon.surgeon$dispatch("418573007", new Object[]{this}) : this.mEventMap;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public Map<String, List<IGalaxyEvent>> getEventMapGalaxy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "999875039") ? (Map) iSurgeon.surgeon$dispatch("999875039", new Object[]{this}) : this.mEventMap;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getEvents() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589668067") ? (JSONObject) iSurgeon.surgeon$dispatch("589668067", new Object[]{this}) : this.mEvents;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public androidx.collection.a<String, Object> getExtMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-951167562") ? (androidx.collection.a) iSurgeon.surgeon$dispatch("-951167562", new Object[]{this}) : this.mExtMap;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getExtension() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440682353")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-440682353", new Object[]{this});
        }
        JSONObject jSONObject = this.mData;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getJSONObject("extension");
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getFields() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1176378691") ? (JSONObject) iSurgeon.surgeon$dispatch("1176378691", new Object[]{this}) : this.mFields;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ JSONObject getHidden() {
        return p20.a.d(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957071039")) {
            return (String) iSurgeon.surgeon$dispatch("957071039", new Object[]{this});
        }
        JSONObject jSONObject = this.mData;
        return jSONObject == null ? "unknown" : jSONObject.getString("id");
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700592241")) {
            return (String) iSurgeon.surgeon$dispatch("1700592241", new Object[]{this});
        }
        return TextUtils.isEmpty(this.mComponentKey) ? "unknown" : this.mComponentKey;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ JSONObject getLayout() {
        return p20.a.e(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ JSONObject getLayoutStyle() {
        return p20.a.f(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ String getLayoutType() {
        return p20.a.g(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ LinkageType getLinkageType() {
        return p20.a.h(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ MessageChannel getMessageChannel() {
        return p20.a.i(this);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public int getModifiedCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1262814213") ? ((Integer) iSurgeon.surgeon$dispatch("-1262814213", new Object[]{this})).intValue() : this.mModifiedCount;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public String getPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324005619")) {
            return (String) iSurgeon.surgeon$dispatch("-324005619", new Object[]{this});
        }
        JSONObject jSONObject = this.mData;
        return jSONObject == null ? "unknown" : jSONObject.getString("position");
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public JSONObject getStashData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1669431537") ? (JSONObject) iSurgeon.surgeon$dispatch("-1669431537", new Object[]{this}) : this.mStashData;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795377603")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1795377603", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.mData;
        if (jSONObject == null) {
            return 2;
        }
        String string = jSONObject.getString(INoCaptchaComponent.status);
        if ("hidden".equals(string)) {
            return 0;
        }
        if ("disable".equals(string)) {
            return 1;
        }
        return "invisible".equals(string) ? 3 : 2;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public String getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71512108")) {
            return (String) iSurgeon.surgeon$dispatch("71512108", new Object[]{this});
        }
        JSONObject jSONObject = this.mData;
        return jSONObject == null ? "unknown" : jSONObject.getString("tag");
    }

    public String getTriggerEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "986987686") ? (String) iSurgeon.surgeon$dispatch("986987686", new Object[]{this}) : this.mTriggerEvent;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ String getType() {
        return p20.a.k(this);
    }

    public boolean hasMore() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-271627769") ? ((Boolean) iSurgeon.surgeon$dispatch("-271627769", new Object[]{this})).booleanValue() : this.mHasMore;
    }

    public boolean needSubmit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1244472654") ? ((Boolean) iSurgeon.surgeon$dispatch("1244472654", new Object[]{this})).booleanValue() : this.mNeedSubmit;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public void onReload(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886933296")) {
            iSurgeon.surgeon$dispatch("1886933296", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                return;
            }
            loadData(jSONObject);
        }
    }

    public void onReloadEvent(Map<String, List<IGalaxyEvent>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47361483")) {
            iSurgeon.surgeon$dispatch("-47361483", new Object[]{this, map});
        } else {
            this.mEventMap = map;
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public void record() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1433365479")) {
            iSurgeon.surgeon$dispatch("1433365479", new Object[]{this});
            return;
        }
        this.mStashData = JSON.parseObject(this.mData.toJSONString());
        Map<String, List<IGalaxyEvent>> map = this.mEventMap;
        if (map != null) {
            u20.b.a(map);
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public void rollBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408890772")) {
            iSurgeon.surgeon$dispatch("1408890772", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.mStashData;
        if (jSONObject != null) {
            loadData(jSONObject);
            this.mStashData = null;
        }
        Map<String, List<IGalaxyEvent>> map = this.mEventMap;
        if (map != null) {
            u20.b.b(map);
        }
    }

    public void setAsyncTypeTrigger() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179001874")) {
            iSurgeon.surgeon$dispatch("-179001874", new Object[]{this});
        } else {
            this.mAsyncType = AsyncType.TRIGGER;
        }
    }

    public void setComponentKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639202968")) {
            iSurgeon.surgeon$dispatch("639202968", new Object[]{this, str});
        } else {
            this.mComponentKey = str;
            w20.a.a(this.mData, str);
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ void setCustomValidate(IDMComponent.CustomValidate customValidate) {
        p20.a.l(this, customValidate);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ void setMessageChannel(MessageChannel messageChannel) {
        p20.a.m(this, messageChannel);
    }

    public void setParent(GalaxyComponent galaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365201807")) {
            iSurgeon.surgeon$dispatch("-365201807", new Object[]{this, galaxyComponent});
        } else {
            this.mParent = galaxyComponent;
        }
    }

    public void setTriggerEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929728248")) {
            iSurgeon.surgeon$dispatch("929728248", new Object[]{this, str});
        } else {
            this.mTriggerEvent = str;
        }
    }

    public JSONObject submitData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2077717590") ? (JSONObject) iSurgeon.surgeon$dispatch("2077717590", new Object[]{this}) : this.mData;
    }

    public boolean supportDynamic() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "25090924") ? ((Boolean) iSurgeon.surgeon$dispatch("25090924", new Object[]{this})).booleanValue() : this.mSupportDynamic;
    }

    @NonNull
    public JSONObject toJsonInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699330937")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1699330937", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", getId());
        jSONObject.put("tag", getTag());
        jSONObject.put("type", this.mCompName);
        JSONObject jSONObject2 = this.mData;
        jSONObject.put(AHEWrapperView.DATA, jSONObject2 != null ? jSONObject2.toJSONString() : null);
        JSONObject jSONObject3 = this.mFields;
        jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3 != null ? jSONObject3.toJSONString() : null);
        AsyncType asyncType = this.mAsyncType;
        jSONObject.put("linkageType", asyncType != null ? asyncType.toString() : null);
        jSONObject.put("containerType", this.mEngineType);
        JSONObject jSONObject4 = this.mEngineInfo;
        jSONObject.put("containerInfo", jSONObject4 != null ? jSONObject4.toJSONString() : null);
        jSONObject.put("submit", Boolean.valueOf(this.mNeedSubmit));
        JSONObject jSONObject5 = this.mEvents;
        jSONObject.put("events", jSONObject5 != null ? jSONObject5.toJSONString() : null);
        jSONObject.put("extendBlock", Boolean.valueOf(this.mSupportDynamic));
        return jSONObject;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public void updateModifiedCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260252501")) {
            iSurgeon.surgeon$dispatch("260252501", new Object[]{this});
        } else {
            this.mModifiedCount++;
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ void writeBackData(JSONObject jSONObject, boolean z) {
        p20.a.o(this, jSONObject, z);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public final /* synthetic */ void writeBackFields(JSONObject jSONObject, boolean z) {
        p20.a.p(this, jSONObject, z);
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    public void writeFields(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539929440")) {
            iSurgeon.surgeon$dispatch("-1539929440", new Object[]{this, str, obj});
        } else {
            if (this.mFields == null || TextUtils.isEmpty(str) || obj == null) {
                return;
            }
            this.mFields.put(str, obj);
        }
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    /* JADX INFO: renamed from: getParent, reason: merged with bridge method [inline-methods] */
    public IGalaxyComponent mo604getParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-737635771") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-737635771", new Object[]{this}) : this.mParent;
    }

    @Override // com.aliexpress.android.galaxy.common.model.IGalaxyComponent
    @NonNull
    public o20.a validate() {
        JSONObject jSONObject;
        int size;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427311988")) {
            return (o20.a) iSurgeon.surgeon$dispatch("-1427311988", new Object[]{this});
        }
        o20.a aVar = new o20.a();
        JSONObject jSONObject2 = this.mData;
        if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("validate")) != null) {
            JSONArray jSONArray = jSONObject.getJSONArray(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            JSONArray jSONArray2 = jSONObject.getJSONArray("regex");
            JSONArray jSONArray3 = jSONObject.getJSONArray("msg");
            if (jSONArray != null && jSONArray2 != null && jSONArray3 != null && !jSONArray.isEmpty() && (size = jSONArray.size()) == jSONArray2.size() && size == jSONArray3.size()) {
                for (int i = 0; i < size; i++) {
                    String string = jSONArray.getString(i);
                    JSONObject jSONObject3 = this.mFields;
                    Pattern patternCompile = null;
                    String string2 = jSONObject3 != null ? jSONObject3.getString(string) : null;
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONArray2.getString(i);
                    String string4 = jSONArray3.getString(i);
                    try {
                        patternCompile = Pattern.compile(string3);
                    } catch (Exception unused) {
                    }
                    if (patternCompile != null && !patternCompile.matcher(string2).find()) {
                        aVar.setValidateState(false);
                        aVar.setValidateFailedMsg(string4);
                        aVar.a(this);
                        return aVar;
                    }
                }
            }
        }
        return aVar;
    }
}
