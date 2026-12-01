package com.ut.mini.behavior.edgecomputing.datacollector;

import android.text.TextUtils;
import androidx.fragment.app.h0;
import com.alibaba.analytics.core.model.LogField;
import com.ut.mini.behavior.UTEventId;
import com.ut.mini.behavior.edgecomputing.node.BaseNode;
import com.ut.mini.behavior.edgecomputing.node.Edge;
import com.ut.mini.behavior.edgecomputing.node.ExposeNode;
import com.ut.mini.behavior.edgecomputing.node.OtherNode;
import com.ut.mini.behavior.edgecomputing.node.PVNode;
import com.ut.mini.behavior.edgecomputing.node.SceneNode;
import com.ut.mini.behavior.edgecomputing.node.ScrollNode;
import com.ut.mini.behavior.edgecomputing.node.TapNode;
import java.util.Iterator;
import java.util.Map;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UserActionTrack {
    private static final String TAG = "UserActionTrack";
    private static Map<String, PVNode> mAppearPVNodeMap = h0.a();
    private static Map<String, SceneNode> mAppearSceneNodeMap = h0.a();
    private static ScrollNode mAppearScrollNode;
    private static PVNode mLastAppearPvNode;
    private static PVNode mLastPvNode;

    public static synchronized void commitBeginScroll(final Map<String, String> map) {
        if (map == null) {
            return;
        }
        final String str = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.1
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitEnterScrollNode(str, map);
            }
        });
    }

    private static synchronized long commitEdge(BaseNode baseNode, BaseNode baseNode2, boolean z) {
        if (baseNode == null || baseNode2 == null) {
            return -1L;
        }
        Edge edge = new Edge();
        edge.left_node_id = baseNode.id;
        edge.left_table = baseNode.getTableName();
        edge.left_event_id = baseNode.event_id;
        edge.left_event_name = baseNode.page;
        edge.left_scene = baseNode.scene;
        edge.right_node_id = baseNode2.id;
        edge.right_table = baseNode2.getTableName();
        edge.right_event_id = baseNode2.event_id;
        if (z) {
            edge.right_event_name = baseNode2.page;
        } else {
            try {
                Map<String, String> map = baseNode2.bizMap;
                if (map != null) {
                    edge.right_event_name = map.get(LogField.ARG1.toString());
                }
            } catch (Exception unused) {
            }
        }
        edge.right_scene = baseNode2.scene;
        edge.create_time = baseNode2.updateTime;
        return edge.save();
    }

    private static synchronized void commitEdgeInPv(BaseNode baseNode) {
        e.f(TAG, new Object[]{"commitEdgeInPv seqId", Long.valueOf(commitEdge(mLastAppearPvNode, baseNode, false))});
    }

    private static synchronized void commitEdgeInScroll(BaseNode baseNode) {
        e.f(TAG, new Object[]{"commitEdgeInScroll seqId", Long.valueOf(commitEdge(mAppearScrollNode, baseNode, false))});
    }

    public static synchronized void commitEndScroll(final Map<String, String> map) {
        if (map == null) {
            return;
        }
        final String str = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.2
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitEndScrollNode(str, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitEndScrollNode(String str, Map<String, String> map) {
        if (mAppearScrollNode != null && map != null) {
            String str2 = map.get(LogField.PAGE.toString());
            if (str2 != null && str2.equals(mAppearScrollNode.page)) {
                mAppearScrollNode.updateBizMap(map);
                ScrollNode scrollNode = mAppearScrollNode;
                scrollNode.updateTime = str;
                e.f(TAG, new Object[]{"update count", Long.valueOf(scrollNode.update())});
                mAppearScrollNode = null;
            }
        }
    }

    public static synchronized void commitEnter(Object obj, final String str) {
        e.f(TAG, new Object[]{"commitEnter context", obj, "pageName", str});
        if (obj == null) {
            return;
        }
        final String str2 = "" + obj.hashCode();
        final String str3 = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.5
            @Override // java.lang.Runnable
            public void run() {
                e.f(UserActionTrack.TAG, new Object[]{"commitEnter contextHashCode", str2});
                UserActionTrack.commitEnterNode(str2, str, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitEnterNode(String str, String str2, String str3) {
        String str4;
        try {
            if (m.e(str2)) {
                str4 = str;
            } else {
                str4 = str + "_" + str2.hashCode();
            }
            PVNode pVNode = new PVNode();
            pVNode.cold_start_id = GlobalData.cold_start_id;
            pVNode.session_id = GlobalData.session_id;
            pVNode.pv_key = str4;
            pVNode.event_id = "2001";
            pVNode.createTime = str3;
            pVNode.user_id = GlobalData.getUserid();
            pVNode.page = str2;
            pVNode.scene = str2;
            long jSave = pVNode.save();
            e.f(TAG, new Object[]{"commitEnterNode seqId", Long.valueOf(jSave)});
            if (jSave <= 0) {
                return;
            }
            pVNode.id = jSave;
            mLastAppearPvNode = pVNode;
            mAppearPVNodeMap.put(str, pVNode);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void commitEnterScene(final String str, final Map<String, String> map) {
        e.f(TAG, new Object[]{"commitSceneEnter scene", str, "properties", map});
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final String str2 = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.3
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitEnterSceneNode(str, map, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitEnterSceneNode(String str, Map<String, String> map, String str2) {
        if (m.e(str)) {
            return;
        }
        SceneNode sceneNode = new SceneNode();
        sceneNode.cold_start_id = GlobalData.cold_start_id;
        sceneNode.session_id = GlobalData.session_id;
        sceneNode.event_id = "2701";
        sceneNode.createTime = str2;
        sceneNode.user_id = GlobalData.getUserid();
        sceneNode.page = str;
        sceneNode.scene = str;
        sceneNode.updateBizMap(map);
        long jSave = sceneNode.save();
        e.f(TAG, new Object[]{"commitEnterSceneNode seqId", Long.valueOf(jSave)});
        if (jSave <= 0) {
            return;
        }
        sceneNode.id = jSave;
        mAppearSceneNodeMap.put(str, sceneNode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitEnterScrollNode(String str, Map<String, String> map) {
        String str2 = map.get(LogField.PAGE.toString());
        ScrollNode scrollNode = new ScrollNode();
        scrollNode.cold_start_id = GlobalData.cold_start_id;
        scrollNode.session_id = GlobalData.session_id;
        scrollNode.event_id = "" + UTEventId.SCROLL.getEventId();
        scrollNode.createTime = str;
        scrollNode.user_id = GlobalData.getUserid();
        scrollNode.page = str2;
        scrollNode.updateBizMap(map);
        long jSave = scrollNode.save();
        e.f(TAG, new Object[]{"commitEnterScrollNode seqId", Long.valueOf(jSave), "tyoe", scrollNode.getTableName()});
        if (jSave <= 0) {
            return;
        }
        scrollNode.id = jSave;
        commitEdgeInPv(scrollNode);
        mAppearScrollNode = scrollNode;
    }

    public static synchronized void commitLeave(Object obj, Map<String, String> map) {
        e.f(TAG, new Object[]{"commitLeave context", obj, "logMap", map});
        commitLeave(obj, map, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitLeaveNode(String str, String str2, Map<String, String> map, boolean z) {
        String str3;
        try {
            PVNode pVNode = mAppearPVNodeMap.get(str);
            if (pVNode == null) {
                return;
            }
            pVNode.updateBizMap(map);
            if (z) {
                String str4 = map.get(LogField.PAGE.toString());
                pVNode.page = str4;
                if (m.e(str4)) {
                    str3 = str + "_";
                } else {
                    str3 = str + "_" + pVNode.page.hashCode();
                }
                pVNode.pv_key = str3;
                pVNode.updateTime = str2;
                pVNode.scene = pVNode.page;
                pVNode.from_scene = map.get(LogField.ARG1.toString());
            }
            e.f(TAG, new Object[]{"update count", Long.valueOf(pVNode.update())});
            if (z) {
                mAppearPVNodeMap.remove(str);
                commitPvEdge(pVNode);
                mLastPvNode = pVNode;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void commitLeaveScene(String str, Map<String, String> map) {
        e.f(TAG, new Object[]{"commitLeaveScene scene", str, "logMap", map});
        commitLeaveScene(str, map, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void commitLeaveSceneNode(String str, String str2, Map<String, String> map, boolean z) {
        try {
            SceneNode sceneNode = mAppearSceneNodeMap.get(str);
            if (sceneNode == null) {
                return;
            }
            sceneNode.updateBizMap(map);
            if (z) {
                sceneNode.updateTime = str2;
            }
            e.f(TAG, new Object[]{"update count", Long.valueOf(sceneNode.update())});
            if (z) {
                mAppearSceneNodeMap.remove(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void commitLog(final Map<String, String> map) {
        if (map == null) {
            return;
        }
        final String str = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.8
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitNode(str, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0019, B:10:0x0021, B:12:0x0031, B:19:0x003d, B:21:0x0045, B:30:0x006c, B:35:0x00bb, B:37:0x00bf, B:39:0x00c4, B:23:0x004d, B:25:0x0055, B:28:0x005e, B:29:0x0065), top: B:44:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[Catch: all -> 0x0038, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0019, B:10:0x0021, B:12:0x0031, B:19:0x003d, B:21:0x0045, B:30:0x006c, B:35:0x00bb, B:37:0x00bf, B:39:0x00c4, B:23:0x004d, B:25:0x0055, B:28:0x005e, B:29:0x0065), top: B:44:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0019, B:10:0x0021, B:12:0x0031, B:19:0x003d, B:21:0x0045, B:30:0x006c, B:35:0x00bb, B:37:0x00bf, B:39:0x00c4, B:23:0x004d, B:25:0x0055, B:28:0x005e, B:29:0x0065), top: B:44:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00b9, please report this as an issue */
    public static synchronized void commitNode(String str, Map<String, String> map) {
        BaseNode exposeNode;
        boolean z;
        boolean z2;
        long jSave;
        String str2 = map.get(LogField.EVENTID.toString());
        if (m.e(str2)) {
            return;
        }
        if ("2001".equals(str2)) {
            if ("1".equalsIgnoreCase(map.get("_ish5"))) {
                commitPvNodeWindVane("2001", str, map);
                return;
            }
            return;
        }
        if (!"2101".equals(str2)) {
            if ("2201".equals(str2) || "2202".equals(str2)) {
                exposeNode = new ExposeNode();
                z = true;
                z2 = true;
            } else {
                exposeNode = new OtherNode();
                z = false;
            }
            exposeNode.cold_start_id = GlobalData.cold_start_id;
            exposeNode.session_id = GlobalData.session_id;
            exposeNode.event_id = str2;
            exposeNode.createTime = str;
            exposeNode.updateTime = str;
            exposeNode.user_id = GlobalData.getUserid();
            exposeNode.page = map.get(LogField.PAGE.toString());
            exposeNode.updateBizMap(map);
            jSave = exposeNode.save();
            e.f(TAG, new Object[]{"commitNode seqId", Long.valueOf(jSave), "tyoe", exposeNode.getTableName()});
            if (jSave <= 0) {
                return;
            }
            exposeNode.id = jSave;
            if (z) {
                commitEdgeInPv(exposeNode);
            }
            if (z2) {
                commitEdgeInScroll(exposeNode);
            }
        }
        exposeNode = new TapNode();
        z = true;
        z2 = false;
        exposeNode.cold_start_id = GlobalData.cold_start_id;
        exposeNode.session_id = GlobalData.session_id;
        exposeNode.event_id = str2;
        exposeNode.createTime = str;
        exposeNode.updateTime = str;
        exposeNode.user_id = GlobalData.getUserid();
        exposeNode.page = map.get(LogField.PAGE.toString());
        exposeNode.updateBizMap(map);
        jSave = exposeNode.save();
        e.f(TAG, new Object[]{"commitNode seqId", Long.valueOf(jSave), "tyoe", exposeNode.getTableName()});
        if (jSave <= 0) {
            return;
        }
        exposeNode.id = jSave;
        if (z) {
            commitEdgeInPv(exposeNode);
        }
        if (z2) {
            commitEdgeInScroll(exposeNode);
        }
    }

    private static synchronized void commitPvEdge(PVNode pVNode) {
        commitPvEdgeInPv(pVNode);
        commitPvEdgeInScene(pVNode);
    }

    private static synchronized void commitPvEdgeInPv(PVNode pVNode) {
        e.f(TAG, new Object[]{"commitPvEdgeInPv seqId", Long.valueOf(commitEdge(mLastPvNode, pVNode, true))});
    }

    private static synchronized void commitPvEdgeInScene(PVNode pVNode) {
        Map<String, SceneNode> map = mAppearSceneNodeMap;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, SceneNode>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                e.f(TAG, new Object[]{"commitPvEdgeInScene seqId", Long.valueOf(commitEdge(it.next().getValue(), pVNode, true))});
            }
        }
    }

    private static synchronized void commitPvNodeWindVane(String str, String str2, Map<String, String> map) {
        e.f(TAG, new Object[]{"commitPvNodeWindVane"});
        PVNode pVNode = new PVNode();
        pVNode.cold_start_id = GlobalData.cold_start_id;
        pVNode.session_id = GlobalData.session_id;
        pVNode.event_id = str;
        pVNode.createTime = str2;
        pVNode.updateTime = str2;
        pVNode.user_id = GlobalData.getUserid();
        pVNode.page = map.get(LogField.PAGE.toString());
        pVNode.updateBizMap(map);
        pVNode.save();
    }

    public static synchronized void commitUpdateProperties(Object obj, Map<String, String> map) {
        e.f(TAG, new Object[]{"commitUpdateProperties context", obj, "logMap", map});
        commitLeave(obj, map, false);
    }

    public static synchronized void commitUpdateSceneProperties(String str, Map<String, String> map) {
        e.f(TAG, new Object[]{"commitUpdateSceneProperties scene", str, "logMap", map});
        commitLeaveScene(str, map, false);
    }

    public static synchronized void updatePvName(Object obj, final String str) {
        e.f(TAG, new Object[]{"updatePvName context", obj, "pageName", str});
        if (obj != null && !m.e(str)) {
            final String str2 = "" + obj.hashCode();
            UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.7
                @Override // java.lang.Runnable
                public void run() {
                    e.f(UserActionTrack.TAG, new Object[]{"updatePvName contextHashCode", str2});
                    UserActionTrack.updatePvNodeName(str2, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void updatePvNodeName(String str, String str2) {
        String str3;
        try {
            if (m.e(str2)) {
                str3 = str;
            } else {
                str3 = str + "_" + str2.hashCode();
            }
            PVNode pVNode = mAppearPVNodeMap.get(str);
            if (pVNode == null) {
                return;
            }
            pVNode.pv_key = str3;
            pVNode.page = str2;
            pVNode.scene = str2;
            e.f(TAG, new Object[]{"updatePvNodeName count", Long.valueOf(pVNode.updatePageName())});
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void commitLeave(Object obj, final Map<String, String> map, final boolean z) {
        if (obj == null || map == null) {
            return;
        }
        final String str = "" + obj.hashCode();
        final String str2 = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.6
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitLeaveNode(str, str2, map, z);
            }
        });
    }

    private static synchronized void commitLeaveScene(final String str, final Map<String, String> map, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final String str2 = "" + System.currentTimeMillis();
        UTDataStoreHelper.postRunnable(new Runnable() { // from class: com.ut.mini.behavior.edgecomputing.datacollector.UserActionTrack.4
            @Override // java.lang.Runnable
            public void run() {
                UserActionTrack.commitLeaveSceneNode(str, str2, map, z);
            }
        });
    }
}
