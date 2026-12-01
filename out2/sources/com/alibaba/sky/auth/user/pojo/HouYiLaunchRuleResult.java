package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HouYiLaunchRuleResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<ResultItem> result;

    public static class Content {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String displayType;
        private String pageUrl;

        public String getDisplayType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1643297600") ? (String) iSurgeon.surgeon$dispatch("-1643297600", new Object[]{this}) : this.displayType;
        }

        public String getPageUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1283100804") ? (String) iSurgeon.surgeon$dispatch("1283100804", new Object[]{this}) : this.pageUrl;
        }

        public void setDisplayType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702569290")) {
                iSurgeon.surgeon$dispatch("-1702569290", new Object[]{this, str});
            } else {
                this.displayType = str;
            }
        }

        public void setPageUrl(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-494834318")) {
                iSurgeon.surgeon$dispatch("-494834318", new Object[]{this, str});
            } else {
                this.pageUrl = str;
            }
        }
    }

    public static class ResultItem {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String activityId;
        private Content content;
        private String positionId;

        public String getActivityId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1277359439") ? (String) iSurgeon.surgeon$dispatch("1277359439", new Object[]{this}) : this.activityId;
        }

        public Content getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-813621489") ? (Content) iSurgeon.surgeon$dispatch("-813621489", new Object[]{this}) : this.content;
        }

        public String getPositionId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "894610409") ? (String) iSurgeon.surgeon$dispatch("894610409", new Object[]{this}) : this.positionId;
        }

        public void setActivityId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1166446481")) {
                iSurgeon.surgeon$dispatch("-1166446481", new Object[]{this, str});
            } else {
                this.activityId = str;
            }
        }

        public void setContent(Content content) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1724194575")) {
                iSurgeon.surgeon$dispatch("-1724194575", new Object[]{this, content});
            } else {
                this.content = content;
            }
        }

        public void setPositionId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-146764523")) {
                iSurgeon.surgeon$dispatch("-146764523", new Object[]{this, str});
            } else {
                this.positionId = str;
            }
        }
    }

    public List<ResultItem> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "99002347") ? (List) iSurgeon.surgeon$dispatch("99002347", new Object[]{this}) : this.result;
    }

    public void setResult(List<ResultItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613104575")) {
            iSurgeon.surgeon$dispatch("-613104575", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
