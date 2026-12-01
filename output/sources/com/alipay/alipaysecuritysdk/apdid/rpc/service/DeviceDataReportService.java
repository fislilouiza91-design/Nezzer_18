package com.alipay.alipaysecuritysdk.apdid.rpc.service;

import a.a.d.a.a.a.a;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportRequest;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.report.ReportResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface DeviceDataReportService {
    @a("alipay.security.deviceFingerPrint.dynamicData.report")
    ReportResult reportDynamicData(ReportRequest reportRequest);

    @a("alipay.security.deviceFingerPrint.staticData.report.v2")
    ReportResult reportStaticData(ReportRequest reportRequest);
}
