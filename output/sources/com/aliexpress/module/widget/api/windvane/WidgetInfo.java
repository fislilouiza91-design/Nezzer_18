package com.aliexpress.module.widget.api.windvane;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WidgetInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String appWidgetId;
    public String bizId;
    public String bizVersion;
    public String channel;
    public long widgetBizIdTime;
    public Class<?> widgetClazz;
    public String widgetId;
    public String widgetName;
    public long widgetRefreshTime;
    public String widgetSize;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494134957")) {
            return (String) iSurgeon.surgeon$dispatch("-1494134957", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("WidgetInfo{appWidgetId='");
        sb2.append(this.appWidgetId);
        sb2.append("', widgetId='");
        sb2.append(this.widgetId);
        sb2.append("', widgetName='");
        sb2.append(this.widgetName);
        sb2.append("', widgetSize='");
        sb2.append(this.widgetSize);
        sb2.append("', widgetClazz=");
        sb2.append(this.widgetClazz);
        sb2.append(", bizId='");
        sb2.append(this.bizId);
        sb2.append("', bizVersion='");
        sb2.append(this.bizVersion);
        sb2.append("', channel='");
        sb2.append(this.channel);
        sb2.append("', widgetBizIdTime=");
        sb2.append(this.widgetBizIdTime);
        sb2.append(", widgetRefreshTime=");
        return a.b(sb2, this.widgetRefreshTime, '}');
    }
}
