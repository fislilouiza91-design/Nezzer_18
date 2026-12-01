package com.aliexpress.android.globalhouyiadapter.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HouyiPullResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<ResultBean> result;

    public static class ResultBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String activityId;
        private ContentBean content;
        private int itemId;
        private String positionId;
        private int priority;
        private String templateCode;

        public static class ContentBean implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private int autoJumpTimeInSec;
            private String backgroundImg;
            private String backgroundImgLogin;
            private String backgroundImgNoLogin;
            private DeliveryDataResponseBean deliveryDataResponse;
            private String houyiTrack;
            private String img1;
            private String isAutoJump;
            private String linkUrl;
            private String track;
            private String url;

            public static class DeliveryDataResponseBean implements Serializable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private String code;
                private DataBean data;
                private boolean success;

                public static class DataBean implements Serializable {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    private LotteryActivityDTOBean lotteryActivityDTO;

                    public static class LotteryActivityDTOBean implements Serializable {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private boolean activePeriod;
                        private String competitionIds;
                        private String goalIds;

                        public String getCompetitionIds() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-326075372") ? (String) iSurgeon.surgeon$dispatch("-326075372", new Object[]{this}) : this.competitionIds;
                        }

                        public String getGoalIds() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "1828538784") ? (String) iSurgeon.surgeon$dispatch("1828538784", new Object[]{this}) : this.goalIds;
                        }

                        public boolean isActivePeriod() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon, "-502499710") ? ((Boolean) iSurgeon.surgeon$dispatch("-502499710", new Object[]{this})).booleanValue() : this.activePeriod;
                        }

                        public void setActivePeriod(boolean z12) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1038264386")) {
                                iSurgeon.surgeon$dispatch("1038264386", new Object[]{this, Boolean.valueOf(z12)});
                            } else {
                                this.activePeriod = z12;
                            }
                        }

                        public void setCompetitionIds(String str) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-635508662")) {
                                iSurgeon.surgeon$dispatch("-635508662", new Object[]{this, str});
                            } else {
                                this.competitionIds = str;
                            }
                        }

                        public void setGoalIds(String str) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-766126122")) {
                                iSurgeon.surgeon$dispatch("-766126122", new Object[]{this, str});
                            } else {
                                this.goalIds = str;
                            }
                        }
                    }

                    public LotteryActivityDTOBean getLotteryActivityDTO() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-1753406847") ? (LotteryActivityDTOBean) iSurgeon.surgeon$dispatch("-1753406847", new Object[]{this}) : this.lotteryActivityDTO;
                    }

                    public void setLotteryActivityDTO(LotteryActivityDTOBean lotteryActivityDTOBean) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-930872547")) {
                            iSurgeon.surgeon$dispatch("-930872547", new Object[]{this, lotteryActivityDTOBean});
                        } else {
                            this.lotteryActivityDTO = lotteryActivityDTOBean;
                        }
                    }
                }

                public String getCode() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1675653317") ? (String) iSurgeon.surgeon$dispatch("1675653317", new Object[]{this}) : this.code;
                }

                public DataBean getData() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "200123529") ? (DataBean) iSurgeon.surgeon$dispatch("200123529", new Object[]{this}) : this.data;
                }

                public boolean isSuccess() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1549790679") ? ((Boolean) iSurgeon.surgeon$dispatch("-1549790679", new Object[]{this})).booleanValue() : this.success;
                }

                public void setCode(String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "112888505")) {
                        iSurgeon.surgeon$dispatch("112888505", new Object[]{this, str});
                    } else {
                        this.code = str;
                    }
                }

                public void setData(DataBean dataBean) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1293177257")) {
                        iSurgeon.surgeon$dispatch("1293177257", new Object[]{this, dataBean});
                    } else {
                        this.data = dataBean;
                    }
                }

                public void setSuccess(boolean z12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1210378935")) {
                        iSurgeon.surgeon$dispatch("-1210378935", new Object[]{this, Boolean.valueOf(z12)});
                    } else {
                        this.success = z12;
                    }
                }
            }

            public int getAutoJumpTimeInSec() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "495515024") ? ((Integer) iSurgeon.surgeon$dispatch("495515024", new Object[]{this})).intValue() : this.autoJumpTimeInSec;
            }

            public String getBackgroundImg() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1831862198") ? (String) iSurgeon.surgeon$dispatch("1831862198", new Object[]{this}) : this.backgroundImg;
            }

            public String getBackgroundImgLogin() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1200136073") ? (String) iSurgeon.surgeon$dispatch("1200136073", new Object[]{this}) : this.backgroundImgLogin;
            }

            public String getBackgroundImgNoLogin() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "942103432") ? (String) iSurgeon.surgeon$dispatch("942103432", new Object[]{this}) : this.backgroundImgNoLogin;
            }

            public DeliveryDataResponseBean getDeliveryDataResponse() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1128292127") ? (DeliveryDataResponseBean) iSurgeon.surgeon$dispatch("-1128292127", new Object[]{this}) : this.deliveryDataResponse;
            }

            public String getHouyiTrack() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2136595870") ? (String) iSurgeon.surgeon$dispatch("-2136595870", new Object[]{this}) : this.houyiTrack;
            }

            public String getImg1() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "295056419") ? (String) iSurgeon.surgeon$dispatch("295056419", new Object[]{this}) : this.img1;
            }

            public String getIsAutoJump() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1209994012") ? (String) iSurgeon.surgeon$dispatch("1209994012", new Object[]{this}) : this.isAutoJump;
            }

            public String getLinkUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1896587158") ? (String) iSurgeon.surgeon$dispatch("1896587158", new Object[]{this}) : this.linkUrl;
            }

            public String getTrack() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-169161652") ? (String) iSurgeon.surgeon$dispatch("-169161652", new Object[]{this}) : this.track;
            }

            public String getUrl() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1646208016") ? (String) iSurgeon.surgeon$dispatch("-1646208016", new Object[]{this}) : this.url;
            }

            public void setAutoJumpTimeInSec(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1672012666")) {
                    iSurgeon.surgeon$dispatch("1672012666", new Object[]{this, Integer.valueOf(i12)});
                } else {
                    this.autoJumpTimeInSec = i12;
                }
            }

            public void setBackgroundImg(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-915510400")) {
                    iSurgeon.surgeon$dispatch("-915510400", new Object[]{this, str});
                } else {
                    this.backgroundImg = str;
                }
            }

            public void setBackgroundImgLogin(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1492493963")) {
                    iSurgeon.surgeon$dispatch("-1492493963", new Object[]{this, str});
                } else {
                    this.backgroundImgLogin = str;
                }
            }

            public void setBackgroundImgNoLogin(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1801875370")) {
                    iSurgeon.surgeon$dispatch("-1801875370", new Object[]{this, str});
                } else {
                    this.backgroundImgNoLogin = str;
                }
            }

            public void setDeliveryDataResponse(DeliveryDataResponseBean deliveryDataResponseBean) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "944253527")) {
                    iSurgeon.surgeon$dispatch("944253527", new Object[]{this, deliveryDataResponseBean});
                } else {
                    this.deliveryDataResponse = deliveryDataResponseBean;
                }
            }

            public void setHouyiTrack(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "375121340")) {
                    iSurgeon.surgeon$dispatch("375121340", new Object[]{this, str});
                } else {
                    this.houyiTrack = str;
                }
            }

            public void setImg1(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "264057627")) {
                    iSurgeon.surgeon$dispatch("264057627", new Object[]{this, str});
                } else {
                    this.img1 = str;
                }
            }

            public void setIsAutoJump(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1040192578")) {
                    iSurgeon.surgeon$dispatch("1040192578", new Object[]{this, str});
                } else {
                    this.isAutoJump = str;
                }
            }

            public void setLinkUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1343373472")) {
                    iSurgeon.surgeon$dispatch("1343373472", new Object[]{this, str});
                } else {
                    this.linkUrl = str;
                }
            }

            public void setTrack(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1542323626")) {
                    iSurgeon.surgeon$dispatch("1542323626", new Object[]{this, str});
                } else {
                    this.track = str;
                }
            }

            public void setUrl(String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1925707142")) {
                    iSurgeon.surgeon$dispatch("1925707142", new Object[]{this, str});
                } else {
                    this.url = str;
                }
            }
        }

        public String getActivityId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1476089724") ? (String) iSurgeon.surgeon$dispatch("-1476089724", new Object[]{this}) : this.activityId;
        }

        public ContentBean getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1163545919") ? (ContentBean) iSurgeon.surgeon$dispatch("-1163545919", new Object[]{this}) : this.content;
        }

        public int getItemId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "410317451") ? ((Integer) iSurgeon.surgeon$dispatch("410317451", new Object[]{this})).intValue() : this.itemId;
        }

        public String getPositionId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1858838754") ? (String) iSurgeon.surgeon$dispatch("-1858838754", new Object[]{this}) : this.positionId;
        }

        public int getPriority() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1623249803") ? ((Integer) iSurgeon.surgeon$dispatch("-1623249803", new Object[]{this})).intValue() : this.priority;
        }

        public String getTemplateCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "420209985") ? (String) iSurgeon.surgeon$dispatch("420209985", new Object[]{this}) : this.templateCode;
        }

        public void setActivityId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-624024614")) {
                iSurgeon.surgeon$dispatch("-624024614", new Object[]{this, str});
            } else {
                this.activityId = str;
            }
        }

        public void setContent(ContentBean contentBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "875746319")) {
                iSurgeon.surgeon$dispatch("875746319", new Object[]{this, contentBean});
            } else {
                this.content = contentBean;
            }
        }

        public void setItemId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "609100151")) {
                iSurgeon.surgeon$dispatch("609100151", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.itemId = i12;
            }
        }

        public void setPositionId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "395657344")) {
                iSurgeon.surgeon$dispatch("395657344", new Object[]{this, str});
            } else {
                this.positionId = str;
            }
        }

        public void setPriority(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2129646029")) {
                iSurgeon.surgeon$dispatch("2129646029", new Object[]{this, Integer.valueOf(i12)});
            } else {
                this.priority = i12;
            }
        }

        public void setTemplateCode(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "539488701")) {
                iSurgeon.surgeon$dispatch("539488701", new Object[]{this, str});
            } else {
                this.templateCode = str;
            }
        }
    }

    public List<ResultBean> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1218077881") ? (List) iSurgeon.surgeon$dispatch("1218077881", new Object[]{this}) : this.result;
    }

    public void setResult(List<ResultBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281501389")) {
            iSurgeon.surgeon$dispatch("-281501389", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
