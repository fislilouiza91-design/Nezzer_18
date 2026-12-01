package com.aliexpress.android.globalhouyi.trigger.config.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HouyiTriggerInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ActionBean action;
    private int activityId;
    private String activityUuid;
    private ConditionBean condition;
    private BaseConfigItem data;
    private int metaPositionId;
    private int pageId;
    private boolean skipGlobalIntervalControl;

    public static class ActionBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ParamsBean params;
        private String type;

        public static class ParamsBean implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private int countDownSecond;
            private long endTime;
            private long startTime;

            public int getCountDownSecond() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2047221866") ? ((Integer) iSurgeon.surgeon$dispatch("-2047221866", new Object[]{this})).intValue() : this.countDownSecond;
            }

            public long getEndTime() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1208859540") ? ((Long) iSurgeon.surgeon$dispatch("1208859540", new Object[]{this})).longValue() : this.endTime;
            }

            public long getStartTime() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1052031341") ? ((Long) iSurgeon.surgeon$dispatch("1052031341", new Object[]{this})).longValue() : this.startTime;
            }

            public void setCountDownSecond(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2021177548")) {
                    iSurgeon.surgeon$dispatch("-2021177548", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.countDownSecond = i12;
                }
            }

            public void setEndTime(long j12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1343201944")) {
                    iSurgeon.surgeon$dispatch("1343201944", new Object[]{this, Long.valueOf(j12)});
                } else {
                    this.endTime = j12;
                }
            }

            public void setStartTime(long j12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "716788447")) {
                    iSurgeon.surgeon$dispatch("716788447", new Object[]{this, Long.valueOf(j12)});
                } else {
                    this.startTime = j12;
                }
            }
        }

        public ParamsBean getParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-368813534") ? (ParamsBean) iSurgeon.surgeon$dispatch("-368813534", new Object[]{this}) : this.params;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1777205698") ? (String) iSurgeon.surgeon$dispatch("1777205698", new Object[]{this}) : this.type;
        }

        public void setParams(ParamsBean paramsBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "889714276")) {
                iSurgeon.surgeon$dispatch("889714276", new Object[]{this, paramsBean});
            } else {
                this.params = paramsBean;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1033954980")) {
                iSurgeon.surgeon$dispatch("-1033954980", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class ConditionBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String type;

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "146795265") ? (String) iSurgeon.surgeon$dispatch("146795265", new Object[]{this}) : this.type;
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-37070851")) {
                iSurgeon.surgeon$dispatch("-37070851", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public ActionBean getAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-653350492") ? (ActionBean) iSurgeon.surgeon$dispatch("-653350492", new Object[]{this}) : this.action;
    }

    public int getActivityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1615340219") ? ((Integer) iSurgeon.surgeon$dispatch("1615340219", new Object[]{this})).intValue() : this.activityId;
    }

    public String getActivityUuid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-811336456") ? (String) iSurgeon.surgeon$dispatch("-811336456", new Object[]{this}) : this.activityUuid;
    }

    public ConditionBean getCondition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384504224") ? (ConditionBean) iSurgeon.surgeon$dispatch("-384504224", new Object[]{this}) : this.condition;
    }

    public BaseConfigItem getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-73798279") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("-73798279", new Object[]{this}) : this.data;
    }

    public int getMetaPositionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606725724") ? ((Integer) iSurgeon.surgeon$dispatch("1606725724", new Object[]{this})).intValue() : this.metaPositionId;
    }

    public int getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169160635") ? ((Integer) iSurgeon.surgeon$dispatch("1169160635", new Object[]{this})).intValue() : this.pageId;
    }

    public boolean isSkipGlobalIntervalControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "184457760") ? ((Boolean) iSurgeon.surgeon$dispatch("184457760", new Object[]{this})).booleanValue() : this.skipGlobalIntervalControl;
    }

    public void setAction(ActionBean actionBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128780616")) {
            iSurgeon.surgeon$dispatch("1128780616", new Object[]{this, actionBean});
        } else {
            this.action = actionBean;
        }
    }

    public void setActivityId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890783559")) {
            iSurgeon.surgeon$dispatch("1890783559", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.activityId = i12;
        }
    }

    public void setActivityUuid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016254694")) {
            iSurgeon.surgeon$dispatch("1016254694", new Object[]{this, str});
        } else {
            this.activityUuid = str;
        }
    }

    public void setCondition(ConditionBean conditionBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101712560")) {
            iSurgeon.surgeon$dispatch("1101712560", new Object[]{this, conditionBean});
        } else {
            this.condition = conditionBean;
        }
    }

    public void setData(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542836613")) {
            iSurgeon.surgeon$dispatch("542836613", new Object[]{this, baseConfigItem});
        } else {
            this.data = baseConfigItem;
        }
    }

    public void setMetaPositionId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805130694")) {
            iSurgeon.surgeon$dispatch("805130694", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.metaPositionId = i12;
        }
    }

    public void setPageId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636564921")) {
            iSurgeon.surgeon$dispatch("-1636564921", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.pageId = i12;
        }
    }

    public void setSkipGlobalIntervalControl(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155589126")) {
            iSurgeon.surgeon$dispatch("155589126", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.skipGlobalIntervalControl = z12;
        }
    }
}
