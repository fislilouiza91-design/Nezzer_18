package com.ut.mini.scene;

import android.text.TextUtils;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import com.ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTSceneTracker {
    private static final String TAG = "UTSceneTracker";
    private Map<String, SceneInfo> mSceneInfoMap = new HashMap();

    private void removeIllegalTmpProperties(Map<String, String> map) {
        if (map != null) {
            map.remove("spm");
            map.remove("spm-cnt");
            map.remove("spm-url");
            map.remove("spm-pre");
            map.remove("utparam-cnt");
            map.remove("utparam-url");
            map.remove("utparam-pre");
        }
    }

    public void beginScene(String str, Map<String, String> map, Map<String, String> map2) {
        e.f(TAG, new Object[]{"beginScene", str, "properties", map, "propertiesRule", map2});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mSceneInfoMap.containsKey(str)) {
            e.m(TAG, new Object[]{"repeat beginScene", str});
        } else {
            this.mSceneInfoMap.put(str, new SceneInfo(str, map, map2));
            UTTrackerListenerMgr.getInstance().beginScene(str, map);
        }
    }

    public Map<String, String> endScene(String str) {
        Map<String, String> sceneProperties;
        e.f(TAG, new Object[]{"endScene", str});
        HashMap map = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null && (sceneProperties = sceneInfo.getSceneProperties()) != null && sceneProperties.size() > 0) {
            map = new HashMap(sceneProperties);
        }
        this.mSceneInfoMap.remove(str);
        UTTrackerListenerMgr.getInstance().endScene(str, map);
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setEventPage("UT_Scene");
        uTCustomHitBuilder.setProperties(map);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
        return map;
    }

    public Map<String, String> eventDispatch(Map<String, String> map) {
        Map<String, SceneInfo> map2 = this.mSceneInfoMap;
        if (map2 == null || map2.size() < 1 || map == null || map.size() < 1) {
            return null;
        }
        HashMap map3 = new HashMap();
        Iterator<Map.Entry<String, SceneInfo>> it = this.mSceneInfoMap.entrySet().iterator();
        while (it.hasNext()) {
            SceneInfo value = it.next().getValue();
            if (value != null) {
                value.updatePropertiesByRule(map);
                Map<String, String> sceneProperties = value.getSceneProperties();
                if (sceneProperties != null) {
                    map3.putAll(sceneProperties);
                }
            }
        }
        return map3;
    }

    public void updateScene(String str, Map<String, String> map) {
        e.f(TAG, new Object[]{"updateScene", str, "properties", map});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.mSceneInfoMap.containsKey(str)) {
            e.m(TAG, new Object[]{"need beginScene", str});
            return;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null) {
            sceneInfo.updateProperties(map);
            UTTrackerListenerMgr.getInstance().updateScene(str, map);
        }
    }

    public void updateTmpScene(String str, Map<String, String> map) {
        e.f(TAG, new Object[]{"updateTmpScene", str, "tmpProperties", map});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.mSceneInfoMap.containsKey(str)) {
            e.m(TAG, new Object[]{"need beginScene", str});
            return;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null) {
            removeIllegalTmpProperties(map);
            sceneInfo.updateTmpProperties(map);
        }
    }

    public void beginScene(String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        e.f(TAG, new Object[]{"beginScene", str, "properties", map, "propertiesRule", map2, "tmpProperties", map3});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mSceneInfoMap.containsKey(str)) {
            e.m(TAG, new Object[]{"repeat beginScene", str});
            return;
        }
        removeIllegalTmpProperties(map3);
        SceneInfo sceneInfo = new SceneInfo(str, map, map2);
        sceneInfo.updateTmpProperties(map3);
        this.mSceneInfoMap.put(str, sceneInfo);
        UTTrackerListenerMgr.getInstance().beginScene(str, map);
    }
}
