package com.alibaba.analytics.core.model;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import com.alibaba.analytics.core.db.annotation.TableName;
import com.alibaba.analytics.core.logbuilder.c;
import com.alibaba.analytics.core.logbuilder.e;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import hh.b;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ph.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("log")
public class Log extends b {

    @Ingore
    public static final String DEFAULT_PRIORITY = "3";

    @Ingore
    private static final int EVENTID_INTERVAL = 800000;

    @Ingore
    public static final String FIELD_NAME_PRIORITY = "priority";

    @Ingore
    public static final String FIELD_NAME_TIME = "time";

    @Ingore
    private static final String TAG = "UTLog";

    @Column("_index")
    public String _index;

    @Ingore
    private String arg1;

    @Ingore
    private String arg2;

    @Ingore
    private String arg3;

    @Ingore
    private Map<String, String> args;

    @Column("content")
    private String content;

    @Column("eventId")
    public String eventId;

    @Ingore
    private String page;

    @Column(FIELD_NAME_PRIORITY)
    public String priority;

    @Column("streamId")
    public String streamId;

    @Column(FIELD_NAME_TIME)
    public String time;

    @Ingore
    private int topicId;

    public Log() {
        this.priority = DEFAULT_PRIORITY;
        this.time = null;
        this._index = CodeInputView.EMPTY_TEXT;
        this.topicId = 0;
    }

    @Deprecated
    private String addEventIdInterval(String str) {
        return CodeInputView.EMPTY_TEXT;
    }

    private String buildStreamId(List<String> list) {
        if (list == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 > 0) {
                sb2.append(",");
            }
            sb2.append(list.get(i10));
        }
        return sb2.toString();
    }

    @Deprecated
    public void buildLogContent() {
        if (TextUtils.isEmpty(this.time)) {
            this.time = String.valueOf(System.currentTimeMillis());
        }
        String str = this.page;
        String str2 = this.eventId;
        String str3 = this.arg1;
        String str4 = this.arg2;
        String str5 = this.arg3;
        Map<String, String> map = this.args;
        String str6 = this._index;
        String str7 = this.time;
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put(LogField.PAGE.toString(), str);
        }
        map2.put(LogField.EVENTID.toString(), str2);
        if (!TextUtils.isEmpty(str3)) {
            map2.put(LogField.ARG1.toString(), str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(LogField.ARG2.toString(), str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map2.put(LogField.ARG3.toString(), str5);
        }
        if (!TextUtils.isEmpty(str7)) {
            map2.put(LogField.RECORD_TIMESTAMP.toString(), str7);
        }
        if (!TextUtils.isEmpty(str6)) {
            map2.put(LogField.RESERVE3.toString(), str6);
        }
        setContent(com.alibaba.analytics.core.logbuilder.b.a(map2));
    }

    @Deprecated
    public String getCipherContent() {
        return this.content;
    }

    public String getContent() {
        try {
            return new String(j.a(ph.b.a(this.content.getBytes("UTF-8"))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public String getPlus80WLogContent() {
        return CodeInputView.EMPTY_TEXT;
    }

    public int getTopicId() {
        return this.topicId;
    }

    @Deprecated
    public void setCipherContent(String str) {
        this.content = str;
    }

    public void setContent(String str) {
        if (str != null) {
            try {
                this.content = new String(ph.b.b(j.a(str.getBytes())), "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
    }

    public void setTopicId(int i10) {
        this.topicId = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Log [eventId=");
        sb2.append(this.eventId);
        sb2.append(", index=");
        return a0.b(sb2, this._index, "]");
    }

    public Log(String str, List<String> list, String str2, Map<String, String> map) {
        this.time = null;
        this._index = CodeInputView.EMPTY_TEXT;
        this.topicId = 0;
        this.priority = str;
        this.streamId = buildStreamId(list);
        this.eventId = str2;
        this.time = String.valueOf(System.currentTimeMillis());
        e.f8964j.c(str2, map);
        this._index = map.get(LogField.RESERVE3.toString());
        setContent(com.alibaba.analytics.core.logbuilder.b.a(map));
    }

    public Log(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        String str6 = DEFAULT_PRIORITY;
        this.priority = DEFAULT_PRIORITY;
        this.time = null;
        this._index = CodeInputView.EMPTY_TEXT;
        this.topicId = 0;
        this.eventId = str2;
        this.page = str;
        this.arg1 = str3;
        this.arg2 = str4;
        this.arg3 = str5;
        this.args = map;
        this.time = String.valueOf(System.currentTimeMillis());
        String str7 = c.b().f8961a.get(str2);
        this.priority = TextUtils.isEmpty(str7) ? str6 : str7;
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put(LogField.PAGE.toString(), str);
        }
        map2.put(LogField.EVENTID.toString(), str2);
        if (!TextUtils.isEmpty(str3)) {
            map2.put(LogField.ARG1.toString(), str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(LogField.ARG2.toString(), str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map2.put(LogField.ARG3.toString(), str5);
        }
        if (!TextUtils.isEmpty(this.time)) {
            map2.put(LogField.RECORD_TIMESTAMP.toString(), this.time);
        }
        e.f8964j.c(str2, map2);
        this._index = (String) map2.get(LogField.RESERVE3.toString());
        setContent(com.alibaba.analytics.core.logbuilder.b.a(map2));
    }
}
