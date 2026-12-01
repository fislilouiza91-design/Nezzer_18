package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.info.pageControll.PopPageControlManager;
import com.aliexpress.android.globalhouyi.trigger.config.model.HouyiTriggerInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopxListResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public List<ActionBean> actions;
    public List<ActivityBean> activities;
    public Map<String, String> channelMutex;
    public String configSet;
    private PopxEventBean event;
    public String globalFreqs;
    public String globalTrack;
    public List<ActivityBean> manualActs;
    public List<PopPageControlManager.PageControlInfo> pageControl;
    public Map<String, String> popxMap;
    public List<HouyiTriggerInfo> triggers;

    public class PopxEventBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private List<EventsBean> events;

        public class EventsBean implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private JSONObject eventConfig;
            private String eventTag;

            public EventsBean() {
            }

            public JSONObject getEventConfig() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1636408809") ? (JSONObject) iSurgeon.surgeon$dispatch("-1636408809", new Object[]{this}) : this.eventConfig;
            }

            public String getEventTag() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-691780759") ? (String) iSurgeon.surgeon$dispatch("-691780759", new Object[]{this}) : this.eventTag;
            }

            public void setEventConfig(JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-480170931")) {
                    iSurgeon.surgeon$dispatch("-480170931", new Object[]{this, jSONObject});
                } else {
                    this.eventConfig = jSONObject;
                }
            }

            public void setEventTag(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "147305109")) {
                    iSurgeon.surgeon$dispatch("147305109", new Object[]{this, str});
                } else {
                    this.eventTag = str;
                }
            }
        }

        public PopxEventBean() {
        }

        public List<EventsBean> getEvents() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1882249590") ? (List) iSurgeon.surgeon$dispatch("-1882249590", new Object[]{this}) : this.events;
        }

        public void setEvents(List<EventsBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1902372478")) {
                iSurgeon.surgeon$dispatch("-1902372478", new Object[]{this, list});
            } else {
                this.events = list;
            }
        }
    }

    public PopxListResult() {
    }

    public static boolean isInvalid(PopxListResult popxListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2126369822") ? ((Boolean) iSurgeon.surgeon$dispatch("2126369822", new Object[]{popxListResult})).booleanValue() : !isValid(popxListResult);
    }

    private boolean isValid() {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525344703")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("525344703", new Object[]{this})).booleanValue();
        }
        String str = this.configSet;
        return str != null && str.length() > 0 && (map = this.popxMap) != null && map.size() > 0;
    }

    public PopxEventBean getEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-757447420") ? (PopxEventBean) iSurgeon.surgeon$dispatch("-757447420", new Object[]{this}) : this.event;
    }

    public void setEvent(PopxEventBean popxEventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497078282")) {
            iSurgeon.surgeon$dispatch("-497078282", new Object[]{this, popxEventBean});
        } else {
            this.event = popxEventBean;
        }
    }

    public PopxListResult(Map<String, String> map, String str) {
        this.popxMap = map;
        this.configSet = str;
    }

    public static boolean isValid(PopxListResult popxListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466511517")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1466511517", new Object[]{popxListResult})).booleanValue();
        }
        return popxListResult != null && popxListResult.isValid();
    }
}
