package com.taobao.monitor.procedure;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IProcedure {
    public static final IProcedure DEFAULT = new Default();

    IProcedure addBiz(String str, Map<String, Object> map);

    IProcedure addBizAbTest(String str, Map<String, Object> map);

    IProcedure addBizStage(String str, Map<String, Object> map);

    IProcedure addProperty(String str, Object obj);

    IProcedure addPropertyIfAbsent(String str, Object obj);

    IProcedure addStatistic(String str, Object obj);

    @Deprecated
    IProcedure addSubTask(String str, long j12, long j13);

    IProcedure begin();

    IProcedure end();

    IProcedure end(boolean z12);

    IProcedure event(String str, Map<String, Object> map);

    boolean isAlive();

    IProcedure onSubTaskBegin(String str);

    IProcedure onSubTaskBegin(String str, long j12);

    IProcedure onSubTaskFail(String str, long j12, String str2, Map<String, Object> map);

    IProcedure onSubTaskFail(String str, String str2, Map<String, Object> map);

    IProcedure onSubTaskSuccess(String str, long j12, Map<String, Object> map);

    IProcedure onSubTaskSuccess(String str, Map<String, Object> map);

    IProcedure parent();

    IProcedure stage(String str, long j12);

    IProcedure stageIfAbsent(String str, long j12);

    String topic();

    String topicSession();
}
