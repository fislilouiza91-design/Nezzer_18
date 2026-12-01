package com.taobao.message.msgboxtree.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.tree.ContentNode;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ContentNodeValueUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean containsPriority(ContentNode contentNode, PropertyKey propertyKey) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563232468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1563232468", new Object[]{contentNode, propertyKey})).booleanValue();
        }
        return (contentNode == null || (map = getMap(contentNode, propertyKey.getType())) == null || !map.containsKey(propertyKey.getKey())) ? false : true;
    }

    public static <T> int getInteger(ContentNode contentNode, PropertyKey propertyKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1292869098") ? ((Integer) iSurgeon.surgeon$dispatch("-1292869098", new Object[]{contentNode, propertyKey})).intValue() : getInteger(contentNode, propertyKey, 0);
    }

    public static <T> long getLong(ContentNode contentNode, PropertyKey propertyKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-126341281") ? ((Long) iSurgeon.surgeon$dispatch("-126341281", new Object[]{contentNode, propertyKey})).longValue() : getLong(contentNode, propertyKey, 0L);
    }

    private static Map<String, String> getMap(ContentNode contentNode, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447514105")) {
            return (Map) iSurgeon.surgeon$dispatch("447514105", new Object[]{contentNode, Integer.valueOf(i12)});
        }
        if (i12 == 0) {
            return contentNode.getPropertyMap();
        }
        if (i12 == 1) {
            return contentNode.getLocalPropertyMap();
        }
        return null;
    }

    public static <T> String getString(ContentNode contentNode, PropertyKey propertyKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315338134") ? (String) iSurgeon.surgeon$dispatch("-315338134", new Object[]{contentNode, propertyKey}) : getString(contentNode, propertyKey, null);
    }

    public static void putValue(ContentNode contentNode, PropertyKey propertyKey, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311439725")) {
            iSurgeon.surgeon$dispatch("-1311439725", new Object[]{contentNode, propertyKey, str});
            return;
        }
        Map<String, String> map = getMap(contentNode, propertyKey.getType());
        if (map != null) {
            map.put(propertyKey.getKey(), str);
        }
    }

    public static <T> int getInteger(ContentNode contentNode, PropertyKey propertyKey, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424206541") ? ((Integer) iSurgeon.surgeon$dispatch("-1424206541", new Object[]{contentNode, propertyKey, Integer.valueOf(i12)})).intValue() : ValueUtil.getInteger(getMap(contentNode, propertyKey.getType()), propertyKey.getKey(), i12);
    }

    public static <T> long getLong(ContentNode contentNode, PropertyKey propertyKey, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "378418349") ? ((Long) iSurgeon.surgeon$dispatch("378418349", new Object[]{contentNode, propertyKey, Long.valueOf(j12)})).longValue() : ValueUtil.getLong(getMap(contentNode, propertyKey.getType()), propertyKey.getKey(), j12);
    }

    public static <T> String getString(ContentNode contentNode, PropertyKey propertyKey, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "148281184") ? (String) iSurgeon.surgeon$dispatch("148281184", new Object[]{contentNode, propertyKey, str}) : ValueUtil.getString(getMap(contentNode, propertyKey.getType()), propertyKey.getKey(), str);
    }
}
