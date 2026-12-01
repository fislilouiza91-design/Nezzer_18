package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PlayRenderResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean duplicate;
    private ModelBean model;
    private boolean notSuccess;
    private boolean retry;

    public static class ModelBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ConfigDataBean configData;
        private DataBean data;
        private List<MaterialsBean> materials;
        private String playActivityStrategyToken;
        private TraceBean trace;

        public static class ConfigDataBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private List<AsacRegionBean> asacRegion;

            public static class AsacRegionBean {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private String asac;
                private boolean needCheckRisk;
                private String processUID;

                public String getAsac() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "551693863") ? (String) iSurgeon.surgeon$dispatch("551693863", new Object[]{this}) : this.asac;
                }

                public String getProcessUID() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1401558220") ? (String) iSurgeon.surgeon$dispatch("-1401558220", new Object[]{this}) : this.processUID;
                }

                public boolean isNeedCheckRisk() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "55846864") ? ((Boolean) iSurgeon.surgeon$dispatch("55846864", new Object[]{this})).booleanValue() : this.needCheckRisk;
                }

                public void setAsac(String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-370116201")) {
                        iSurgeon.surgeon$dispatch("-370116201", new Object[]{this, str});
                    } else {
                        this.asac = str;
                    }
                }

                public void setNeedCheckRisk(boolean z12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-47163284")) {
                        iSurgeon.surgeon$dispatch("-47163284", new Object[]{this, Boolean.valueOf(z12)});
                    } else {
                        this.needCheckRisk = z12;
                    }
                }

                public void setProcessUID(String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1686452010")) {
                        iSurgeon.surgeon$dispatch("1686452010", new Object[]{this, str});
                    } else {
                        this.processUID = str;
                    }
                }
            }

            public List<AsacRegionBean> getAsacRegion() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "120962880") ? (List) iSurgeon.surgeon$dispatch("120962880", new Object[]{this}) : this.asacRegion;
            }

            public void setAsacRegion(List<AsacRegionBean> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "478100876")) {
                    iSurgeon.surgeon$dispatch("478100876", new Object[]{this, list});
                } else {
                    this.asacRegion = list;
                }
            }
        }

        public static class DataBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String amountAt;
            private String decreaseAmount;
            private long endTime;
            private int rebateCouponStatus;
            private long startTime;

            public String getAmountAt() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "154443518") ? (String) iSurgeon.surgeon$dispatch("154443518", new Object[]{this}) : this.amountAt;
            }

            public String getDecreaseAmount() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "814254441") ? (String) iSurgeon.surgeon$dispatch("814254441", new Object[]{this}) : this.decreaseAmount;
            }

            public long getEndTime() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1877373911") ? ((Long) iSurgeon.surgeon$dispatch("-1877373911", new Object[]{this})).longValue() : this.endTime;
            }

            public int getRebateCouponStatus() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1836557701") ? ((Integer) iSurgeon.surgeon$dispatch("1836557701", new Object[]{this})).intValue() : this.rebateCouponStatus;
            }

            public long getStartTime() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1290880830") ? ((Long) iSurgeon.surgeon$dispatch("-1290880830", new Object[]{this})).longValue() : this.startTime;
            }

            public void setAmountAt(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "610453920")) {
                    iSurgeon.surgeon$dispatch("610453920", new Object[]{this, str});
                } else {
                    this.amountAt = str;
                }
            }

            public void setDecreaseAmount(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "354977173")) {
                    iSurgeon.surgeon$dispatch("354977173", new Object[]{this, str});
                } else {
                    this.decreaseAmount = str;
                }
            }

            public void setEndTime(long j12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "159245475")) {
                    iSurgeon.surgeon$dispatch("159245475", new Object[]{this, Long.valueOf(j12)});
                } else {
                    this.endTime = j12;
                }
            }

            public void setRebateCouponStatus(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1942035389")) {
                    iSurgeon.surgeon$dispatch("1942035389", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.rebateCouponStatus = i12;
                }
            }

            public void setStartTime(long j12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1100955178")) {
                    iSurgeon.surgeon$dispatch("1100955178", new Object[]{this, Long.valueOf(j12)});
                } else {
                    this.startTime = j12;
                }
            }
        }

        public static class MaterialsBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String componentType;
            private int id;
            private String materialSchema;
            private String playActivityType;

            public String getComponentType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-910851594") ? (String) iSurgeon.surgeon$dispatch("-910851594", new Object[]{this}) : this.componentType;
            }

            public int getId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1640129089") ? ((Integer) iSurgeon.surgeon$dispatch("1640129089", new Object[]{this})).intValue() : this.id;
            }

            public String getMaterialSchema() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1128198625") ? (String) iSurgeon.surgeon$dispatch("-1128198625", new Object[]{this}) : this.materialSchema;
            }

            public String getPlayActivityType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "934981940") ? (String) iSurgeon.surgeon$dispatch("934981940", new Object[]{this}) : this.playActivityType;
            }

            public void setComponentType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-40292032")) {
                    iSurgeon.surgeon$dispatch("-40292032", new Object[]{this, str});
                } else {
                    this.componentType = str;
                }
            }

            public void setId(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-910193023")) {
                    iSurgeon.surgeon$dispatch("-910193023", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.id = i12;
                }
            }

            public void setMaterialSchema(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "268474271")) {
                    iSurgeon.surgeon$dispatch("268474271", new Object[]{this, str});
                } else {
                    this.materialSchema = str;
                }
            }

            public void setPlayActivityType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2042841642")) {
                    iSurgeon.surgeon$dispatch("2042841642", new Object[]{this, str});
                } else {
                    this.playActivityType = str;
                }
            }
        }

        public static class TraceBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private List<Integer> hitPlayActivityIds;
            private int playActivityId;

            public List<Integer> getHitPlayActivityIds() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1623366745") ? (List) iSurgeon.surgeon$dispatch("-1623366745", new Object[]{this}) : this.hitPlayActivityIds;
            }

            public int getPlayActivityId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1259457033") ? ((Integer) iSurgeon.surgeon$dispatch("-1259457033", new Object[]{this})).intValue() : this.playActivityId;
            }

            public void setHitPlayActivityIds(List<Integer> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "948990469")) {
                    iSurgeon.surgeon$dispatch("948990469", new Object[]{this, list});
                } else {
                    this.hitPlayActivityIds = list;
                }
            }

            public void setPlayActivityId(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2147188853")) {
                    iSurgeon.surgeon$dispatch("-2147188853", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.playActivityId = i12;
                }
            }
        }

        public ConfigDataBean getConfigData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2146492287") ? (ConfigDataBean) iSurgeon.surgeon$dispatch("-2146492287", new Object[]{this}) : this.configData;
        }

        public DataBean getData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "985573185") ? (DataBean) iSurgeon.surgeon$dispatch("985573185", new Object[]{this}) : this.data;
        }

        public List<MaterialsBean> getMaterials() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2141197242") ? (List) iSurgeon.surgeon$dispatch("2141197242", new Object[]{this}) : this.materials;
        }

        public String getPlayActivityStrategyToken() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "907811914") ? (String) iSurgeon.surgeon$dispatch("907811914", new Object[]{this}) : this.playActivityStrategyToken;
        }

        public TraceBean getTrace() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1707362349") ? (TraceBean) iSurgeon.surgeon$dispatch("-1707362349", new Object[]{this}) : this.trace;
        }

        public void setConfigData(ConfigDataBean configDataBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "919469129")) {
                iSurgeon.surgeon$dispatch("919469129", new Object[]{this, configDataBean});
            } else {
                this.configData = configDataBean;
            }
        }

        public void setData(DataBean dataBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-122118835")) {
                iSurgeon.surgeon$dispatch("-122118835", new Object[]{this, dataBean});
            } else {
                this.data = dataBean;
            }
        }

        public void setMaterials(List<MaterialsBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1241898218")) {
                iSurgeon.surgeon$dispatch("1241898218", new Object[]{this, list});
            } else {
                this.materials = list;
            }
        }

        public void setPlayActivityStrategyToken(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "748367724")) {
                iSurgeon.surgeon$dispatch("748367724", new Object[]{this, str});
            } else {
                this.playActivityStrategyToken = str;
            }
        }

        public void setTrace(TraceBean traceBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "470136815")) {
                iSurgeon.surgeon$dispatch("470136815", new Object[]{this, traceBean});
            } else {
                this.trace = traceBean;
            }
        }
    }

    public ModelBean getModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154034507") ? (ModelBean) iSurgeon.surgeon$dispatch("-154034507", new Object[]{this}) : this.model;
    }

    public boolean isDuplicate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "467733685") ? ((Boolean) iSurgeon.surgeon$dispatch("467733685", new Object[]{this})).booleanValue() : this.duplicate;
    }

    public boolean isNotSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1072429698") ? ((Boolean) iSurgeon.surgeon$dispatch("1072429698", new Object[]{this})).booleanValue() : this.notSuccess;
    }

    public boolean isRetry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-184442504") ? ((Boolean) iSurgeon.surgeon$dispatch("-184442504", new Object[]{this})).booleanValue() : this.retry;
    }

    public void setDuplicate(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270983397")) {
            iSurgeon.surgeon$dispatch("270983397", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.duplicate = z12;
        }
    }

    public void setModel(ModelBean modelBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027648399")) {
            iSurgeon.surgeon$dispatch("2027648399", new Object[]{this, modelBean});
        } else {
            this.model = modelBean;
        }
    }

    public void setNotSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174258100")) {
            iSurgeon.surgeon$dispatch("174258100", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.notSuccess = z12;
        }
    }

    public void setRetry(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604811390")) {
            iSurgeon.surgeon$dispatch("-1604811390", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.retry = z12;
        }
    }
}
