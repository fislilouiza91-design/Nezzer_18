package com.alibaba.snsauth.user.naver.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NaverUserInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 4464435704347160747L;
    private String message;
    private ResponseBean response;
    private String resultcode;

    public static class ResponseBean implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 7949862535106349379L;
        private String age;
        private String birthday;
        private String birthyear;
        private String email;
        private String gender;
        private String id;
        private String mobile;
        private String name;
        private String nickname;
        private String profile_image;

        public String getAge() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1647198971") ? (String) iSurgeon.surgeon$dispatch("1647198971", new Object[]{this}) : this.age;
        }

        public String getBirthday() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1116212407") ? (String) iSurgeon.surgeon$dispatch("1116212407", new Object[]{this}) : this.birthday;
        }

        public String getBirthyear() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1353737784") ? (String) iSurgeon.surgeon$dispatch("1353737784", new Object[]{this}) : this.birthyear;
        }

        public String getEmail() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1802765096") ? (String) iSurgeon.surgeon$dispatch("-1802765096", new Object[]{this}) : this.email;
        }

        public String getGender() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1804516677") ? (String) iSurgeon.surgeon$dispatch("-1804516677", new Object[]{this}) : this.gender;
        }

        public String getId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-592028779") ? (String) iSurgeon.surgeon$dispatch("-592028779", new Object[]{this}) : this.id;
        }

        public String getMobile() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1983194652") ? (String) iSurgeon.surgeon$dispatch("1983194652", new Object[]{this}) : this.mobile;
        }

        public String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1933090491") ? (String) iSurgeon.surgeon$dispatch("-1933090491", new Object[]{this}) : this.name;
        }

        public String getNickname() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "648802344") ? (String) iSurgeon.surgeon$dispatch("648802344", new Object[]{this}) : this.nickname;
        }

        public String getProfile_image() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-937282303") ? (String) iSurgeon.surgeon$dispatch("-937282303", new Object[]{this}) : this.profile_image;
        }

        public void setAge(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "942108635")) {
                iSurgeon.surgeon$dispatch("942108635", new Object[]{this, str});
            } else {
                this.age = str;
            }
        }

        public void setBirthday(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "360518407")) {
                iSurgeon.surgeon$dispatch("360518407", new Object[]{this, str});
            } else {
                this.birthday = str;
            }
        }

        public void setBirthyear(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1345960766")) {
                iSurgeon.surgeon$dispatch("1345960766", new Object[]{this, str});
            } else {
                this.birthyear = str;
            }
        }

        public void setEmail(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1854742882")) {
                iSurgeon.surgeon$dispatch("-1854742882", new Object[]{this, str});
            } else {
                this.email = str;
            }
        }

        public void setGender(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1500534141")) {
                iSurgeon.surgeon$dispatch("-1500534141", new Object[]{this, str});
            } else {
                this.gender = str;
            }
        }

        public void setId(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1963296489")) {
                iSurgeon.surgeon$dispatch("1963296489", new Object[]{this, str});
            } else {
                this.id = str;
            }
        }

        public void setMobile(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-45599934")) {
                iSurgeon.surgeon$dispatch("-45599934", new Object[]{this, str});
            } else {
                this.mobile = str;
            }
        }

        public void setName(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-89019847")) {
                iSurgeon.surgeon$dispatch("-89019847", new Object[]{this, str});
            } else {
                this.name = str;
            }
        }

        public void setNickname(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1244291658")) {
                iSurgeon.surgeon$dispatch("-1244291658", new Object[]{this, str});
            } else {
                this.nickname = str;
            }
        }

        public void setProfile_image(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-859644011")) {
                iSurgeon.surgeon$dispatch("-859644011", new Object[]{this, str});
            } else {
                this.profile_image = str;
            }
        }
    }

    public String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-412499764") ? (String) iSurgeon.surgeon$dispatch("-412499764", new Object[]{this}) : this.message;
    }

    public ResponseBean getResponse() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1959841727") ? (ResponseBean) iSurgeon.surgeon$dispatch("1959841727", new Object[]{this}) : this.response;
    }

    public String getResultcode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1784841627") ? (String) iSurgeon.surgeon$dispatch("1784841627", new Object[]{this}) : this.resultcode;
    }

    public void setMessage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518844374")) {
            iSurgeon.surgeon$dispatch("-1518844374", new Object[]{this, str});
        } else {
            this.message = str;
        }
    }

    public void setResponse(ResponseBean responseBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023559111")) {
            iSurgeon.surgeon$dispatch("-2023559111", new Object[]{this, responseBean});
        } else {
            this.response = responseBean;
        }
    }

    public void setResultcode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680599459")) {
            iSurgeon.surgeon$dispatch("1680599459", new Object[]{this, str});
        } else {
            this.resultcode = str;
        }
    }
}
