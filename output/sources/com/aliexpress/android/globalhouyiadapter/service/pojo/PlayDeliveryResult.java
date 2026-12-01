package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PlayDeliveryResult implements Serializable {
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
                    return InstrumentAPI.support(iSurgeon, "-753297591") ? (String) iSurgeon.surgeon$dispatch("-753297591", new Object[]{this}) : this.asac;
                }

                public String getProcessUID() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "240022230") ? (String) iSurgeon.surgeon$dispatch("240022230", new Object[]{this}) : this.processUID;
                }

                public boolean isNeedCheckRisk() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1819963282") ? ((Boolean) iSurgeon.surgeon$dispatch("-1819963282", new Object[]{this})).booleanValue() : this.needCheckRisk;
                }

                public void setAsac(String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2124821685")) {
                        iSurgeon.surgeon$dispatch("2124821685", new Object[]{this, str});
                    } else {
                        this.asac = str;
                    }
                }

                public void setNeedCheckRisk(boolean z12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1185550730")) {
                        iSurgeon.surgeon$dispatch("1185550730", new Object[]{this, Boolean.valueOf(z12)});
                    } else {
                        this.needCheckRisk = z12;
                    }
                }

                public void setProcessUID(String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1035838408")) {
                        iSurgeon.surgeon$dispatch("1035838408", new Object[]{this, str});
                    } else {
                        this.processUID = str;
                    }
                }
            }

            public List<AsacRegionBean> getAsacRegion() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1598338910") ? (List) iSurgeon.surgeon$dispatch("1598338910", new Object[]{this}) : this.asacRegion;
            }

            public void setAsacRegion(List<AsacRegionBean> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-967882450")) {
                    iSurgeon.surgeon$dispatch("-967882450", new Object[]{this, list});
                } else {
                    this.asacRegion = list;
                }
            }
        }

        public static class DataBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String landing_page_url;

            public String getLanding_page_url() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1626423256") ? (String) iSurgeon.surgeon$dispatch("1626423256", new Object[]{this}) : this.landing_page_url;
            }

            public void setLanding_page_url(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2002685958")) {
                    iSurgeon.surgeon$dispatch("2002685958", new Object[]{this, str});
                } else {
                    this.landing_page_url = str;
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
                return InstrumentAPI.support(iSurgeon, "321862420") ? (String) iSurgeon.surgeon$dispatch("321862420", new Object[]{this}) : this.componentType;
            }

            public int getId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-195144609") ? ((Integer) iSurgeon.surgeon$dispatch("-195144609", new Object[]{this})).intValue() : this.id;
            }

            public String getMaterialSchema() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1568769855") ? (String) iSurgeon.surgeon$dispatch("-1568769855", new Object[]{this}) : this.materialSchema;
            }

            public String getPlayActivityType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1547175082") ? (String) iSurgeon.surgeon$dispatch("-1547175082", new Object[]{this}) : this.playActivityType;
            }

            public void setComponentType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-480863262")) {
                    iSurgeon.surgeon$dispatch("-480863262", new Object[]{this, str});
                } else {
                    this.componentType = str;
                }
            }

            public void setId(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1969102813")) {
                    iSurgeon.surgeon$dispatch("-1969102813", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.id = i12;
                }
            }

            public void setMaterialSchema(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-504331971")) {
                    iSurgeon.surgeon$dispatch("-504331971", new Object[]{this, str});
                } else {
                    this.materialSchema = str;
                }
            }

            public void setPlayActivityType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1889582008")) {
                    iSurgeon.surgeon$dispatch("-1889582008", new Object[]{this, str});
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
                return InstrumentAPI.support(iSurgeon, "356060873") ? (List) iSurgeon.surgeon$dispatch("356060873", new Object[]{this}) : this.hitPlayActivityIds;
            }

            public int getPlayActivityId() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1921177067") ? ((Integer) iSurgeon.surgeon$dispatch("-1921177067", new Object[]{this})).intValue() : this.playActivityId;
            }

            public void setHitPlayActivityIds(List<Integer> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2113262813")) {
                    iSurgeon.surgeon$dispatch("-2113262813", new Object[]{this, list});
                } else {
                    this.hitPlayActivityIds = list;
                }
            }

            public void setPlayActivityId(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1185673427")) {
                    iSurgeon.surgeon$dispatch("-1185673427", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.playActivityId = i12;
                }
            }
        }

        public ConfigDataBean getConfigData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1659342337") ? (ConfigDataBean) iSurgeon.surgeon$dispatch("1659342337", new Object[]{this}) : this.configData;
        }

        public DataBean getData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2011896127") ? (DataBean) iSurgeon.surgeon$dispatch("-2011896127", new Object[]{this}) : this.data;
        }

        public List<MaterialsBean> getMaterials() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1479477208") ? (List) iSurgeon.surgeon$dispatch("1479477208", new Object[]{this}) : this.materials;
        }

        public String getPlayActivityStrategyToken() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-967998232") ? (String) iSurgeon.surgeon$dispatch("-967998232", new Object[]{this}) : this.playActivityStrategyToken;
        }

        public TraceBean getTrace() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1975521175") ? (TraceBean) iSurgeon.surgeon$dispatch("1975521175", new Object[]{this}) : this.trace;
        }

        public void setConfigData(ConfigDataBean configDataBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1106773637")) {
                iSurgeon.surgeon$dispatch("1106773637", new Object[]{this, configDataBean});
            } else {
                this.configData = configDataBean;
            }
        }

        public void setData(DataBean dataBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "407949961")) {
                iSurgeon.surgeon$dispatch("407949961", new Object[]{this, dataBean});
            } else {
                this.data = dataBean;
            }
        }

        public void setMaterials(List<MaterialsBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2091553652")) {
                iSurgeon.surgeon$dispatch("-2091553652", new Object[]{this, list});
            } else {
                this.materials = list;
            }
        }

        public void setPlayActivityStrategyToken(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1567171954")) {
                iSurgeon.surgeon$dispatch("-1567171954", new Object[]{this, str});
            } else {
                this.playActivityStrategyToken = str;
            }
        }

        public void setTrace(TraceBean traceBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1650930031")) {
                iSurgeon.surgeon$dispatch("1650930031", new Object[]{this, traceBean});
            } else {
                this.trace = traceBean;
            }
        }
    }

    public ModelBean getModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-508959303") ? (ModelBean) iSurgeon.surgeon$dispatch("-508959303", new Object[]{this}) : this.model;
    }

    public boolean isDuplicate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-856561069") ? ((Boolean) iSurgeon.surgeon$dispatch("-856561069", new Object[]{this})).booleanValue() : this.duplicate;
    }

    public boolean isNotSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1326002012") ? ((Boolean) iSurgeon.surgeon$dispatch("-1326002012", new Object[]{this})).booleanValue() : this.notSuccess;
    }

    public boolean isRetry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1659764246") ? ((Boolean) iSurgeon.surgeon$dispatch("1659764246", new Object[]{this})).booleanValue() : this.retry;
    }

    public void setDuplicate(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065955581")) {
            iSurgeon.surgeon$dispatch("-1065955581", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.duplicate = z12;
        }
    }

    public void setModel(ModelBean modelBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919188273")) {
            iSurgeon.surgeon$dispatch("-919188273", new Object[]{this, modelBean});
        } else {
            this.model = modelBean;
        }
    }

    public void setNotSuccess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678822742")) {
            iSurgeon.surgeon$dispatch("1678822742", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.notSuccess = z12;
        }
    }

    public void setRetry(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151349408")) {
            iSurgeon.surgeon$dispatch("1151349408", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.retry = z12;
        }
    }
}
