package com.taobao.android.ultron.datamodel.imp;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.diff.DeleteDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.InsertDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.ReplaceDiffInfo;
import i.a;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ParseModule {
    private static String CARD_GROUP_TAG = "CardGroupTag";
    private static String POSITION_TAG = "PositionTag";
    private static final String TAG = "ParseModule";
    private IDMComponent mRootComponent;
    boolean useTagIdFeature = false;

    @SuppressLint({"NewApi"})
    private DMComponent createDMComponent(DMContext dMContext, JSONObject jSONObject, String str) {
        String[] componentInfo;
        if (jSONObject == null) {
            return null;
        }
        if (str != null && this.useTagIdFeature && (componentInfo = getComponentInfo(str)) != null && componentInfo.length == 2) {
            jSONObject.put("tag", componentInfo[0]);
            jSONObject.put(ProtocolConst.KEY_ID, componentInfo[1]);
        }
        String string = jSONObject.getString("type");
        jSONObject.getString("tag");
        DMComponent dMComponent = new DMComponent(jSONObject, getContainerTypeByComponentType(dMContext, string), getContainerInfo(dMContext, string), parseEventMap(dMContext, jSONObject.getJSONObject(ProtocolConst.KEY_EVENTS)));
        dMComponent.setComponentKey(str);
        return dMComponent;
    }

    private void dealLinkageType(DMContext dMContext) {
        Map<String, DMComponent> componentMap = dMContext.getComponentMap();
        JSONArray request = dMContext.getRequest();
        if (request == null) {
            request = new JSONArray();
            dMContext.getLinkage().put(ProtocolConst.KEY_REQUEST, request);
        }
        Iterator it = request.iterator();
        while (it.hasNext()) {
            DMComponent dMComponent = componentMap.get((String) it.next());
            if (dMComponent != null) {
                dMComponent.setLinkageType(LinkageType.REQUEST);
            }
        }
    }

    private String getCardGroupTag(IDMComponent iDMComponent, IDMComponent iDMComponent2) {
        String key = (iDMComponent == null || iDMComponent.getFields() == null || !"true".equals(iDMComponent.getCardGroup())) ? null : iDMComponent.getKey();
        return (iDMComponent2 == null || iDMComponent2.getExtMap() == null || iDMComponent2.getExtMap().get(CARD_GROUP_TAG) == null || TextUtils.isEmpty(String.valueOf(iDMComponent2.getExtMap().get(CARD_GROUP_TAG)))) ? key : (String) iDMComponent2.getExtMap().get(CARD_GROUP_TAG);
    }

    public static String[] getComponentInfo(String str) {
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf("_")) > 0 && iIndexOf < str.length() - 1) {
            return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + 1, str.length())};
        }
        return null;
    }

    public static String getComponentPosition(IDMComponent iDMComponent) {
        Object obj;
        if (iDMComponent == null || iDMComponent.getExtMap() == null || (obj = iDMComponent.getExtMap().get(POSITION_TAG)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    private JSONObject getContainerInfo(DMContext dMContext, String str) {
        if (str == null) {
            return null;
        }
        return dMContext.getType2containerInfoMap().get(str);
    }

    private String getContainerTypeByComponentType(DMContext dMContext, String str) {
        JSONObject jSONObject;
        return (str == null || (jSONObject = dMContext.getType2containerInfoMap().get(str)) == null) ? "native" : jSONObject.getString(ProtocolConst.KEY_CONTAINER_TYPE);
    }

    private IDMComponent getFirstRenderComponent(@NonNull IDMComponent iDMComponent) {
        return (iDMComponent.getChildren() == null || iDMComponent.getChildren().isEmpty()) ? iDMComponent : getFirstRenderComponent(iDMComponent.getChildren().get(0));
    }

    private List<IDMComponent> getNormolComponentList(List<IDMComponent> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (isNormalComponent(iDMComponent)) {
                arrayList.add(iDMComponent);
            }
        }
        return arrayList;
    }

    private String getPosition(IDMComponent iDMComponent, IDMComponent iDMComponent2) {
        String position = (iDMComponent == null || iDMComponent.getFields() == null || iDMComponent.getPosition() == null) ? null : iDMComponent.getPosition();
        return (iDMComponent2 == null || iDMComponent2.getExtMap() == null || iDMComponent2.getExtMap().get(POSITION_TAG) == null || TextUtils.isEmpty(String.valueOf(iDMComponent2.getExtMap().get(POSITION_TAG)))) ? position : (String) iDMComponent2.getExtMap().get(POSITION_TAG);
    }

    private boolean isNormalComponent(IDMComponent iDMComponent) {
        return (iDMComponent == null || iDMComponent.getStatus() == 0 || iDMComponent.getFields() == null || iDMComponent.getFields().isEmpty()) ? false : true;
    }

    private List<IDMComponent> parseAdjustResponseJson(DMContext dMContext, JSONObject jSONObject) {
        String[] componentInfo;
        JSONObject jSONObject2;
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> renderComponentMap = dMContext.getRenderComponentMap();
        if (jSONObject == null || renderComponentMap == null || renderComponentMap.size() == 0) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("data");
        if (jSONObject3 == null) {
            return components;
        }
        updateContextData(dMContext, jSONObject3);
        for (Map.Entry entry : jSONObject3.entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject4 = (JSONObject) entry.getValue();
            DMComponent dMComponent = renderComponentMap.get(str);
            if (dMComponent != null) {
                try {
                    String string = dMComponent.getFields().getString(ProtocolConst.KEY_CORNER_TYPE);
                    if (!TextUtils.isEmpty(string) && jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject(ProtocolConst.KEY_FIELDS)) != null) {
                        jSONObject2.put(ProtocolConst.KEY_CORNER_TYPE, string);
                    }
                    if (str != null && this.useTagIdFeature && (componentInfo = getComponentInfo(str)) != null && componentInfo.length == 2) {
                        jSONObject4.put("tag", componentInfo[0]);
                        jSONObject4.put(ProtocolConst.KEY_ID, componentInfo[1]);
                    }
                    dMComponent.onReload(dMContext, jSONObject4);
                    dMComponent.onReloadEvent(parseEventMap(dMContext, jSONObject4.getJSONObject(ProtocolConst.KEY_EVENTS)));
                } catch (Throwable unused) {
                }
            }
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject(ProtocolConst.KEY_LINKAGE);
        if (jSONObject5 != null) {
            for (Map.Entry entry2 : jSONObject5.entrySet()) {
                if (ProtocolConst.KEY_COMMON.equals((String) entry2.getKey())) {
                    JSONObject jSONObject6 = (JSONObject) entry2.getValue();
                    if (jSONObject6 != null) {
                        JSONObject common = dMContext.getCommon();
                        if (common != null) {
                            for (Map.Entry entry3 : jSONObject6.entrySet()) {
                                common.put((String) entry3.getKey(), entry3.getValue());
                            }
                        } else {
                            dMContext.setCommon(jSONObject6);
                        }
                    }
                } else {
                    dMContext.getLinkage().put((String) entry2.getKey(), entry2.getValue());
                }
            }
        }
        dealLinkageType(dMContext);
        return components;
    }

    private void parseContainer(DMContext dMContext, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        if (jSONObject == null || dMContext == null) {
            return;
        }
        if ((dMContext.isUseCache(ProtocolConst.KEY_CONTAINER) && !dMContext.getType2containerInfoMap().isEmpty()) || (jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_CONTAINER)) == null || (jSONArray = jSONObject2.getJSONArray("data")) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            if (jSONObject3 != null) {
                arrayList.add(new DynamicTemplate(jSONObject3));
                JSONArray jSONArray2 = jSONObject3.getJSONArray("type");
                if (jSONArray2 != null) {
                    int size2 = jSONArray2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        dMContext.getType2containerInfoMap().put(jSONArray2.getString(i2), jSONObject3);
                    }
                }
            }
        }
        if (dMContext.getDynamicTemplateList() == null) {
            dMContext.setTemplateList(arrayList);
        } else {
            dMContext.getDynamicTemplateList().addAll(arrayList);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0052  */
    private List<IDMComponent> parseDelta(DMContext dMContext) {
        ArrayList arrayList = new ArrayList();
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> map = dMContext.mComponentMap;
        for (Object obj : dMContext.getHierarchy().getJSONArray("delta")) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("opType");
                String string2 = jSONObject.getString(Constants.KEY_TARGET);
                String string3 = jSONObject.getString("parent");
                String string4 = jSONObject.getString(ProtocolConst.KEY_POSITION);
                string.getClass();
                switch (string) {
                    case "delete":
                        DMComponent dMComponent = map.get(string2);
                        if (dMComponent != null) {
                            DMComponent dMComponent2 = (DMComponent) dMComponent.getParent();
                            if (dMComponent2 != null) {
                                int iIndexOf = dMComponent2.getChildren().indexOf(dMComponent);
                                dMComponent2.getChildren().remove(iIndexOf);
                                dMComponent.setParent(null);
                                DeleteDiffInfo deleteDiffInfo = new DeleteDiffInfo();
                                deleteDiffInfo.setComponent(dMComponent);
                                deleteDiffInfo.setPosition(iIndexOf);
                                arrayList.add(deleteDiffInfo);
                                components.remove(dMComponent);
                                map.remove(string2);
                            }
                            break;
                        } else {
                            UnifyLog.e(TAG, "delete target is null");
                            break;
                        }
                        break;
                    case "insert":
                        DMComponent dMComponent3 = string4 != null ? map.get(string4) : null;
                        JSONObject jSONObject2 = dMContext.getData().getJSONObject(string2);
                        if (jSONObject2 != null) {
                            DMComponent dMComponentCreateDMComponent = createDMComponent(dMContext, jSONObject2, string2);
                            DMComponent dMComponent4 = map.get(string3);
                            if (dMComponent4 != null) {
                                dMComponent4.getChildren().add((dMComponent3 != null ? dMComponent4.getChildren().indexOf(dMComponent3) : 0) + 1, dMComponentCreateDMComponent);
                                dMComponentCreateDMComponent.setParent(dMComponent4);
                                String cardGroupTag = getCardGroupTag(dMComponentCreateDMComponent, dMComponent4);
                                String position = getPosition(dMComponentCreateDMComponent, dMComponent4);
                                setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
                                setComponentPosition(dMComponentCreateDMComponent, position);
                                InsertDiffInfo insertDiffInfo = new InsertDiffInfo();
                                insertDiffInfo.setComponents(new ArrayList<IDMComponent>(dMComponentCreateDMComponent) { // from class: com.taobao.android.ultron.datamodel.imp.ParseModule.1
                                    final /* synthetic */ DMComponent val$insertComponent;

                                    {
                                        this.val$insertComponent = dMComponentCreateDMComponent;
                                        add(dMComponentCreateDMComponent);
                                    }
                                });
                                insertDiffInfo.setPosition(dMComponent3);
                                insertDiffInfo.setParent(dMComponent4);
                                arrayList.add(insertDiffInfo);
                                if (dMComponent3 != null) {
                                    components.add(components.indexOf(dMComponent3) + 1, dMComponentCreateDMComponent);
                                } else {
                                    IDMComponent firstRenderComponent = getFirstRenderComponent(dMComponent4);
                                    if (firstRenderComponent == null || components.indexOf(firstRenderComponent) < 0) {
                                        StringBuilder sb = new StringBuilder("firstRender is not in renderComponent, firstRender : ");
                                        sb.append(firstRenderComponent != null ? firstRenderComponent.getKey() : "null");
                                        UnifyLog.e(TAG, sb.toString());
                                    } else {
                                        components.add(components.indexOf(firstRenderComponent), dMComponentCreateDMComponent);
                                    }
                                }
                                map.put(string2, dMComponentCreateDMComponent);
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "reload":
                        DMComponent dMComponent5 = map.get(string2);
                        if (dMComponent5 == null) {
                            UnifyLog.e(TAG, "reload target is null");
                        }
                        JSONObject jSONObject3 = dMContext.getData().getJSONObject(string2).getJSONObject(ProtocolConst.KEY_EVENTS);
                        dMComponent5.onReloadEvent(parseEventMap(dMContext, jSONObject3));
                        dMComponent5.setEvents(jSONObject3);
                        break;
                    case "replace":
                        DMComponent dMComponent6 = map.get(string2);
                        if (dMComponent6 != null) {
                            DMComponent dMComponentCreateDMComponent2 = createDMComponent(dMContext, dMContext.getData().getJSONObject(string2), string2);
                            DMComponent dMComponent7 = (DMComponent) dMComponent6.getParent();
                            if (dMComponent7 != null) {
                                int iIndexOf2 = dMComponent7.getChildren().indexOf(dMComponent6);
                                if (iIndexOf2 == -1) {
                                    UnifyLog.e(TAG, "target component index is -1");
                                }
                                dMComponent7.getChildren().remove(iIndexOf2);
                                dMComponent7.getChildren().add(iIndexOf2, dMComponentCreateDMComponent2);
                                dMComponentCreateDMComponent2.setParent(dMComponent7);
                                String cardGroupTag2 = getCardGroupTag(dMComponentCreateDMComponent2, dMComponent7);
                                String position2 = getPosition(dMComponentCreateDMComponent2, dMComponent7);
                                setComponentCardGroupTag(dMComponentCreateDMComponent2, cardGroupTag2);
                                setComponentPosition(dMComponentCreateDMComponent2, position2);
                                ReplaceDiffInfo replaceDiffInfo = new ReplaceDiffInfo();
                                replaceDiffInfo.setComponent(dMComponentCreateDMComponent2);
                                replaceDiffInfo.setReplaced(dMComponent6);
                                replaceDiffInfo.setPosition(iIndexOf2);
                                arrayList.add(replaceDiffInfo);
                                int iIndexOf3 = components.indexOf(dMComponent6);
                                components.remove(iIndexOf3);
                                components.add(iIndexOf3, dMComponentCreateDMComponent2);
                                map.put(string2, dMComponentCreateDMComponent2);
                            }
                            break;
                        } else {
                            UnifyLog.e(TAG, "replace target is null");
                            break;
                        }
                        break;
                }
            }
        }
        dMContext.getDiffInfos().addAll(arrayList);
        return components;
    }

    private IDMEvent parseEvent(DMContext dMContext, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS);
        String string2 = jSONObject2 == null ? "" : jSONObject2.getString(ProtocolConst.KEY_NEXT_RENDER_ROOT);
        return new DMEvent(string, jSONObject2, TextUtils.isEmpty(string2) ? null : getComponentsByRoot(dMContext, string2));
    }

    private Map<String, List<IDMEvent>> parseEventMap(DMContext dMContext, JSONObject jSONObject) {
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
                    if ((obj instanceof JSONObject) && (event = parseEvent(dMContext, (JSONObject) obj)) != null) {
                        arrayList.add(event);
                    }
                }
                map.put(str, arrayList);
            }
        }
        return map;
    }

    private List<IDMComponent> parseFullResponseJson(DMContext dMContext, JSONObject jSONObject) {
        if (jSONObject != null && dMContext != null) {
            String str = "data";
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String str2 = ProtocolConst.KEY_HIERARCHY;
            JSONObject jSONObject3 = jSONObject.getJSONObject(ProtocolConst.KEY_HIERARCHY);
            JSONObject jSONObject4 = jSONObject.getJSONObject(ProtocolConst.KEY_LINKAGE);
            JSONObject jSONObject5 = jSONObject.getJSONObject(ProtocolConst.KEY_GLOBAL);
            JSONObject jSONObject6 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT);
            JSONObject jSONObject7 = jSONObject3 != null ? jSONObject3.getJSONObject(ProtocolConst.KEY_STRUCTURE) : null;
            if (jSONObject2 != null && jSONObject3 != null) {
                dMContext.getDiffInfos().clear();
                if (jSONObject3.containsKey("delta") && jSONObject3.get("delta") != null) {
                    dMContext.setData(jSONObject2);
                    dMContext.setStructure(jSONObject7);
                    dMContext.setHierarchy(jSONObject3);
                    dMContext.setGlobal(jSONObject5);
                    dMContext.setLinkage(jSONObject4);
                    dMContext.setEndpoint(jSONObject6);
                    parseContainer(dMContext, jSONObject);
                    if (jSONObject6 != null) {
                        dMContext.setProtocolVersion(jSONObject6.getString(ProtocolConst.KEY_PROTOCOL_VERSION));
                    }
                    return parseDelta(dMContext);
                }
                if (dMContext.getData() == null) {
                    dMContext.reset();
                    dMContext.setData(jSONObject2);
                    dMContext.setStructure(jSONObject7);
                } else {
                    dMContext.getRenderComponentMap().clear();
                    dMContext.mergeData(jSONObject2);
                    jSONObject3.put(ProtocolConst.KEY_STRUCTURE, dMContext.mergeStructure(jSONObject7));
                }
                dMContext.setHierarchy(jSONObject3);
                dMContext.setGlobal(jSONObject5);
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                dMContext.setLinkage(jSONObject4);
                dMContext.setEndpoint(jSONObject6);
                if (jSONObject6 != null) {
                    dMContext.setProtocolVersion(jSONObject6.getString(ProtocolConst.KEY_PROTOCOL_VERSION));
                }
                parseContainer(dMContext, jSONObject);
                dMContext.setCommon(jSONObject4.getJSONObject(ProtocolConst.KEY_COMMON));
                String rootComponentKey = dMContext.getRootComponentKey();
                if (TextUtils.isEmpty(rootComponentKey)) {
                    rootComponentKey = jSONObject3.getString(ProtocolConst.KEY_ROOT);
                }
                if (TextUtils.isEmpty(rootComponentKey)) {
                    return null;
                }
                List<IDMComponent> componentsByRoot = getComponentsByRoot(dMContext, rootComponentKey);
                this.mRootComponent = dMContext.getRenderComponentMap().get(rootComponentKey);
                return componentsByRoot;
            }
            if (jSONObject2 == null) {
                str2 = str;
            } else if (jSONObject3 != null) {
                str = "default";
                str2 = str;
            }
            UmbrellaTracker.commitFailureStability("protocolError", str2, "1.0", dMContext.getBizName(), (String) null, (Map) null, "errorcode", str2.concat(" is empty"));
        }
        return null;
    }

    private List<IDMComponent> resolve(DMContext dMContext, String str, DMComponent dMComponent) {
        ExtendBlock extendBlock = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONObject data = dMContext.getData();
        JSONObject structure = dMContext.getStructure();
        JSONObject jSONObject = data != null ? data.getJSONObject(str) : null;
        Map<String, DMComponent> componentMap = dMContext.getComponentMap();
        Map<String, DMComponent> renderComponentMap = dMContext.getRenderComponentMap();
        DMComponent dMComponentCreateDMComponent = (jSONObject == null || dMContext.isUseCache("data")) ? componentMap.get(str) : null;
        if (dMComponentCreateDMComponent == null) {
            try {
                dMComponentCreateDMComponent = createDMComponent(dMContext, jSONObject, str);
            } catch (Throwable th) {
                UnifyLog.e(TAG, "createDMComponent error", th.getMessage());
            }
        } else {
            dMComponentCreateDMComponent.getChildren().clear();
        }
        if (dMComponentCreateDMComponent != null) {
            dMComponentCreateDMComponent.setParent(dMComponent);
            componentMap.put(str, dMComponentCreateDMComponent);
            renderComponentMap.put(str, dMComponentCreateDMComponent);
        }
        String cardGroupTag = getCardGroupTag(dMComponentCreateDMComponent, dMComponent);
        String position = getPosition(dMComponentCreateDMComponent, dMComponent);
        if (dMComponentCreateDMComponent != null && dMComponentCreateDMComponent.isExtendBlock()) {
            extendBlock = dMContext.getExtendBlockComponentMap().get(str);
            if (extendBlock == null) {
                extendBlock = new ExtendBlock(dMComponentCreateDMComponent);
                dMContext.getExtendBlockComponentMap().put(str, extendBlock);
            } else {
                extendBlock.updateExtendBlock(dMComponentCreateDMComponent);
            }
        }
        JSONArray<String> jSONArray = structure.getJSONArray(str);
        if (jSONArray != null) {
            for (String str2 : jSONArray) {
                setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
                setComponentPosition(dMComponentCreateDMComponent, position);
                List<IDMComponent> listResolve = resolve(dMContext, str2, dMComponentCreateDMComponent);
                if (extendBlock != null) {
                    extendBlock.addBlock(str2, listResolve);
                    extendBlock.addHierarchy(str2, dMContext);
                } else if (listResolve != null) {
                    arrayList.addAll(listResolve);
                    if (componentMap != null) {
                        DMComponent dMComponent2 = componentMap.get(str2);
                        if (dMComponentCreateDMComponent != null && dMComponent2 != null) {
                            dMComponentCreateDMComponent.addChild(dMComponent2);
                        }
                    }
                }
            }
            if (extendBlock != null) {
                arrayList.addAll(extendBlock.getblockComponentList());
            }
        } else if (dMComponentCreateDMComponent != null && dMComponentCreateDMComponent.getFields() != null) {
            arrayList.add(dMComponentCreateDMComponent);
            setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
            setComponentPosition(dMComponentCreateDMComponent, position);
        }
        return arrayList;
    }

    private void setComponentCardGroupTag(IDMComponent iDMComponent, String str) {
        if (TextUtils.isEmpty(str) || iDMComponent.getExtMap() == null) {
            return;
        }
        iDMComponent.getExtMap().put(CARD_GROUP_TAG, str);
    }

    private void setComponentPosition(IDMComponent iDMComponent, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        iDMComponent.getExtMap().put(POSITION_TAG, str);
    }

    private void setCornerType(List<IDMComponent> list) {
        int i;
        String str;
        List<IDMComponent> normolComponentList = getNormolComponentList(list);
        String str2 = "";
        IDMComponent iDMComponent = null;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            i = 16;
            if (i2 >= normolComponentList.size() - 1) {
                break;
            }
            IDMComponent iDMComponent2 = normolComponentList.get(i2);
            if (iDMComponent2.getExtMap() != null && (str = (String) iDMComponent2.getExtMap().get(CARD_GROUP_TAG)) != null) {
                IDMComponent iDMComponent3 = normolComponentList.get(i2 + 1);
                String str3 = (String) iDMComponent3.getExtMap().get(CARD_GROUP_TAG);
                if (str.equals(str3)) {
                    if (1 == i3) {
                        setCornerTypeFields(iDMComponent2, 1);
                    }
                    i3++;
                } else {
                    if (1 == i3) {
                        i = 17;
                    } else {
                        i3 = 1;
                    }
                    setCornerTypeFields(iDMComponent2, i);
                }
                iDMComponent = iDMComponent3;
                str2 = str3;
            }
            i2++;
        }
        i = 1 == i3 ? 17 : 16;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        setCornerTypeFields(iDMComponent, i);
    }

    private void setCornerTypeFields(IDMComponent iDMComponent, int i) {
        if (iDMComponent == null) {
            return;
        }
        if (i == 1) {
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, ProtocolConst.VAL_CORNER_TYPE_TOP);
        } else if (i == 16) {
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, ProtocolConst.VAL_CORNER_TYPE_BOTTOM);
        } else {
            if (i != 17) {
                return;
            }
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, ProtocolConst.VAL_CORNER_TYPE_BOTH);
        }
    }

    private void updateContextData(DMContext dMContext, JSONObject jSONObject) {
        JSONObject data;
        if (dMContext == null || jSONObject == null || (data = dMContext.getData()) == null) {
            return;
        }
        data.putAll(jSONObject);
    }

    public List<IDMComponent> getComponentsByRoot(DMContext dMContext, String str) {
        List<IDMComponent> listResolve = null;
        try {
            listResolve = resolve(dMContext, str, null);
            if (listResolve == null || listResolve.isEmpty()) {
                UnifyLog.e(TAG, "getComponentsByRoot", "output is empty，rootComponentKey:", str);
                return listResolve;
            }
            setCornerType(listResolve);
            dealLinkageType(dMContext);
            return listResolve;
        } catch (Throwable unused) {
        }
    }

    public IDMComponent getRootComponent() {
        return this.mRootComponent;
    }

    public boolean parseComponents(DMContext dMContext, JSONObject jSONObject) {
        List<IDMComponent> adjustResponseJson;
        if (dMContext.getProtocolFeatures() != null) {
            try {
                this.useTagIdFeature = ProtocolFeatures.hasFeature(new BigInteger(dMContext.getProtocolFeatures()), ProtocolFeatures.FEATURE_TAG_ID);
            } catch (Exception e) {
                UnifyLog.e(TAG, e.getMessage());
            }
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            if (jSONObject.getBooleanValue(ProtocolConst.KEY_RELOAD)) {
                UnifyLog.e(TAG, "parseComponents", "parseFullResponseJson");
                adjustResponseJson = parseFullResponseJson(dMContext, jSONObject);
            } else {
                UnifyLog.e(TAG, "parseComponents", "parseAdjustResponseJson");
                adjustResponseJson = parseAdjustResponseJson(dMContext, jSONObject);
            }
            if (adjustResponseJson == null) {
                return false;
            }
            dMContext.setComponentList(adjustResponseJson);
            UnifyLog.e(TAG, "parseComponents", "parse success");
            return true;
        } catch (Throwable th) {
            UnifyLog.e(TAG, "parseComponents", a.a(th, new StringBuilder("parse failed: ")));
            return false;
        }
    }
}
