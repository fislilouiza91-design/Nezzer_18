package anet.channel.statist;

import com.alibaba.fastjson.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "amdcReqStrategySort")
public class AmdcReqStrategySortStat extends StatObject {

    @AmdcStrategyExpire
    @Dimension
    public int expireType;

    @Dimension
    public String host;

    @AmdcStrategyScene
    @Dimension
    public int scene;

    @AmdcStrategyRefer
    @Dimension
    public int strategyRefer;

    @Dimension
    public JSONArray strategySortList;
}
