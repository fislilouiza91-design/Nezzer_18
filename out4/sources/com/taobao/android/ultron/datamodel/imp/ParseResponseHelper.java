package com.taobao.android.ultron.datamodel.imp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.aliexpress.framework.base.a;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.cache.CacheDataResult;
import com.taobao.android.ultron.datamodel.cache.UltronTemplateManager;
import com.taobao.android.ultron.utils.UMLLUtils;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ParseResponseHelper {
    private static final String TAG = "ParseResponseHelper";
    private volatile CacheDataResult cacheDataResult;
    private DMContext mDMContext;
    private AsyncTask<Void, Void, CacheDataResult> parseCacheAsyncTask;
    private boolean mIsSuccess = false;
    private Map<String, Object> mExtraData = new HashMap();

    @Keep
    public static class TemplateInfo implements Serializable {
        public String id;
        public String version;

        public TemplateInfo(String str, String str2) {
            this.id = str;
            this.version = str2;
        }
    }

    public ParseResponseHelper(DMContext dMContext) {
        this.mDMContext = dMContext;
    }

    private String getContainerTypeByComponentType(String str, Map<String, JSONObject> map) {
        JSONObject jSONObject = map.get(str);
        return jSONObject != null ? jSONObject.getString(ProtocolConst.KEY_CONTAINER_TYPE) : "native";
    }

    public static List<TemplateInfo> getTemplateInfo(Context context, String str) {
        List<String> templateIds = UltronTemplateManager.getInstance(context, str).getTemplateIds();
        UnifyLog.i(TAG, "getTemplateInfo list:" + templateIds);
        if (templateIds == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(templateIds.size());
        Iterator<String> it = templateIds.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split("_\\$_");
            if (strArrSplit.length >= 1) {
                arrayList.add(new TemplateInfo(strArrSplit[0], strArrSplit.length == 2 ? strArrSplit[1] : null));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CacheDataResult parseCacheData(JSONObject jSONObject, JSONArray jSONArray) {
        String str;
        String[] componentInfo;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        CacheDataResult cacheDataResult = new CacheDataResult();
        if (jSONObject != null && jSONArray != null && !jSONArray.isEmpty()) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_CONTAINER);
            if (jSONObject2 != null && (jSONArray2 = jSONObject2.getJSONArray("data")) != null) {
                int size = jSONArray2.size();
                int i = 0;
                while (i < size) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                    if (jSONObject3 == null) {
                        jSONArray3 = jSONArray2;
                    } else {
                        arrayList.add(new DynamicTemplate(jSONObject3));
                        JSONArray jSONArray4 = jSONObject3.getJSONArray("type");
                        int size2 = jSONArray4.size();
                        int i2 = 0;
                        while (true) {
                            jSONArray3 = jSONArray2;
                            if (i2 < size2) {
                                String string = jSONArray4.getString(i2);
                                jSONObject3.toString();
                                map.put(string, jSONObject3);
                                i2++;
                                jSONArray2 = jSONArray3;
                            }
                        }
                    }
                    i++;
                    jSONArray2 = jSONArray3;
                }
            }
            if (jSONArray.contains(ProtocolConst.KEY_CONTAINER)) {
                cacheDataResult.setTemplateList(arrayList);
                cacheDataResult.setContainerMap(map);
            }
            if (jSONArray.contains("data")) {
                HashMap map2 = new HashMap();
                JSONObject jSONObject4 = jSONObject.getJSONObject("data");
                if (jSONObject4 != null) {
                    boolean zHasFeature = hasFeature(ProtocolFeatures.FEATURE_TAG_ID);
                    for (Map.Entry entry : jSONObject4.entrySet()) {
                        if (entry != null && (str = (String) entry.getKey()) != null) {
                            Object value = entry.getValue();
                            if (value instanceof JSONObject) {
                                if (zHasFeature && (componentInfo = ParseModule.getComponentInfo(str)) != null && componentInfo.length == 2) {
                                    jSONObject.put("tag", componentInfo[0]);
                                    jSONObject.put(ProtocolConst.KEY_ID, componentInfo[1]);
                                }
                                JSONObject jSONObject5 = (JSONObject) value;
                                String string2 = jSONObject5.getString("type");
                                String string3 = jSONObject5.getString("tag");
                                String containerTypeByComponentType = getContainerTypeByComponentType(string2, map);
                                JSONObject jSONObject6 = (JSONObject) map.get(string2);
                                if (jSONObject6 != null) {
                                    UnifyLog.e(TAG, "createDMComponent", "type", string2, "tag", string3);
                                }
                                DMComponent dMComponent = new DMComponent(jSONObject5, containerTypeByComponentType, jSONObject6, parseEventMap(jSONObject.getJSONObject(ProtocolConst.KEY_EVENTS)));
                                dMComponent.setComponentKey(str);
                                map2.put(str, dMComponent);
                            }
                        }
                    }
                }
                cacheDataResult.setComponentMap(map2);
            }
        }
        return cacheDataResult;
    }

    private IDMEvent parseEvent(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        return new DMEvent(jSONObject.getString("type"), jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS), null);
    }

    private Map<String, List<IDMEvent>> parseEventMap(JSONObject jSONObject) {
        IDMEvent event;
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap(jSONObject.size());
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(str) && (value instanceof JSONArray)) {
                JSONArray jSONArray = (JSONArray) value;
                ArrayList arrayList = new ArrayList(jSONArray.size());
                for (Object obj : jSONArray) {
                    if ((obj instanceof JSONObject) && (event = parseEvent((JSONObject) obj)) != null) {
                        arrayList.add(event);
                    }
                }
                map.put(str, arrayList);
            }
        }
        return map;
    }

    public void addExtraData(String str, Object obj) {
        this.mExtraData.put(str, obj);
    }

    public Map<String, Object> getExtraData() {
        return this.mExtraData;
    }

    public boolean hasFeature(BigInteger bigInteger) {
        if (this.mDMContext.getProtocolFeatures() == null) {
            return false;
        }
        return ProtocolFeatures.hasFeature(new BigInteger(this.mDMContext.getProtocolFeatures()), bigInteger);
    }

    public boolean isSuccess() {
        return this.mIsSuccess;
    }

    public void parseDataWithCache(JSONObject jSONObject, CacheDataResult cacheDataResult) {
        UnifyLog.e(TAG, "parseDataWithCache");
        DMContext dMContext = this.mDMContext;
        if (dMContext == null || jSONObject == null) {
            return;
        }
        DMEngine engine = dMContext.getEngine();
        if (engine == null) {
            engine = new DMEngine(this.mDMContext.mGzip);
            this.mDMContext.setEngine(engine);
        }
        if (cacheDataResult != null) {
            Map<String, DMComponent> componentMap = cacheDataResult.getComponentMap();
            List<DynamicTemplate> templateList = cacheDataResult.getTemplateList();
            Map<String, JSONObject> container = cacheDataResult.getContainer();
            if (componentMap != null) {
                this.mDMContext.getComponentMap().putAll(componentMap);
                this.mDMContext.setUseCache("data");
            }
            if (templateList != null) {
                this.mDMContext.setTemplateList(templateList);
                this.mDMContext.setUseCache(ProtocolConst.KEY_CONTAINER);
                StringBuilder sb = new StringBuilder("template cache info: \n");
                for (DynamicTemplate dynamicTemplate : templateList) {
                    if (dynamicTemplate != null) {
                        sb.append(dynamicTemplate.toString());
                        sb.append(";\n");
                    }
                }
                UnifyLog.e(TAG, sb.toString());
            }
            if (container != null) {
                this.mDMContext.setType2containerInfoMap(container);
                this.mDMContext.setUseCache(ProtocolConst.KEY_CONTAINER);
            }
        } else {
            this.mDMContext.setUseCache(null);
        }
        if (!jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT)) {
            jSONObject = jSONObject.getJSONObject("data");
        }
        this.mIsSuccess = engine.parseProcess(this.mDMContext, jSONObject);
        this.mExtraData.put(ProtocolConst.KEY_PROTOCOL_VERSION, this.mDMContext.getProtocolVersion());
        if (jSONObject == null) {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.TRUE);
        } else {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.valueOf(Boolean.TRUE.toString().equalsIgnoreCase(jSONObject.getString(ProtocolConst.KEY_RELOAD))));
        }
    }

    public void parseProtocolFeatures(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null || !jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT) || (jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT)) == null) {
            return;
        }
        String string = jSONObject2.getString(ProtocolConst.KEY_FEATURES);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.mDMContext.setProtocolFeatures(string);
        UnifyLog.e(TAG, "protocol features: " + string);
    }

    public void parseResponse(MtopResponse mtopResponse) {
        if (mtopResponse == null) {
            return;
        }
        parseResponse(mtopResponse.getBytedata());
    }

    public void parseResponseWithoutCache(JSONObject jSONObject) {
        TimeProfileUtil.start("ParseResponse", Constants.KEY_START);
        DMContext dMContext = this.mDMContext;
        if (dMContext == null || jSONObject == null) {
            return;
        }
        DMEngine engine = dMContext.getEngine();
        if (engine == null) {
            engine = new DMEngine(this.mDMContext.mGzip);
            this.mDMContext.setEngine(engine);
        }
        if (!jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT)) {
            jSONObject = jSONObject.getJSONObject("data");
        }
        this.mIsSuccess = engine.parseProcess(this.mDMContext, jSONObject);
        this.mExtraData.put(ProtocolConst.KEY_PROTOCOL_VERSION, this.mDMContext.getProtocolVersion());
        if (jSONObject == null) {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.TRUE);
            return;
        }
        this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.valueOf(Boolean.TRUE.toString().equalsIgnoreCase(jSONObject.getString(ProtocolConst.KEY_RELOAD))));
        TimeProfileUtil.end("ParseResponse", "end");
    }

    @SuppressLint({"StaticFieldLeak"})
    public void processCache(Context context, String str, final JSONObject jSONObject, boolean z, boolean z2) {
        ParseResponseHelper parseResponseHelper;
        JSONObject jSONObject2;
        UnifyLog.i(TAG, "processCache");
        if (jSONObject != null && z) {
            JSONObject jSONObject3 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT);
            JSONObject jSONObject4 = (jSONObject3 == null || jSONObject3.isEmpty() || (jSONObject2 = jSONObject3.getJSONObject("meta")) == null) ? null : jSONObject2.getJSONObject("template");
            if (jSONObject4 != null) {
                final UltronTemplateManager ultronTemplateManager = UltronTemplateManager.getInstance(context, str);
                UnifyLog.i(TAG, "processCache with cacheConfig:" + jSONObject4);
                final String string = jSONObject4.getString(ProtocolConst.KEY_ID);
                final String string2 = jSONObject4.getString("version");
                if (string != null) {
                    final String strA = string2 != null ? a.a(string, "_$_", string2) : string;
                    final JSONArray jSONArray = jSONObject4.getJSONArray("cacheFields");
                    UnifyLog.i(TAG, android.taobao.windvane.embed.a.c("processCache templateKey:", strA));
                    if (!TextUtils.isEmpty(strA) && jSONArray != null) {
                        Iterator it = jSONArray.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                JSONObject jSONObject5 = new JSONObject();
                                for (Object obj : jSONArray) {
                                    jSONObject5.put((String) obj, jSONObject.get(obj));
                                }
                                final String jSONString = jSONObject5.toJSONString();
                                parseResponseHelper = this;
                                new AsyncTask() { // from class: com.taobao.android.ultron.datamodel.imp.ParseResponseHelper.1
                                    @Override // android.os.AsyncTask
                                    public Object doInBackground(Object[] objArr) {
                                        ultronTemplateManager.saveTemplate(strA, jSONString);
                                        UnifyLog.i(ParseResponseHelper.TAG, "processCache save cache");
                                        List<String> templateIds = ultronTemplateManager.getTemplateIds();
                                        if (templateIds == null) {
                                            return null;
                                        }
                                        for (String str2 : new ArrayList(templateIds)) {
                                            String[] strArrSplit = str2.split("_\\$_");
                                            if (strArrSplit.length == 2 && TextUtils.equals(strArrSplit[0], string) && !TextUtils.equals(strArrSplit[1], string2)) {
                                                ultronTemplateManager.deleteTemplateById(str2);
                                                ultronTemplateManager.deleteCacheDataResult(str2);
                                                UnifyLog.i(ParseResponseHelper.TAG, "processCache deleteTemplateById:".concat(str2));
                                            }
                                        }
                                        return null;
                                    }
                                }.execute(new Object[0]);
                                break;
                            }
                            if (!jSONObject.containsKey(it.next())) {
                                JSONObject templateById = ultronTemplateManager.getTemplateById(strA);
                                boolean z3 = true;
                                if (templateById != null) {
                                    boolean z4 = false;
                                    for (Object obj2 : jSONArray) {
                                        if (!jSONObject.containsKey(obj2)) {
                                            Object obj3 = templateById.get(obj2);
                                            if (obj3 != null) {
                                                jSONObject.put((String) obj2, obj3);
                                            } else {
                                                z4 = true;
                                            }
                                        }
                                    }
                                    UnifyLog.i(TAG, "processCache use cache");
                                    z3 = z4;
                                }
                                if (z3) {
                                    UnifyLog.e(TAG, "processCache dataWrong");
                                    ultronTemplateManager.deleteTemplateById(strA);
                                }
                                parseResponseHelper = this;
                                break;
                            }
                        }
                        if (z2) {
                            parseResponseHelper.cacheDataResult = ultronTemplateManager.getCacheDataResult(strA);
                            if (parseResponseHelper.cacheDataResult == null) {
                                final String str2 = strA;
                                AsyncTask<Void, Void, CacheDataResult> asyncTask = new AsyncTask<Void, Void, CacheDataResult>() { // from class: com.taobao.android.ultron.datamodel.imp.ParseResponseHelper.2
                                    @Override // android.os.AsyncTask
                                    public CacheDataResult doInBackground(Void... voidArr) {
                                        UnifyLog.i(ParseResponseHelper.TAG, "parseCacheData async running");
                                        ParseResponseHelper parseResponseHelper2 = ParseResponseHelper.this;
                                        parseResponseHelper2.cacheDataResult = parseResponseHelper2.parseCacheData(jSONObject, jSONArray);
                                        if (ParseResponseHelper.this.cacheDataResult != null) {
                                            ultronTemplateManager.saveCacheDataResult(str2, ParseResponseHelper.this.cacheDataResult);
                                        }
                                        UnifyLog.i(ParseResponseHelper.TAG, " parseCacheData done");
                                        return ParseResponseHelper.this.cacheDataResult;
                                    }
                                };
                                parseResponseHelper.parseCacheAsyncTask = asyncTask;
                                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                            }
                        }
                    }
                }
            }
        }
    }

    public void parseResponse(JSONObject jSONObject) {
        UMLLUtils.logInfoUltronParse(this.mDMContext);
        if (this.cacheDataResult != null) {
            parseDataWithCache(jSONObject, this.cacheDataResult);
            UnifyLog.i(TAG, "parseDataWithCache");
        } else {
            parseResponseWithoutCache(jSONObject);
            UnifyLog.i(TAG, "parseResponseWithoutCache");
        }
    }

    public void parseResponse(byte[] bArr) {
        if (this.mDMContext == null || bArr == null) {
            return;
        }
        parseResponse((JSONObject) JSON.parseObject(bArr, JSONObject.class, new Feature[0]));
    }
}
