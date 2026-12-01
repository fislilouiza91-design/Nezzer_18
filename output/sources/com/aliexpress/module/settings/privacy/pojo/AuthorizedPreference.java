package com.aliexpress.module.settings.privacy.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AuthorizedPreference implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -8609276537319796699L;
    private AdCloseAlertBean adCloseAlert;
    private AdCloseReasonBean adCloseReason;
    private AdPreferenceBean adPreference;
    private InfiniteScrollingPreferenceBean infiniteScrollingPreference;
    private RecCloseAlertBean recCloseAlert;
    private RecCloseReasonBean recCloseReason;
    private RecPreferenceBean recPreference;
    private RiskPreferenceBean riskPreference;
    private String titleText;

    public static class AdCloseAlertBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 6228622379413118768L;
        private String cancelButtonText;
        private String confirmButtonText;
        private String contentText;
        private String secondConfirmText;
        private String turnOffText;
        private String version;

        public String getCancelButtonText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1333086576") ? (String) iSurgeon.surgeon$dispatch("1333086576", new Object[]{this}) : this.cancelButtonText;
        }

        public String getConfirmButtonText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-247743586") ? (String) iSurgeon.surgeon$dispatch("-247743586", new Object[]{this}) : this.confirmButtonText;
        }

        public String getContentText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-112736251") ? (String) iSurgeon.surgeon$dispatch("-112736251", new Object[]{this}) : this.contentText;
        }

        public String getSecondConfirmText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-854772936") ? (String) iSurgeon.surgeon$dispatch("-854772936", new Object[]{this}) : this.secondConfirmText;
        }

        public String getTurnOffText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "716980286") ? (String) iSurgeon.surgeon$dispatch("716980286", new Object[]{this}) : this.turnOffText;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2140108951") ? (String) iSurgeon.surgeon$dispatch("2140108951", new Object[]{this}) : this.version;
        }

        public void setCancelButtonText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1499183470")) {
                iSurgeon.surgeon$dispatch("1499183470", new Object[]{this, str});
            } else {
                this.cancelButtonText = str;
            }
        }

        public void setConfirmButtonText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1920878232")) {
                iSurgeon.surgeon$dispatch("1920878232", new Object[]{this, str});
            } else {
                this.confirmButtonText = str;
            }
        }

        public void setContentText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1499807727")) {
                iSurgeon.surgeon$dispatch("-1499807727", new Object[]{this, str});
            } else {
                this.contentText = str;
            }
        }

        public void setSecondConfirmText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "282837566")) {
                iSurgeon.surgeon$dispatch("282837566", new Object[]{this, str});
            } else {
                this.secondConfirmText = str;
            }
        }

        public void setTurnOffText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1548398856")) {
                iSurgeon.surgeon$dispatch("-1548398856", new Object[]{this, str});
            } else {
                this.turnOffText = str;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "302614463")) {
                iSurgeon.surgeon$dispatch("302614463", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class AdCloseReasonBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 754154762320328095L;
        private List<ItemListBean> itemList;
        private String text;
        private String version;

        public List<ItemListBean> getItemList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-724064863") ? (List) iSurgeon.surgeon$dispatch("-724064863", new Object[]{this}) : this.itemList;
        }

        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1346938538") ? (String) iSurgeon.surgeon$dispatch("-1346938538", new Object[]{this}) : this.text;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2029560581") ? (String) iSurgeon.surgeon$dispatch("2029560581", new Object[]{this}) : this.version;
        }

        public void setItemList(List<ItemListBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1460719541")) {
                iSurgeon.surgeon$dispatch("-1460719541", new Object[]{this, list});
            } else {
                this.itemList = list;
            }
        }

        public void setText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "901821512")) {
                iSurgeon.surgeon$dispatch("901821512", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1170582289")) {
                iSurgeon.surgeon$dispatch("1170582289", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class AdPreferenceBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -5143126177764453356L;
        private String oneKeyText;
        private String scene;
        private String sceneDescription;
        private String sceneText;
        private List<SubScenesBean> subScenes;
        private String version;

        public String getOneKeyText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "440643782") ? (String) iSurgeon.surgeon$dispatch("440643782", new Object[]{this}) : this.oneKeyText;
        }

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1992875998") ? (String) iSurgeon.surgeon$dispatch("-1992875998", new Object[]{this}) : this.scene;
        }

        public String getSceneDescription() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1113580304") ? (String) iSurgeon.surgeon$dispatch("-1113580304", new Object[]{this}) : this.sceneDescription;
        }

        public String getSceneText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "425536879") ? (String) iSurgeon.surgeon$dispatch("425536879", new Object[]{this}) : this.sceneText;
        }

        public List<SubScenesBean> getSubScenes() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1272095932") ? (List) iSurgeon.surgeon$dispatch("-1272095932", new Object[]{this}) : this.subScenes;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "134889390") ? (String) iSurgeon.surgeon$dispatch("134889390", new Object[]{this}) : this.version;
        }

        public void setOneKeyText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1334828072")) {
                iSurgeon.surgeon$dispatch("-1334828072", new Object[]{this, str});
            } else {
                this.oneKeyText = str;
            }
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "841753748")) {
                iSurgeon.surgeon$dispatch("841753748", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }

        public void setSceneDescription(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1333045778")) {
                iSurgeon.surgeon$dispatch("-1333045778", new Object[]{this, str});
            } else {
                this.sceneDescription = str;
            }
        }

        public void setSceneText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1658463513")) {
                iSurgeon.surgeon$dispatch("-1658463513", new Object[]{this, str});
            } else {
                this.sceneText = str;
            }
        }

        public void setSubScenes(List<SubScenesBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1490975072")) {
                iSurgeon.surgeon$dispatch("-1490975072", new Object[]{this, list});
            } else {
                this.subScenes = list;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1729649784")) {
                iSurgeon.surgeon$dispatch("-1729649784", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class InfiniteScrollingPreferenceBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -4965188256722944737L;
        private String scene;
        private List<SubScenesBean> subScenes;
        private String version;

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1940668348") ? (String) iSurgeon.surgeon$dispatch("1940668348", new Object[]{this}) : this.scene;
        }

        public List<SubScenesBean> getSubScenes() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-707199906") ? (List) iSurgeon.surgeon$dispatch("-707199906", new Object[]{this}) : this.subScenes;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "699785416") ? (String) iSurgeon.surgeon$dispatch("699785416", new Object[]{this}) : this.version;
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1772423110")) {
                iSurgeon.surgeon$dispatch("-1772423110", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }

        public void setSubScenes(List<SubScenesBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1159067450")) {
                iSurgeon.surgeon$dispatch("-1159067450", new Object[]{this, list});
            } else {
                this.subScenes = list;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1397742162")) {
                iSurgeon.surgeon$dispatch("-1397742162", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class ItemListBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 8544837410022331878L;
        private String text;
        private String type;

        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1430010438") ? (String) iSurgeon.surgeon$dispatch("-1430010438", new Object[]{this}) : this.text;
        }

        public String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2055239865") ? (String) iSurgeon.surgeon$dispatch("-2055239865", new Object[]{this}) : this.type;
        }

        public void setText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1673407388")) {
                iSurgeon.surgeon$dispatch("-1673407388", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public void setType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "419316855")) {
                iSurgeon.surgeon$dispatch("419316855", new Object[]{this, str});
            } else {
                this.type = str;
            }
        }
    }

    public static class RecCloseAlertBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -6351002590733064737L;
        private String cancelButtonText;
        private String confirmButtonText;
        private String contentText;
        private String secondConfirmText;
        private String turnOffText;
        private String version;

        public String getCancelButtonText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2064175591") ? (String) iSurgeon.surgeon$dispatch("2064175591", new Object[]{this}) : this.cancelButtonText;
        }

        public String getConfirmButtonText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "941179399") ? (String) iSurgeon.surgeon$dispatch("941179399", new Object[]{this}) : this.confirmButtonText;
        }

        public String getContentText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2092994862") ? (String) iSurgeon.surgeon$dispatch("2092994862", new Object[]{this}) : this.contentText;
        }

        public String getSecondConfirmText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "334150049") ? (String) iSurgeon.surgeon$dispatch("334150049", new Object[]{this}) : this.secondConfirmText;
        }

        public String getTurnOffText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1372255897") ? (String) iSurgeon.surgeon$dispatch("-1372255897", new Object[]{this}) : this.turnOffText;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1948597824") ? (String) iSurgeon.surgeon$dispatch("1948597824", new Object[]{this}) : this.version;
        }

        public void setCancelButtonText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1606860841")) {
                iSurgeon.surgeon$dispatch("-1606860841", new Object[]{this, str});
            } else {
                this.cancelButtonText = str;
            }
        }

        public void setConfirmButtonText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "122785103")) {
                iSurgeon.surgeon$dispatch("122785103", new Object[]{this, str});
            } else {
                this.confirmButtonText = str;
            }
        }

        public void setContentText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1841619960")) {
                iSurgeon.surgeon$dispatch("-1841619960", new Object[]{this, str});
            } else {
                this.contentText = str;
            }
        }

        public void setSecondConfirmText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1515255563")) {
                iSurgeon.surgeon$dispatch("-1515255563", new Object[]{this, str});
            } else {
                this.secondConfirmText = str;
            }
        }

        public void setTurnOffText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1890211089")) {
                iSurgeon.surgeon$dispatch("-1890211089", new Object[]{this, str});
            } else {
                this.turnOffText = str;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1339263178")) {
                iSurgeon.surgeon$dispatch("-1339263178", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class RecCloseReasonBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -7961273798519631746L;
        private List<ItemListBean> itemList;
        private String text;
        private String version;

        public List<ItemListBean> getItemList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-915575990") ? (List) iSurgeon.surgeon$dispatch("-915575990", new Object[]{this}) : this.itemList;
        }

        public String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-886803137") ? (String) iSurgeon.surgeon$dispatch("-886803137", new Object[]{this}) : this.text;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "387682940") ? (String) iSurgeon.surgeon$dispatch("387682940", new Object[]{this}) : this.version;
        }

        public void setItemList(List<ItemListBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1192370114")) {
                iSurgeon.surgeon$dispatch("1192370114", new Object[]{this, list});
            } else {
                this.itemList = list;
            }
        }

        public void setText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2013850241")) {
                iSurgeon.surgeon$dispatch("-2013850241", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811982970")) {
                iSurgeon.surgeon$dispatch("1811982970", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class RecPreferenceBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 6880773880839522552L;
        private String oneKeyText;
        private String scene;
        private String sceneDescription;
        private String sceneText;
        private List<SubScenesBean> subScenes;
        private String version;

        public String getOneKeyText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1150771587") ? (String) iSurgeon.surgeon$dispatch("-1150771587", new Object[]{this}) : this.oneKeyText;
        }

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1532740597") ? (String) iSurgeon.surgeon$dispatch("-1532740597", new Object[]{this}) : this.scene;
        }

        public String getSceneDescription() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-382491289") ? (String) iSurgeon.surgeon$dispatch("-382491289", new Object[]{this}) : this.sceneDescription;
        }

        public String getSceneText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1066937560") ? (String) iSurgeon.surgeon$dispatch("1066937560", new Object[]{this}) : this.sceneText;
        }

        public List<SubScenesBean> getSubScenes() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1463607059") ? (List) iSurgeon.surgeon$dispatch("-1463607059", new Object[]{this}) : this.subScenes;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-56621737") ? (String) iSurgeon.surgeon$dispatch("-56621737", new Object[]{this}) : this.version;
        }

        public void setOneKeyText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "870903041")) {
                iSurgeon.surgeon$dispatch("870903041", new Object[]{this, str});
            } else {
                this.oneKeyText = str;
            }
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2073918005")) {
                iSurgeon.surgeon$dispatch("-2073918005", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }

        public void setSceneDescription(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-144122793")) {
                iSurgeon.surgeon$dispatch("-144122793", new Object[]{this, str});
            } else {
                this.sceneDescription = str;
            }
        }

        public void setSceneText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1045088414")) {
                iSurgeon.surgeon$dispatch("1045088414", new Object[]{this, str});
            } else {
                this.sceneText = str;
            }
        }

        public void setSubScenes(List<SubScenesBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1162114583")) {
                iSurgeon.surgeon$dispatch("1162114583", new Object[]{this, list});
            } else {
                this.subScenes = list;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "923439871")) {
                iSurgeon.surgeon$dispatch("923439871", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class RiskPreferenceBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -4228855224715472755L;
        private String oneKeyText;
        private String scene;
        private String sceneText;
        private List<SubScenesBean> subScenes;
        private String version;

        public String getOneKeyText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1834319898") ? (String) iSurgeon.surgeon$dispatch("1834319898", new Object[]{this}) : this.oneKeyText;
        }

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1297216434") ? (String) iSurgeon.surgeon$dispatch("-1297216434", new Object[]{this}) : this.scene;
        }

        public String getSceneText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1746263141") ? (String) iSurgeon.surgeon$dispatch("-1746263141", new Object[]{this}) : this.sceneText;
        }

        public List<SubScenesBean> getSubScenes() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1536814192") ? (List) iSurgeon.surgeon$dispatch("1536814192", new Object[]{this}) : this.subScenes;
        }

        public String getVersion() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1351167782") ? (String) iSurgeon.surgeon$dispatch("-1351167782", new Object[]{this}) : this.version;
        }

        public void setOneKeyText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1080541436")) {
                iSurgeon.surgeon$dispatch("-1080541436", new Object[]{this, str});
            } else {
                this.oneKeyText = str;
            }
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "932363752")) {
                iSurgeon.surgeon$dispatch("932363752", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }

        public void setSceneText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-264787397")) {
                iSurgeon.surgeon$dispatch("-264787397", new Object[]{this, str});
            } else {
                this.sceneText = str;
            }
        }

        public void setSubScenes(List<SubScenesBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-314107148")) {
                iSurgeon.surgeon$dispatch("-314107148", new Object[]{this, list});
            } else {
                this.subScenes = list;
            }
        }

        public void setVersion(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-552781860")) {
                iSurgeon.surgeon$dispatch("-552781860", new Object[]{this, str});
            } else {
                this.version = str;
            }
        }
    }

    public static class SubScenesBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = -3739306378328728276L;
        private String isAgree;
        private String scene;
        private String sceneDescriptionText;
        private String sceneText;

        public String getScene() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-761970105") ? (String) iSurgeon.surgeon$dispatch("-761970105", new Object[]{this}) : this.scene;
        }

        public String getSceneDescriptionText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-861027720") ? (String) iSurgeon.surgeon$dispatch("-861027720", new Object[]{this}) : this.sceneDescriptionText;
        }

        public String getSceneText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1692644628") ? (String) iSurgeon.surgeon$dispatch("1692644628", new Object[]{this}) : this.sceneText;
        }

        public boolean isIsAgree() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2016280057") ? ((Boolean) iSurgeon.surgeon$dispatch("-2016280057", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(this.isAgree);
        }

        public void setIsAgree(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1891201541")) {
                iSurgeon.surgeon$dispatch("1891201541", new Object[]{this, Boolean.valueOf(z12)});
            } else {
                this.isAgree = String.valueOf(z12);
            }
        }

        public void setScene(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "345130767")) {
                iSurgeon.surgeon$dispatch("345130767", new Object[]{this, str});
            } else {
                this.scene = str;
            }
        }

        public void setSceneDescriptionText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1864366234")) {
                iSurgeon.surgeon$dispatch("-1864366234", new Object[]{this, str});
            } else {
                this.sceneDescriptionText = str;
            }
        }

        public void setSceneText(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1032828958")) {
                iSurgeon.surgeon$dispatch("-1032828958", new Object[]{this, str});
            } else {
                this.sceneText = str;
            }
        }
    }

    public AdCloseAlertBean getAdCloseAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "899718115") ? (AdCloseAlertBean) iSurgeon.surgeon$dispatch("899718115", new Object[]{this}) : this.adCloseAlert;
    }

    public AdCloseReasonBean getAdCloseReason() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1723948641") ? (AdCloseReasonBean) iSurgeon.surgeon$dispatch("-1723948641", new Object[]{this}) : this.adCloseReason;
    }

    public AdPreferenceBean getAdPreference() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1124195979") ? (AdPreferenceBean) iSurgeon.surgeon$dispatch("-1124195979", new Object[]{this}) : this.adPreference;
    }

    public InfiniteScrollingPreferenceBean getInfiniteScrollingPreference() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690940543") ? (InfiniteScrollingPreferenceBean) iSurgeon.surgeon$dispatch("1690940543", new Object[]{this}) : this.infiniteScrollingPreference;
    }

    public RecCloseAlertBean getRecCloseAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "37156927") ? (RecCloseAlertBean) iSurgeon.surgeon$dispatch("37156927", new Object[]{this}) : this.recCloseAlert;
    }

    public RecCloseReasonBean getRecCloseReason() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "368998553") ? (RecCloseReasonBean) iSurgeon.surgeon$dispatch("368998553", new Object[]{this}) : this.recCloseReason;
    }

    public RecPreferenceBean getRecPreference() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1007233887") ? (RecPreferenceBean) iSurgeon.surgeon$dispatch("1007233887", new Object[]{this}) : this.recPreference;
    }

    public RiskPreferenceBean getRiskPreference() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "112836317") ? (RiskPreferenceBean) iSurgeon.surgeon$dispatch("112836317", new Object[]{this}) : this.riskPreference;
    }

    public String getTitleText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1877436211") ? (String) iSurgeon.surgeon$dispatch("-1877436211", new Object[]{this}) : this.titleText;
    }

    public void setAdCloseAlert(AdCloseAlertBean adCloseAlertBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055414775")) {
            iSurgeon.surgeon$dispatch("-2055414775", new Object[]{this, adCloseAlertBean});
        } else {
            this.adCloseAlert = adCloseAlertBean;
        }
    }

    public void setAdCloseReason(AdCloseReasonBean adCloseReasonBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646215475")) {
            iSurgeon.surgeon$dispatch("646215475", new Object[]{this, adCloseReasonBean});
        } else {
            this.adCloseReason = adCloseReasonBean;
        }
    }

    public void setAdPreference(AdPreferenceBean adPreferenceBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258883817")) {
            iSurgeon.surgeon$dispatch("258883817", new Object[]{this, adPreferenceBean});
        } else {
            this.adPreference = adPreferenceBean;
        }
    }

    public void setInfiniteScrollingPreference(InfiniteScrollingPreferenceBean infiniteScrollingPreferenceBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383443693")) {
            iSurgeon.surgeon$dispatch("383443693", new Object[]{this, infiniteScrollingPreferenceBean});
        } else {
            this.infiniteScrollingPreference = infiniteScrollingPreferenceBean;
        }
    }

    public void setRecCloseAlert(RecCloseAlertBean recCloseAlertBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092123395")) {
            iSurgeon.surgeon$dispatch("-2092123395", new Object[]{this, recCloseAlertBean});
        } else {
            this.recCloseAlert = recCloseAlertBean;
        }
    }

    public void setRecCloseReason(RecCloseReasonBean recCloseReasonBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922646953")) {
            iSurgeon.surgeon$dispatch("1922646953", new Object[]{this, recCloseReasonBean});
        } else {
            this.recCloseReason = recCloseReasonBean;
        }
    }

    public void setRecPreference(RecPreferenceBean recPreferenceBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453382641")) {
            iSurgeon.surgeon$dispatch("-1453382641", new Object[]{this, recPreferenceBean});
        } else {
            this.recPreference = recPreferenceBean;
        }
    }

    public void setRiskPreference(RiskPreferenceBean riskPreferenceBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002009577")) {
            iSurgeon.surgeon$dispatch("1002009577", new Object[]{this, riskPreferenceBean});
        } else {
            this.riskPreference = riskPreferenceBean;
        }
    }

    public void setTitleText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36185271")) {
            iSurgeon.surgeon$dispatch("-36185271", new Object[]{this, str});
        } else {
            this.titleText = str;
        }
    }
}
