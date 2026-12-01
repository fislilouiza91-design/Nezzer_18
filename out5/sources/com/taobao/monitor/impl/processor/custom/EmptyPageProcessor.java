package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EmptyPageProcessor extends BasePageProcessor {
    public EmptyPageProcessor(Page page, boolean z) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.procedure.IPage.PageDataSetter
    public void addProperty(String str, Object obj) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void batteryChanged(float f, int i, int i2) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void frameDataPerSecond(String str, int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void initDispatcher() {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void initProcedure() {
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.procedure.IPage.PageDataSetter
    public void onEvent(String str, Object obj) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.impl.trace.ImageStageDispatcher.IImageStageListener
    public void onImageStage(int i) {
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher.LowMemoryListener
    public void onLowMemory() {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.impl.trace.NetworkStageDispatcher.INetworkStageListener
    public void onNetworkStage(int i) {
    }

    @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
    public void onPageClickTime(long j) {
    }

    @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
    public void onPageNavStartTime(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor, com.taobao.monitor.procedure.IPage.PageDataSetter
    public void onStage(String str, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageAppear(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCreate(String str, String str2, Map<String, Object> map, long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageCustomVisible(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDestroy(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageDisappear(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageInteractive(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageLoadError(int i) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderPercent(float f, long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageRenderStart(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processPageVisible(long j) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void processTriggeredPageVisible(Page page, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void screenChanged(@NonNull String str) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorRegister(String str, int i, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorUnRegister(String str) {
    }

    @Override // com.taobao.monitor.impl.processor.custom.BasePageProcessor
    public void watchLifecycle() {
    }

    public EmptyPageProcessor(Page page) {
    }
}
