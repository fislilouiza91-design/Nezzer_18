package com.aliexpress.sky.user.manager;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.HouYiLaunchRuleResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b extends GdmOceanNetScene<HouYiLaunchRuleResult> {
    public b() {
        super("houYiLaunchRulePull", "mtop.aliexpress.usertouch.houyi.launchRule.runtime.pull", "2.0", "POST");
        putRequest("positionId", "appAfterRegisterVibe");
    }
}
