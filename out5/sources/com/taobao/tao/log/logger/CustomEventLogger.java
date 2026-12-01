package com.taobao.tao.log.logger;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.android.aesearch.recommend.module.pager.c;
import com.taobao.opentracing.api.log.Fields;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class CustomEventLogger extends EventLogger {

    @JSONField(name = "biz")
    public final String biz;

    @JSONField(name = Fields.EVENT)
    public final String event;

    private CustomEventLogger(String str, String str2) {
        super(8);
        this.biz = str;
        this.event = str2;
    }

    public static CustomEventLogger builder(String str, String str2) {
        return new CustomEventLogger(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$log$0() {
        TLogNative.writeLog(LogCategory.EventLog, LogLevel.I, "EventLog", this.biz, toString());
    }

    @Override // com.taobao.tao.log.logger.EventLogger, com.taobao.tao.log.logger.ILogger
    public void log() {
        TLogThreadPool.getInstance().logExecute(new c(this, 3));
    }
}
