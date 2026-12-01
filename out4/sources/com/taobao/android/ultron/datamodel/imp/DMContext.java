package com.taobao.android.ultron.datamodel.imp;

import android.content.Context;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.ISubmitModule;
import com.taobao.android.ultron.datamodel.cache.CacheDataResult;
import com.taobao.android.ultron.datamodel.imp.diff.ComponentDiffInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DMContext implements IDMContext {
    public static final String LOG_TAG = "ultron-sdk";
    private Context mAppContext;
    private String mBizName;
    private CacheDataResult mCacheDataResult;
    private String mChildBizName;
    private JSONObject mCommon;
    List<IDMComponent> mComponentList;
    private JSONObject mData;
    List<DynamicTemplate> mDynamicTemplateList;
    private JSONObject mEndpoint;
    private DMEngine mEngine;
    private JSONObject mGlobal;
    boolean mGzip;
    private JSONObject mHierarchy;
    private JSONObject mLinkage;
    private String mProtocolFeatures;
    private String mRootComponentKey;
    private JSONObject mStructure;
    private ValidateModule mValidateModule;
    private String mProtocolVersion = "";
    Map<String, DMComponent> mComponentMap = new ConcurrentHashMap();
    Map<String, DMComponent> mRenderComponentMap = new ConcurrentHashMap();
    private Map<String, ExtendBlock> extendBlockComponentMap = new HashMap();
    private ConcurrentHashMap<String, JSONObject> mType2containerInfoMap = new ConcurrentHashMap<>();
    List<ComponentDiffInfo> diffInfos = new ArrayList();
    private boolean isCacheData = false;
    private Set<String> mCacheFields = new HashSet();

    public DMContext(boolean z) {
        this.mEngine = new DMEngine(z);
        this.mGzip = z;
    }

    private void mergeExtendBlock(Object obj, Object obj2) {
        if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
            return;
        }
        int i = 0;
        while (true) {
            JSONArray jSONArray = (JSONArray) obj;
            if (i >= jSONArray.size()) {
                return;
            }
            Object obj3 = jSONArray.get(i);
            JSONArray jSONArray2 = (JSONArray) obj2;
            if (!jSONArray2.contains(obj3)) {
                jSONArray2.add(obj3);
            }
            i++;
        }
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public String getBizName() {
        return this.mBizName;
    }

    public CacheDataResult getCacheDataResult() {
        return this.mCacheDataResult;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public String getChildBizName() {
        return this.mChildBizName;
    }

    public JSONObject getCommon() {
        return this.mCommon;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public IDMComponent getComponentByName(String str) {
        return this.mComponentMap.get(str);
    }

    public Map<String, DMComponent> getComponentMap() {
        return this.mComponentMap;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public List<IDMComponent> getComponents() {
        return this.mComponentList;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public List<IDMComponent> getComponentsByRoot(String str) {
        return this.mEngine.getComponentsByRoot(this, str);
    }

    public Context getContext() {
        return this.mAppContext;
    }

    public JSONObject getData() {
        return this.mData;
    }

    public List<ComponentDiffInfo> getDiffInfos() {
        return this.diffInfos;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public List<DynamicTemplate> getDynamicTemplateList() {
        return this.mDynamicTemplateList;
    }

    public JSONObject getEndpoint() {
        return this.mEndpoint;
    }

    public DMEngine getEngine() {
        return this.mEngine;
    }

    public Map<String, ExtendBlock> getExtendBlockComponentMap() {
        return this.extendBlockComponentMap;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public JSONObject getGlobal() {
        return this.mGlobal;
    }

    public JSONObject getHierarchy() {
        return this.mHierarchy;
    }

    public JSONArray getInput() {
        JSONObject jSONObject = this.mLinkage;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getJSONArray(ProtocolConst.KEY_INPUT);
    }

    public JSONObject getLinkage() {
        return this.mLinkage;
    }

    public String getProtocolFeatures() {
        return this.mProtocolFeatures;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public String getProtocolVersion() {
        return this.mProtocolVersion;
    }

    public Map<String, DMComponent> getRenderComponentMap() {
        return this.mRenderComponentMap;
    }

    public JSONArray getRequest() {
        JSONObject jSONObject = this.mLinkage;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getJSONArray(ProtocolConst.KEY_REQUEST);
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public IDMComponent getRootComponent() {
        return this.mEngine.getRootComponent();
    }

    public String getRootComponentKey() {
        return this.mRootComponentKey;
    }

    public JSONObject getStructure() {
        return this.mStructure;
    }

    public ConcurrentHashMap<String, JSONObject> getType2containerInfoMap() {
        return this.mType2containerInfoMap;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public boolean isCacheData() {
        return this.isCacheData;
    }

    public boolean isUseCache(String str) {
        return this.mCacheFields.contains(str);
    }

    public JSONObject mergeData(JSONObject jSONObject) {
        JSONObject jSONObject2 = this.mData;
        if (jSONObject2 == null) {
            this.mData = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
        return this.mData;
    }

    public JSONObject mergeStructure(JSONObject jSONObject) {
        Set<String> setKeySet = this.extendBlockComponentMap.keySet();
        if (setKeySet == null || setKeySet.isEmpty()) {
            this.mStructure = jSONObject;
            return jSONObject;
        }
        for (Map.Entry entry : jSONObject.entrySet()) {
            if (entry != null) {
                String str = (String) entry.getKey();
                if (setKeySet.contains(str)) {
                    Object value = entry.getValue();
                    Object obj = this.mStructure.get(str);
                    if (obj == null) {
                        this.mStructure.put(str, value);
                    }
                    mergeExtendBlock(value, obj);
                } else {
                    this.mStructure.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        return this.mStructure;
    }

    public void reset() {
        this.mEndpoint = null;
        this.mHierarchy = null;
        this.mStructure = null;
        this.mGlobal = null;
        this.mLinkage = null;
        this.mCommon = null;
        this.mProtocolVersion = null;
        this.mComponentList = null;
        this.mDynamicTemplateList = null;
        this.mData = null;
        if (!isUseCache("data")) {
            this.mComponentMap.clear();
        }
        this.mType2containerInfoMap.clear();
        this.mRenderComponentMap.clear();
        this.extendBlockComponentMap.clear();
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public void setBizName(String str) {
        this.mBizName = str;
    }

    public void setCacheData(boolean z) {
        this.isCacheData = z;
    }

    public void setCacheDataResult(CacheDataResult cacheDataResult) {
        this.mCacheDataResult = cacheDataResult;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public void setChildBizName(String str) {
        this.mChildBizName = str;
    }

    public void setCommon(JSONObject jSONObject) {
        this.mCommon = jSONObject;
    }

    public void setComponentList(List<IDMComponent> list) {
        this.mComponentList = list;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public void setComponents(List<IDMComponent> list) {
        this.mComponentList = list;
    }

    public void setContext(Context context) {
        if (context == null) {
            return;
        }
        this.mAppContext = context.getApplicationContext();
    }

    public void setData(JSONObject jSONObject) {
        this.mData = jSONObject;
    }

    public void setEndpoint(JSONObject jSONObject) {
        this.mEndpoint = jSONObject;
    }

    public void setEngine(DMEngine dMEngine) {
        this.mEngine = dMEngine;
    }

    public void setGlobal(JSONObject jSONObject) {
        this.mGlobal = jSONObject;
    }

    public void setHierarchy(JSONObject jSONObject) {
        this.mHierarchy = jSONObject;
    }

    public void setLinkage(JSONObject jSONObject) {
        this.mLinkage = jSONObject;
    }

    public void setProtocolFeatures(String str) {
        this.mProtocolFeatures = str;
    }

    public void setProtocolVersion(String str) {
        this.mProtocolVersion = str;
    }

    public void setRootComponentKey(String str) {
        this.mRootComponentKey = str;
    }

    public void setStructure(JSONObject jSONObject) {
        this.mStructure = jSONObject;
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public void setSubmitModule(ISubmitModule iSubmitModule) {
        this.mEngine.setSubmitModule(iSubmitModule);
    }

    public void setTemplateList(List<DynamicTemplate> list) {
        this.mDynamicTemplateList = list;
    }

    public void setType2containerInfoMap(Map<String, JSONObject> map) {
        if (map != null) {
            this.mType2containerInfoMap.clear();
            this.mType2containerInfoMap.putAll(map);
        }
    }

    public void setUseCache(String... strArr) {
        if (strArr != null) {
            this.mCacheFields.addAll(Arrays.asList(strArr));
        } else {
            this.mCacheFields.clear();
        }
    }

    @Override // com.taobao.android.ultron.datamodel.IDMContext
    public ValidateResult validate() {
        if (this.mValidateModule == null) {
            this.mValidateModule = new ValidateModule(this);
        }
        return this.mValidateModule.execute();
    }

    public DMContext(boolean z, Context context) {
        this.mEngine = new DMEngine(z);
        this.mGzip = z;
        setContext(context);
    }
}
