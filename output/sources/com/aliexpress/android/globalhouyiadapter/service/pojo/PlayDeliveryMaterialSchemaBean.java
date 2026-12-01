package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PlayDeliveryMaterialSchemaBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ComponentInfoBean componentInfo;
    private LocaleBean locale;
    private ValuesBean values;

    public static class ComponentInfoBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String componentCode;
        private int componentId;
        private String componentImage;
        private String componentName;
        private String componentOwnerId;
        private String componentOwnerName;
        private List<String> gameType;
        private String gitlab;
        private List<String> keywords;
        private SchemaBean schema;
        private String schema_url;
        private String source_version;
        private List<SourcesBean> sources;

        public static class SchemaBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private PropertiesBeanXXXXXXXXXX properties;
            private String title;
            private String type;

            public static class PropertiesBeanXXXXXXXXXX {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private DrawBean draw;
                private ErrorBean error;
                private FeedbackBean feedback;
                private GeneralBean general;
                private GuideBean guide;
                private HelpBean help;
                private MissBean miss;
                private OrderGuideBean orderGuide;
                private ShareBean share;
                private SubscribeBean subscribe;

                public static class DrawBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private DrawSuccessNormalImgBean drawSuccessNormalImg;
                        private DrawSuccessSpecialImgBean drawSuccessSpecialImg;
                        private FallbackLoadingBoxBean fallbackLoadingBox;
                        private FallbackLoadingBoxImageBean fallbackLoadingBoxImage;
                        private LoadingShowMaskBean loadingShowMask;
                        private SpecialDrawPrizeListBean specialDrawPrizeList;

                        public static class DrawSuccessNormalImgBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "295882418") ? (String) iSurgeon.surgeon$dispatch("295882418", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1604778902") ? (String) iSurgeon.surgeon$dispatch("1604778902", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1221179388")) {
                                    iSurgeon.surgeon$dispatch("-1221179388", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-2084218360")) {
                                    iSurgeon.surgeon$dispatch("-2084218360", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class DrawSuccessSpecialImgBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "22096208") ? (String) iSurgeon.surgeon$dispatch("22096208", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "764663096") ? (String) iSurgeon.surgeon$dispatch("764663096", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1118617306")) {
                                    iSurgeon.surgeon$dispatch("-1118617306", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1936962726")) {
                                    iSurgeon.surgeon$dispatch("1936962726", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class FallbackLoadingBoxBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-747765530") ? (String) iSurgeon.surgeon$dispatch("-747765530", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "324186850") ? (String) iSurgeon.surgeon$dispatch("324186850", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "785472592")) {
                                    iSurgeon.surgeon$dispatch("785472592", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1167100988")) {
                                    iSurgeon.surgeon$dispatch("1167100988", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class FallbackLoadingBoxImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1173570703") ? (String) iSurgeon.surgeon$dispatch("-1173570703", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "33356535") ? (String) iSurgeon.surgeon$dispatch("33356535", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "470414117")) {
                                    iSurgeon.surgeon$dispatch("470414117", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "741295815")) {
                                    iSurgeon.surgeon$dispatch("741295815", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class LoadingShowMaskBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @SerializedName("enum")
                            private List<EnumBeanXXXX> enumX;
                            private String title;
                            private String type;

                            @SerializedName("x-props")
                            private XpropsBeanXXXX xprops;

                            public static class EnumBeanXXXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String label;
                                private String value;

                                public String getLabel() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "1905680321") ? (String) iSurgeon.surgeon$dispatch("1905680321", new Object[]{this}) : this.label;
                                }

                                public String getValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1852419650") ? (String) iSurgeon.surgeon$dispatch("-1852419650", new Object[]{this}) : this.value;
                                }

                                public void setLabel(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "1437915349")) {
                                        iSurgeon.surgeon$dispatch("1437915349", new Object[]{this, str});
                                    } else {
                                        this.label = str;
                                    }
                                }

                                public void setValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "900933240")) {
                                        iSurgeon.surgeon$dispatch("900933240", new Object[]{this, str});
                                    } else {
                                        this.value = str;
                                    }
                                }
                            }

                            public static class XpropsBeanXXXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String defaultValue;

                                public String getDefaultValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1898829278") ? (String) iSurgeon.surgeon$dispatch("-1898829278", new Object[]{this}) : this.defaultValue;
                                }

                                public void setDefaultValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "1663715580")) {
                                        iSurgeon.surgeon$dispatch("1663715580", new Object[]{this, str});
                                    } else {
                                        this.defaultValue = str;
                                    }
                                }
                            }

                            public List<EnumBeanXXXX> getEnumX() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1292014130") ? (List) iSurgeon.surgeon$dispatch("1292014130", new Object[]{this}) : this.enumX;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-815775188") ? (String) iSurgeon.surgeon$dispatch("-815775188", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1894764324") ? (String) iSurgeon.surgeon$dispatch("-1894764324", new Object[]{this}) : this.type;
                            }

                            public XpropsBeanXXXX getXprops() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2108571039") ? (XpropsBeanXXXX) iSurgeon.surgeon$dispatch("-2108571039", new Object[]{this}) : this.xprops;
                            }

                            public void setEnumX(List<EnumBeanXXXX> list) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-573140110")) {
                                    iSurgeon.surgeon$dispatch("-573140110", new Object[]{this, list});
                                } else {
                                    this.enumX = list;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1322826806")) {
                                    iSurgeon.surgeon$dispatch("-1322826806", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1099091330")) {
                                    iSurgeon.surgeon$dispatch("1099091330", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXprops(XpropsBeanXXXX xpropsBeanXXXX) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-354801013")) {
                                    iSurgeon.surgeon$dispatch("-354801013", new Object[]{this, xpropsBeanXXXX});
                                } else {
                                    this.xprops = xpropsBeanXXXX;
                                }
                            }
                        }

                        public static class SpecialDrawPrizeListBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @SerializedName("enum")
                            private List<EnumBeanXXX> enumX;
                            private String title;
                            private String type;

                            public static class EnumBeanXXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String label;
                                private String value;

                                public String getLabel() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "158963431") ? (String) iSurgeon.surgeon$dispatch("158963431", new Object[]{this}) : this.label;
                                }

                                public String getValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "695830756") ? (String) iSurgeon.surgeon$dispatch("695830756", new Object[]{this}) : this.value;
                                }

                                public void setLabel(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1170700689")) {
                                        iSurgeon.surgeon$dispatch("-1170700689", new Object[]{this, str});
                                    } else {
                                        this.label = str;
                                    }
                                }

                                public void setValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1707682798")) {
                                        iSurgeon.surgeon$dispatch("-1707682798", new Object[]{this, str});
                                    } else {
                                        this.value = str;
                                    }
                                }
                            }

                            public List<EnumBeanXXX> getEnumX() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-271945490") ? (List) iSurgeon.surgeon$dispatch("-271945490", new Object[]{this}) : this.enumX;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-542416408") ? (String) iSurgeon.surgeon$dispatch("-542416408", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1162095008") ? (String) iSurgeon.surgeon$dispatch("1162095008", new Object[]{this}) : this.type;
                            }

                            public void setEnumX(List<EnumBeanXXX> list) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1811248074")) {
                                    iSurgeon.surgeon$dispatch("-1811248074", new Object[]{this, list});
                                } else {
                                    this.enumX = list;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1438639218")) {
                                    iSurgeon.surgeon$dispatch("-1438639218", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1372450110")) {
                                    iSurgeon.surgeon$dispatch("1372450110", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public DrawSuccessNormalImgBean getDrawSuccessNormalImg() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-705370783") ? (DrawSuccessNormalImgBean) iSurgeon.surgeon$dispatch("-705370783", new Object[]{this}) : this.drawSuccessNormalImg;
                        }

                        public DrawSuccessSpecialImgBean getDrawSuccessSpecialImg() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1269180883") ? (DrawSuccessSpecialImgBean) iSurgeon.surgeon$dispatch("1269180883", new Object[]{this}) : this.drawSuccessSpecialImg;
                        }

                        public FallbackLoadingBoxBean getFallbackLoadingBox() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-899811679") ? (FallbackLoadingBoxBean) iSurgeon.surgeon$dispatch("-899811679", new Object[]{this}) : this.fallbackLoadingBox;
                        }

                        public FallbackLoadingBoxImageBean getFallbackLoadingBoxImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-475447279") ? (FallbackLoadingBoxImageBean) iSurgeon.surgeon$dispatch("-475447279", new Object[]{this}) : this.fallbackLoadingBoxImage;
                        }

                        public LoadingShowMaskBean getLoadingShowMask() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-216634533") ? (LoadingShowMaskBean) iSurgeon.surgeon$dispatch("-216634533", new Object[]{this}) : this.loadingShowMask;
                        }

                        public SpecialDrawPrizeListBean getSpecialDrawPrizeList() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-271124831") ? (SpecialDrawPrizeListBean) iSurgeon.surgeon$dispatch("-271124831", new Object[]{this}) : this.specialDrawPrizeList;
                        }

                        public void setDrawSuccessNormalImg(DrawSuccessNormalImgBean drawSuccessNormalImgBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1371868383")) {
                                iSurgeon.surgeon$dispatch("1371868383", new Object[]{this, drawSuccessNormalImgBean});
                            } else {
                                this.drawSuccessNormalImg = drawSuccessNormalImgBean;
                            }
                        }

                        public void setDrawSuccessSpecialImg(DrawSuccessSpecialImgBean drawSuccessSpecialImgBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1875722513")) {
                                iSurgeon.surgeon$dispatch("-1875722513", new Object[]{this, drawSuccessSpecialImgBean});
                            } else {
                                this.drawSuccessSpecialImg = drawSuccessSpecialImgBean;
                            }
                        }

                        public void setFallbackLoadingBox(FallbackLoadingBoxBean fallbackLoadingBoxBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1053987849")) {
                                iSurgeon.surgeon$dispatch("-1053987849", new Object[]{this, fallbackLoadingBoxBean});
                            } else {
                                this.fallbackLoadingBox = fallbackLoadingBoxBean;
                            }
                        }

                        public void setFallbackLoadingBoxImage(FallbackLoadingBoxImageBean fallbackLoadingBoxImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1206194289")) {
                                iSurgeon.surgeon$dispatch("-1206194289", new Object[]{this, fallbackLoadingBoxImageBean});
                            } else {
                                this.fallbackLoadingBoxImage = fallbackLoadingBoxImageBean;
                            }
                        }

                        public void setLoadingShowMask(LoadingShowMaskBean loadingShowMaskBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "522559855")) {
                                iSurgeon.surgeon$dispatch("522559855", new Object[]{this, loadingShowMaskBean});
                            } else {
                                this.loadingShowMask = loadingShowMaskBean;
                            }
                        }

                        public void setSpecialDrawPrizeList(SpecialDrawPrizeListBean specialDrawPrizeListBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1861511667")) {
                                iSurgeon.surgeon$dispatch("1861511667", new Object[]{this, specialDrawPrizeListBean});
                            } else {
                                this.specialDrawPrizeList = specialDrawPrizeListBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "2102125714") ? (List) iSurgeon.surgeon$dispatch("2102125714", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1702133083") ? (PropertiesBeanXXXXXX) iSurgeon.surgeon$dispatch("1702133083", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1894489288") ? (String) iSurgeon.surgeon$dispatch("1894489288", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-6221120") ? (String) iSurgeon.surgeon$dispatch("-6221120", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1354177658")) {
                            iSurgeon.surgeon$dispatch("1354177658", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXXXX propertiesBeanXXXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-591828791")) {
                            iSurgeon.surgeon$dispatch("-591828791", new Object[]{this, propertiesBeanXXXXXX});
                        } else {
                            this.properties = propertiesBeanXXXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1090993326")) {
                            iSurgeon.surgeon$dispatch("1090993326", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-485611490")) {
                            iSurgeon.surgeon$dispatch("-485611490", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class ErrorBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private MissIconImageSystemErrorBean missIconImageSystemError;
                        private MissTxtSystemErrorBean missTxtSystemError;
                        private RetryBtnTextBean retryBtnText;
                        private SystemBusyTextBean systemBusyText;

                        public static class MissIconImageSystemErrorBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-117461934") ? (String) iSurgeon.surgeon$dispatch("-117461934", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1872238090") ? (String) iSurgeon.surgeon$dispatch("-1872238090", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1149952412")) {
                                    iSurgeon.surgeon$dispatch("-1149952412", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1797404584")) {
                                    iSurgeon.surgeon$dispatch("1797404584", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class MissTxtSystemErrorBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-842463548") ? (String) iSurgeon.surgeon$dispatch("-842463548", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1152416068") ? (String) iSurgeon.surgeon$dispatch("1152416068", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "2066599631") ? (String) iSurgeon.surgeon$dispatch("2066599631", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "2144801330")) {
                                    iSurgeon.surgeon$dispatch("2144801330", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1072402970")) {
                                    iSurgeon.surgeon$dispatch("1072402970", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1825162991")) {
                                    iSurgeon.surgeon$dispatch("1825162991", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class RetryBtnTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2105207360") ? (String) iSurgeon.surgeon$dispatch("-2105207360", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "418945736") ? (String) iSurgeon.surgeon$dispatch("418945736", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-305152685") ? (String) iSurgeon.surgeon$dispatch("-305152685", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1654448822")) {
                                    iSurgeon.surgeon$dispatch("1654448822", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-190340842")) {
                                    iSurgeon.surgeon$dispatch("-190340842", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1315285227")) {
                                    iSurgeon.surgeon$dispatch("1315285227", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SystemBusyTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1005523788") ? (String) iSurgeon.surgeon$dispatch("-1005523788", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "870061396") ? (String) iSurgeon.surgeon$dispatch("870061396", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1197990177") ? (String) iSurgeon.surgeon$dispatch("-1197990177", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1384901186")) {
                                    iSurgeon.surgeon$dispatch("1384901186", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "909342730")) {
                                    iSurgeon.surgeon$dispatch("909342730", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-592873249")) {
                                    iSurgeon.surgeon$dispatch("-592873249", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public MissIconImageSystemErrorBean getMissIconImageSystemError() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1784678497") ? (MissIconImageSystemErrorBean) iSurgeon.surgeon$dispatch("1784678497", new Object[]{this}) : this.missIconImageSystemError;
                        }

                        public MissTxtSystemErrorBean getMissTxtSystemError() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1673591393") ? (MissTxtSystemErrorBean) iSurgeon.surgeon$dispatch("1673591393", new Object[]{this}) : this.missTxtSystemError;
                        }

                        public RetryBtnTextBean getRetryBtnText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1354898849") ? (RetryBtnTextBean) iSurgeon.surgeon$dispatch("1354898849", new Object[]{this}) : this.retryBtnText;
                        }

                        public SystemBusyTextBean getSystemBusyText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-103976223") ? (SystemBusyTextBean) iSurgeon.surgeon$dispatch("-103976223", new Object[]{this}) : this.systemBusyText;
                        }

                        public void setMissIconImageSystemError(MissIconImageSystemErrorBean missIconImageSystemErrorBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "871799007")) {
                                iSurgeon.surgeon$dispatch("871799007", new Object[]{this, missIconImageSystemErrorBean});
                            } else {
                                this.missIconImageSystemError = missIconImageSystemErrorBean;
                            }
                        }

                        public void setMissTxtSystemError(MissTxtSystemErrorBean missTxtSystemErrorBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "2124118267")) {
                                iSurgeon.surgeon$dispatch("2124118267", new Object[]{this, missTxtSystemErrorBean});
                            } else {
                                this.missTxtSystemError = missTxtSystemErrorBean;
                            }
                        }

                        public void setRetryBtnText(RetryBtnTextBean retryBtnTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-833764861")) {
                                iSurgeon.surgeon$dispatch("-833764861", new Object[]{this, retryBtnTextBean});
                            } else {
                                this.retryBtnText = retryBtnTextBean;
                            }
                        }

                        public void setSystemBusyText(SystemBusyTextBean systemBusyTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "2041587483")) {
                                iSurgeon.surgeon$dispatch("2041587483", new Object[]{this, systemBusyTextBean});
                            } else {
                                this.systemBusyText = systemBusyTextBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1113064134") ? (List) iSurgeon.surgeon$dispatch("-1113064134", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "2143402269") ? (PropertiesBeanXXXXXXX) iSurgeon.surgeon$dispatch("2143402269", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1007851808") ? (String) iSurgeon.surgeon$dispatch("1007851808", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1073556328") ? (String) iSurgeon.surgeon$dispatch("1073556328", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "467540178")) {
                            iSurgeon.surgeon$dispatch("467540178", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXXXXX propertiesBeanXXXXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-66383845")) {
                            iSurgeon.surgeon$dispatch("-66383845", new Object[]{this, propertiesBeanXXXXXXX});
                        } else {
                            this.properties = propertiesBeanXXXXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-624964778")) {
                            iSurgeon.surgeon$dispatch("-624964778", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1372248970")) {
                            iSurgeon.surgeon$dispatch("-1372248970", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class FeedbackBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBean properties;
                    private String title;
                    private String type;

                    @SerializedName("x-props")
                    private XpropsBean xprops;

                    public static class PropertiesBean {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private AutoJumpTimeInSecBean autoJumpTimeInSec;
                        private BackgroundImgLoginBean backgroundImgLogin;
                        private BackgroundImgLoginDowngradeBean backgroundImgLoginDowngrade;
                        private BackgroundImgNoLoginBean backgroundImgNoLogin;
                        private BackgroundImgTitleBean backgroundImgTitle;
                        private FeedbackShowMaskBean feedbackShowMask;
                        private IsAutoJumpBean isAutoJump;

                        public static class AutoJumpTimeInSecBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private DependenciesBean dependencies;
                            private String title;
                            private String type;

                            public static class DependenciesBean {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private List<ItemsBean> items;

                                public static class ItemsBean {
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                    private String condition;
                                    private String field;
                                    private String value;

                                    public String getCondition() {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon, "846984064") ? (String) iSurgeon.surgeon$dispatch("846984064", new Object[]{this}) : this.condition;
                                    }

                                    public String getField() {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon, "314023647") ? (String) iSurgeon.surgeon$dispatch("314023647", new Object[]{this}) : this.field;
                                    }

                                    public String getValue() {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        return InstrumentAPI.support(iSurgeon, "1146596822") ? (String) iSurgeon.surgeon$dispatch("1146596822", new Object[]{this}) : this.value;
                                    }

                                    public void setCondition(String str) {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon, "-1478502666")) {
                                            iSurgeon.surgeon$dispatch("-1478502666", new Object[]{this, str});
                                        } else {
                                            this.condition = str;
                                        }
                                    }

                                    public void setField(String str) {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon, "-658801289")) {
                                            iSurgeon.surgeon$dispatch("-658801289", new Object[]{this, str});
                                        } else {
                                            this.field = str;
                                        }
                                    }

                                    public void setValue(String str) {
                                        ISurgeon iSurgeon = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon, "-618836640")) {
                                            iSurgeon.surgeon$dispatch("-618836640", new Object[]{this, str});
                                        } else {
                                            this.value = str;
                                        }
                                    }
                                }

                                public List<ItemsBean> getItems() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1572601984") ? (List) iSurgeon.surgeon$dispatch("-1572601984", new Object[]{this}) : this.items;
                                }

                                public void setItems(List<ItemsBean> list) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "818073572")) {
                                        iSurgeon.surgeon$dispatch("818073572", new Object[]{this, list});
                                    } else {
                                        this.items = list;
                                    }
                                }
                            }

                            public DependenciesBean getDependencies() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-371195007") ? (DependenciesBean) iSurgeon.surgeon$dispatch("-371195007", new Object[]{this}) : this.dependencies;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-772686264") ? (String) iSurgeon.surgeon$dispatch("-772686264", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1016119616") ? (String) iSurgeon.surgeon$dispatch("1016119616", new Object[]{this}) : this.type;
                            }

                            public void setDependencies(DependenciesBean dependenciesBean) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1976352991")) {
                                    iSurgeon.surgeon$dispatch("-1976352991", new Object[]{this, dependenciesBean});
                                } else {
                                    this.dependencies = dependenciesBean;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "12929838")) {
                                    iSurgeon.surgeon$dispatch("12929838", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1142180254")) {
                                    iSurgeon.surgeon$dispatch("1142180254", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class BackgroundImgLoginBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "555807466") ? (String) iSurgeon.surgeon$dispatch("555807466", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1573425058") ? (String) iSurgeon.surgeon$dispatch("-1573425058", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1753437492")) {
                                    iSurgeon.surgeon$dispatch("-1753437492", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1824293312")) {
                                    iSurgeon.surgeon$dispatch("-1824293312", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class BackgroundImgLoginDowngradeBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-322495865") ? (String) iSurgeon.surgeon$dispatch("-322495865", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1047568095") ? (String) iSurgeon.surgeon$dispatch("-1047568095", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1083930319")) {
                                    iSurgeon.surgeon$dispatch("1083930319", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1592370653")) {
                                    iSurgeon.surgeon$dispatch("1592370653", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class BackgroundImgNoLoginBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1688294103") ? (String) iSurgeon.surgeon$dispatch("-1688294103", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "709489215") ? (String) iSurgeon.surgeon$dispatch("709489215", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-745971830") ? (String) iSurgeon.surgeon$dispatch("-745971830", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1693857901")) {
                                    iSurgeon.surgeon$dispatch("1693857901", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "226572415")) {
                                    iSurgeon.surgeon$dispatch("226572415", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "534793620")) {
                                    iSurgeon.surgeon$dispatch("534793620", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class BackgroundImgTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-539121127") ? (String) iSurgeon.surgeon$dispatch("-539121127", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "746559311") ? (String) iSurgeon.surgeon$dispatch("746559311", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1284700314") ? (String) iSurgeon.surgeon$dispatch("1284700314", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1336485507")) {
                                    iSurgeon.surgeon$dispatch("-1336485507", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1375745391")) {
                                    iSurgeon.surgeon$dispatch("1375745391", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-938879356")) {
                                    iSurgeon.surgeon$dispatch("-938879356", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class FeedbackShowMaskBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @SerializedName("enum")
                            private List<EnumBeanX> enumX;
                            private String title;
                            private String type;

                            @SerializedName("x-props")
                            private XpropsBeanXX xprops;

                            public static class EnumBeanX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String label;
                                private String value;

                                public String getLabel() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1107615197") ? (String) iSurgeon.surgeon$dispatch("-1107615197", new Object[]{this}) : this.label;
                                }

                                public String getValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-570747872") ? (String) iSurgeon.surgeon$dispatch("-570747872", new Object[]{this}) : this.value;
                                }

                                public void setLabel(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1779932493")) {
                                        iSurgeon.surgeon$dispatch("-1779932493", new Object[]{this, str});
                                    } else {
                                        this.label = str;
                                    }
                                }

                                public void setValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "1978052694")) {
                                        iSurgeon.surgeon$dispatch("1978052694", new Object[]{this, str});
                                    } else {
                                        this.value = str;
                                    }
                                }
                            }

                            public static class XpropsBeanXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String defaultValue;

                                public String getDefaultValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "2051308378") ? (String) iSurgeon.surgeon$dispatch("2051308378", new Object[]{this}) : this.defaultValue;
                                }

                                public void setDefaultValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-436068668")) {
                                        iSurgeon.surgeon$dispatch("-436068668", new Object[]{this, str});
                                    } else {
                                        this.defaultValue = str;
                                    }
                                }
                            }

                            public List<EnumBeanX> getEnumX() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1200432662") ? (List) iSurgeon.surgeon$dispatch("-1200432662", new Object[]{this}) : this.enumX;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "534608868") ? (String) iSurgeon.surgeon$dispatch("534608868", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1851203548") ? (String) iSurgeon.surgeon$dispatch("-1851203548", new Object[]{this}) : this.type;
                            }

                            public XpropsBeanXX getXprops() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1584599927") ? (XpropsBeanXX) iSurgeon.surgeon$dispatch("-1584599927", new Object[]{this}) : this.xprops;
                            }

                            public void setEnumX(List<EnumBeanX> list) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-529579334")) {
                                    iSurgeon.surgeon$dispatch("-529579334", new Object[]{this, list});
                                } else {
                                    this.enumX = list;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1884373266")) {
                                    iSurgeon.surgeon$dispatch("1884373266", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1845491910")) {
                                    iSurgeon.surgeon$dispatch("-1845491910", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXprops(XpropsBeanXX xpropsBeanXX) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "756242217")) {
                                    iSurgeon.surgeon$dispatch("756242217", new Object[]{this, xpropsBeanXX});
                                } else {
                                    this.xprops = xpropsBeanXX;
                                }
                            }
                        }

                        public static class IsAutoJumpBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @SerializedName("enum")
                            private List<EnumBean> enumX;
                            private String title;
                            private String type;

                            @SerializedName("x-props")
                            private XpropsBeanX xprops;

                            public static class EnumBean {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String label;
                                private String value;

                                public String getLabel() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "2064026448") ? (String) iSurgeon.surgeon$dispatch("2064026448", new Object[]{this}) : this.label;
                                }

                                public String getValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1694073523") ? (String) iSurgeon.surgeon$dispatch("-1694073523", new Object[]{this}) : this.value;
                                }

                                public void setLabel(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "2051677990")) {
                                        iSurgeon.surgeon$dispatch("2051677990", new Object[]{this, str});
                                    } else {
                                        this.label = str;
                                    }
                                }

                                public void setValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "1514695881")) {
                                        iSurgeon.surgeon$dispatch("1514695881", new Object[]{this, str});
                                    } else {
                                        this.value = str;
                                    }
                                }
                            }

                            public static class XpropsBeanX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String defaultValue;

                                public String getDefaultValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "-1805254571") ? (String) iSurgeon.surgeon$dispatch("-1805254571", new Object[]{this}) : this.defaultValue;
                                }

                                public void setDefaultValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "269564201")) {
                                        iSurgeon.surgeon$dispatch("269564201", new Object[]{this, str});
                                    } else {
                                        this.defaultValue = str;
                                    }
                                }
                            }

                            public List<EnumBean> getEnumX() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2119196797") ? (List) iSurgeon.surgeon$dispatch("-2119196797", new Object[]{this}) : this.enumX;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1929429187") ? (String) iSurgeon.surgeon$dispatch("-1929429187", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-268120661") ? (String) iSurgeon.surgeon$dispatch("-268120661", new Object[]{this}) : this.type;
                            }

                            public XpropsBeanX getXprops() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "2101421667") ? (XpropsBeanX) iSurgeon.surgeon$dispatch("2101421667", new Object[]{this}) : this.xprops;
                            }

                            public void setEnumX(List<EnumBean> list) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1053503553")) {
                                    iSurgeon.surgeon$dispatch("1053503553", new Object[]{this, list});
                                } else {
                                    this.enumX = list;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1486362407")) {
                                    iSurgeon.surgeon$dispatch("-1486362407", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-14562669")) {
                                    iSurgeon.surgeon$dispatch("-14562669", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXprops(XpropsBeanX xpropsBeanX) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1942093489")) {
                                    iSurgeon.surgeon$dispatch("-1942093489", new Object[]{this, xpropsBeanX});
                                } else {
                                    this.xprops = xpropsBeanX;
                                }
                            }
                        }

                        public AutoJumpTimeInSecBean getAutoJumpTimeInSec() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "770448739") ? (AutoJumpTimeInSecBean) iSurgeon.surgeon$dispatch("770448739", new Object[]{this}) : this.autoJumpTimeInSec;
                        }

                        public BackgroundImgLoginBean getBackgroundImgLogin() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1795239135") ? (BackgroundImgLoginBean) iSurgeon.surgeon$dispatch("-1795239135", new Object[]{this}) : this.backgroundImgLogin;
                        }

                        public BackgroundImgLoginDowngradeBean getBackgroundImgLoginDowngrade() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-22439003") ? (BackgroundImgLoginDowngradeBean) iSurgeon.surgeon$dispatch("-22439003", new Object[]{this}) : this.backgroundImgLoginDowngrade;
                        }

                        public BackgroundImgNoLoginBean getBackgroundImgNoLogin() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "797561409") ? (BackgroundImgNoLoginBean) iSurgeon.surgeon$dispatch("797561409", new Object[]{this}) : this.backgroundImgNoLogin;
                        }

                        public BackgroundImgTitleBean getBackgroundImgTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-980391743") ? (BackgroundImgTitleBean) iSurgeon.surgeon$dispatch("-980391743", new Object[]{this}) : this.backgroundImgTitle;
                        }

                        public FeedbackShowMaskBean getFeedbackShowMask() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1943390175") ? (FeedbackShowMaskBean) iSurgeon.surgeon$dispatch("-1943390175", new Object[]{this}) : this.feedbackShowMask;
                        }

                        public IsAutoJumpBean getIsAutoJump() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "912329793") ? (IsAutoJumpBean) iSurgeon.surgeon$dispatch("912329793", new Object[]{this}) : this.isAutoJump;
                        }

                        public void setAutoJumpTimeInSec(AutoJumpTimeInSecBean autoJumpTimeInSecBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1906201937")) {
                                iSurgeon.surgeon$dispatch("-1906201937", new Object[]{this, autoJumpTimeInSecBean});
                            } else {
                                this.autoJumpTimeInSec = autoJumpTimeInSecBean;
                            }
                        }

                        public void setBackgroundImgLogin(BackgroundImgLoginBean backgroundImgLoginBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "375469359")) {
                                iSurgeon.surgeon$dispatch("375469359", new Object[]{this, backgroundImgLoginBean});
                            } else {
                                this.backgroundImgLogin = backgroundImgLoginBean;
                            }
                        }

                        public void setBackgroundImgLoginDowngrade(BackgroundImgLoginDowngradeBean backgroundImgLoginDowngradeBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "367442511")) {
                                iSurgeon.surgeon$dispatch("367442511", new Object[]{this, backgroundImgLoginDowngradeBean});
                            } else {
                                this.backgroundImgLoginDowngrade = backgroundImgLoginDowngradeBean;
                            }
                        }

                        public void setBackgroundImgNoLogin(BackgroundImgNoLoginBean backgroundImgNoLoginBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "461902385")) {
                                iSurgeon.surgeon$dispatch("461902385", new Object[]{this, backgroundImgNoLoginBean});
                            } else {
                                this.backgroundImgNoLogin = backgroundImgNoLoginBean;
                            }
                        }

                        public void setBackgroundImgTitle(BackgroundImgTitleBean backgroundImgTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1700708881")) {
                                iSurgeon.surgeon$dispatch("1700708881", new Object[]{this, backgroundImgTitleBean});
                            } else {
                                this.backgroundImgTitle = backgroundImgTitleBean;
                            }
                        }

                        public void setFeedbackShowMask(FeedbackShowMaskBean feedbackShowMaskBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-192112197")) {
                                iSurgeon.surgeon$dispatch("-192112197", new Object[]{this, feedbackShowMaskBean});
                            } else {
                                this.feedbackShowMask = feedbackShowMaskBean;
                            }
                        }

                        public void setIsAutoJump(IsAutoJumpBean isAutoJumpBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-778357303")) {
                                iSurgeon.surgeon$dispatch("-778357303", new Object[]{this, isAutoJumpBean});
                            } else {
                                this.isAutoJump = isAutoJumpBean;
                            }
                        }
                    }

                    public static class XpropsBean {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private String previewUrl;

                        public String getPreviewUrl() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-2004477482") ? (String) iSurgeon.surgeon$dispatch("-2004477482", new Object[]{this}) : this.previewUrl;
                        }

                        public void setPreviewUrl(String str) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "175824072")) {
                                iSurgeon.surgeon$dispatch("175824072", new Object[]{this, str});
                            } else {
                                this.previewUrl = str;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1322880369") ? (List) iSurgeon.surgeon$dispatch("1322880369", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBean getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-454918115") ? (PropertiesBean) iSurgeon.surgeon$dispatch("-454918115", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-787279927") ? (String) iSurgeon.surgeon$dispatch("-787279927", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-785466465") ? (String) iSurgeon.surgeon$dispatch("-785466465", new Object[]{this}) : this.type;
                    }

                    public XpropsBean getXprops() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1412341869") ? (XpropsBean) iSurgeon.surgeon$dispatch("-1412341869", new Object[]{this}) : this.xprops;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1327591557")) {
                            iSurgeon.surgeon$dispatch("-1327591557", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBean propertiesBean) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1178090327")) {
                            iSurgeon.surgeon$dispatch("-1178090327", new Object[]{this, propertiesBean});
                        } else {
                            this.properties = propertiesBean;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-439473715")) {
                            iSurgeon.surgeon$dispatch("-439473715", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1127586591")) {
                            iSurgeon.surgeon$dispatch("1127586591", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }

                    public void setXprops(XpropsBean xpropsBean) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "534747401")) {
                            iSurgeon.surgeon$dispatch("534747401", new Object[]{this, xpropsBean});
                        } else {
                            this.xprops = xpropsBean;
                        }
                    }
                }

                public static class GeneralBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private FeedbackPopBgImageBean feedbackPopBgImage;
                        private FeedbackPopButtonImageBean feedbackPopButtonImage;
                        private FeedbackPopButtonTextColorBean feedbackPopButtonTextColor;
                        private FeedbackPopMessageColorBean feedbackPopMessageColor;
                        private GuidePlaceOrderWhenShakeLimitBean guidePlaceOrderWhenShakeLimit;

                        public static class FeedbackPopBgImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-368450263") ? (String) iSurgeon.surgeon$dispatch("-368450263", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1029159487") ? (String) iSurgeon.surgeon$dispatch("1029159487", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-340656019")) {
                                    iSurgeon.surgeon$dispatch("-340656019", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1546416255")) {
                                    iSurgeon.surgeon$dispatch("1546416255", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class FeedbackPopButtonImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "917794588") ? (String) iSurgeon.surgeon$dispatch("917794588", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "655009260") ? (String) iSurgeon.surgeon$dispatch("655009260", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "878228698")) {
                                    iSurgeon.surgeon$dispatch("878228698", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1462306190")) {
                                    iSurgeon.surgeon$dispatch("-1462306190", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class FeedbackPopButtonTextColorBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1301333065") ? (String) iSurgeon.surgeon$dispatch("-1301333065", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "583424497") ? (String) iSurgeon.surgeon$dispatch("583424497", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-386811460") ? (String) iSurgeon.surgeon$dispatch("-386811460", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "804748191")) {
                                    iSurgeon.surgeon$dispatch("804748191", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "613533453")) {
                                    iSurgeon.surgeon$dispatch("613533453", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1216136798")) {
                                    iSurgeon.surgeon$dispatch("-1216136798", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class FeedbackPopMessageColorBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-325550075") ? (String) iSurgeon.surgeon$dispatch("-325550075", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-77835293") ? (String) iSurgeon.surgeon$dispatch("-77835293", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "789378606") ? (String) iSurgeon.surgeon$dispatch("789378606", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "989249809")) {
                                    iSurgeon.surgeon$dispatch("989249809", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1589316443")) {
                                    iSurgeon.surgeon$dispatch("1589316443", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "886016880")) {
                                    iSurgeon.surgeon$dispatch("886016880", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class GuidePlaceOrderWhenShakeLimitBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @SerializedName("enum")
                            private List<EnumBeanXX> enumX;
                            private String title;
                            private String type;

                            @SerializedName("x-props")
                            private XpropsBeanXXX xprops;

                            public static class EnumBeanXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String label;
                                private String value;

                                public String getLabel() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "1553063966") ? (String) iSurgeon.surgeon$dispatch("1553063966", new Object[]{this}) : this.label;
                                }

                                public String getValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "2089931291") ? (String) iSurgeon.surgeon$dispatch("2089931291", new Object[]{this}) : this.value;
                                }

                                public void setLabel(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-903257064")) {
                                        iSurgeon.surgeon$dispatch("-903257064", new Object[]{this, str});
                                    } else {
                                        this.label = str;
                                    }
                                }

                                public void setValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-1440239173")) {
                                        iSurgeon.surgeon$dispatch("-1440239173", new Object[]{this, str});
                                    } else {
                                        this.value = str;
                                    }
                                }
                            }

                            public static class XpropsBeanXXX {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                private String defaultValue;

                                public String getDefaultValue() {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    return InstrumentAPI.support(iSurgeon, "1956784611") ? (String) iSurgeon.surgeon$dispatch("1956784611", new Object[]{this}) : this.defaultValue;
                                }

                                public void setDefaultValue(String str) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "928661851")) {
                                        iSurgeon.surgeon$dispatch("928661851", new Object[]{this, str});
                                    } else {
                                        this.defaultValue = str;
                                    }
                                }
                            }

                            public List<EnumBeanXX> getEnumX() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "681992565") ? (List) iSurgeon.surgeon$dispatch("681992565", new Object[]{this}) : this.enumX;
                            }

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1364020399") ? (String) iSurgeon.surgeon$dispatch("1364020399", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "669403641") ? (String) iSurgeon.surgeon$dispatch("669403641", new Object[]{this}) : this.type;
                            }

                            public XpropsBeanXXX getXprops() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1885840989") ? (XpropsBeanXXX) iSurgeon.surgeon$dispatch("1885840989", new Object[]{this}) : this.xprops;
                            }

                            public void setEnumX(List<EnumBeanXX> list) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1991027855")) {
                                    iSurgeon.surgeon$dispatch("1991027855", new Object[]{this, list});
                                } else {
                                    this.enumX = list;
                                }
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1826326951")) {
                                    iSurgeon.surgeon$dispatch("1826326951", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1016080379")) {
                                    iSurgeon.surgeon$dispatch("-1016080379", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXprops(XpropsBeanXXX xpropsBeanXXX) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "445715271")) {
                                    iSurgeon.surgeon$dispatch("445715271", new Object[]{this, xpropsBeanXXX});
                                } else {
                                    this.xprops = xpropsBeanXXX;
                                }
                            }
                        }

                        public FeedbackPopBgImageBean getFeedbackPopBgImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-945692095") ? (FeedbackPopBgImageBean) iSurgeon.surgeon$dispatch("-945692095", new Object[]{this}) : this.feedbackPopBgImage;
                        }

                        public FeedbackPopButtonImageBean getFeedbackPopButtonImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "2142340833") ? (FeedbackPopButtonImageBean) iSurgeon.surgeon$dispatch("2142340833", new Object[]{this}) : this.feedbackPopButtonImage;
                        }

                        public FeedbackPopButtonTextColorBean getFeedbackPopButtonTextColor() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-223903871") ? (FeedbackPopButtonTextColorBean) iSurgeon.surgeon$dispatch("-223903871", new Object[]{this}) : this.feedbackPopButtonTextColor;
                        }

                        public FeedbackPopMessageColorBean getFeedbackPopMessageColor() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1067437015") ? (FeedbackPopMessageColorBean) iSurgeon.surgeon$dispatch("-1067437015", new Object[]{this}) : this.feedbackPopMessageColor;
                        }

                        public GuidePlaceOrderWhenShakeLimitBean getGuidePlaceOrderWhenShakeLimit() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "197561301") ? (GuidePlaceOrderWhenShakeLimitBean) iSurgeon.surgeon$dispatch("197561301", new Object[]{this}) : this.guidePlaceOrderWhenShakeLimit;
                        }

                        public void setFeedbackPopBgImage(FeedbackPopBgImageBean feedbackPopBgImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-75893647")) {
                                iSurgeon.surgeon$dispatch("-75893647", new Object[]{this, feedbackPopBgImageBean});
                            } else {
                                this.feedbackPopBgImage = feedbackPopBgImageBean;
                            }
                        }

                        public void setFeedbackPopButtonImage(FeedbackPopButtonImageBean feedbackPopButtonImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1330705611")) {
                                iSurgeon.surgeon$dispatch("1330705611", new Object[]{this, feedbackPopButtonImageBean});
                            } else {
                                this.feedbackPopButtonImage = feedbackPopButtonImageBean;
                            }
                        }

                        public void setFeedbackPopButtonTextColor(FeedbackPopButtonTextColorBean feedbackPopButtonTextColorBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1797809963")) {
                                iSurgeon.surgeon$dispatch("-1797809963", new Object[]{this, feedbackPopButtonTextColorBean});
                            } else {
                                this.feedbackPopButtonTextColor = feedbackPopButtonTextColorBean;
                            }
                        }

                        public void setFeedbackPopMessageColor(FeedbackPopMessageColorBean feedbackPopMessageColorBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "328935567")) {
                                iSurgeon.surgeon$dispatch("328935567", new Object[]{this, feedbackPopMessageColorBean});
                            } else {
                                this.feedbackPopMessageColor = feedbackPopMessageColorBean;
                            }
                        }

                        public void setGuidePlaceOrderWhenShakeLimit(GuidePlaceOrderWhenShakeLimitBean guidePlaceOrderWhenShakeLimitBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "966819599")) {
                                iSurgeon.surgeon$dispatch("966819599", new Object[]{this, guidePlaceOrderWhenShakeLimitBean});
                            } else {
                                this.guidePlaceOrderWhenShakeLimit = guidePlaceOrderWhenShakeLimitBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1227934502") ? (List) iSurgeon.surgeon$dispatch("-1227934502", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1189041757") ? (PropertiesBeanX) iSurgeon.surgeon$dispatch("1189041757", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1741837696") ? (String) iSurgeon.surgeon$dispatch("1741837696", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "958685960") ? (String) iSurgeon.surgeon$dispatch("958685960", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1201526066")) {
                            iSurgeon.surgeon$dispatch("1201526066", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanX propertiesBeanX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1681602277")) {
                            iSurgeon.surgeon$dispatch("-1681602277", new Object[]{this, propertiesBeanX});
                        } else {
                            this.properties = propertiesBeanX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "653761270")) {
                            iSurgeon.surgeon$dispatch("653761270", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-638263082")) {
                            iSurgeon.surgeon$dispatch("-638263082", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class GuideBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXXXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXXXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private ShakeGuidePopIconImageBean shakeGuidePopIconImage;
                        private ShakeGuideTitleBean shakeGuideTitle;

                        public static class ShakeGuidePopIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "658046408") ? (String) iSurgeon.surgeon$dispatch("658046408", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1985769024") ? (String) iSurgeon.surgeon$dispatch("-1985769024", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1415969710")) {
                                    iSurgeon.surgeon$dispatch("1415969710", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1722054370")) {
                                    iSurgeon.surgeon$dispatch("-1722054370", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class ShakeGuideTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1838252637") ? (String) iSurgeon.surgeon$dispatch("1838252637", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "546154123") ? (String) iSurgeon.surgeon$dispatch("546154123", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1636805334") ? (String) iSurgeon.surgeon$dispatch("1636805334", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-652342855")) {
                                    iSurgeon.surgeon$dispatch("-652342855", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-541848141")) {
                                    iSurgeon.surgeon$dispatch("-541848141", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1386441672")) {
                                    iSurgeon.surgeon$dispatch("1386441672", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public ShakeGuidePopIconImageBean getShakeGuidePopIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-949461695") ? (ShakeGuidePopIconImageBean) iSurgeon.surgeon$dispatch("-949461695", new Object[]{this}) : this.shakeGuidePopIconImage;
                        }

                        public ShakeGuideTitleBean getShakeGuideTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "2023651295") ? (ShakeGuideTitleBean) iSurgeon.surgeon$dispatch("2023651295", new Object[]{this}) : this.shakeGuideTitle;
                        }

                        public void setShakeGuidePopIconImage(ShakeGuidePopIconImageBean shakeGuidePopIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1134687081")) {
                                iSurgeon.surgeon$dispatch("1134687081", new Object[]{this, shakeGuidePopIconImageBean});
                            } else {
                                this.shakeGuidePopIconImage = shakeGuidePopIconImageBean;
                            }
                        }

                        public void setShakeGuideTitle(ShakeGuideTitleBean shakeGuideTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "771507971")) {
                                iSurgeon.surgeon$dispatch("771507971", new Object[]{this, shakeGuideTitleBean});
                            } else {
                                this.shakeGuideTitle = shakeGuideTitleBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "522093254") ? (List) iSurgeon.surgeon$dispatch("522093254", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXXXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1770650687") ? (PropertiesBeanXXXXXXXX) iSurgeon.surgeon$dispatch("-1770650687", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "158123284") ? (String) iSurgeon.surgeon$dispatch("158123284", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1586253580") ? (String) iSurgeon.surgeon$dispatch("-1586253580", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-382188346")) {
                            iSurgeon.surgeon$dispatch("-382188346", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXXXXXX propertiesBeanXXXXXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "448632165")) {
                            iSurgeon.surgeon$dispatch("448632165", new Object[]{this, propertiesBeanXXXXXXXX});
                        } else {
                            this.properties = propertiesBeanXXXXXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1196745246")) {
                            iSurgeon.surgeon$dispatch("-1196745246", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "2072989802")) {
                            iSurgeon.surgeon$dispatch("2072989802", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class HelpBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private HelpPopIconImageBean helpPopIconImage;
                        private HelpedTitleBean helpedTitle;
                        private NewUserHelpedTitleBean newUserHelpedTitle;

                        public static class HelpPopIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1596904860") ? (String) iSurgeon.surgeon$dispatch("-1596904860", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1682268580") ? (String) iSurgeon.surgeon$dispatch("1682268580", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "231957138")) {
                                    iSurgeon.surgeon$dispatch("231957138", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "317961658")) {
                                    iSurgeon.surgeon$dispatch("317961658", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class HelpedTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1140990210") ? (String) iSurgeon.surgeon$dispatch("1140990210", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-169074874") ? (String) iSurgeon.surgeon$dispatch("-169074874", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-933139631") ? (String) iSurgeon.surgeon$dispatch("-933139631", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-792641612")) {
                                    iSurgeon.surgeon$dispatch("-792641612", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1239110568")) {
                                    iSurgeon.surgeon$dispatch("-1239110568", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-972440915")) {
                                    iSurgeon.surgeon$dispatch("-972440915", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class NewUserHelpedTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1621463105") ? (String) iSurgeon.surgeon$dispatch("-1621463105", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "18908393") ? (String) iSurgeon.surgeon$dispatch("18908393", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "546163380") ? (String) iSurgeon.surgeon$dispatch("546163380", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-529348457")) {
                                    iSurgeon.surgeon$dispatch("-529348457", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "293403413")) {
                                    iSurgeon.surgeon$dispatch("293403413", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1936279466")) {
                                    iSurgeon.surgeon$dispatch("1936279466", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public HelpPopIconImageBean getHelpPopIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-89410271") ? (HelpPopIconImageBean) iSurgeon.surgeon$dispatch("-89410271", new Object[]{this}) : this.helpPopIconImage;
                        }

                        public HelpedTitleBean getHelpedTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "152612143") ? (HelpedTitleBean) iSurgeon.surgeon$dispatch("152612143", new Object[]{this}) : this.helpedTitle;
                        }

                        public NewUserHelpedTitleBean getNewUserHelpedTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "234317505") ? (NewUserHelpedTitleBean) iSurgeon.surgeon$dispatch("234317505", new Object[]{this}) : this.newUserHelpedTitle;
                        }

                        public void setHelpPopIconImage(HelpPopIconImageBean helpPopIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-362584837")) {
                                iSurgeon.surgeon$dispatch("-362584837", new Object[]{this, helpPopIconImageBean});
                            } else {
                                this.helpPopIconImage = helpPopIconImageBean;
                            }
                        }

                        public void setHelpedTitle(HelpedTitleBean helpedTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "119900719")) {
                                iSurgeon.surgeon$dispatch("119900719", new Object[]{this, helpedTitleBean});
                            } else {
                                this.helpedTitle = helpedTitleBean;
                            }
                        }

                        public void setNewUserHelpedTitle(NewUserHelpedTitleBean newUserHelpedTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-186660667")) {
                                iSurgeon.surgeon$dispatch("-186660667", new Object[]{this, newUserHelpedTitleBean});
                            } else {
                                this.newUserHelpedTitle = newUserHelpedTitleBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1540934091") ? (List) iSurgeon.surgeon$dispatch("-1540934091", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-2133988843") ? (PropertiesBeanXX) iSurgeon.surgeon$dispatch("-2133988843", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "628785029") ? (String) iSurgeon.surgeon$dispatch("628785029", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "645686371") ? (String) iSurgeon.surgeon$dispatch("645686371", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "88473399")) {
                            iSurgeon.surgeon$dispatch("88473399", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXX propertiesBeanXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-944864919")) {
                            iSurgeon.surgeon$dispatch("-944864919", new Object[]{this, propertiesBeanXX});
                        } else {
                            this.properties = propertiesBeanXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "508866961")) {
                            iSurgeon.surgeon$dispatch("508866961", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1751315749")) {
                            iSurgeon.surgeon$dispatch("-1751315749", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class MissBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXXXXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXXXXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private MissIconImageBean missIconImage;
                        private MissTxtBean missTxt;
                        private MissTxtAfterCloseHasChanceBean missTxtAfterCloseHasChance;

                        public static class MissIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1162651075") ? (String) iSurgeon.surgeon$dispatch("1162651075", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1355644517") ? (String) iSurgeon.surgeon$dispatch("1355644517", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-121154797")) {
                                    iSurgeon.surgeon$dispatch("-121154797", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1217449703")) {
                                    iSurgeon.surgeon$dispatch("-1217449703", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class MissTxtAfterCloseHasChanceBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1444869347") ? (String) iSurgeon.surgeon$dispatch("-1444869347", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1271530955") ? (String) iSurgeon.surgeon$dispatch("1271530955", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-648570346") ? (String) iSurgeon.surgeon$dispatch("-648570346", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "650090745")) {
                                    iSurgeon.surgeon$dispatch("650090745", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "469997171")) {
                                    iSurgeon.surgeon$dispatch("469997171", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-740727672")) {
                                    iSurgeon.surgeon$dispatch("-740727672", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class MissTxtBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-907307375") ? (String) iSurgeon.surgeon$dispatch("-907307375", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "457587671") ? (String) iSurgeon.surgeon$dispatch("457587671", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "656283426") ? (String) iSurgeon.surgeon$dispatch("656283426", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "134642693")) {
                                    iSurgeon.surgeon$dispatch("134642693", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1007559143")) {
                                    iSurgeon.surgeon$dispatch("1007559143", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1055033596")) {
                                    iSurgeon.surgeon$dispatch("1055033596", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public MissIconImageBean getMissIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1724813921") ? (MissIconImageBean) iSurgeon.surgeon$dispatch("-1724813921", new Object[]{this}) : this.missIconImage;
                        }

                        public MissTxtBean getMissTxt() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1175659359") ? (MissTxtBean) iSurgeon.surgeon$dispatch("1175659359", new Object[]{this}) : this.missTxt;
                        }

                        public MissTxtAfterCloseHasChanceBean getMissTxtAfterCloseHasChance() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1431123945") ? (MissTxtAfterCloseHasChanceBean) iSurgeon.surgeon$dispatch("-1431123945", new Object[]{this}) : this.missTxtAfterCloseHasChance;
                        }

                        public void setMissIconImage(MissIconImageBean missIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-371633289")) {
                                iSurgeon.surgeon$dispatch("-371633289", new Object[]{this, missIconImageBean});
                            } else {
                                this.missIconImage = missIconImageBean;
                            }
                        }

                        public void setMissTxt(MissTxtBean missTxtBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "360126107")) {
                                iSurgeon.surgeon$dispatch("360126107", new Object[]{this, missTxtBean});
                            } else {
                                this.missTxt = missTxtBean;
                            }
                        }

                        public void setMissTxtAfterCloseHasChance(MissTxtAfterCloseHasChanceBean missTxtAfterCloseHasChanceBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-884570935")) {
                                iSurgeon.surgeon$dispatch("-884570935", new Object[]{this, missTxtAfterCloseHasChanceBean});
                            } else {
                                this.missTxtAfterCloseHasChance = missTxtAfterCloseHasChanceBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1589101530") ? (List) iSurgeon.surgeon$dispatch("1589101530", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXXXXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "707958099") ? (PropertiesBeanXXXXXXXXX) iSurgeon.surgeon$dispatch("707958099", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1124358528") ? (String) iSurgeon.surgeon$dispatch("-1124358528", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-519245304") ? (String) iSurgeon.surgeon$dispatch("-519245304", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1664670158")) {
                            iSurgeon.surgeon$dispatch("-1664670158", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXXXXXXX propertiesBeanXXXXXXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-9647665")) {
                            iSurgeon.surgeon$dispatch("-9647665", new Object[]{this, propertiesBeanXXXXXXXXX});
                        } else {
                            this.properties = propertiesBeanXXXXXXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1995991542")) {
                            iSurgeon.surgeon$dispatch("1995991542", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "790507990")) {
                            iSurgeon.surgeon$dispatch("790507990", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class OrderGuideBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private OrderGuideButtonUrlBean orderGuideButtonUrl;
                        private OrderGuidePopButtonTextBean orderGuidePopButtonText;
                        private OrderGuidePopButtonTextAfterCloseNoChanceBean orderGuidePopButtonTextAfterCloseNoChance;
                        private OrderGuidePopButtonTextAfterMissingBean orderGuidePopButtonTextAfterMissing;
                        private OrderGuidePopIconImageBean orderGuidePopIconImage;
                        private OrderGuidePopTitleBean orderGuidePopTitle;
                        private OrderGuidePopTitleAfterCloseNoChanceBean orderGuidePopTitleAfterCloseNoChance;
                        private OrderGuidePopTitleAfterMissingBean orderGuidePopTitleAfterMissing;

                        public static class OrderGuideButtonUrlBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "2052078718") ? (String) iSurgeon.surgeon$dispatch("2052078718", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1137590") ? (String) iSurgeon.surgeon$dispatch("-1137590", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1681298360")) {
                                    iSurgeon.surgeon$dispatch("1681298360", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-328022060")) {
                                    iSurgeon.surgeon$dispatch("-328022060", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class OrderGuidePopButtonTextAfterCloseNoChanceBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1624748322") ? (String) iSurgeon.surgeon$dispatch("1624748322", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-569111770") ? (String) iSurgeon.surgeon$dispatch("-569111770", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1495330609") ? (String) iSurgeon.surgeon$dispatch("1495330609", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1318957972")) {
                                    iSurgeon.surgeon$dispatch("1318957972", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-755352456")) {
                                    iSurgeon.surgeon$dispatch("-755352456", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1295692493")) {
                                    iSurgeon.surgeon$dispatch("1295692493", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class OrderGuidePopButtonTextAfterMissingBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1251826917") ? (String) iSurgeon.surgeon$dispatch("-1251826917", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "30832141") ? (String) iSurgeon.surgeon$dispatch("30832141", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "866865368") ? (String) iSurgeon.surgeon$dispatch("866865368", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1955528517")) {
                                    iSurgeon.surgeon$dispatch("-1955528517", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "663039601")) {
                                    iSurgeon.surgeon$dispatch("663039601", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1006860794")) {
                                    iSurgeon.surgeon$dispatch("-1006860794", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class OrderGuidePopButtonTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-787043823") ? (String) iSurgeon.surgeon$dispatch("-787043823", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1062553513") ? (String) iSurgeon.surgeon$dispatch("-1062553513", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "693318562") ? (String) iSurgeon.surgeon$dispatch("693318562", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-432154491")) {
                                    iSurgeon.surgeon$dispatch("-432154491", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1127822695")) {
                                    iSurgeon.surgeon$dispatch("1127822695", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-2091844484")) {
                                    iSurgeon.surgeon$dispatch("-2091844484", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class OrderGuidePopIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1583837164") ? (String) iSurgeon.surgeon$dispatch("1583837164", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "260852508") ? (String) iSurgeon.surgeon$dispatch("260852508", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "50712074")) {
                                    iSurgeon.surgeon$dispatch("50712074", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-796263614")) {
                                    iSurgeon.surgeon$dispatch("-796263614", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class OrderGuidePopTitleAfterCloseNoChanceBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1241765683") ? (String) iSurgeon.surgeon$dispatch("1241765683", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1219649269") ? (String) iSurgeon.surgeon$dispatch("1219649269", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1084156864") ? (String) iSurgeon.surgeon$dispatch("1084156864", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1963569245")) {
                                    iSurgeon.surgeon$dispatch("-1963569245", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1138335095")) {
                                    iSurgeon.surgeon$dispatch("-1138335095", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1434208286")) {
                                    iSurgeon.surgeon$dispatch("1434208286", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class OrderGuidePopTitleAfterMissingBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-471537172") ? (String) iSurgeon.surgeon$dispatch("-471537172", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2022207204") ? (String) iSurgeon.surgeon$dispatch("-2022207204", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1639340889") ? (String) iSurgeon.surgeon$dispatch("-1639340889", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "758617098")) {
                                    iSurgeon.surgeon$dispatch("758617098", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1443329346")) {
                                    iSurgeon.surgeon$dispatch("1443329346", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1389843433")) {
                                    iSurgeon.surgeon$dispatch("-1389843433", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class OrderGuidePopTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2009603486") ? (String) iSurgeon.surgeon$dispatch("-2009603486", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1656180250") ? (String) iSurgeon.surgeon$dispatch("-1656180250", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-663910927") ? (String) iSurgeon.surgeon$dispatch("-663910927", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "323201620")) {
                                    iSurgeon.surgeon$dispatch("323201620", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-94736968")) {
                                    iSurgeon.surgeon$dispatch("-94736968", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1216285683")) {
                                    iSurgeon.surgeon$dispatch("-1216285683", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public OrderGuideButtonUrlBean getOrderGuideButtonUrl() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-422809729") ? (OrderGuideButtonUrlBean) iSurgeon.surgeon$dispatch("-422809729", new Object[]{this}) : this.orderGuideButtonUrl;
                        }

                        public OrderGuidePopButtonTextBean getOrderGuidePopButtonText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-305009505") ? (OrderGuidePopButtonTextBean) iSurgeon.surgeon$dispatch("-305009505", new Object[]{this}) : this.orderGuidePopButtonText;
                        }

                        public OrderGuidePopButtonTextAfterCloseNoChanceBean getOrderGuidePopButtonTextAfterCloseNoChance() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1634949567") ? (OrderGuidePopButtonTextAfterCloseNoChanceBean) iSurgeon.surgeon$dispatch("1634949567", new Object[]{this}) : this.orderGuidePopButtonTextAfterCloseNoChance;
                        }

                        public OrderGuidePopButtonTextAfterMissingBean getOrderGuidePopButtonTextAfterMissing() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1635215711") ? (OrderGuidePopButtonTextAfterMissingBean) iSurgeon.surgeon$dispatch("1635215711", new Object[]{this}) : this.orderGuidePopButtonTextAfterMissing;
                        }

                        public OrderGuidePopIconImageBean getOrderGuidePopIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1293610503") ? (OrderGuidePopIconImageBean) iSurgeon.surgeon$dispatch("-1293610503", new Object[]{this}) : this.orderGuidePopIconImage;
                        }

                        public OrderGuidePopTitleBean getOrderGuidePopTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "924925453") ? (OrderGuidePopTitleBean) iSurgeon.surgeon$dispatch("924925453", new Object[]{this}) : this.orderGuidePopTitle;
                        }

                        public OrderGuidePopTitleAfterCloseNoChanceBean getOrderGuidePopTitleAfterCloseNoChance() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1505573035") ? (OrderGuidePopTitleAfterCloseNoChanceBean) iSurgeon.surgeon$dispatch("1505573035", new Object[]{this}) : this.orderGuidePopTitleAfterCloseNoChance;
                        }

                        public OrderGuidePopTitleAfterMissingBean getOrderGuidePopTitleAfterMissing() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "135701241") ? (OrderGuidePopTitleAfterMissingBean) iSurgeon.surgeon$dispatch("135701241", new Object[]{this}) : this.orderGuidePopTitleAfterMissing;
                        }

                        public void setOrderGuideButtonUrl(OrderGuideButtonUrlBean orderGuideButtonUrlBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1189620607")) {
                                iSurgeon.surgeon$dispatch("-1189620607", new Object[]{this, orderGuideButtonUrlBean});
                            } else {
                                this.orderGuideButtonUrl = orderGuideButtonUrlBean;
                            }
                        }

                        public void setOrderGuidePopButtonText(OrderGuidePopButtonTextBean orderGuidePopButtonTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-688602853")) {
                                iSurgeon.surgeon$dispatch("-688602853", new Object[]{this, orderGuidePopButtonTextBean});
                            } else {
                                this.orderGuidePopButtonText = orderGuidePopButtonTextBean;
                            }
                        }

                        public void setOrderGuidePopButtonTextAfterCloseNoChance(OrderGuidePopButtonTextAfterCloseNoChanceBean orderGuidePopButtonTextAfterCloseNoChanceBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1207653561")) {
                                iSurgeon.surgeon$dispatch("1207653561", new Object[]{this, orderGuidePopButtonTextAfterCloseNoChanceBean});
                            } else {
                                this.orderGuidePopButtonTextAfterCloseNoChance = orderGuidePopButtonTextAfterCloseNoChanceBean;
                            }
                        }

                        public void setOrderGuidePopButtonTextAfterMissing(OrderGuidePopButtonTextAfterMissingBean orderGuidePopButtonTextAfterMissingBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1219895289")) {
                                iSurgeon.surgeon$dispatch("-1219895289", new Object[]{this, orderGuidePopButtonTextAfterMissingBean});
                            } else {
                                this.orderGuidePopButtonTextAfterMissing = orderGuidePopButtonTextAfterMissingBean;
                            }
                        }

                        public void setOrderGuidePopIconImage(OrderGuidePopIconImageBean orderGuidePopIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-989157591")) {
                                iSurgeon.surgeon$dispatch("-989157591", new Object[]{this, orderGuidePopIconImageBean});
                            } else {
                                this.orderGuidePopIconImage = orderGuidePopIconImageBean;
                            }
                        }

                        public void setOrderGuidePopTitle(OrderGuidePopTitleBean orderGuidePopTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "2103961833")) {
                                iSurgeon.surgeon$dispatch("2103961833", new Object[]{this, orderGuidePopTitleBean});
                            } else {
                                this.orderGuidePopTitle = orderGuidePopTitleBean;
                            }
                        }

                        public void setOrderGuidePopTitleAfterCloseNoChance(OrderGuidePopTitleAfterCloseNoChanceBean orderGuidePopTitleAfterCloseNoChanceBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "2103867337")) {
                                iSurgeon.surgeon$dispatch("2103867337", new Object[]{this, orderGuidePopTitleAfterCloseNoChanceBean});
                            } else {
                                this.orderGuidePopTitleAfterCloseNoChance = orderGuidePopTitleAfterCloseNoChanceBean;
                            }
                        }

                        public void setOrderGuidePopTitleAfterMissing(OrderGuidePopTitleAfterMissingBean orderGuidePopTitleAfterMissingBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1754117335")) {
                                iSurgeon.surgeon$dispatch("-1754117335", new Object[]{this, orderGuidePopTitleAfterMissingBean});
                            } else {
                                this.orderGuidePopTitleAfterMissing = orderGuidePopTitleAfterMissingBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "2082156360") ? (List) iSurgeon.surgeon$dispatch("2082156360", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1463244561") ? (PropertiesBeanXXXXX) iSurgeon.surgeon$dispatch("-1463244561", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1275439314") ? (String) iSurgeon.surgeon$dispatch("1275439314", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-26190474") ? (String) iSurgeon.surgeon$dispatch("-26190474", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "735127684")) {
                            iSurgeon.surgeon$dispatch("735127684", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXXX propertiesBeanXXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1824603919")) {
                            iSurgeon.surgeon$dispatch("1824603919", new Object[]{this, propertiesBeanXXXXX});
                        } else {
                            this.properties = propertiesBeanXXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-919686684")) {
                            iSurgeon.surgeon$dispatch("-919686684", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1104661464")) {
                            iSurgeon.surgeon$dispatch("-1104661464", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class ShareBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private ShareBizTypeBean shareBizType;
                        private ShareContentBean shareContent;
                        private ShareFailTextBean shareFailText;
                        private ShareImage1Bean shareImage1;
                        private ShareImage2Bean shareImage2;
                        private ShareImageContentSubTitleBean shareImageContentSubTitle;
                        private ShareImageContentTitleBean shareImageContentTitle;
                        private SharePopButtonTextBean sharePopButtonText;
                        private SharePopButtonTextAfterCloseNoChanceBean sharePopButtonTextAfterCloseNoChance;
                        private SharePopButtonTextAfterMissingBean sharePopButtonTextAfterMissing;
                        private SharePopIconImageBean sharePopIconImage;
                        private SharePopTitleBean sharePopTitle;
                        private SharePopTitleAfterCloseNoChanceBean sharePopTitleAfterCloseNoChance;
                        private SharePopTitleAfterMissingBean sharePopTitleAfterMissing;
                        private ShareSpreadTypeBean shareSpreadType;
                        private ShareTitleBean shareTitle;
                        private ShareUrlBean shareUrl;

                        public static class ShareBizTypeBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2129226190") ? (String) iSurgeon.surgeon$dispatch("-2129226190", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-690207722") ? (String) iSurgeon.surgeon$dispatch("-690207722", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "909865092")) {
                                    iSurgeon.surgeon$dispatch("909865092", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-214359672")) {
                                    iSurgeon.surgeon$dispatch("-214359672", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class ShareContentBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1808443582") ? (String) iSurgeon.surgeon$dispatch("1808443582", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "2069213194") ? (String) iSurgeon.surgeon$dispatch("2069213194", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-593209067") ? (String) iSurgeon.surgeon$dispatch("-593209067", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1576423560")) {
                                    iSurgeon.surgeon$dispatch("-1576423560", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-571657196")) {
                                    iSurgeon.surgeon$dispatch("-571657196", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "975471977")) {
                                    iSurgeon.surgeon$dispatch("975471977", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class ShareFailTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "151268834") ? (String) iSurgeon.surgeon$dispatch("151268834", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-201001370") ? (String) iSurgeon.surgeon$dispatch("-201001370", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-855348623") ? (String) iSurgeon.surgeon$dispatch("-855348623", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1409233196")) {
                                    iSurgeon.surgeon$dispatch("-1409233196", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "2066135352")) {
                                    iSurgeon.surgeon$dispatch("2066135352", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1439080333")) {
                                    iSurgeon.surgeon$dispatch("1439080333", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class ShareImage1Bean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "454576685") ? (String) iSurgeon.surgeon$dispatch("454576685", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "640066747") ? (String) iSurgeon.surgeon$dispatch("640066747", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-596624407")) {
                                    iSurgeon.surgeon$dispatch("-596624407", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1925524093")) {
                                    iSurgeon.surgeon$dispatch("-1925524093", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class ShareImage2Bean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2114909714") ? (String) iSurgeon.surgeon$dispatch("-2114909714", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1665558746") ? (String) iSurgeon.surgeon$dispatch("1665558746", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1353675848")) {
                                    iSurgeon.surgeon$dispatch("1353675848", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-200043196")) {
                                    iSurgeon.surgeon$dispatch("-200043196", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class ShareImageContentSubTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1680827155") ? (String) iSurgeon.surgeon$dispatch("-1680827155", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-675743237") ? (String) iSurgeon.surgeon$dispatch("-675743237", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1771394490") ? (String) iSurgeon.surgeon$dispatch("-1771394490", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1925333289")) {
                                    iSurgeon.surgeon$dispatch("1925333289", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "234039363")) {
                                    iSurgeon.surgeon$dispatch("234039363", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1188537768")) {
                                    iSurgeon.surgeon$dispatch("-1188537768", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class ShareImageContentTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "910145951") ? (String) iSurgeon.surgeon$dispatch("910145951", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-176521463") ? (String) iSurgeon.surgeon$dispatch("-176521463", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "550218964") ? (String) iSurgeon.surgeon$dispatch("550218964", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "641120951")) {
                                    iSurgeon.surgeon$dispatch("641120951", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1469954827")) {
                                    iSurgeon.surgeon$dispatch("-1469954827", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "2062002570")) {
                                    iSurgeon.surgeon$dispatch("2062002570", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopButtonTextAfterCloseNoChanceBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-2122406906") ? (String) iSurgeon.surgeon$dispatch("-2122406906", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1659819070") ? (String) iSurgeon.surgeon$dispatch("-1659819070", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "705833677") ? (String) iSurgeon.surgeon$dispatch("705833677", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1121262896")) {
                                    iSurgeon.surgeon$dispatch("1121262896", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-207540388")) {
                                    iSurgeon.surgeon$dispatch("-207540388", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1703875919")) {
                                    iSurgeon.surgeon$dispatch("-1703875919", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopButtonTextAfterMissingBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1331859711") ? (String) iSurgeon.surgeon$dispatch("1331859711", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1964033111") ? (String) iSurgeon.surgeon$dispatch("-1964033111", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-223841932") ? (String) iSurgeon.surgeon$dispatch("-223841932", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "829345623")) {
                                    iSurgeon.surgeon$dispatch("829345623", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1048241067")) {
                                    iSurgeon.surgeon$dispatch("-1048241067", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-459048726")) {
                                    iSurgeon.surgeon$dispatch("-459048726", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopButtonTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "4279797") ? (String) iSurgeon.surgeon$dispatch("4279797", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1452668941") ? (String) iSurgeon.surgeon$dispatch("-1452668941", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1889051074") ? (String) iSurgeon.surgeon$dispatch("-1889051074", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1670926047")) {
                                    iSurgeon.surgeon$dispatch("-1670926047", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1919146315")) {
                                    iSurgeon.surgeon$dispatch("1919146315", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-540924576")) {
                                    iSurgeon.surgeon$dispatch("-540924576", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1193721736") ? (String) iSurgeon.surgeon$dispatch("1193721736", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "941004800") ? (String) iSurgeon.surgeon$dispatch("941004800", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "842035694")) {
                                    iSurgeon.surgeon$dispatch("842035694", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1186379042")) {
                                    iSurgeon.surgeon$dispatch("-1186379042", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class SharePopTitleAfterCloseNoChanceBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-268327473") ? (String) iSurgeon.surgeon$dispatch("-268327473", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-491631399") ? (String) iSurgeon.surgeon$dispatch("-491631399", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1631968932") ? (String) iSurgeon.surgeon$dispatch("1631968932", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1531816825")) {
                                    iSurgeon.surgeon$dispatch("-1531816825", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1646539045")) {
                                    iSurgeon.surgeon$dispatch("1646539045", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1236513210")) {
                                    iSurgeon.surgeon$dispatch("1236513210", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopTitleAfterMissingBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "362339720") ? (String) iSurgeon.surgeon$dispatch("362339720", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-471287296") ? (String) iSurgeon.surgeon$dispatch("-471287296", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "944345739") ? (String) iSurgeon.surgeon$dispatch("944345739", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "838996974")) {
                                    iSurgeon.surgeon$dispatch("838996974", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-2017761058")) {
                                    iSurgeon.surgeon$dispatch("-2017761058", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1395030707")) {
                                    iSurgeon.surgeon$dispatch("1395030707", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SharePopTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "912744446") ? (String) iSurgeon.surgeon$dispatch("912744446", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1700458294") ? (String) iSurgeon.surgeon$dispatch("-1700458294", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "127412693") ? (String) iSurgeon.surgeon$dispatch("127412693", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "721674296")) {
                                    iSurgeon.surgeon$dispatch("721674296", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1467356332")) {
                                    iSurgeon.surgeon$dispatch("-1467356332", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1839910057")) {
                                    iSurgeon.surgeon$dispatch("1839910057", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class ShareSpreadTypeBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "405641476") ? (String) iSurgeon.surgeon$dispatch("405641476", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "777035524") ? (String) iSurgeon.surgeon$dispatch("777035524", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-2113615886")) {
                                    iSurgeon.surgeon$dispatch("-2113615886", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1974459302")) {
                                    iSurgeon.surgeon$dispatch("-1974459302", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class ShareTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1755957091") ? (String) iSurgeon.surgeon$dispatch("-1755957091", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1815685195") ? (String) iSurgeon.surgeon$dispatch("1815685195", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1316823914") ? (String) iSurgeon.surgeon$dispatch("-1316823914", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-403694727")) {
                                    iSurgeon.surgeon$dispatch("-403694727", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "158909427")) {
                                    iSurgeon.surgeon$dispatch("158909427", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "18248200")) {
                                    iSurgeon.surgeon$dispatch("18248200", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class ShareUrlBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-505765964") ? (String) iSurgeon.surgeon$dispatch("-505765964", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "747635284") ? (String) iSurgeon.surgeon$dispatch("747635284", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-302475454")) {
                                    iSurgeon.surgeon$dispatch("-302475454", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1409100554")) {
                                    iSurgeon.surgeon$dispatch("1409100554", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public ShareBizTypeBean getShareBizType() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-632028627") ? (ShareBizTypeBean) iSurgeon.surgeon$dispatch("-632028627", new Object[]{this}) : this.shareBizType;
                        }

                        public ShareContentBean getShareContent() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-2113889771") ? (ShareContentBean) iSurgeon.surgeon$dispatch("-2113889771", new Object[]{this}) : this.shareContent;
                        }

                        public ShareFailTextBean getShareFailText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1794624447") ? (ShareFailTextBean) iSurgeon.surgeon$dispatch("1794624447", new Object[]{this}) : this.shareFailText;
                        }

                        public ShareImage1Bean getShareImage1() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "2118395359") ? (ShareImage1Bean) iSurgeon.surgeon$dispatch("2118395359", new Object[]{this}) : this.shareImage1;
                        }

                        public ShareImage2Bean getShareImage2() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "61181695") ? (ShareImage2Bean) iSurgeon.surgeon$dispatch("61181695", new Object[]{this}) : this.shareImage2;
                        }

                        public ShareImageContentSubTitleBean getShareImageContentSubTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "153876063") ? (ShareImageContentSubTitleBean) iSurgeon.surgeon$dispatch("153876063", new Object[]{this}) : this.shareImageContentSubTitle;
                        }

                        public ShareImageContentTitleBean getShareImageContentTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1854353939") ? (ShareImageContentTitleBean) iSurgeon.surgeon$dispatch("1854353939", new Object[]{this}) : this.shareImageContentTitle;
                        }

                        public SharePopButtonTextBean getSharePopButtonText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-694605721") ? (SharePopButtonTextBean) iSurgeon.surgeon$dispatch("-694605721", new Object[]{this}) : this.sharePopButtonText;
                        }

                        public SharePopButtonTextAfterCloseNoChanceBean getSharePopButtonTextAfterCloseNoChance() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-560623995") ? (SharePopButtonTextAfterCloseNoChanceBean) iSurgeon.surgeon$dispatch("-560623995", new Object[]{this}) : this.sharePopButtonTextAfterCloseNoChance;
                        }

                        public SharePopButtonTextAfterMissingBean getSharePopButtonTextAfterMissing() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1306784941") ? (SharePopButtonTextAfterMissingBean) iSurgeon.surgeon$dispatch("-1306784941", new Object[]{this}) : this.sharePopButtonTextAfterMissing;
                        }

                        public SharePopIconImageBean getSharePopIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "2131826303") ? (SharePopIconImageBean) iSurgeon.surgeon$dispatch("2131826303", new Object[]{this}) : this.sharePopIconImage;
                        }

                        public SharePopTitleBean getSharePopTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-826665921") ? (SharePopTitleBean) iSurgeon.surgeon$dispatch("-826665921", new Object[]{this}) : this.sharePopTitle;
                        }

                        public SharePopTitleAfterCloseNoChanceBean getSharePopTitleAfterCloseNoChance() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-948143585") ? (SharePopTitleAfterCloseNoChanceBean) iSurgeon.surgeon$dispatch("-948143585", new Object[]{this}) : this.sharePopTitleAfterCloseNoChance;
                        }

                        public SharePopTitleAfterMissingBean getSharePopTitleAfterMissing() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1872697727") ? (SharePopTitleAfterMissingBean) iSurgeon.surgeon$dispatch("1872697727", new Object[]{this}) : this.sharePopTitleAfterMissing;
                        }

                        public ShareSpreadTypeBean getShareSpreadType() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1162799935") ? (ShareSpreadTypeBean) iSurgeon.surgeon$dispatch("1162799935", new Object[]{this}) : this.shareSpreadType;
                        }

                        public ShareTitleBean getShareTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-436805353") ? (ShareTitleBean) iSurgeon.surgeon$dispatch("-436805353", new Object[]{this}) : this.shareTitle;
                        }

                        public ShareUrlBean getShareUrl() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1123968983") ? (ShareUrlBean) iSurgeon.surgeon$dispatch("-1123968983", new Object[]{this}) : this.shareUrl;
                        }

                        public void setShareBizType(ShareBizTypeBean shareBizTypeBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "2047984809")) {
                                iSurgeon.surgeon$dispatch("2047984809", new Object[]{this, shareBizTypeBean});
                            } else {
                                this.shareBizType = shareBizTypeBean;
                            }
                        }

                        public void setShareContent(ShareContentBean shareContentBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-107904471")) {
                                iSurgeon.surgeon$dispatch("-107904471", new Object[]{this, shareContentBean});
                            } else {
                                this.shareContent = shareContentBean;
                            }
                        }

                        public void setShareFailText(ShareFailTextBean shareFailTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-83969415")) {
                                iSurgeon.surgeon$dispatch("-83969415", new Object[]{this, shareFailTextBean});
                            } else {
                                this.shareFailText = shareFailTextBean;
                            }
                        }

                        public void setShareImage1(ShareImage1Bean shareImage1Bean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "270845539")) {
                                iSurgeon.surgeon$dispatch("270845539", new Object[]{this, shareImage1Bean});
                            } else {
                                this.shareImage1 = shareImage1Bean;
                            }
                        }

                        public void setShareImage2(ShareImage2Bean shareImage2Bean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1777038049")) {
                                iSurgeon.surgeon$dispatch("1777038049", new Object[]{this, shareImage2Bean});
                            } else {
                                this.shareImage2 = shareImage2Bean;
                            }
                        }

                        public void setShareImageContentSubTitle(ShareImageContentSubTitleBean shareImageContentSubTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-209095517")) {
                                iSurgeon.surgeon$dispatch("-209095517", new Object[]{this, shareImageContentSubTitleBean});
                            } else {
                                this.shareImageContentSubTitle = shareImageContentSubTitleBean;
                            }
                        }

                        public void setShareImageContentTitle(ShareImageContentTitleBean shareImageContentTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1184780425")) {
                                iSurgeon.surgeon$dispatch("1184780425", new Object[]{this, shareImageContentTitleBean});
                            } else {
                                this.shareImageContentTitle = shareImageContentTitleBean;
                            }
                        }

                        public void setSharePopButtonText(SharePopButtonTextBean sharePopButtonTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1422821449")) {
                                iSurgeon.surgeon$dispatch("1422821449", new Object[]{this, sharePopButtonTextBean});
                            } else {
                                this.sharePopButtonText = sharePopButtonTextBean;
                            }
                        }

                        public void setSharePopButtonTextAfterCloseNoChance(SharePopButtonTextAfterCloseNoChanceBean sharePopButtonTextAfterCloseNoChanceBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1108545239")) {
                                iSurgeon.surgeon$dispatch("-1108545239", new Object[]{this, sharePopButtonTextAfterCloseNoChanceBean});
                            } else {
                                this.sharePopButtonTextAfterCloseNoChance = sharePopButtonTextAfterCloseNoChanceBean;
                            }
                        }

                        public void setSharePopButtonTextAfterMissing(SharePopButtonTextAfterMissingBean sharePopButtonTextAfterMissingBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1271806583")) {
                                iSurgeon.surgeon$dispatch("-1271806583", new Object[]{this, sharePopButtonTextAfterMissingBean});
                            } else {
                                this.sharePopButtonTextAfterMissing = sharePopButtonTextAfterMissingBean;
                            }
                        }

                        public void setSharePopIconImage(SharePopIconImageBean sharePopIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "705544877")) {
                                iSurgeon.surgeon$dispatch("705544877", new Object[]{this, sharePopIconImageBean});
                            } else {
                                this.sharePopIconImage = sharePopIconImageBean;
                            }
                        }

                        public void setSharePopTitle(SharePopTitleBean sharePopTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1452514625")) {
                                iSurgeon.surgeon$dispatch("1452514625", new Object[]{this, sharePopTitleBean});
                            } else {
                                this.sharePopTitle = sharePopTitleBean;
                            }
                        }

                        public void setSharePopTitleAfterCloseNoChance(SharePopTitleAfterCloseNoChanceBean sharePopTitleAfterCloseNoChanceBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1960471199")) {
                                iSurgeon.surgeon$dispatch("1960471199", new Object[]{this, sharePopTitleAfterCloseNoChanceBean});
                            } else {
                                this.sharePopTitleAfterCloseNoChance = sharePopTitleAfterCloseNoChanceBean;
                            }
                        }

                        public void setSharePopTitleAfterMissing(SharePopTitleAfterMissingBean sharePopTitleAfterMissingBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1755821395")) {
                                iSurgeon.surgeon$dispatch("-1755821395", new Object[]{this, sharePopTitleAfterMissingBean});
                            } else {
                                this.sharePopTitleAfterMissing = sharePopTitleAfterMissingBean;
                            }
                        }

                        public void setShareSpreadType(ShareSpreadTypeBean shareSpreadTypeBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "392305845")) {
                                iSurgeon.surgeon$dispatch("392305845", new Object[]{this, shareSpreadTypeBean});
                            } else {
                                this.shareSpreadType = shareSpreadTypeBean;
                            }
                        }

                        public void setShareTitle(ShareTitleBean shareTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "399098953")) {
                                iSurgeon.surgeon$dispatch("399098953", new Object[]{this, shareTitleBean});
                            } else {
                                this.shareTitle = shareTitleBean;
                            }
                        }

                        public void setShareUrl(ShareUrlBean shareUrlBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "980170985")) {
                                iSurgeon.surgeon$dispatch("980170985", new Object[]{this, shareUrlBean});
                            } else {
                                this.shareUrl = shareUrlBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1386686909") ? (List) iSurgeon.surgeon$dispatch("-1386686909", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-734153887") ? (PropertiesBeanXXXX) iSurgeon.surgeon$dispatch("-734153887", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1115480375") ? (String) iSurgeon.surgeon$dispatch("1115480375", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "799933553") ? (String) iSurgeon.surgeon$dispatch("799933553", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "575168745")) {
                            iSurgeon.surgeon$dispatch("575168745", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXXX propertiesBeanXXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-55919125")) {
                            iSurgeon.surgeon$dispatch("-55919125", new Object[]{this, propertiesBeanXXXX});
                        } else {
                            this.properties = propertiesBeanXXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1583446497")) {
                            iSurgeon.surgeon$dispatch("-1583446497", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1264620403")) {
                            iSurgeon.surgeon$dispatch("-1264620403", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public static class SubscribeBean {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private List<String> orders;
                    private PropertiesBeanXXX properties;
                    private String title;
                    private String type;

                    public static class PropertiesBeanXXX {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private SubscribeBtnTextBean subscribeBtnText;
                        private SubscribeFailMsgBean subscribeFailMsg;
                        private SubscribeGroupCodeBean subscribeGroupCode;
                        private SubscribePopDaysBean subscribePopDays;
                        private SubscribePopIconImageBean subscribePopIconImage;
                        private SubscribeSubCodeBean subscribeSubCode;
                        private SubscribeSuccessMsgBean subscribeSuccessMsg;
                        private SubscribeTitleBean subscribeTitle;

                        public static class SubscribeBtnTextBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1163910820") ? (String) iSurgeon.surgeon$dispatch("-1163910820", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-104879188") ? (String) iSurgeon.surgeon$dispatch("-104879188", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1578603319") ? (String) iSurgeon.surgeon$dispatch("1578603319", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "769870490")) {
                                    iSurgeon.surgeon$dispatch("769870490", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "750955698")) {
                                    iSurgeon.surgeon$dispatch("750955698", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-417820793")) {
                                    iSurgeon.surgeon$dispatch("-417820793", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SubscribeFailMsgBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1386749110") ? (String) iSurgeon.surgeon$dispatch("1386749110", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1501420818") ? (String) iSurgeon.surgeon$dispatch("1501420818", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1670864867") ? (String) iSurgeon.surgeon$dispatch("-1670864867", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1764050304")) {
                                    iSurgeon.surgeon$dispatch("-1764050304", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-993351668")) {
                                    iSurgeon.surgeon$dispatch("-993351668", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1927880545")) {
                                    iSurgeon.surgeon$dispatch("1927880545", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SubscribeGroupCodeBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1743514945") ? (String) iSurgeon.surgeon$dispatch("-1743514945", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "153518569") ? (String) iSurgeon.surgeon$dispatch("153518569", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-17988201")) {
                                    iSurgeon.surgeon$dispatch("-17988201", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "171351573")) {
                                    iSurgeon.surgeon$dispatch("171351573", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class SubscribePopDaysBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-211020229") ? (String) iSurgeon.surgeon$dispatch("-211020229", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1321066771") ? (String) iSurgeon.surgeon$dispatch("-1321066771", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "244707739")) {
                                    iSurgeon.surgeon$dispatch("244707739", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1703846289")) {
                                    iSurgeon.surgeon$dispatch("1703846289", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class SubscribePopIconImageBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1495669542") ? (String) iSurgeon.surgeon$dispatch("-1495669542", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "161513582") ? (String) iSurgeon.surgeon$dispatch("161513582", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-924715300")) {
                                    iSurgeon.surgeon$dispatch("-924715300", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "419196976")) {
                                    iSurgeon.surgeon$dispatch("419196976", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class SubscribeSubCodeBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "784568064") ? (String) iSurgeon.surgeon$dispatch("784568064", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1704593016") ? (String) iSurgeon.surgeon$dispatch("-1704593016", new Object[]{this}) : this.type;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1043173750")) {
                                    iSurgeon.surgeon$dispatch("1043173750", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1595532714")) {
                                    iSurgeon.surgeon$dispatch("-1595532714", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }
                        }

                        public static class SubscribeSuccessMsgBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1092311097") ? (String) iSurgeon.surgeon$dispatch("-1092311097", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "451619809") ? (String) iSurgeon.surgeon$dispatch("451619809", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1001564244") ? (String) iSurgeon.surgeon$dispatch("-1001564244", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1305505393")) {
                                    iSurgeon.surgeon$dispatch("-1305505393", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "822555421")) {
                                    iSurgeon.surgeon$dispatch("822555421", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1201363378")) {
                                    iSurgeon.surgeon$dispatch("1201363378", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public static class SubscribeTitleBean {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            private String title;
                            private String type;

                            @SerializedName("x-component")
                            private String xcomponent;

                            public String getTitle() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "786074507") ? (String) iSurgeon.surgeon$dispatch("786074507", new Object[]{this}) : this.title;
                            }

                            public String getType() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "512212893") ? (String) iSurgeon.surgeon$dispatch("512212893", new Object[]{this}) : this.type;
                            }

                            public String getXcomponent() {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "-1341968792") ? (String) iSurgeon.surgeon$dispatch("-1341968792", new Object[]{this}) : this.xcomponent;
                            }

                            public void setTitle(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1089873483")) {
                                    iSurgeon.surgeon$dispatch("1089873483", new Object[]{this, str});
                                } else {
                                    this.title = str;
                                }
                            }

                            public void setType(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1594026271")) {
                                    iSurgeon.surgeon$dispatch("-1594026271", new Object[]{this, str});
                                } else {
                                    this.type = str;
                                }
                            }

                            public void setXcomponent(String str) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-761243018")) {
                                    iSurgeon.surgeon$dispatch("-761243018", new Object[]{this, str});
                                } else {
                                    this.xcomponent = str;
                                }
                            }
                        }

                        public SubscribeBtnTextBean getSubscribeBtnText() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-885512799") ? (SubscribeBtnTextBean) iSurgeon.surgeon$dispatch("-885512799", new Object[]{this}) : this.subscribeBtnText;
                        }

                        public SubscribeFailMsgBean getSubscribeFailMsg() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "655053025") ? (SubscribeFailMsgBean) iSurgeon.surgeon$dispatch("655053025", new Object[]{this}) : this.subscribeFailMsg;
                        }

                        public SubscribeGroupCodeBean getSubscribeGroupCode() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1853618175") ? (SubscribeGroupCodeBean) iSurgeon.surgeon$dispatch("-1853618175", new Object[]{this}) : this.subscribeGroupCode;
                        }

                        public SubscribePopDaysBean getSubscribePopDays() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1901945217") ? (SubscribePopDaysBean) iSurgeon.surgeon$dispatch("1901945217", new Object[]{this}) : this.subscribePopDays;
                        }

                        public SubscribePopIconImageBean getSubscribePopIconImage() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1087541057") ? (SubscribePopIconImageBean) iSurgeon.surgeon$dispatch("-1087541057", new Object[]{this}) : this.subscribePopIconImage;
                        }

                        public SubscribeSubCodeBean getSubscribeSubCode() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-199796191") ? (SubscribeSubCodeBean) iSurgeon.surgeon$dispatch("-199796191", new Object[]{this}) : this.subscribeSubCode;
                        }

                        public SubscribeSuccessMsgBean getSubscribeSuccessMsg() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-1043326939") ? (SubscribeSuccessMsgBean) iSurgeon.surgeon$dispatch("-1043326939", new Object[]{this}) : this.subscribeSuccessMsg;
                        }

                        public SubscribeTitleBean getSubscribeTitle() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "699275393") ? (SubscribeTitleBean) iSurgeon.surgeon$dispatch("699275393", new Object[]{this}) : this.subscribeTitle;
                        }

                        public void setSubscribeBtnText(SubscribeBtnTextBean subscribeBtnTextBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1912275509")) {
                                iSurgeon.surgeon$dispatch("-1912275509", new Object[]{this, subscribeBtnTextBean});
                            } else {
                                this.subscribeBtnText = subscribeBtnTextBean;
                            }
                        }

                        public void setSubscribeFailMsg(SubscribeFailMsgBean subscribeFailMsgBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1277249257")) {
                                iSurgeon.surgeon$dispatch("-1277249257", new Object[]{this, subscribeFailMsgBean});
                            } else {
                                this.subscribeFailMsg = subscribeFailMsgBean;
                            }
                        }

                        public void setSubscribeGroupCode(SubscribeGroupCodeBean subscribeGroupCodeBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-1608259131")) {
                                iSurgeon.surgeon$dispatch("-1608259131", new Object[]{this, subscribeGroupCodeBean});
                            } else {
                                this.subscribeGroupCode = subscribeGroupCodeBean;
                            }
                        }

                        public void setSubscribePopDays(SubscribePopDaysBean subscribePopDaysBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-828303603")) {
                                iSurgeon.surgeon$dispatch("-828303603", new Object[]{this, subscribePopDaysBean});
                            } else {
                                this.subscribePopDays = subscribePopDaysBean;
                            }
                        }

                        public void setSubscribePopIconImage(SubscribePopIconImageBean subscribePopIconImageBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1815420143")) {
                                iSurgeon.surgeon$dispatch("1815420143", new Object[]{this, subscribePopIconImageBean});
                            } else {
                                this.subscribePopIconImage = subscribePopIconImageBean;
                            }
                        }

                        public void setSubscribeSubCode(SubscribeSubCodeBean subscribeSubCodeBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-793332093")) {
                                iSurgeon.surgeon$dispatch("-793332093", new Object[]{this, subscribeSubCodeBean});
                            } else {
                                this.subscribeSubCode = subscribeSubCodeBean;
                            }
                        }

                        public void setSubscribeSuccessMsg(SubscribeSuccessMsgBean subscribeSuccessMsgBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-2088863537")) {
                                iSurgeon.surgeon$dispatch("-2088863537", new Object[]{this, subscribeSuccessMsgBean});
                            } else {
                                this.subscribeSuccessMsg = subscribeSuccessMsgBean;
                            }
                        }

                        public void setSubscribeTitle(SubscribeTitleBean subscribeTitleBean) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-881053267")) {
                                iSurgeon.surgeon$dispatch("-881053267", new Object[]{this, subscribeTitleBean});
                            } else {
                                this.subscribeTitle = subscribeTitleBean;
                            }
                        }
                    }

                    public List<String> getOrders() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-677222600") ? (List) iSurgeon.surgeon$dispatch("-677222600", new Object[]{this}) : this.orders;
                    }

                    public PropertiesBeanXXX getProperties() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-135542051") ? (PropertiesBeanXXX) iSurgeon.surgeon$dispatch("-135542051", new Object[]{this}) : this.properties;
                    }

                    public String getTitle() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1634037474") ? (String) iSurgeon.surgeon$dispatch("1634037474", new Object[]{this}) : this.title;
                    }

                    public String getType() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1509397862") ? (String) iSurgeon.surgeon$dispatch("1509397862", new Object[]{this}) : this.type;
                    }

                    public void setOrders(List<String> list) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1093725844")) {
                            iSurgeon.surgeon$dispatch("1093725844", new Object[]{this, list});
                        } else {
                            this.orders = list;
                        }
                    }

                    public void setProperties(PropertiesBeanXXX propertiesBeanXXX) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "704083735")) {
                            iSurgeon.surgeon$dispatch("704083735", new Object[]{this, propertiesBeanXXX});
                        } else {
                            this.properties = propertiesBeanXXX;
                        }
                    }

                    public void setTitle(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1606921684")) {
                            iSurgeon.surgeon$dispatch("1606921684", new Object[]{this, str});
                        } else {
                            this.title = str;
                        }
                    }

                    public void setType(String str) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-746063304")) {
                            iSurgeon.surgeon$dispatch("-746063304", new Object[]{this, str});
                        } else {
                            this.type = str;
                        }
                    }
                }

                public DrawBean getDraw() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1744312031") ? (DrawBean) iSurgeon.surgeon$dispatch("-1744312031", new Object[]{this}) : this.draw;
                }

                public ErrorBean getError() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "931213875") ? (ErrorBean) iSurgeon.surgeon$dispatch("931213875", new Object[]{this}) : this.error;
                }

                public FeedbackBean getFeedback() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1781022145") ? (FeedbackBean) iSurgeon.surgeon$dispatch("1781022145", new Object[]{this}) : this.feedback;
                }

                public GeneralBean getGeneral() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1292537523") ? (GeneralBean) iSurgeon.surgeon$dispatch("1292537523", new Object[]{this}) : this.general;
                }

                public GuideBean getGuide() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "531190603") ? (GuideBean) iSurgeon.surgeon$dispatch("531190603", new Object[]{this}) : this.guide;
                }

                public HelpBean getHelp() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1541072961") ? (HelpBean) iSurgeon.surgeon$dispatch("1541072961", new Object[]{this}) : this.help;
                }

                public MissBean getMiss() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1707813855") ? (MissBean) iSurgeon.surgeon$dispatch("-1707813855", new Object[]{this}) : this.miss;
                }

                public OrderGuideBean getOrderGuide() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1099495135") ? (OrderGuideBean) iSurgeon.surgeon$dispatch("-1099495135", new Object[]{this}) : this.orderGuide;
                }

                public ShareBean getShare() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1314530501") ? (ShareBean) iSurgeon.surgeon$dispatch("1314530501", new Object[]{this}) : this.share;
                }

                public SubscribeBean getSubscribe() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-332597073") ? (SubscribeBean) iSurgeon.surgeon$dispatch("-332597073", new Object[]{this}) : this.subscribe;
                }

                public void setDraw(DrawBean drawBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1940570509")) {
                        iSurgeon.surgeon$dispatch("-1940570509", new Object[]{this, drawBean});
                    } else {
                        this.draw = drawBean;
                    }
                }

                public void setError(ErrorBean errorBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-595813841")) {
                        iSurgeon.surgeon$dispatch("-595813841", new Object[]{this, errorBean});
                    } else {
                        this.error = errorBean;
                    }
                }

                public void setFeedback(FeedbackBean feedbackBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1235264399")) {
                        iSurgeon.surgeon$dispatch("-1235264399", new Object[]{this, feedbackBean});
                    } else {
                        this.feedback = feedbackBean;
                    }
                }

                public void setGeneral(GeneralBean generalBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1593133265")) {
                        iSurgeon.surgeon$dispatch("-1593133265", new Object[]{this, generalBean});
                    } else {
                        this.general = generalBean;
                    }
                }

                public void setGuide(GuideBean guideBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-510323025")) {
                        iSurgeon.surgeon$dispatch("-510323025", new Object[]{this, guideBean});
                    } else {
                        this.guide = guideBean;
                    }
                }

                public void setHelp(HelpBean helpBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1752517241")) {
                        iSurgeon.surgeon$dispatch("1752517241", new Object[]{this, helpBean});
                    } else {
                        this.help = helpBean;
                    }
                }

                public void setMiss(MissBean missBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1746718467")) {
                        iSurgeon.surgeon$dispatch("1746718467", new Object[]{this, missBean});
                    } else {
                        this.miss = missBean;
                    }
                }

                public void setOrderGuide(OrderGuideBean orderGuideBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2008668895")) {
                        iSurgeon.surgeon$dispatch("2008668895", new Object[]{this, orderGuideBean});
                    } else {
                        this.orderGuide = orderGuideBean;
                    }
                }

                public void setShare(ShareBean shareBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "805112719")) {
                        iSurgeon.surgeon$dispatch("805112719", new Object[]{this, shareBean});
                    } else {
                        this.share = shareBean;
                    }
                }

                public void setSubscribe(SubscribeBean subscribeBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-792019345")) {
                        iSurgeon.surgeon$dispatch("-792019345", new Object[]{this, subscribeBean});
                    } else {
                        this.subscribe = subscribeBean;
                    }
                }
            }

            public PropertiesBeanXXXXXXXXXX getProperties() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1141091911") ? (PropertiesBeanXXXXXXXXXX) iSurgeon.surgeon$dispatch("-1141091911", new Object[]{this}) : this.properties;
            }

            public String getTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-244971881") ? (String) iSurgeon.surgeon$dispatch("-244971881", new Object[]{this}) : this.title;
            }

            public String getType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1448784657") ? (String) iSurgeon.surgeon$dispatch("1448784657", new Object[]{this}) : this.type;
            }

            public void setProperties(PropertiesBeanXXXXXXXXXX propertiesBeanXXXXXXXXXX) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1508453225")) {
                    iSurgeon.surgeon$dispatch("1508453225", new Object[]{this, propertiesBeanXXXXXXXXXX});
                } else {
                    this.properties = propertiesBeanXXXXXXXXXX;
                }
            }

            public void setTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-807793473")) {
                    iSurgeon.surgeon$dispatch("-807793473", new Object[]{this, str});
                } else {
                    this.title = str;
                }
            }

            public void setType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1669894637")) {
                    iSurgeon.surgeon$dispatch("1669894637", new Object[]{this, str});
                } else {
                    this.type = str;
                }
            }
        }

        public static class SourcesBean {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String type;
            private String url;

            public String getType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2004479894") ? (String) iSurgeon.surgeon$dispatch("-2004479894", new Object[]{this}) : this.type;
            }

            public String getUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1941284683") ? (String) iSurgeon.surgeon$dispatch("-1941284683", new Object[]{this}) : this.url;
            }

            public void setType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1992875956")) {
                    iSurgeon.surgeon$dispatch("1992875956", new Object[]{this, str});
                } else {
                    this.type = str;
                }
            }

            public void setUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1368265057")) {
                    iSurgeon.surgeon$dispatch("1368265057", new Object[]{this, str});
                } else {
                    this.url = str;
                }
            }
        }

        public String getComponentCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "787943116") ? (String) iSurgeon.surgeon$dispatch("787943116", new Object[]{this}) : this.componentCode;
        }

        public int getComponentId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1136013991") ? ((Integer) iSurgeon.surgeon$dispatch("-1136013991", new Object[]{this})).intValue() : this.componentId;
        }

        public String getComponentImage() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1704258194") ? (String) iSurgeon.surgeon$dispatch("1704258194", new Object[]{this}) : this.componentImage;
        }

        public String getComponentName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1358602134") ? (String) iSurgeon.surgeon$dispatch("-1358602134", new Object[]{this}) : this.componentName;
        }

        public String getComponentOwnerId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1086138853") ? (String) iSurgeon.surgeon$dispatch("1086138853", new Object[]{this}) : this.componentOwnerId;
        }

        public String getComponentOwnerName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "173267861") ? (String) iSurgeon.surgeon$dispatch("173267861", new Object[]{this}) : this.componentOwnerName;
        }

        public List<String> getGameType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1584382951") ? (List) iSurgeon.surgeon$dispatch("1584382951", new Object[]{this}) : this.gameType;
        }

        public String getGitlab() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1839671599") ? (String) iSurgeon.surgeon$dispatch("1839671599", new Object[]{this}) : this.gitlab;
        }

        public List<String> getKeywords() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1177747003") ? (List) iSurgeon.surgeon$dispatch("-1177747003", new Object[]{this}) : this.keywords;
        }

        public SchemaBean getSchema() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-608618495") ? (SchemaBean) iSurgeon.surgeon$dispatch("-608618495", new Object[]{this}) : this.schema;
        }

        public String getSchema_url() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2009927429") ? (String) iSurgeon.surgeon$dispatch("2009927429", new Object[]{this}) : this.schema_url;
        }

        public String getSource_version() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1002770920") ? (String) iSurgeon.surgeon$dispatch("1002770920", new Object[]{this}) : this.source_version;
        }

        public List<SourcesBean> getSources() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1986138015") ? (List) iSurgeon.surgeon$dispatch("-1986138015", new Object[]{this}) : this.sources;
        }

        public void setComponentCode(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1082736426")) {
                iSurgeon.surgeon$dispatch("1082736426", new Object[]{this, str});
            } else {
                this.componentCode = str;
            }
        }

        public void setComponentId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "63368145")) {
                iSurgeon.surgeon$dispatch("63368145", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.componentId = i12;
            }
        }

        public void setComponentImage(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2119677556")) {
                iSurgeon.surgeon$dispatch("-2119677556", new Object[]{this, str});
            } else {
                this.componentImage = str;
            }
        }

        public void setComponentName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1035656884")) {
                iSurgeon.surgeon$dispatch("-1035656884", new Object[]{this, str});
            } else {
                this.componentName = str;
            }
        }

        public void setComponentOwnerId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861228647")) {
                iSurgeon.surgeon$dispatch("-1861228647", new Object[]{this, str});
            } else {
                this.componentOwnerId = str;
            }
        }

        public void setComponentOwnerName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1034329833")) {
                iSurgeon.surgeon$dispatch("1034329833", new Object[]{this, str});
            } else {
                this.componentOwnerName = str;
            }
        }

        public void setGameType(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1381685957")) {
                iSurgeon.surgeon$dispatch("1381685957", new Object[]{this, list});
            } else {
                this.gameType = list;
            }
        }

        public void setGitlab(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-199847281")) {
                iSurgeon.surgeon$dispatch("-199847281", new Object[]{this, str});
            } else {
                this.gitlab = str;
            }
        }

        public void setKeywords(List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1655003303")) {
                iSurgeon.surgeon$dispatch("1655003303", new Object[]{this, list});
            } else {
                this.keywords = list;
            }
        }

        public void setSchema(SchemaBean schemaBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-444791531")) {
                iSurgeon.surgeon$dispatch("-444791531", new Object[]{this, schemaBean});
            } else {
                this.schema = schemaBean;
            }
        }

        public void setSchema_url(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "68324729")) {
                iSurgeon.surgeon$dispatch("68324729", new Object[]{this, str});
            } else {
                this.schema_url = str;
            }
        }

        public void setSource_version(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1904020726")) {
                iSurgeon.surgeon$dispatch("1904020726", new Object[]{this, str});
            } else {
                this.source_version = str;
            }
        }

        public void setSources(List<SourcesBean> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1956177955")) {
                iSurgeon.surgeon$dispatch("1956177955", new Object[]{this, list});
            } else {
                this.sources = list;
            }
        }
    }

    public static class LocaleBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @SerializedName("locale-app-6|2wpUYNkIDGUxZ")
        private String _$Localeapp62wpUYNkIDGUxZ323;

        @SerializedName("locale-app-6|3FF8bv42NHID8")
        private String _$Localeapp63FF8bv42NHID832;

        @SerializedName("locale-app-6|4zU0LkrRaXv68")
        private String _$Localeapp64zU0LkrRaXv68238;

        @SerializedName("locale-app-6|B2ZrqzdraCZNh")
        private String _$Localeapp6B2ZrqzdraCZNh262;

        @SerializedName("locale-app-6|GBbWUelQxOFIf")
        private String _$Localeapp6GBbWUelQxOFIf117;

        @SerializedName("locale-app-6|HogLFD54nt0vo")
        private String _$Localeapp6HogLFD54nt0vo5;

        @SerializedName("locale-app-6|Ij92NbkSO82mj")
        private String _$Localeapp6Ij92NbkSO82mj130;

        @SerializedName("locale-app-6|LTDgcI36QBrqp")
        private String _$Localeapp6LTDgcI36QBrqp7;

        @SerializedName("locale-app-6|la7qUiLmjvdtZ")
        private String _$Localeapp6La7qUiLmjvdtZ199;

        @SerializedName("locale-app-6|MOhPRSL1cgcNa")
        private String _$Localeapp6MOhPRSL1cgcNa164;

        @SerializedName("locale-app-6|rpQLUBxs8CwsvU9XkJyC7")
        private String _$Localeapp6RpQLUBxs8CwsvU9XkJyC7161;

        @SerializedName("locale-app-6|t48ovXKluIBl1")
        private String _$Localeapp6T48ovXKluIBl177;

        @SerializedName("locale-app-6|VxLAhXw8l7oBG")
        private String _$Localeapp6VxLAhXw8l7oBG272;

        @SerializedName("locale-app-6|XJ09z-LCQyWGovq3pul7t")
        private String _$Localeapp6XJ09zLCQyWGovq3pul7t241;

        @SerializedName("locale-app-6|YPAKgTx7FRvLb")
        private String _$Localeapp6YPAKgTx7FRvLb74;

        @SerializedName("mcms://D11shakeandwinunlogin")
        private String _$McmsD11shakeandwinunlogin176;

        @SerializedName("mcms://locale-app-6|sPMBHgE2zfVgU")
        private String _$McmsLocaleapp6SPMBHgE2zfVgU263;

        @SerializedName("mcms://Snackbar_Button_Retry")
        private String _$McmsSnackbar_Button_Retry101;

        public String get_$Localeapp62wpUYNkIDGUxZ323() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2142003448") ? (String) iSurgeon.surgeon$dispatch("2142003448", new Object[]{this}) : this._$Localeapp62wpUYNkIDGUxZ323;
        }

        public String get_$Localeapp63FF8bv42NHID832() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "341847558") ? (String) iSurgeon.surgeon$dispatch("341847558", new Object[]{this}) : this._$Localeapp63FF8bv42NHID832;
        }

        public String get_$Localeapp64zU0LkrRaXv68238() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "677126929") ? (String) iSurgeon.surgeon$dispatch("677126929", new Object[]{this}) : this._$Localeapp64zU0LkrRaXv68238;
        }

        public String get_$Localeapp6B2ZrqzdraCZNh262() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1218622678") ? (String) iSurgeon.surgeon$dispatch("1218622678", new Object[]{this}) : this._$Localeapp6B2ZrqzdraCZNh262;
        }

        public String get_$Localeapp6GBbWUelQxOFIf117() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1456113461") ? (String) iSurgeon.surgeon$dispatch("-1456113461", new Object[]{this}) : this._$Localeapp6GBbWUelQxOFIf117;
        }

        public String get_$Localeapp6HogLFD54nt0vo5() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "649303958") ? (String) iSurgeon.surgeon$dispatch("649303958", new Object[]{this}) : this._$Localeapp6HogLFD54nt0vo5;
        }

        public String get_$Localeapp6Ij92NbkSO82mj130() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1646588025") ? (String) iSurgeon.surgeon$dispatch("1646588025", new Object[]{this}) : this._$Localeapp6Ij92NbkSO82mj130;
        }

        public String get_$Localeapp6LTDgcI36QBrqp7() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-56739386") ? (String) iSurgeon.surgeon$dispatch("-56739386", new Object[]{this}) : this._$Localeapp6LTDgcI36QBrqp7;
        }

        public String get_$Localeapp6La7qUiLmjvdtZ199() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "568032690") ? (String) iSurgeon.surgeon$dispatch("568032690", new Object[]{this}) : this._$Localeapp6La7qUiLmjvdtZ199;
        }

        public String get_$Localeapp6MOhPRSL1cgcNa164() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1087897960") ? (String) iSurgeon.surgeon$dispatch("1087897960", new Object[]{this}) : this._$Localeapp6MOhPRSL1cgcNa164;
        }

        public String get_$Localeapp6RpQLUBxs8CwsvU9XkJyC7161() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1000615199") ? (String) iSurgeon.surgeon$dispatch("1000615199", new Object[]{this}) : this._$Localeapp6RpQLUBxs8CwsvU9XkJyC7161;
        }

        public String get_$Localeapp6T48ovXKluIBl177() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "268101044") ? (String) iSurgeon.surgeon$dispatch("268101044", new Object[]{this}) : this._$Localeapp6T48ovXKluIBl177;
        }

        public String get_$Localeapp6VxLAhXw8l7oBG272() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-688192857") ? (String) iSurgeon.surgeon$dispatch("-688192857", new Object[]{this}) : this._$Localeapp6VxLAhXw8l7oBG272;
        }

        public String get_$Localeapp6XJ09zLCQyWGovq3pul7t241() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2125756803") ? (String) iSurgeon.surgeon$dispatch("-2125756803", new Object[]{this}) : this._$Localeapp6XJ09zLCQyWGovq3pul7t241;
        }

        public String get_$Localeapp6YPAKgTx7FRvLb74() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "620628011") ? (String) iSurgeon.surgeon$dispatch("620628011", new Object[]{this}) : this._$Localeapp6YPAKgTx7FRvLb74;
        }

        public String get_$McmsD11shakeandwinunlogin176() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1830531439") ? (String) iSurgeon.surgeon$dispatch("1830531439", new Object[]{this}) : this._$McmsD11shakeandwinunlogin176;
        }

        public String get_$McmsLocaleapp6SPMBHgE2zfVgU263() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1950856332") ? (String) iSurgeon.surgeon$dispatch("1950856332", new Object[]{this}) : this._$McmsLocaleapp6SPMBHgE2zfVgU263;
        }

        public String get_$McmsSnackbar_Button_Retry101() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2074635483") ? (String) iSurgeon.surgeon$dispatch("-2074635483", new Object[]{this}) : this._$McmsSnackbar_Button_Retry101;
        }

        public void set_$Localeapp62wpUYNkIDGUxZ323(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1086817510")) {
                iSurgeon.surgeon$dispatch("1086817510", new Object[]{this, str});
            } else {
                this._$Localeapp62wpUYNkIDGUxZ323 = str;
            }
        }

        public void set_$Localeapp63FF8bv42NHID832(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1189839408")) {
                iSurgeon.surgeon$dispatch("1189839408", new Object[]{this, str});
            } else {
                this._$Localeapp63FF8bv42NHID832 = str;
            }
        }

        public void set_$Localeapp64zU0LkrRaXv68238(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1374681619")) {
                iSurgeon.surgeon$dispatch("-1374681619", new Object[]{this, str});
            } else {
                this._$Localeapp64zU0LkrRaXv68238 = str;
            }
        }

        public void set_$Localeapp6B2ZrqzdraCZNh262(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1768182584")) {
                iSurgeon.surgeon$dispatch("-1768182584", new Object[]{this, str});
            } else {
                this._$Localeapp6B2ZrqzdraCZNh262 = str;
            }
        }

        public void set_$Localeapp6GBbWUelQxOFIf117(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214343027")) {
                iSurgeon.surgeon$dispatch("1214343027", new Object[]{this, str});
            } else {
                this._$Localeapp6GBbWUelQxOFIf117 = str;
            }
        }

        public void set_$Localeapp6HogLFD54nt0vo5(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1468813560")) {
                iSurgeon.surgeon$dispatch("-1468813560", new Object[]{this, str});
            } else {
                this._$Localeapp6HogLFD54nt0vo5 = str;
            }
        }

        public void set_$Localeapp6Ij92NbkSO82mj130(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1386158715")) {
                iSurgeon.surgeon$dispatch("-1386158715", new Object[]{this, str});
            } else {
                this._$Localeapp6Ij92NbkSO82mj130 = str;
            }
        }

        public void set_$Localeapp6LTDgcI36QBrqp7(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1881320744")) {
                iSurgeon.surgeon$dispatch("-1881320744", new Object[]{this, str});
            } else {
                this._$Localeapp6LTDgcI36QBrqp7 = str;
            }
        }

        public void set_$Localeapp6La7qUiLmjvdtZ199(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-461635732")) {
                iSurgeon.surgeon$dispatch("-461635732", new Object[]{this, str});
            } else {
                this._$Localeapp6La7qUiLmjvdtZ199 = str;
            }
        }

        public void set_$Localeapp6MOhPRSL1cgcNa164(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1525681546")) {
                iSurgeon.surgeon$dispatch("-1525681546", new Object[]{this, str});
            } else {
                this._$Localeapp6MOhPRSL1cgcNa164 = str;
            }
        }

        public void set_$Localeapp6RpQLUBxs8CwsvU9XkJyC7161(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "634358175")) {
                iSurgeon.surgeon$dispatch("634358175", new Object[]{this, str});
            } else {
                this._$Localeapp6RpQLUBxs8CwsvU9XkJyC7161 = str;
            }
        }

        public void set_$Localeapp6T48ovXKluIBl177(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1096302526")) {
                iSurgeon.surgeon$dispatch("-1096302526", new Object[]{this, str});
            } else {
                this._$Localeapp6T48ovXKluIBl177 = str;
            }
        }

        public void set_$Localeapp6VxLAhXw8l7oBG272(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-749922025")) {
                iSurgeon.surgeon$dispatch("-749922025", new Object[]{this, str});
            } else {
                this._$Localeapp6VxLAhXw8l7oBG272 = str;
            }
        }

        public void set_$Localeapp6XJ09zLCQyWGovq3pul7t241(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "359361689")) {
                iSurgeon.surgeon$dispatch("359361689", new Object[]{this, str});
            } else {
                this._$Localeapp6XJ09zLCQyWGovq3pul7t241 = str;
            }
        }

        public void set_$Localeapp6YPAKgTx7FRvLb74(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1242098859")) {
                iSurgeon.surgeon$dispatch("1242098859", new Object[]{this, str});
            } else {
                this._$Localeapp6YPAKgTx7FRvLb74 = str;
            }
        }

        public void set_$McmsD11shakeandwinunlogin176(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "342160975")) {
                iSurgeon.surgeon$dispatch("342160975", new Object[]{this, str});
            } else {
                this._$McmsD11shakeandwinunlogin176 = str;
            }
        }

        public void set_$McmsLocaleapp6SPMBHgE2zfVgU263(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-939832878")) {
                iSurgeon.surgeon$dispatch("-939832878", new Object[]{this, str});
            } else {
                this._$McmsLocaleapp6SPMBHgE2zfVgU263 = str;
            }
        }

        public void set_$McmsSnackbar_Button_Retry101(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-458929319")) {
                iSurgeon.surgeon$dispatch("-458929319", new Object[]{this, str});
            } else {
                this._$McmsSnackbar_Button_Retry101 = str;
            }
        }
    }

    public static class ValuesBean {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private DrawBeanX draw;
        private ErrorBeanX error;
        private FeedbackBeanX feedback;
        private GeneralBeanX general;
        private GuideBeanX guide;
        private HelpBeanX help;
        private MissBeanX miss;
        private OrderGuideBeanX orderGuide;
        private String prizeType;
        private ShareBeanX share;
        private SubscribeBeanX subscribe;

        public static class DrawBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String drawSuccessNormalImg;
            private String drawSuccessSpecialImg;
            private String fallbackLoadingBox;
            private String fallbackLoadingBoxImage;
            private String loadingShowMask;

            public String getDrawSuccessNormalImg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-6627172") ? (String) iSurgeon.surgeon$dispatch("-6627172", new Object[]{this}) : this.drawSuccessNormalImg;
            }

            public String getDrawSuccessSpecialImg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1257914304") ? (String) iSurgeon.surgeon$dispatch("-1257914304", new Object[]{this}) : this.drawSuccessSpecialImg;
            }

            public String getFallbackLoadingBox() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2032730864") ? (String) iSurgeon.surgeon$dispatch("-2032730864", new Object[]{this}) : this.fallbackLoadingBox;
            }

            public String getFallbackLoadingBoxImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-652069023") ? (String) iSurgeon.surgeon$dispatch("-652069023", new Object[]{this}) : this.fallbackLoadingBoxImage;
            }

            public String getLoadingShowMask() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1038308444") ? (String) iSurgeon.surgeon$dispatch("1038308444", new Object[]{this}) : this.loadingShowMask;
            }

            public void setDrawSuccessNormalImg(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1147753022")) {
                    iSurgeon.surgeon$dispatch("-1147753022", new Object[]{this, str});
                } else {
                    this.drawSuccessNormalImg = str;
                }
            }

            public void setDrawSuccessSpecialImg(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-805572554")) {
                    iSurgeon.surgeon$dispatch("-805572554", new Object[]{this, str});
                } else {
                    this.drawSuccessSpecialImg = str;
                }
            }

            public void setFallbackLoadingBox(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1367846094")) {
                    iSurgeon.surgeon$dispatch("1367846094", new Object[]{this, str});
                } else {
                    this.fallbackLoadingBox = str;
                }
            }

            public void setFallbackLoadingBoxImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1906248245")) {
                    iSurgeon.surgeon$dispatch("1906248245", new Object[]{this, str});
                } else {
                    this.fallbackLoadingBoxImage = str;
                }
            }

            public void setLoadingShowMask(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1890363238")) {
                    iSurgeon.surgeon$dispatch("-1890363238", new Object[]{this, str});
                } else {
                    this.loadingShowMask = str;
                }
            }
        }

        public static class ErrorBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String missIconImageSystemError;
            private String missTxtSystemError;
            private String retryBtnText;
            private String systemBusyText;

            public String getMissIconImageSystemError() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-812552112") ? (String) iSurgeon.surgeon$dispatch("-812552112", new Object[]{this}) : this.missIconImageSystemError;
            }

            public String getMissTxtSystemError() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1366694142") ? (String) iSurgeon.surgeon$dispatch("-1366694142", new Object[]{this}) : this.missTxtSystemError;
            }

            public String getRetryBtnText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "257686462") ? (String) iSurgeon.surgeon$dispatch("257686462", new Object[]{this}) : this.retryBtnText;
            }

            public String getSystemBusyText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "111987058") ? (String) iSurgeon.surgeon$dispatch("111987058", new Object[]{this}) : this.systemBusyText;
            }

            public void setMissIconImageSystemError(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2094840462")) {
                    iSurgeon.surgeon$dispatch("2094840462", new Object[]{this, str});
                } else {
                    this.missIconImageSystemError = str;
                }
            }

            public void setMissTxtSystemError(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "540147996")) {
                    iSurgeon.surgeon$dispatch("540147996", new Object[]{this, str});
                } else {
                    this.missTxtSystemError = str;
                }
            }

            public void setRetryBtnText(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-203773216")) {
                    iSurgeon.surgeon$dispatch("-203773216", new Object[]{this, str});
                } else {
                    this.retryBtnText = str;
                }
            }

            public void setSystemBusyText(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "59524780")) {
                    iSurgeon.surgeon$dispatch("59524780", new Object[]{this, str});
                } else {
                    this.systemBusyText = str;
                }
            }
        }

        public static class FeedbackBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String backgroundImgLogin;
            private String backgroundImgLoginDowngrade;
            private String backgroundImgNoLogin;
            private String backgroundImgTitle;
            private String feedbackShowMask;
            private String isAutoJump;

            public String getBackgroundImgLogin() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "660544916") ? (String) iSurgeon.surgeon$dispatch("660544916", new Object[]{this}) : this.backgroundImgLogin;
            }

            public String getBackgroundImgLoginDowngrade() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1791882249") ? (String) iSurgeon.surgeon$dispatch("-1791882249", new Object[]{this}) : this.backgroundImgLoginDowngrade;
            }

            public String getBackgroundImgNoLogin() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2086044371") ? (String) iSurgeon.surgeon$dispatch("2086044371", new Object[]{this}) : this.backgroundImgNoLogin;
            }

            public String getBackgroundImgTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1200456451") ? (String) iSurgeon.surgeon$dispatch("1200456451", new Object[]{this}) : this.backgroundImgTitle;
            }

            public String getFeedbackShowMask() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-610798770") ? (String) iSurgeon.surgeon$dispatch("-610798770", new Object[]{this}) : this.feedbackShowMask;
            }

            public String getIsAutoJump() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-489831385") ? (String) iSurgeon.surgeon$dispatch("-489831385", new Object[]{this}) : this.isAutoJump;
            }

            public void setBackgroundImgLogin(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1039950646")) {
                    iSurgeon.surgeon$dispatch("-1039950646", new Object[]{this, str});
                } else {
                    this.backgroundImgLogin = str;
                }
            }

            public void setBackgroundImgLoginDowngrade(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-531275169")) {
                    iSurgeon.surgeon$dispatch("-531275169", new Object[]{this, str});
                } else {
                    this.backgroundImgLoginDowngrade = str;
                }
            }

            public void setBackgroundImgNoLogin(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-699444629")) {
                    iSurgeon.surgeon$dispatch("-699444629", new Object[]{this, str});
                } else {
                    this.backgroundImgNoLogin = str;
                }
            }

            public void setBackgroundImgTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1482562245")) {
                    iSurgeon.surgeon$dispatch("-1482562245", new Object[]{this, str});
                } else {
                    this.backgroundImgTitle = str;
                }
            }

            public void setFeedbackShowMask(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1368279888")) {
                    iSurgeon.surgeon$dispatch("1368279888", new Object[]{this, str});
                } else {
                    this.feedbackShowMask = str;
                }
            }

            public void setIsAutoJump(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-114787177")) {
                    iSurgeon.surgeon$dispatch("-114787177", new Object[]{this, str});
                } else {
                    this.isAutoJump = str;
                }
            }
        }

        public static class GeneralBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String feedbackPopBgImage;
            private String feedbackPopButtonImage;
            private String feedbackPopButtonTextColor;
            private String feedbackPopMessageColor;
            private String guidePlaceOrderWhenShakeLimit;

            public String getFeedbackPopBgImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1881668761") ? (String) iSurgeon.surgeon$dispatch("-1881668761", new Object[]{this}) : this.feedbackPopBgImage;
            }

            public String getFeedbackPopButtonImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1674930714") ? (String) iSurgeon.surgeon$dispatch("1674930714", new Object[]{this}) : this.feedbackPopButtonImage;
            }

            public String getFeedbackPopButtonTextColor() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1053006197") ? (String) iSurgeon.surgeon$dispatch("1053006197", new Object[]{this}) : this.feedbackPopButtonTextColor;
            }

            public String getFeedbackPopMessageColor() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-978029919") ? (String) iSurgeon.surgeon$dispatch("-978029919", new Object[]{this}) : this.feedbackPopMessageColor;
            }

            public String getGuidePlaceOrderWhenShakeLimit() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-54258293") ? (String) iSurgeon.surgeon$dispatch("-54258293", new Object[]{this}) : this.guidePlaceOrderWhenShakeLimit;
            }

            public void setFeedbackPopBgImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1755803991")) {
                    iSurgeon.surgeon$dispatch("1755803991", new Object[]{this, str});
                } else {
                    this.feedbackPopBgImage = str;
                }
            }

            public void setFeedbackPopButtonImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1832060676")) {
                    iSurgeon.surgeon$dispatch("1832060676", new Object[]{this, str});
                } else {
                    this.feedbackPopButtonImage = str;
                }
            }

            public void setFeedbackPopButtonTextColor(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1838946039")) {
                    iSurgeon.surgeon$dispatch("-1838946039", new Object[]{this, str});
                } else {
                    this.feedbackPopButtonTextColor = str;
                }
            }

            public void setFeedbackPopMessageColor(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "391395061")) {
                    iSurgeon.surgeon$dispatch("391395061", new Object[]{this, str});
                } else {
                    this.feedbackPopMessageColor = str;
                }
            }

            public void setGuidePlaceOrderWhenShakeLimit(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-549488565")) {
                    iSurgeon.surgeon$dispatch("-549488565", new Object[]{this, str});
                } else {
                    this.guidePlaceOrderWhenShakeLimit = str;
                }
            }
        }

        public static class GuideBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String shakeGuidePopIconImage;
            private String shakeGuideTitle;

            public String getShakeGuidePopIconImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1000517400") ? (String) iSurgeon.surgeon$dispatch("1000517400", new Object[]{this}) : this.shakeGuidePopIconImage;
            }

            public String getShakeGuideTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-816153369") ? (String) iSurgeon.surgeon$dispatch("-816153369", new Object[]{this}) : this.shakeGuideTitle;
            }

            public void setShakeGuidePopIconImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1894882874")) {
                    iSurgeon.surgeon$dispatch("-1894882874", new Object[]{this, str});
                } else {
                    this.shakeGuidePopIconImage = str;
                }
            }

            public void setShakeGuideTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "750862703")) {
                    iSurgeon.surgeon$dispatch("750862703", new Object[]{this, str});
                } else {
                    this.shakeGuideTitle = str;
                }
            }
        }

        public static class HelpBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String helpPopIconImage;
            private String helpedTitle;
            private String newUserHelpedTitle;

            public String getHelpPopIconImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2116817330") ? (String) iSurgeon.surgeon$dispatch("-2116817330", new Object[]{this}) : this.helpPopIconImage;
            }

            public String getHelpedTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1085439794") ? (String) iSurgeon.surgeon$dispatch("1085439794", new Object[]{this}) : this.helpedTitle;
            }

            public String getNewUserHelpedTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-591638615") ? (String) iSurgeon.surgeon$dispatch("-591638615", new Object[]{this}) : this.newUserHelpedTitle;
            }

            public void setHelpPopIconImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1926344784")) {
                    iSurgeon.surgeon$dispatch("1926344784", new Object[]{this, str});
                } else {
                    this.helpPopIconImage = str;
                }
            }

            public void setHelpedTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1283911300")) {
                    iSurgeon.surgeon$dispatch("1283911300", new Object[]{this, str});
                } else {
                    this.helpedTitle = str;
                }
            }

            public void setNewUserHelpedTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1202934443")) {
                    iSurgeon.surgeon$dispatch("-1202934443", new Object[]{this, str});
                } else {
                    this.newUserHelpedTitle = str;
                }
            }
        }

        public static class MissBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String missIconImage;
            private String missTxt;
            private String missTxtAfterCloseHasChance;

            public String getMissIconImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-891947003") ? (String) iSurgeon.surgeon$dispatch("-891947003", new Object[]{this}) : this.missIconImage;
            }

            public String getMissTxt() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1914648301") ? (String) iSurgeon.surgeon$dispatch("-1914648301", new Object[]{this}) : this.missTxt;
            }

            public String getMissTxtAfterCloseHasChance() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2113236811") ? (String) iSurgeon.surgeon$dispatch("-2113236811", new Object[]{this}) : this.missTxtAfterCloseHasChance;
            }

            public void setMissIconImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "545750289")) {
                    iSurgeon.surgeon$dispatch("545750289", new Object[]{this, str});
                } else {
                    this.missIconImage = str;
                }
            }

            public void setMissTxt(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-840808765")) {
                    iSurgeon.surgeon$dispatch("-840808765", new Object[]{this, str});
                } else {
                    this.missTxt = str;
                }
            }

            public void setMissTxtAfterCloseHasChance(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1208231479")) {
                    iSurgeon.surgeon$dispatch("-1208231479", new Object[]{this, str});
                } else {
                    this.missTxtAfterCloseHasChance = str;
                }
            }
        }

        public static class OrderGuideBeanX {
        }

        public static class ShareBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String shareBizType;
            private String shareContent;
            private String shareImage1;
            private String shareImage2;
            private String shareImageContentSubTitle;
            private String shareImageContentTitle;
            private String sharePopButtonText;
            private String sharePopButtonTextAfterCloseNoChance;
            private String sharePopButtonTextAfterMissing;
            private String sharePopIconImage;
            private String sharePopTitle;
            private String sharePopTitleAfterCloseNoChance;
            private String sharePopTitleAfterMissing;
            private String shareSpreadType;
            private String shareTitle;
            private String shareUrl;

            public String getShareBizType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2140295298") ? (String) iSurgeon.surgeon$dispatch("2140295298", new Object[]{this}) : this.shareBizType;
            }

            public String getShareContent() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-168523762") ? (String) iSurgeon.surgeon$dispatch("-168523762", new Object[]{this}) : this.shareContent;
            }

            public String getShareImage1() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "774304631") ? (String) iSurgeon.surgeon$dispatch("774304631", new Object[]{this}) : this.shareImage1;
            }

            public String getShareImage2() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "985655544") ? (String) iSurgeon.surgeon$dispatch("985655544", new Object[]{this}) : this.shareImage2;
            }

            public String getShareImageContentSubTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-683547785") ? (String) iSurgeon.surgeon$dispatch("-683547785", new Object[]{this}) : this.shareImageContentSubTitle;
            }

            public String getShareImageContentTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "788853487") ? (String) iSurgeon.surgeon$dispatch("788853487", new Object[]{this}) : this.shareImageContentTitle;
            }

            public String getSharePopButtonText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-138033339") ? (String) iSurgeon.surgeon$dispatch("-138033339", new Object[]{this}) : this.sharePopButtonText;
            }

            public String getSharePopButtonTextAfterCloseNoChance() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2011134038") ? (String) iSurgeon.surgeon$dispatch("2011134038", new Object[]{this}) : this.sharePopButtonTextAfterCloseNoChance;
            }

            public String getSharePopButtonTextAfterMissing() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1460973745") ? (String) iSurgeon.surgeon$dispatch("-1460973745", new Object[]{this}) : this.sharePopButtonTextAfterMissing;
            }

            public String getSharePopIconImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-900587950") ? (String) iSurgeon.surgeon$dispatch("-900587950", new Object[]{this}) : this.sharePopIconImage;
            }

            public String getSharePopTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1610195912") ? (String) iSurgeon.surgeon$dispatch("1610195912", new Object[]{this}) : this.sharePopTitle;
            }

            public String getSharePopTitleAfterCloseNoChance() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "59005465") ? (String) iSurgeon.surgeon$dispatch("59005465", new Object[]{this}) : this.sharePopTitleAfterCloseNoChance;
            }

            public String getSharePopTitleAfterMissing() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "54624082") ? (String) iSurgeon.surgeon$dispatch("54624082", new Object[]{this}) : this.sharePopTitleAfterMissing;
            }

            public String getShareSpreadType() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2017667058") ? (String) iSurgeon.surgeon$dispatch("-2017667058", new Object[]{this}) : this.shareSpreadType;
            }

            public String getShareTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "901536493") ? (String) iSurgeon.surgeon$dispatch("901536493", new Object[]{this}) : this.shareTitle;
            }

            public String getShareUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "419346180") ? (String) iSurgeon.surgeon$dispatch("419346180", new Object[]{this}) : this.shareUrl;
            }

            public void setShareBizType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1972441444")) {
                    iSurgeon.surgeon$dispatch("-1972441444", new Object[]{this, str});
                } else {
                    this.shareBizType = str;
                }
            }

            public void setShareContent(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-531388272")) {
                    iSurgeon.surgeon$dispatch("-531388272", new Object[]{this, str});
                } else {
                    this.shareContent = str;
                }
            }

            public void setShareImage1(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "228655839")) {
                    iSurgeon.surgeon$dispatch("228655839", new Object[]{this, str});
                } else {
                    this.shareImage1 = str;
                }
            }

            public void setShareImage2(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1809400450")) {
                    iSurgeon.surgeon$dispatch("-1809400450", new Object[]{this, str});
                } else {
                    this.shareImage2 = str;
                }
            }

            public void setShareImageContentSubTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1339142689")) {
                    iSurgeon.surgeon$dispatch("-1339142689", new Object[]{this, str});
                } else {
                    this.shareImageContentSubTitle = str;
                }
            }

            public void setShareImageContentTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "133470415")) {
                    iSurgeon.surgeon$dispatch("133470415", new Object[]{this, str});
                } else {
                    this.shareImageContentTitle = str;
                }
            }

            public void setSharePopButtonText(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-26072775")) {
                    iSurgeon.surgeon$dispatch("-26072775", new Object[]{this, str});
                } else {
                    this.sharePopButtonText = str;
                }
            }

            public void setSharePopButtonTextAfterCloseNoChance(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1895671112")) {
                    iSurgeon.surgeon$dispatch("1895671112", new Object[]{this, str});
                } else {
                    this.sharePopButtonTextAfterCloseNoChance = str;
                }
            }

            public void setSharePopButtonTextAfterMissing(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1384715375")) {
                    iSurgeon.surgeon$dispatch("1384715375", new Object[]{this, str});
                } else {
                    this.sharePopButtonTextAfterMissing = str;
                }
            }

            public void setSharePopIconImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1137427868")) {
                    iSurgeon.surgeon$dispatch("-1137427868", new Object[]{this, str});
                } else {
                    this.sharePopIconImage = str;
                }
            }

            public void setSharePopTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "802769326")) {
                    iSurgeon.surgeon$dispatch("802769326", new Object[]{this, str});
                } else {
                    this.sharePopTitle = str;
                }
            }

            public void setSharePopTitleAfterCloseNoChance(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "29061757")) {
                    iSurgeon.surgeon$dispatch("29061757", new Object[]{this, str});
                } else {
                    this.sharePopTitleAfterCloseNoChance = str;
                }
            }

            public void setSharePopTitleAfterMissing(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "69348708")) {
                    iSurgeon.surgeon$dispatch("69348708", new Object[]{this, str});
                } else {
                    this.sharePopTitleAfterMissing = str;
                }
            }

            public void setShareSpreadType(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2136323288")) {
                    iSurgeon.surgeon$dispatch("-2136323288", new Object[]{this, str});
                } else {
                    this.shareSpreadType = str;
                }
            }

            public void setShareTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "67944081")) {
                    iSurgeon.surgeon$dispatch("67944081", new Object[]{this, str});
                } else {
                    this.shareTitle = str;
                }
            }

            public void setShareUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "232501850")) {
                    iSurgeon.surgeon$dispatch("232501850", new Object[]{this, str});
                } else {
                    this.shareUrl = str;
                }
            }
        }

        public static class SubscribeBeanX {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private String subscribeBtnText;
            private String subscribeFailMsg;
            private String subscribeGroupCode;
            private int subscribePopDays;
            private String subscribePopIconImage;
            private String subscribeSubCode;
            private String subscribeSuccessMsg;
            private String subscribeTitle;

            public String getSubscribeBtnText() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-130139106") ? (String) iSurgeon.surgeon$dispatch("-130139106", new Object[]{this}) : this.subscribeBtnText;
            }

            public String getSubscribeFailMsg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1936868104") ? (String) iSurgeon.surgeon$dispatch("-1936868104", new Object[]{this}) : this.subscribeFailMsg;
            }

            public String getSubscribeGroupCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1883397759") ? (String) iSurgeon.surgeon$dispatch("-1883397759", new Object[]{this}) : this.subscribeGroupCode;
            }

            public int getSubscribePopDays() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1981120586") ? ((Integer) iSurgeon.surgeon$dispatch("-1981120586", new Object[]{this})).intValue() : this.subscribePopDays;
            }

            public String getSubscribePopIconImage() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "498905970") ? (String) iSurgeon.surgeon$dispatch("498905970", new Object[]{this}) : this.subscribePopIconImage;
            }

            public String getSubscribeSubCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2136827710") ? (String) iSurgeon.surgeon$dispatch("-2136827710", new Object[]{this}) : this.subscribeSubCode;
            }

            public String getSubscribeSuccessMsg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1868495839") ? (String) iSurgeon.surgeon$dispatch("1868495839", new Object[]{this}) : this.subscribeSuccessMsg;
            }

            public String getSubscribeTitle() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "143739341") ? (String) iSurgeon.surgeon$dispatch("143739341", new Object[]{this}) : this.subscribeTitle;
            }

            public void setSubscribeBtnText(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-911139712")) {
                    iSurgeon.surgeon$dispatch("-911139712", new Object[]{this, str});
                } else {
                    this.subscribeBtnText = str;
                }
            }

            public void setSubscribeFailMsg(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1085163802")) {
                    iSurgeon.surgeon$dispatch("-1085163802", new Object[]{this, str});
                } else {
                    this.subscribeFailMsg = str;
                }
            }

            public void setSubscribeGroupCode(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1702205053")) {
                    iSurgeon.surgeon$dispatch("1702205053", new Object[]{this, str});
                } else {
                    this.subscribeGroupCode = str;
                }
            }

            public void setSubscribePopDays(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "767105708")) {
                    iSurgeon.surgeon$dispatch("767105708", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.subscribePopDays = i12;
                }
            }

            public void setSubscribePopIconImage(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2116248388")) {
                    iSurgeon.surgeon$dispatch("2116248388", new Object[]{this, str});
                } else {
                    this.subscribePopIconImage = str;
                }
            }

            public void setSubscribeSubCode(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1306023004")) {
                    iSurgeon.surgeon$dispatch("1306023004", new Object[]{this, str});
                } else {
                    this.subscribeSubCode = str;
                }
            }

            public void setSubscribeSuccessMsg(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-531481737")) {
                    iSurgeon.surgeon$dispatch("-531481737", new Object[]{this, str});
                } else {
                    this.subscribeSuccessMsg = str;
                }
            }

            public void setSubscribeTitle(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1043845553")) {
                    iSurgeon.surgeon$dispatch("1043845553", new Object[]{this, str});
                } else {
                    this.subscribeTitle = str;
                }
            }
        }

        public DrawBeanX getDraw() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1845188201") ? (DrawBeanX) iSurgeon.surgeon$dispatch("-1845188201", new Object[]{this}) : this.draw;
        }

        public ErrorBeanX getError() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1776498817") ? (ErrorBeanX) iSurgeon.surgeon$dispatch("-1776498817", new Object[]{this}) : this.error;
        }

        public FeedbackBeanX getFeedback() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1765851879") ? (FeedbackBeanX) iSurgeon.surgeon$dispatch("-1765851879", new Object[]{this}) : this.feedback;
        }

        public GeneralBeanX getGeneral() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1256249985") ? (GeneralBeanX) iSurgeon.surgeon$dispatch("-1256249985", new Object[]{this}) : this.general;
        }

        public GuideBeanX getGuide() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1390029311") ? (GuideBeanX) iSurgeon.surgeon$dispatch("1390029311", new Object[]{this}) : this.guide;
        }

        public HelpBeanX getHelp() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1547607791") ? (HelpBeanX) iSurgeon.surgeon$dispatch("-1547607791", new Object[]{this}) : this.help;
        }

        public MissBeanX getMiss() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2002480391") ? (MissBeanX) iSurgeon.surgeon$dispatch("2002480391", new Object[]{this}) : this.miss;
        }

        public OrderGuideBeanX getOrderGuide() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "283930667") ? (OrderGuideBeanX) iSurgeon.surgeon$dispatch("283930667", new Object[]{this}) : this.orderGuide;
        }

        public String getPrizeType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1517387101") ? (String) iSurgeon.surgeon$dispatch("-1517387101", new Object[]{this}) : this.prizeType;
        }

        public ShareBeanX getShare() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "51402079") ? (ShareBeanX) iSurgeon.surgeon$dispatch("51402079", new Object[]{this}) : this.share;
        }

        public SubscribeBeanX getSubscribe() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-866476353") ? (SubscribeBeanX) iSurgeon.surgeon$dispatch("-866476353", new Object[]{this}) : this.subscribe;
        }

        public void setDraw(DrawBeanX drawBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "406440399")) {
                iSurgeon.surgeon$dispatch("406440399", new Object[]{this, drawBeanX});
            } else {
                this.draw = drawBeanX;
            }
        }

        public void setError(ErrorBeanX errorBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-527409183")) {
                iSurgeon.surgeon$dispatch("-527409183", new Object[]{this, errorBeanX});
            } else {
                this.error = errorBeanX;
            }
        }

        public void setFeedback(FeedbackBeanX feedbackBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1799756369")) {
                iSurgeon.surgeon$dispatch("-1799756369", new Object[]{this, feedbackBeanX});
            } else {
                this.feedback = feedbackBeanX;
            }
        }

        public void setGeneral(GeneralBeanX generalBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-896205983")) {
                iSurgeon.surgeon$dispatch("-896205983", new Object[]{this, generalBeanX});
            } else {
                this.general = generalBeanX;
            }
        }

        public void setGuide(GuideBeanX guideBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-623761975")) {
                iSurgeon.surgeon$dispatch("-623761975", new Object[]{this, guideBeanX});
            } else {
                this.guide = guideBeanX;
            }
        }

        public void setHelp(HelpBeanX helpBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-890912977")) {
                iSurgeon.surgeon$dispatch("-890912977", new Object[]{this, helpBeanX});
            } else {
                this.help = helpBeanX;
            }
        }

        public void setMiss(MissBeanX missBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1346882255")) {
                iSurgeon.surgeon$dispatch("1346882255", new Object[]{this, missBeanX});
            } else {
                this.miss = missBeanX;
            }
        }

        public void setOrderGuide(OrderGuideBeanX orderGuideBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1696811569")) {
                iSurgeon.surgeon$dispatch("-1696811569", new Object[]{this, orderGuideBeanX});
            } else {
                this.orderGuide = orderGuideBeanX;
            }
        }

        public void setPrizeType(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1759564749")) {
                iSurgeon.surgeon$dispatch("-1759564749", new Object[]{this, str});
            } else {
                this.prizeType = str;
            }
        }

        public void setShare(ShareBeanX shareBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1781904015")) {
                iSurgeon.surgeon$dispatch("1781904015", new Object[]{this, shareBeanX});
            } else {
                this.share = shareBeanX;
            }
        }

        public void setSubscribe(SubscribeBeanX subscribeBeanX) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1568662245")) {
                iSurgeon.surgeon$dispatch("1568662245", new Object[]{this, subscribeBeanX});
            } else {
                this.subscribe = subscribeBeanX;
            }
        }
    }

    public ComponentInfoBean getComponentInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1737464383") ? (ComponentInfoBean) iSurgeon.surgeon$dispatch("1737464383", new Object[]{this}) : this.componentInfo;
    }

    public LocaleBean getLocale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413313601") ? (LocaleBean) iSurgeon.surgeon$dispatch("1413313601", new Object[]{this}) : this.locale;
    }

    public ValuesBean getValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-196907711") ? (ValuesBean) iSurgeon.surgeon$dispatch("-196907711", new Object[]{this}) : this.values;
    }

    public void setComponentInfo(ComponentInfoBean componentInfoBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "399714095")) {
            iSurgeon.surgeon$dispatch("399714095", new Object[]{this, componentInfoBean});
        } else {
            this.componentInfo = componentInfoBean;
        }
    }

    public void setLocale(LocaleBean localeBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-964968523")) {
            iSurgeon.surgeon$dispatch("-964968523", new Object[]{this, localeBean});
        } else {
            this.locale = localeBean;
        }
    }

    public void setValues(ValuesBean valuesBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660334555")) {
            iSurgeon.surgeon$dispatch("-1660334555", new Object[]{this, valuesBean});
        } else {
            this.values = valuesBean;
        }
    }
}
